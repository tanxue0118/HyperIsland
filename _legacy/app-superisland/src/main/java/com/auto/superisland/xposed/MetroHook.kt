package com.auto.superisland.xposed

import android.app.Notification
import android.app.Service
import android.content.Context
import io.github.libxposed.api.XposedModule
import java.lang.reflect.Method
import java.util.Collections
import java.util.IdentityHashMap

/**
 * 地铁导航上岛。
 *
 * ## 三段结构（按进程分流）
 *
 * | 段 | 进程 | 做什么 |
 * |---|---|---|
 * | A 准入 | `com.android.systemui` | hook 插件 loader 上三个准入方法 → 放行地图包 / 放行自己的岛通知 |
 * | B 高德 | `com.autonavi.minimap` | 读 `BusPath`/`BusPathSection`/`Trip` → 归一成 [MetroState] |
 * | C 百度 | `com.baidu.BaiduMap` | 读 `OEMGuideData` → 同上（设备未装则跳过） |
 * | P 发布 | B/C 进程内 | [LiveIslandPublisher] 每 2s 心跳，**自己发**一条常驻通知带岛参数 |
 *
 * ## 本轮（0.6.0）相对 0.5.0 的实质变化
 *
 * 1. **不再等地图发通知**。0.5.0 的注入全挂在 `NotificationManager#notify` /
 *    `Service#startForeground` 上，地图不发通知 = 岛不更新；实测也没有任何
 *    「取数→注入→渲染」成功的证据。现在改为 [LiveIslandPublisher] 自建常驻通知 +
 *    心跳重发（照抄参考实现「地铁岛」`AbstractC0135i` / `IslandKeepAlive` 的节奏）。
 * 2. **载荷换成成品协议**。[IslandPayload] 逐键照抄参考实现的 protocol 3 骨架
 *    （`param_v2` + `param_island` + `coverInfo` + `multiProgressInfo`），
 *    不再是我们自己按 `scene` 表猜的 v1 扁平 JSON。
 * 3. **取数改成乘客视角 + 未知即 null**。[MetroState] 的 `remainStops` 允许为 null，
 *    渲染层省略而不是填 0；`Trip.station_left` 降级为「可疑来源」，
 *    只有在 `[0, 段总站数]` 区间内、且拿不到站点级证据时才用，并且**在日志里标明来源**。
 * 4. **地图自己的通知仍然会被注入**（`origin="map"`），作为附加路径；
 *    但不再是唯一路径。
 *
 * ## 数据语义纪律（本轮最重要的一条）
 *
 * 【已核实 · 设备版 dex 17.03.0.2008】
 * - `Trip.station_left : I`，同名字段还出现在
 *   `com.autonavi.jni.eyrie.amap.tbt.bus.response.BusRealTimeResponse$RealTimeBusInfo`
 *   （**String**，那是实时公交车辆响应）。也就是说 `station_left` 的语义
 *   **可能是「车辆还有几站到下一站」，不是「乘客还有几站下车」**。
 * - `BusPathSection.getNearRealTimeBusTrip()`（jadx5 `BusPathSection.java`）是
 *   「按 `mExactSectionName` 过滤 `tripList`，优先有 `track` 的，按 `dis` 升序取第一个」
 *   —— 即「该线路上最近的一辆车」。
 * ⇒ 所以本轮**不把 `Trip.station_left` 当作剩余站数的主要来源**，改用
 *   `BusPathSection.mStations[]` 的站序（乘客所在段内的位置），
 *   `Trip` 只用来拿下一站名和到站倒计时。
 *   每条快照都会打一行 `AMAP snap ...` 证据日志，标明每个数字的来源，
 *   真机跑一次就能确认哪条通道真的通。
 */
object MetroHook {

    const val PKG_SYSTEMUI = XposedContract.SYSTEMUI_PKG
    const val PKG_AMAP = "com.autonavi.minimap"
    const val PKG_BAIDU = "com.baidu.BaiduMap"

    /** 需要放开准入的地图包。参考实现 `FocusPermissionBypass` 用的也是这三家。 */
    private val MAP_PKGS = setOf(PKG_AMAP, PKG_BAIDU, "com.tencent.map")

    // ── 与 Config.kt 对齐的开关 key（本文件只读，不改 Config.kt）──
    private const val K_GATE = "gate_enabled"
    private const val K_INJECT = "inject_enabled"
    private const val K_METRO = "metro_enabled"

    /**
     * 永远不放开准入的包。
     *
     * - `com.android.systemui`：放开系统自身通知会形成回环（通知 → 上岛 → 又产生通知）
     *
     * 注意 `com.auto.superisland` 已**不在**这个集合里：参考实现会把自己发的岛通知
     * 也放行（`FocusPermissionBypass` 的 `arm` 窗口分支）。我们目前从地图进程发通知
     * （包名是地图），所以暂时用不到，但保留这个语义以免以后挪到 App 进程时踩坑。
     */
    private val NEVER_GATE = setOf("com.android.systemui")

    /** 唯一入口。`SuperIslandModule.onPackageReady` 里加一行调用它。 */
    fun install(module: XposedModule, pkg: String, hostLoader: ClassLoader) {
        when (pkg) {
            PKG_SYSTEMUI -> installGate(module, hostLoader)
            XmsUnlockHook.PKG_XMSF -> XmsUnlockHook.install(module, hostLoader)
            PKG_AMAP -> {
                AmapProbe.install(module, hostLoader)
                installInjector(module, hostLoader, Source.AMAP)
                startPublisher(module, Source.AMAP)
            }
            PKG_BAIDU -> {
                BaiduProbe.install(module, hostLoader)
                installInjector(module, hostLoader, Source.BAIDU)
                startPublisher(module, Source.BAIDU)
            }
            else -> Unit
        }
    }

    // ══════════════════════════════════════════════════════════════════
    // A 段：准入放开（SystemUI 进程 · 插件 ClassLoader）
    // ══════════════════════════════════════════════════════════════════

    /** 插件类名。【实证】反编译 `MIUISystemUIPlugin.apk`（SHA256 与设备一字不差） */
    private const val CLS_FOCUS_UTILS = "miui.systemui.notification.focus.FocusNotifUtils"
    private const val CLS_SIG_CHECKER = "miui.systemui.notification.focus.SignatureChecker"
    private const val CLS_SETTINGS_MGR = "miui.systemui.notification.NotificationSettingsManager"

    private fun installGate(module: XposedModule, hostLoader: ClassLoader) {
        val flags = RemoteFlags(module)
        val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }
        val installed = Collections.newSetFromMap(IdentityHashMap<ClassLoader, Boolean>())

        // 先写一次诊断：即使 loader 永远找不到，App 侧也能看到「模块活着 + 来源 none」
        Diag.write(module, log, XposedContract.SOURCE_NONE)

        fun onPluginLoader(loader: ClassLoader, how: String): Boolean {
            synchronized(installed) {
                if (!installed.add(loader)) return true
            }
            val okShow = hookReplaceTrue(module, log, loader, CLS_FOCUS_UTILS, "canShowFocus", 3)
            val okSig = hookReplaceTrue(module, log, loader, CLS_SIG_CHECKER, "checkSignatures", 1)
            val okCustom = hookReplaceTrue(module, log, loader, CLS_SETTINGS_MGR, "canCustomFocus", 1)
            log.always(
                "A段[$how] canShowFocus=$okShow checkSignatures=$okSig " +
                    "canCustomFocus=$okCustom loader=${loader.javaClass.simpleName}",
            )
            if (!okShow) {
                // 没装上就放回名额，后续来源还能再试
                synchronized(installed) { installed.remove(loader) }
                return false
            }
            installAuthBypass(module, log, loader, how)
            Diag.write(module, log, how)
            return true
        }

        // 先试当前 loader（插件已经初始化的热重启场景能一步到位）
        if (onPluginLoader(hostLoader, "now")) {
            log.always("A段 当前 loader 已装上准入三件套")
            return
        }

        // 走 HookCore 的 IslandLoader 三级策略，等插件 loader 就绪
        val finder = IslandLoader(module, log) { loader, source ->
            if (onPluginLoader(loader, source)) {
                log.always("A段 插件 loader 就绪（$source），准入三件套已装")
            }
        }
        finder.installDiscovery(hostLoader)
        log.always("A段 已挂三级 loader 发现（cache/factory/dynloader/cache-lazy），等插件就绪")
    }

    // ══════════════════════════════════════════════════════════════════
    // A2 段：XMS 授权旁路（真机实证的真墙）
    // ══════════════════════════════════════════════════════════════════

    /**
     * 旁路小米 XMS 授权。
     *
     * ## 为什么准入 hook 不够（真机日志实证）
     *
     * `FocusNotificationController.fetchAuthResult(...)`（插件 `:508-546`）的实际顺序：
     * ```java
     * if (DynamicFeatureConfig.ISLAND_XMS_SWITCHER || settingsManager.canPassXMSPermission(pkg)) → onAuthSuccess
     * if (NotificationUtil.IS_INTERNATIONAL_BUILD)                                            → onAuthSuccess
     * if (!focusNotifUtils.hasCustomFocusView(sbn)) {
     *     if (!signatureChecker.checkSignatures(pkg)) → AuthManager.auth(...); return;   // ★ 我们被卡在这
     *     onAuthSuccess; return;
     * }
     * if (settingsManager.canCustomFocus(pkg) || PromotedNotificationParamUtils.isNotificationPromotedOngoing(sbn))
     *     → onAuthSuccess
     * else { focusNotifUtils.resetAllParam(bundle); → onAuthFailed }                     // ★ 或卡在这
     * ```
     *
     * 真机日志（2026-11-30 23:25:58，发一条自测岛通知）：
     * ```
     * D FocusPlugin: onNotificationPosted 0|com.auto.superisland|20012|null|10343
     * D FocusPlugin: inflateFinishCallback ...
     * E FocusPlugin: onInflateSuccess ...
     * E FocusPlugin: onAuthFailed 0|com.auto.superisland|20012|null|10343 com.auto.superisland   ← ★
     * I FocusPlugin: removeFocusNotificationByKey / removeIslandDataByKey
     * ```
     * 同时 `dumpsys notification` 里这条通知已经是 `focusType=PARAMS`，
     * 证明**我们的 `miui.focus.param` 解析是成功的**，卡点在授权而不是载荷。
     *
     * ## 做法
     *
     * 只对「地铁相关包」放行：地图包 + 模块自己。其余包一律走原逻辑，
     * 不做无差别放行（那会把系统里所有 App 都变成可上岛，副作用太大）。
     *
     * 放行方式不是伪造返回值，而是**直接回调 `onAuthSuccess(key, pkg)`**，
     * 与原代码成功分支完全一致，后续 inflate/finish 链路照常走。
     */
    private fun installAuthBypass(
        module: XposedModule,
        log: HookLog,
        loader: ClassLoader,
        how: String,
    ): Boolean = runCatching {
        val authCls = Class.forName("miui.systemui.notification.auth.AuthManager", false, loader)
        val target = authCls.declaredMethods.firstOrNull {
            it.name == "auth" && it.parameterTypes.size == 4
        } ?: run {
            log.warn("A2段[$how] AuthManager#auth(Context,String,String,cb) 未找到")
            return false
        }
        val cbCls = Class.forName(
            "miui.systemui.notification.focus.InflateAndAuthCallBack", false, loader,
        )
        val onSuccess = cbCls.methods.firstOrNull {
            it.name == "onAuthSuccess" && it.parameterTypes.size == 2
        } ?: run {
            log.warn("A2段[$how] InflateAndAuthCallBack#onAuthSuccess 未找到")
            return false
        }
        target.isAccessible = true
        onSuccess.isAccessible = true

        val handle = SafeHook.hook(module, target, "metro:auth:bypass", log) { chain ->
            val key = chain.args.getOrNull(1) as? String
            val pkg = chain.args.getOrNull(2) as? String
            val cb = chain.args.getOrNull(3)
            val flags = flagsOf(module)
            val allow = pkg != null && cb != null && key != null &&
                flags.bool(K_METRO, false) &&
                (pkg in MAP_PKGS || pkg == PKG_SELF)
            if (allow) {
                log.always("AUTH bypass xms key=$key pkg=$pkg")
                runCatching { onSuccess.invoke(cb, key, pkg) }
                null // void
            } else {
                log.detail("auth-passthru") { "AUTH passthru pkg=$pkg" }
                chain.proceed()
            }
        }
        if (handle != null) log.always("A2段[$how] XMS 授权旁路已装（仅地图包/模块自身）")
        handle != null
    }.getOrElse {
        log.warn("A2段[$how] 授权旁路失败: ${it.javaClass.simpleName}: ${it.message}")
        false
    }

    /** 模块自身包名（自己发的岛通知从这里来）。 */
    private const val PKG_SELF = "com.auto.superisland"

    /** 同一个 (方法, 包名) 只打一次 always，避免刷屏。 */
    private val gateHitKeys = HashSet<String>()

    private fun logHit(method: String, pkg: String?): Boolean = synchronized(gateHitKeys) {
        if (gateHitKeys.size > 256) gateHitKeys.clear()
        gateHitKeys.add("$method|${pkg ?: "-"}")
    }

    /**
     * hook 一个返回 `boolean` 的方法并**替换**为常量 `true`。
     *
     * 用「方法名 + 参数个数 + 返回 boolean」匹配，避免插件 loader 与模块 loader 的
     * `Class` 身份不同导致 `getDeclaredMethod(typeArray)` 失配。
     *
     * 返回类型纪律：三个方法都是 `Z`，必须返回 Kotlin `Boolean`（`java.lang.Boolean.TRUE`），
     * 返 Int 会让 SystemUI 在 JNI 层类型不匹配直接崩。
     *
     * @return true=装成功；false=类在但方法没找到 / hook 抛错
     */
    private fun hookReplaceTrue(
        module: XposedModule,
        log: HookLog,
        loader: ClassLoader,
        className: String,
        methodName: String,
        paramCount: Int,
    ): Boolean {
        val clazz = try {
            Class.forName(className, false, loader)
        } catch (t: Throwable) {
            log.detail("probe-$className") { "PROBE miss $className (${t.javaClass.simpleName})" }
            return false
        }
        val candidates = clazz.declaredMethods.filter { m ->
            m.name == methodName &&
                m.parameterTypes.size == paramCount &&
                m.returnType == java.lang.Boolean.TYPE
        }
        val target = candidates.firstOrNull { m -> m.parameterTypes.all { it == String::class.java } }
            ?: candidates.firstOrNull()

        if (target == null) {
            log.warn(
                "PROBE $className 里找不到 $methodName/${paramCount}->Z，" +
                    "同名候选=" + clazz.declaredMethods.filter { it.name == methodName }
                        .joinToString { m -> "(" + m.parameterTypes.joinToString(",") { it.simpleName } + ")" },
            )
            return false
        }
        log.always(
            "PROBE $className#$methodName 选中(" +
                target.parameterTypes.joinToString(",") { it.simpleName } + ")Z",
        )
        target.isAccessible = true
        val handle = SafeHook.hook(module, target, "metro:gate:$methodName", log) { chain ->
            val flags = flagsOf(module)
            val pkg = chain.args.firstOrNull { it is String } as? String

            if (pkg != null && pkg in NEVER_GATE) {
                log.detail("gate-skip-$pkg") { "gate skip system pkg=$pkg ($methodName)" }
                return@hook chain.proceed()
            }

            // 两条独立的放行理由：
            // 1) 用户打开了「准入放开」总开关 → 按白名单过滤后放行
            // 2) 用户打开了「地铁导航上岛」→ 地图包无条件放行
            //    （地铁是我们自己发的岛通知，语义上属于地铁功能的一部分，
            //     不应该因为用户没开通用准入而失效 —— 这是 0.5.0 静默失效的教训之一）
            val byGate = flags.bool(K_GATE, false) &&
                (pkg == null || flags.whitelist().let { it.isEmpty() || pkg in it })
            val byMetro = flags.bool(K_METRO, false) && pkg != null && pkg in MAP_PKGS

            if (byGate || byMetro) {
                if (logHit(methodName, pkg)) {
                    log.always("GATE allow pkg=$pkg byGate=$byGate byMetro=$byMetro ($methodName)")
                }
                java.lang.Boolean.TRUE // ★ 不调 proceed()，直接 true
            } else {
                log.detail("gate-miss") {
                    "gate proceed pkg=$pkg byGate=$byGate byMetro=$byMetro ($methodName)"
                }
                chain.proceed()
            }
        }
        if (handle != null) log.always("HOOK ok  $className#$methodName -> true")
        return handle != null
    }

    // ══════════════════════════════════════════════════════════════════
    // B 段：高德取数 → MetroState
    // ══════════════════════════════════════════════════════════════════

    /**
     * 高德数据抓取器。
     *
     * 【实证 · 设备版 dex 17.03.0.2008 实测仍存在】
     * ```
     * Lcom/autonavi/minimap/route/bus/localbus/RouteBusResultData;
     *   . getFocusBusPath() / getFocusBusPathIndex() / getFocusStationIndex()
     *   . mBusPathsResult : BusPaths
     * Lcom/autonavi/bundle/routecommon/entity/BusPaths;  . mBusPaths : [BusPath]
     * Lcom/autonavi/bundle/routecommon/entity/BusPath;
     *   . mPathSections : [BusPathSection]  . mNearTrip : Trip  . mSectionNum : I  . isSubway(I)Z
     * Lcom/autonavi/bundle/routecommon/entity/BusPathSection;
     *   . mBusType : I  . mStationNum : I  . mStations : [Station]
     *   . mSectionName/mExactSectionName/mStartName/mEndName/mTransferTip : String
     *   . tripList : Vector<Trip>  . subway_inport/subway_outport : SubwayPort
     *   . getNearRealTimeBusTrip() : Trip
     * Lcom/autonavi/bundle/routecommon/entity/Station;
     *   . isNearestStation : Z  . mStationdirection : I  . mName : String
     * Lcom/autonavi/bundle/routecommon/entity/Trip;
     *   . station_left : I  . arrival : I  . lindName/stationName : String  . track : ArrayList
     * ```
     *
     * **只读 public 字段 + 只调已知方法，不按类名强转**，高德热修复换实现也不会 CCE。
     */
    private object AmapProbe {

        /** `getFocusBusPath()` 返回的整条方案 */
        @Volatile private var path: Any? = null

        /** 最近一次 `getNearRealTimeBusTrip()` 的宿主段与其返回值 */
        @Volatile private var section: Any? = null
        @Volatile private var trip: Any? = null

        /** 最近一次 `RouteBusResultData.parse(...)` 的实例（path 为空时兜底） */
        @Volatile private var result: Any? = null

        /** 最近一次快照时间，用于判断缓存是否过期（行程结束后不该一直沿用） */
        @Volatile private var updatedAt: Long = 0L

        /** 缓存有效期：超过这么久没刷新就当作没有行程。 */
        private const val CACHE_TTL_MS = 90_000L

        private val PROBES = listOf(
            "com.autonavi.minimap.route.bus.localbus.RouteBusResultData",
            "com.autonavi.bundle.routecommon.entity.BusPath",
            "com.autonavi.bundle.routecommon.entity.BusPathSection",
            "com.autonavi.bundle.routecommon.entity.Trip",
            "com.autonavi.bundle.routecommon.entity.Station",
        )

        fun install(module: XposedModule, loader: ClassLoader) {
            val flags = RemoteFlags(module)
            val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }

            var hit = 0
            PROBES.forEach { name ->
                try {
                    Class.forName(name, false, loader)
                    hit++
                    log.always("PROBE ok   $name")
                } catch (t: Throwable) {
                    log.detail("probe-$name") { "PROBE miss $name (${t.javaClass.simpleName})" }
                }
            }
            log.always("B段 高德：${hit}/${PROBES.size} 个类命中")

            // ① 主取数：getFocusBusPath() after → BusPath
            hookAfter(module, log, loader,
                "com.autonavi.minimap.route.bus.localbus.RouteBusResultData",
                "getFocusBusPath", "metro:amap:focusPath",
            ) { self, ret ->
                if (self != null) result = self
                if (ret != null) {
                    path = ret
                    updatedAt = System.currentTimeMillis()
                }
            }

            // ② 实时进度：getNearRealTimeBusTrip() after → 段 + Trip
            hookAfter(module, log, loader,
                "com.autonavi.bundle.routecommon.entity.BusPathSection",
                "getNearRealTimeBusTrip", "metro:amap:nearTrip",
            ) { self, ret ->
                if (ret != null) {
                    section = self
                    trip = ret
                    updatedAt = System.currentTimeMillis()
                }
            }

            // ③ 解析落库：RouteBusResultData.parse(JSONObject,int) after → 记录最新结果实例
            runCatching {
                val c = Class.forName(
                    "com.autonavi.minimap.route.bus.localbus.RouteBusResultData", false, loader,
                )
                val m = c.declaredMethods.firstOrNull {
                    it.name == "parse" && it.parameterTypes.size == 2
                } ?: throw NoSuchMethodException("parse(?,?)")
                m.isAccessible = true
                SafeHook.hook(module, m, "metro:amap:parse", log) { chain ->
                    val r = chain.proceed()
                    runCatching {
                        result = chain.thisObject
                        updatedAt = System.currentTimeMillis()
                    }
                    r
                }?.let { log.always("HOOK ok  RouteBusResultData#parse(JSONObject,int)") }
            }.onFailure { log.detail("amap-parse") { "skip parse: ${it.javaClass.simpleName}" } }
        }

        private fun hookAfter(
            module: XposedModule,
            log: HookLog,
            loader: ClassLoader,
            className: String,
            methodName: String,
            hookId: String,
            onAfter: (self: Any?, ret: Any?) -> Unit,
        ) {
            runCatching {
                val c = Class.forName(className, false, loader)
                val m = c.declaredMethods.firstOrNull {
                    it.name == methodName && it.parameterTypes.isEmpty()
                } ?: throw NoSuchMethodException("$className#$methodName()")
                m.isAccessible = true
                SafeHook.hook(module, m, hookId, log) { chain ->
                    val r = chain.proceed()
                    runCatching { onAfter(chain.thisObject, r) }
                    r
                }?.let { log.always("HOOK ok  $className#$methodName()") }
            }.onFailure {
                log.detail("skip-$methodName") { "skip $className#$methodName: ${it.javaClass.simpleName}" }
            }
        }

        /**
         * 把当前高德对象归一成乘客视角的 [MetroState]。
         *
         * 每个数字的来源都会写进 `evidence`，随日志一起打出来 —— 这样真机跑一次就知道
         * 哪条通道真的通，不用再靠猜。
         */
        fun snapshot(module: XposedModule): MetroState? {
            val flags = RemoteFlags(module)
            val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }

            val now = System.currentTimeMillis()
            if (updatedAt > 0 && now - updatedAt > CACHE_TTL_MS) {
                log.detail("amap-stale") { "snapshot: cache stale (${now - updatedAt}ms), ignore" }
                return null
            }

            val p = path ?: fallbackPath() ?: return null
            val sections = (pick(p, "mPathSections") as? Array<*>)?.filterNotNull() ?: return null
            if (sections.isEmpty()) return null

            val secs = sections
            val subwayIdx = subwayIndices(secs)
            if (subwayIdx.isEmpty()) {
                log.detail("amap-nosubway") {
                    "有 BusPath 但无地铁段，mBusType=" + secs.joinToString { pickInt(it, "mBusType").toString() }
                }
                return null
            }

            val evidence = StringBuilder()

            // ── 当前段：优先「含乘客最近站（isNearestStation）」的段，其次缓存的 trip 宿主段，
            //            再次第一个地铁段
            val nearest = findNearestStationSection(secs, subwayIdx)
            val cachedSecIdx = secs.indexOfFirst { it === section }
            val curIdx = nearest?.first
                ?: cachedSecIdx.takeIf { it >= 0 && it in subwayIdx }
                ?: subwayIdx.first()
            val sec = secs[curIdx]
            evidence.append("secIdx=").append(curIdx)
            evidence.append(" type=").append(pickInt(sec, "mBusType"))
            evidence.append(" pick=").append(
                when {
                    nearest != null -> "nearestStation"
                    curIdx == cachedSecIdx -> "cachedTrip"
                    else -> "firstSubway"
                },
            )

            val stations = (pick(sec, "mStations") as? Array<*>)?.filterNotNull().orEmpty()
            val totalRaw = pickInt(sec, "mStationNum", 0)
            val total = if (totalRaw > 0) totalRaw else stations.size

            // ── 段内位置：优先 isNearestStation，其次 Trip.stationName 反查站名
            val nearestPos = nearest?.second ?: stations.indexOfFirst { pick(it, "isNearestStation") == true }
            val t = if (section === sec && trip != null) trip else pickTrip(sec, p)
            val tripStation = t?.let { pickStr(it, "stationName") }
            val tripPos = tripStation?.let { name ->
                stations.indexOfFirst { pickStr(it, "mName") == name }
            } ?: -1
            val pos = if (nearestPos >= 0) nearestPos else tripPos.takeIf { it >= 0 }
            evidence.append(" stations=").append(stations.size)
            evidence.append(" pos=").append(pos)
            evidence.append(" posSrc=").append(
                when {
                    nearestPos >= 0 -> "isNearestStation"
                    tripPos >= 0 -> "trip.stationName"
                    else -> "unknown"
                },
            )

            // ── 剩余站数：乘客视角 = 段内还有几站到本段终点
            var remain: Int? = null
            var remainSrc = "unknown"
            if (pos != null && stations.size > 0) {
                remain = (stations.size - 1 - pos).coerceAtLeast(0)
                remainSrc = "stationIndex"
            } else {
                val left = t?.let { pickInt(it, "station_left", -1) } ?: -1
                evidence.append(" tripLeft=").append(left)
                // ⚠ station_left 是「实时车还有几站」的可疑语义，只在区间合理时兜底使用
                if (total > 0 && left in 0..total) {
                    remain = left
                    remainSrc = "tripStationLeft(suspect)"
                }
            }
            evidence.append(" remain=").append(remain).append("(").append(remainSrc).append(')')

            val line = (t?.let { pickStr(it, "lindName") })
                ?: pickStr(sec, "mSectionName")
                ?: pickStr(sec, "mExactSectionName")
                ?: "地铁"
            val next = tripStation
                ?: stations.getOrNull((pos ?: -1) + 1)?.let { pickStr(it, "mName") }
                ?: pickStr(sec, "mEndName")
            val dest = pickStr(sec, "mEndName")
                ?: secs.lastOrNull()?.let { pickStr(it, "mEndName") }

            // ── 换乘：本段 mTransferTip 优先，其次后面第一个地铁段的线路名
            val transfer = pickStr(sec, "mTransferTip")?.let(::cleanTransferTip)
                ?: nextSubwaySection(secs, curIdx)?.let { pickStr(it, "mSectionName") }
            val transferStation = pickStr(sec, "mEndName")

            // ── 当前站名（列车停靠/通过）
            val current = stations.getOrNull(pos ?: -1)?.let { pickStr(it, "mName") }

            val arrival = t?.let { pickInt(it, "arrival", -1) } ?: -1
            val state = MetroState(
                srcPkg = PKG_AMAP,
                lineName = line,
                nextStation = next,
                currentStation = current,
                destination = dest,
                remainStops = remain,
                totalStops = total.takeIf { it > 0 },
                stationIndex = pos?.let { (it + 1).takeIf { p2 -> p2 > 0 } },
                transferLine = transfer,
                transferStation = transferStation,
                isTerminal = arrival in 0..15 && remain == 0,
                source = "amap",
            )
            evidence.append(" line=").append(line)
            evidence.append(" next=").append(next ?: "-")
            evidence.append(" transfer=").append(transfer ?: "-")
            evidence.append(" arrival=").append(arrival)
            log.detail("amap-snap") { "AMAP snap " + evidence }
            // 状态变化时打 always，保证用户/开发者一眼看到地铁真的进链路了
            logStateOnce(log, state)
            return state
        }

        private fun fallbackPath(): Any? {
            val r = result ?: return null
            val busPaths = pick(r, "mBusPathsResult") ?: return null
            val arr = (pick(busPaths, "mBusPaths") as? Array<*>)
                ?: (pick(busPaths, "mBusPathList") as? Array<*>)
                ?: return null
            return arr.filterNotNull().firstOrNull()
        }

        private fun subwayIndices(secs: List<Any>): List<Int> = secs.indices.filter { i ->
            isSubway(pickInt(secs[i], "mBusType")) || hasSubwayPort(secs[i])
        }

        /** `subway_inport` / `subway_outport` 非空也是地铁段的强信号。 */
        private fun hasSubwayPort(sec: Any): Boolean =
            pick(sec, "subway_inport") != null || pick(sec, "subway_outport") != null

        /** 找「乘客最近站」落在哪个地铁段，返回 (段下标, 段内站下标)。 */
        private fun findNearestStationSection(secs: List<Any>, subwayIdx: List<Int>): Pair<Int, Int>? {
            subwayIdx.forEach { i ->
                val stations = (pick(secs[i], "mStations") as? Array<*>)?.filterNotNull() ?: return@forEach
                val pos = stations.indexOfFirst { pick(it, "isNearestStation") == true }
                if (pos >= 0) return i to pos
            }
            return null
        }

        /** 从 [from] 之后找第一个真正的地铁段（跳过步行段）。 */
        private fun nextSubwaySection(secs: List<Any>, from: Int): Any? {
            for (i in (from + 1) until secs.size) {
                val s = secs[i]
                if (isSubway(pickInt(s, "mBusType")) || hasSubwayPort(s)) return s
            }
            return null
        }

        /** `tripList` 里挑最有意义的：有 track 优先，其次 dis 最小（与高德自己一致）。 */
        private fun pickTrip(sec: Any?, realPath: Any?): Any? {
            val list = (pick(sec, "tripList") as? List<*>)?.filterNotNull()
            if (list.isNullOrEmpty()) return pick(realPath, "mNearTrip")
            val withTrack = list.filter { pick(it, "track") != null }
            val pool = if (withTrack.isNotEmpty()) withTrack else list
            return pool.minByOrNull { pickInt(it, "dis", Int.MAX_VALUE) } ?: pool.firstOrNull()
        }

        private fun cleanTransferTip(raw: String): String? {
            val s = raw.trim()
            if (s.isEmpty()) return null
            val m = Regex("换乘\\s*([^\\s，,。；;]+)").find(s)
            return (m?.groupValues?.getOrNull(1) ?: s).takeIf { it.isNotBlank() }
        }
    }

    // ══════════════════════════════════════════════════════════════════
    // C 段：百度取数
    // ══════════════════════════════════════════════════════════════════

    /**
     * 百度数据抓取器。
     *
     * 【实证】类与字段（本地下载样本 `classes13.dex` 反编译；**设备未装百度地图**，
     * 只装了百度输入法，所以这段代码在真机上不会被触发，保留是为了换机后可用）：
     * ```
     * com.baidu.baidumaps.route.busnavi.OEMGuideData
     *   remainStopCount : String   ★ 还剩几站（是 String，不是 int）
     *   lineName / stationName / isSubWay / isTransfer / transferNameDesc / status
     * com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData
     *   getRemainStopCountInStep() / getTotalStopCountInStep()
     * ```
     * ⚠ `OEMGuideData` 被 `com.baidu.titan.sdk.runtime` 热修复框架插桩 →
     * **不 hook getter**，改 hook 构造器拿实例后直接读 public 字段。
     */
    private object BaiduProbe {

        @Volatile private var guide: Any? = null
        @Volatile private var bindData: Any? = null
        @Volatile private var updatedAt: Long = 0L

        private const val CLS_GUIDE = "com.baidu.baidumaps.route.busnavi.OEMGuideData"
        private const val CLS_BIND = "com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData"
        private const val CLS_STRATEGY = "com.baidu.baidumaps.route.bus.reminder.strategy.SubwayRemindStrategy"

        fun install(module: XposedModule, loader: ClassLoader) {
            val flags = RemoteFlags(module)
            val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }

            val present = runCatching { Class.forName(CLS_GUIDE, false, loader) }.isSuccess
            if (!present) {
                log.always("PROBE miss $CLS_GUIDE → 百度未安装 / 类被混淆，C 段跳过（属预期）")
                return
            }

            runCatching {
                val c = Class.forName(CLS_GUIDE, false, loader)
                var n = 0
                c.declaredConstructors.forEach { ctor ->
                    ctor.isAccessible = true
                    SafeHook.hook(module, ctor, "metro:baidu:guide-ctor", log) { chain ->
                        val r = chain.proceed()
                        runCatching {
                            guide = chain.thisObject
                            updatedAt = System.currentTimeMillis()
                        }
                        r
                    }?.let { n++ }
                }
                log.always("HOOK ok  OEMGuideData 构造器 ×$n")
            }.onFailure { log.detail("baidu-ctor") { "skip OEMGuideData ctor: ${it.javaClass.simpleName}" } }

            runCatching {
                val c = Class.forName(CLS_BIND, false, loader)
                var n = 0
                c.declaredMethods.filter {
                    it.name in setOf("getRemainStopCountInStep", "getTotalStopCountInStep") &&
                        it.parameterTypes.isEmpty()
                }.forEach { m ->
                    m.isAccessible = true
                    SafeHook.hook(module, m, "metro:baidu:bind-" + m.name, log) { chain ->
                        val r = chain.proceed()
                        runCatching {
                            bindData = chain.thisObject
                            updatedAt = System.currentTimeMillis()
                        }
                        r
                    }?.let { n++ }
                }
                log.always("HOOK ok  BusSolutionBindData 站数 getter ×$n")
            }.onFailure { log.detail("baidu-bind") { "skip BusSolutionBindData: ${it.javaClass.simpleName}" } }

            runCatching {
                val c = Class.forName(CLS_STRATEGY, false, loader)
                val m = c.declaredMethods.firstOrNull { it.name == "doRemind" }
                    ?: throw NoSuchMethodException("doRemind")
                m.isAccessible = true
                SafeHook.hook(module, m, "metro:baidu:doRemind", log) { chain ->
                    chain.proceed()
                }?.let { log.always("HOOK ok  SubwayRemindStrategy#doRemind（观测点）") }
            }.onFailure { log.detail("baidu-remind") { "skip doRemind: ${it.javaClass.simpleName}" } }
        }

        fun snapshot(module: XposedModule): MetroState? {
            val g = guide ?: return null
            val flags = RemoteFlags(module)
            val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }

            if (pick(g, "isSubWay") != true) return null
            val line = pickStr(g, "lineName") ?: return null

            val remainStr = pickStr(g, "remainStopCount")
            val remain = remainStr?.filter { it.isDigit() }?.toIntOrNull()
            val total = bindData?.let { pickInt(it, "mTotalStopCountInStep", 0) }?.takeIf { it > 0 }
            val status = pickInt(g, "status", -1)

            val state = MetroState(
                srcPkg = PKG_BAIDU,
                lineName = line,
                nextStation = pickStr(g, "stationName"),
                destination = null,
                remainStops = remain,
                totalStops = total,
                stationIndex = null,
                transferLine = if (pick(g, "isTransfer") == true) pickStr(g, "transferNameDesc") else null,
                transferStation = null,
                // status: NAVI_END_STATION=5, NAVI_NEXT_STATION=6
                isTerminal = status == 5,
                source = "baidu",
            )
            log.detail("baidu-snap") {
                "BAIDU snap line=$line remain=$remain total=$total status=$status"
            }
            logStateOnce(log, state)
            return state
        }
    }

    // ══════════════════════════════════════════════════════════════════
    // 通用：文本兜底（地图内部对象拿不到时，从它自己的通知文案里抠）
    // ══════════════════════════════════════════════════════════════════

    /** 最近一次看到的导航通知文案（给发布器兜底用）。 */
    @Volatile private var lastTitle: String = ""
    @Volatile private var lastText: String = ""
    @Volatile private var lastTextAt: Long = 0L

    /**
     * 从通知文案解析地铁状态。
     *
     * 只认有明确数量语义的短语，宁可返回 null 也不猜：
     * `还有 3 站` / `剩余 3 站` / `还有 3 站到人民广场` / `换乘 2号线` / `下一站 人民广场`。
     */
    private fun parseFromText(title: String, text: String, source: Source): MetroState? {
        val all = "$title $text"
        if (all.isBlank()) return null

        val remain = Regex("(?:还有|剩余|还剩|剩)\\s*(\\d{1,2})\\s*站").find(all)
            ?.groupValues?.getOrNull(1)?.toIntOrNull()
        val line = Regex("(?:地铁)?\\s*(\\d{1,2})\\s*号线").find(all)?.value?.trim()
            ?: Regex("([\\u4e00-\\u9fa5]{2,6}线)").find(all)?.value?.trim()
        val transfer = Regex("换乘\\s*([^\\s，,。；;、]{1,8})").find(all)?.groupValues?.getOrNull(1)
        val next = Regex("(?:下一站|前方到站|即将到达)\\s*[:：]?\\s*([\\u4e00-\\u9fa5A-Za-z0-9]{2,12})")
            .find(all)?.groupValues?.getOrNull(1)
        val dest = Regex("(?:开往|往)\\s*([\\u4e00-\\u9fa5A-Za-z0-9]{2,12})").find(all)
            ?.groupValues?.getOrNull(1)

        if (remain == null && line == null && next == null && transfer == null) return null

        return MetroState(
            srcPkg = if (source == Source.AMAP) PKG_AMAP else PKG_BAIDU,
            lineName = line ?: "地铁",
            nextStation = next,
            currentStation = null,
            destination = dest,
            remainStops = remain,
            totalStops = null,
            stationIndex = null,
            transferLine = transfer,
            transferStation = null,
            isTerminal = all.contains("已到达") || all.contains("行程结束"),
            source = "text",
        )
    }

    // ══════════════════════════════════════════════════════════════════
    // P 段：发布器（自己发岛通知，不等地图）
    // ══════════════════════════════════════════════════════════════════

    private fun startPublisher(module: XposedModule, source: Source) {
        val flags = RemoteFlags(module)
        val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }

        LiveIslandPublisher.attach(
            state = {
                val metroOn = flags.bool(K_METRO, false)
                if (!metroOn) {
                    null
                } else {
                    val fromProbe = when (source) {
                        Source.AMAP -> AmapProbe.snapshot(module)
                        Source.BAIDU -> BaiduProbe.snapshot(module)
                    }
                    fromProbe ?: textStateFromCache(source)
                }
            },
            ctx = { appContext() },
            log = { log },
        )
        log.always("P段 发布器已挂（${source.tag}），心跳 ${2}000ms")
    }

    /** 内部对象拿不到时，用最近一次导航通知的文案兜底（15 秒内有效）。 */
    private fun textStateFromCache(source: Source): MetroState? {
        if (lastTextAt == 0L) return null
        if (System.currentTimeMillis() - lastTextAt > 15_000L) return null
        return parseFromText(lastTitle, lastText, source)
    }

    /** 拿一个能做 NotificationManager / ContentResolver 操作的 Context。 */
    private fun appContext(): Context? {
        val at = try {
            Class.forName("android.app.ActivityThread")
        } catch (t: Throwable) {
            return null
        }
        runCatching {
            val c = at.getMethod("currentApplication").invoke(null) as? Context
            if (c != null) return c
        }
        runCatching {
            val thread = at.getMethod("currentActivityThread").invoke(null) ?: return@runCatching
            val m = at.getDeclaredMethod("getSystemContext")
            m.isAccessible = true
            val c = m.invoke(thread) as? Context
            if (c != null) return c
        }
        return null
    }

    // ══════════════════════════════════════════════════════════════════
    // 注入器：把岛参数写进地图自己的通知（附加路径）
    // ══════════════════════════════════════════════════════════════════

    private enum class Source(val tag: String) {
        AMAP("amap"),
        BAIDU("baidu"),
    }

    /** 已注入过的签名，避免同一状态刷日志。 */
    private val injectedKeys = HashSet<String>()

    /** 最近一次打过的状态签名（always 日志用）。 */
    @Volatile private var lastLoggedSig: String = ""

    private fun logStateOnce(log: HookLog, state: MetroState) {
        val sig = state.signature()
        if (sig == lastLoggedSig) return
        lastLoggedSig = sig
        log.always(
            "STATE line=${state.lineName} next=${state.nextStation ?: "-"} " +
                "remain=${state.remainStops ?: "?"}/${state.totalStops ?: "?"} " +
                "idx=${state.stationIndex ?: "?"} transfer=${state.transferLine ?: "-"} " +
                "src=${state.source}",
        )
    }

    private fun installInjector(module: XposedModule, loader: ClassLoader, source: Source) {
        val flags = RemoteFlags(module)
        val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }
        var n = 0
        n += hookNotify(module, log, loader, 2, source)
        n += hookNotify(module, log, loader, 3, source)
        n += hookStartForeground(module, log, loader, 2, source)
        n += hookStartForeground(module, log, loader, 3, source)
        log.always("注入器[${source.tag}] 装上 $n 个 hook（需 metro_enabled 开）")
    }

    private fun hookNotify(
        module: XposedModule,
        log: HookLog,
        loader: ClassLoader,
        argc: Int,
        source: Source,
    ): Int = runCatching {
        val c = Class.forName("android.app.NotificationManager", false, loader)
        val m = c.declaredMethods.firstOrNull {
            it.name == "notify" && it.parameterTypes.size == argc &&
                it.parameterTypes.last() == Notification::class.java
        } ?: return 0
        m.isAccessible = true
        SafeHook.hook(module, m, "metro:inject:notify$argc", log) { chain ->
            runCatching { beforeSend(module, log, chain.args.lastOrNull() as? Notification, source) }
            chain.proceed()
        }?.let {
            log.always("HOOK ok  NotificationManager#notify/$argc")
            1
        } ?: 0
    }.getOrElse {
        log.detail("notify$argc-err") { "skip notify/$argc: ${it.javaClass.simpleName}" }
        0
    }

    private fun hookStartForeground(
        module: XposedModule,
        log: HookLog,
        loader: ClassLoader,
        argc: Int,
        source: Source,
    ): Int = runCatching {
        val c = Class.forName("android.app.Service", false, loader)
        val m = c.declaredMethods.firstOrNull {
            it.name == "startForeground" && it.parameterTypes.size == argc &&
                it.parameterTypes.getOrNull(1) == Notification::class.java
        } ?: return 0
        m.isAccessible = true
        SafeHook.hook(module, m, "metro:inject:fg$argc", log) { chain ->
            runCatching { beforeSend(module, log, chain.args.getOrNull(1) as? Notification, source) }
            chain.proceed()
        }?.let {
            log.always("HOOK ok  Service#startForeground/$argc")
            1
        } ?: 0
    }.getOrElse {
        log.detail("fg$argc-err") { "skip startForeground/$argc: ${it.javaClass.simpleName}" }
        0
    }

    /**
     * 过滤 → 取数 → 拼 JSON → 塞 extras。
     *
     * 注意顺序：先判 `isSelfPosting()`，否则我们自己发的那条通知会被这里重新注入，
     * 形成「注入 → notify → 再注入」的循环。
     */
    private fun beforeSend(module: XposedModule, log: HookLog, n: Notification?, source: Source) {
        if (n == null) return
        if (LiveIslandPublisher.isSelfPosting()) return

        val extras = n.extras ?: return
        val title = extras.getCharSequence("android.title")?.toString() ?: ""
        val text = extras.getCharSequence("android.text")?.toString() ?: ""

        // 无论开关是否打开，都记下文案备兜底（内存里，代价极低）
        if (looksLikeNavigation(n, title, text)) {
            lastTitle = title
            lastText = text
            lastTextAt = System.currentTimeMillis()
        }

        val flags = flagsOf(module)
        if (!flags.bool(K_METRO, false)) return
        if (!looksLikeNavigation(n, title, text)) return

        val state = when (source) {
            Source.AMAP -> AmapProbe.snapshot(module)
            Source.BAIDU -> BaiduProbe.snapshot(module)
        } ?: parseFromText(title, text, source) ?: return

        val ctx = appContext()
        val proto = IslandPayload.protocolVersion(ctx, log)
        val bytes = IslandPayload.inject(n, state, proto, ORIGIN_MAP, ctx, log)
        if (bytes <= 0) return

        val key = state.signature()
        val firstTime = synchronized(injectedKeys) {
            if (injectedKeys.size > 512) injectedKeys.clear()
            injectedKeys.add(key)
        }
        if (firstTime) {
            log.always(
                "INJECT[map] ${source.tag} line=${state.lineName} remain=${state.remainStops ?: "?"} " +
                    "proto=$proto bytes=$bytes",
            )
        } else {
            log.detail("inject-dup") { "INJECT[map] $key（重复状态）" }
        }
    }

    /** 地图导航通知的判据：高德自己打的标记 / category / 文案形态，三者任一。 */
    private fun looksLikeNavigation(n: Notification, title: String, text: String): Boolean {
        val extras = n.extras ?: return false
        if (extras.getBoolean("com.autonavi.minimap.navigating", false)) return true
        if ("navigation" == n.category) return true
        val all = "$title $text"
        return all.contains("站") &&
            (all.contains("还有") || all.contains("换乘") || all.contains("到站") || all.contains("下一站"))
    }

    /** 来源标记：写进 `superisland.origin`，与参考实现 `subwayisland.origin` 同构。 */
    private const val ORIGIN_MAP = "map"

    // ══════════════════════════════════════════════════════════════════
    // 反射读字段（不按类名强转）
    // ══════════════════════════════════════════════════════════════════

    private fun pick(obj: Any?, field: String): Any? {
        if (obj == null) return null
        return runCatching { obj.javaClass.getField(field).get(obj) }.getOrNull()
    }

    private fun pickInt(obj: Any?, field: String, def: Int = 0): Int =
        when (val v = pick(obj, field)) {
            is Int -> v
            is Number -> v.toInt()
            is String -> v.toIntOrNull() ?: def
            else -> def
        }

    private fun pickStr(obj: Any?, field: String): String? =
        (pick(obj, field) as? String)?.trim()?.takeIf { it.isNotEmpty() }

    /**
     * 地铁段判据。
     *
     * 【实证】`BusPath.isSubway(int)` = `i == 2 || i == 3 || i == 10`（jadx5 `BusPath.java`）。
     * 另有强信号 `subway_inport` / `subway_outport`（`BusPathSection.SubwayPort`）非空。
     */
    private fun isSubway(busType: Int): Boolean = busType == 2 || busType == 3 || busType == 10

    // ══════════════════════════════════════════════════════════════════
    // 开关 / 诊断
    // ══════════════════════════════════════════════════════════════════

    /** 每进程一个 [RemoteFlags]（它内部有 800ms TTL 缓存，不能每次新建） */
    private val flagsCache = HashMap<String, RemoteFlags>()

    private fun flagsOf(module: XposedModule): RemoteFlags {
        val key = System.identityHashCode(module).toString()
        return synchronized(flagsCache) {
            flagsCache.getOrPut(key) { RemoteFlags(module) }
        }
    }

    /** 类型锚点，防误删 import */
    @Suppress("unused")
    private val anchors: List<Class<*>> = listOf(Service::class.java, Method::class.java)
}
