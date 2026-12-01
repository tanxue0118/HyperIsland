package io.github.hyperisland.xposed.metro

import android.app.Application
import android.app.BroadcastOptions
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import io.github.hyperisland.xposed.ConfigManager
import io.github.hyperisland.xposed.hook.BaseHook
import io.github.hyperisland.xposed.logDebug
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageLoadedParam

/**
 * 高德地图进程：读取地铁进度，按心跳上报给 SystemUI。
 *
 * ## 这一层只做两件事
 *
 * 1. **取数**：hook 高德的地铁对象，归一成乘客视角的 [MetroState]；
 * 2. **上报**：状态变化或超时未更新时，`sendBroadcast` 给 SystemUI（见 [MetroContract]）。
 *
 * 不发通知、不碰 `miui.focus.param`、不做渲染 —— 渲染全部交给 SystemUI 侧的上游管线。
 * 这样即使高德版本变动导致取数失效，也不会影响岛上已有的其它功能。
 *
 * ## 取数纪律（关键，别推翻）
 *
 * - `Trip.station_left` 是**车辆语义**（「一辆在途车距离本次查询指定的那个站还隔着几站」，
 *   高德自己的 UI 显示时还 +1）。**不能**当「乘客还有几站下车」。
 * - 剩余站数优先用 `BusPathSection.mStations[]` 的站序推算；
 *   `station_left` 只在区间合理时作为兜底，且日志里标 `suspect`。
 * - `Station.isNearestStation` / `BusPath.mNearTrip` / `mFocusStationIndex` 是**死字段**，不要用。
 * - 未知一律 `null`，不要填 0。
 */
object AmapMetroHook : BaseHook() {

    private const val TAG = MetroContract.TAG

    private const val PKG_AMAP = "com.autonavi.minimap"

    // 高德类名（设备版 17.03.0.2008 dex 实测存在）
    private const val CLS_RESULT = "com.autonavi.minimap.route.bus.localbus.RouteBusResultData"
    private const val CLS_SECTION = "com.autonavi.bundle.routecommon.entity.BusPathSection"
    private const val CLS_PATH = "com.autonavi.bundle.routecommon.entity.BusPath"
    private const val CLS_TRIP = "com.autonavi.bundle.routecommon.entity.Trip"
    private const val CLS_STATION = "com.autonavi.bundle.routecommon.entity.Station"

    /** 心跳间隔。 */
    private const val TICK_MS = 2_000L

    /** 超过这么久没刷新数据就当行程结束。 */
    private const val STALE_MS = 90_000L

    /** 距上次上报超过这么久，即使状态没变也重发（防 SystemUI 侧岛被系统撤掉）。 */
    private const val REPOST_MS = 9_000L

    @Volatile private var path: Any? = null
    @Volatile private var section: Any? = null
    @Volatile private var trip: Any? = null
    @Volatile private var result: Any? = null
    @Volatile private var updatedAt = 0L

    @Volatile private var appCtx: Context? = null
    @Volatile private var heartbeatStarted = false
    @Volatile private var lastSig = ""
    @Volatile private var lastPostAt = 0L
    @Volatile private var lastLoggedSig = ""

    private val main = Handler(Looper.getMainLooper())

    override fun getTag() = TAG

    override fun onInit(module: XposedModule, param: PackageLoadedParam) {
        val loader = param.defaultClassLoader

        // 拿 Context：attachBaseContext 比 onCreate 早，且不占用上游在 SystemUI 用的那个方法
        hookAppContext(module, loader)

        val hit = listOf(CLS_RESULT, CLS_PATH, CLS_SECTION, CLS_TRIP, CLS_STATION).count { name ->
            try {
                Class.forName(name, false, loader)
                true
            } catch (t: Throwable) {
                module.logDebug(TAG) { "probe miss $name" }
                false
            }
        }
        module.logDebug(TAG) { "amap classes hit=$hit/5" }

        // ① 主取数：getFocusBusPath()
        hookAfterNoArg(module, loader, CLS_RESULT, "getFocusBusPath", "metro:amap:focusPath") { self, ret ->
            if (self != null) result = self
            if (ret != null) {
                path = ret
                touch()
            }
        }

        // ② 段内实时 Trip
        hookAfterNoArg(module, loader, CLS_SECTION, "getNearRealTimeBusTrip", "metro:amap:nearTrip") { self, ret ->
            if (ret != null) {
                section = self
                trip = ret
                touch()
            }
        }

        // ③ 方案解析落库（拿最新 result 实例，path 为空时兜底）
        runCatching {
            val c = Class.forName(CLS_RESULT, false, loader)
            val m = c.declaredMethods.firstOrNull { it.name == "parse" && it.parameterTypes.size == 2 }
                ?: return@runCatching
            m.isAccessible = true
            module.hook(m).setId("metro:amap:parse").intercept { chain ->
                val r = chain.proceed()
                try {
                    result = chain.thisObject
                    touch()
                } catch (_: Throwable) {
                }
                r
            }
            module.logDebug(TAG) { "hooked RouteBusResultData#parse" }
        }.onFailure { module.logDebug(TAG) { "skip parse: ${it.message}" } }

        startHeartbeat(module)
    }

    private fun touch() {
        updatedAt = SystemClock.elapsedRealtime()
    }

    private fun hookAppContext(module: XposedModule, loader: ClassLoader) {
        runCatching {
            val appClass = Class.forName("android.app.Application", false, loader)
            val m = appClass.getDeclaredMethod("attachBaseContext", Context::class.java)
            m.isAccessible = true
            module.hook(m).setId("metro:amap:ctx").intercept { chain ->
                val r = chain.proceed()
                try {
                    val app = chain.thisObject as? Application
                    if (app != null) appCtx = app.applicationContext ?: app
                } catch (_: Throwable) {
                }
                r
            }
        }.onFailure { module.logDebug(TAG) { "attachBaseContext hook failed: ${it.message}" } }
    }

    private fun hookAfterNoArg(
        module: XposedModule,
        loader: ClassLoader,
        className: String,
        methodName: String,
        id: String,
        onAfter: (self: Any?, ret: Any?) -> Unit,
    ) {
        runCatching {
            val c = Class.forName(className, false, loader)
            val m = c.declaredMethods.firstOrNull { it.name == methodName && it.parameterTypes.isEmpty() }
                ?: return@runCatching
            m.isAccessible = true
            module.hook(m).setId(id).intercept { chain ->
                val r = chain.proceed()
                try {
                    onAfter(chain.thisObject, r)
                } catch (_: Throwable) {
                }
                r
            }
            module.logDebug(TAG) { "hooked $className#$methodName" }
        }.onFailure { module.logDebug(TAG) { "skip $className#$methodName: ${it.message}" } }
    }

    // ── 心跳 ─────────────────────────────────────────────────────────

    private fun startHeartbeat(module: XposedModule) {
        if (heartbeatStarted) return
        heartbeatStarted = true
        main.post(object : Runnable {
            override fun run() {
                try {
                    tick(module)
                } catch (t: Throwable) {
                    module.logDebug(TAG) { "tick error: ${t.message}" }
                } finally {
                    main.postDelayed(this, TICK_MS)
                }
            }
        })
    }

    private fun tick(module: XposedModule) {
        if (!isEnabled()) return
        val now = SystemClock.elapsedRealtime()
        if (updatedAt == 0L || now - updatedAt > STALE_MS) return

        val state = snapshot(module) ?: return
        if (!state.hasCore) return

        if (state.isTerminal) {
            sendEnd(module)
            return
        }

        val sig = state.signature()
        val stale = now - lastPostAt >= REPOST_MS
        if (sig == lastSig && !stale) return

        if (sig != lastSig) {
            lastSig = sig
            lastPostAt = now
            if (sig != lastLoggedSig) {
                lastLoggedSig = sig
                module.logDebug(TAG) {
                    "STATE line=${state.lineName} next=${state.nextStation ?: "-"} " +
                        "remain=${state.remainStops ?: "?"}/${state.totalStops ?: "?"} " +
                        "idx=${state.stationIndex ?: "?"} transfer=${state.transferLine ?: "-"} " +
                        "src=${state.source}"
                }
            }
        } else {
            lastPostAt = now
        }
        sendState(module, state)
    }

    private fun isEnabled(): Boolean = try {
        ConfigManager.getBoolean("pref_metro_island", true)
    } catch (t: Throwable) {
        true
    }

    private fun sendState(module: XposedModule, state: MetroState) {
        val ctx = appCtx ?: return
        try {
            val intent = Intent(MetroContract.ACTION_STATE).apply {
                setPackage("com.android.systemui")
                putExtras(MetroContract.stateBundle(state))
            }
            if (Build.VERSION.SDK_INT >= 34) {
                val opts = BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle()
                ctx.sendBroadcast(intent, null, opts)
            } else {
                ctx.sendBroadcast(intent)
            }
        } catch (t: Throwable) {
            module.logDebug(TAG) { "sendBroadcast failed: ${t.message}" }
        }
    }

    private fun sendEnd(module: XposedModule) {
        val ctx = appCtx ?: return
        try {
            val intent = Intent(MetroContract.ACTION_END).apply { setPackage("com.android.systemui") }
            if (Build.VERSION.SDK_INT >= 34) {
                val opts = BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle()
                ctx.sendBroadcast(intent, null, opts)
            } else {
                ctx.sendBroadcast(intent)
            }
            lastSig = ""
            module.logDebug(TAG) { "metro terminal → send END" }
        } catch (t: Throwable) {
            module.logDebug(TAG) { "sendEnd failed: ${t.message}" }
        }
    }

    // ── 归一化：高德对象 → MetroState ─────────────────────────────────

    private fun snapshot(module: XposedModule): MetroState? {
        val p = path ?: fallbackPath() ?: return null
        val sections = (pick(p, "mPathSections") as? Array<*>)?.filterNotNull().orEmpty()
        if (sections.isEmpty()) return null

        val subwayIdx = sections.indices.filter { i ->
            isSubway(pickInt(sections[i], "mBusType")) || hasSubwayPort(sections[i])
        }
        if (subwayIdx.isEmpty()) return null

        // 当前段：优先「缓存 trip 的宿主段」，其次第一个地铁段
        val cachedIdx = sections.indexOfFirst { it === section }
        val curIdx = cachedIdx.takeIf { it in subwayIdx } ?: subwayIdx.first()
        val sec = sections[curIdx]

        val stations = (pick(sec, "mStations") as? Array<*>)?.filterNotNull().orEmpty()
        val totalRaw = pickInt(sec, "mStationNum", 0)
        val total = if (totalRaw > 0) totalRaw else stations.size

        val t = if (section === sec && trip != null) trip else pickTrip(sec, p)
        val tripStation = t?.let { pickStr(it, "stationName") }

        // 站序：用 isNearestStation 定位；该字段在高德侧是死字段，实际常拿不到，
        // 所以用 trip.stationName 反查站表兜底
        val nearestPos = stations.indexOfFirst { pick(it, "isNearestStation") == true }
        val tripPos = tripStation?.let { name -> stations.indexOfFirst { pickStr(it, "mName") == name } } ?: -1
        val pos = if (nearestPos >= 0) nearestPos else tripPos.takeIf { it >= 0 }

        var remain: Int? = null
        var remainSrc = "unknown"
        if (pos != null) {
            remain = (stations.size - 1 - pos).coerceAtLeast(0)
            remainSrc = "stationIndex"
        } else {
            val left = t?.let { pickInt(it, "station_left", -1) } ?: -1
            if (total > 0 && left in 0..total) {
                remain = left
                remainSrc = "tripStationLeft(suspect)"
            }
        }

        val line = t?.let { pickStr(it, "lindName") }
            ?: pickStr(sec, "mSectionName")
            ?: pickStr(sec, "mExactSectionName")
            ?: "地铁"
        val next = tripStation
            ?: stations.getOrNull((pos ?: -1) + 1)?.let { pickStr(it, "mName") }
            ?: pickStr(sec, "mEndName")
        val dest = pickStr(sec, "mEndName")
        val transfer = pickStr(sec, "mTransferTip")?.let(::cleanTransferTip)
            ?: nextSubwaySection(sections, curIdx)?.let { pickStr(it, "mSectionName") }
        val current = stations.getOrNull(pos ?: -1)?.let { pickStr(it, "mName") }
        val arrival = t?.let { pickInt(it, "arrival", -1) } ?: -1

        module.logDebug(TAG) {
            "snap secIdx=$curIdx stations=${stations.size} pos=${pos ?: -1} " +
                "remain=$remain($remainSrc) arrival=$arrival"
        }

        return MetroState(
            srcPkg = PKG_AMAP,
            lineName = line,
            nextStation = next,
            currentStation = current,
            destination = dest,
            remainStops = remain,
            totalStops = total.takeIf { it > 0 },
            stationIndex = pos?.let { it + 1 }?.takeIf { it > 0 },
            transferLine = transfer,
            transferStation = pickStr(sec, "mEndName"),
            isTerminal = arrival in 0..15 && remain == 0,
            source = "amap",
        )
    }

    private fun fallbackPath(): Any? {
        val r = result ?: return null
        val busPaths = pick(r, "mBusPathsResult") ?: return null
        val arr = (pick(busPaths, "mBusPaths") as? Array<*>) ?: return null
        return arr.filterNotNull().firstOrNull()
    }

    /** `BusPath.isSubway(int)` = i ∈ {2,3,10}；另有 subway_inport/outport 作强信号。 */
    private fun isSubway(busType: Int): Boolean = busType == 2 || busType == 3 || busType == 10

    private fun hasSubwayPort(sec: Any): Boolean =
        pick(sec, "subway_inport") != null || pick(sec, "subway_outport") != null

    /** 从 [from] 之后找第一个真正的地铁段（跳过步行段）。 */
    private fun nextSubwaySection(sections: List<Any>, from: Int): Any? {
        for (i in (from + 1) until sections.size) {
            val s = sections[i]
            if (isSubway(pickInt(s, "mBusType")) || hasSubwayPort(s)) return s
        }
        return null
    }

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

    // ── 反射读字段（不按类名强转）─────────────────────────────────────

    private fun pick(obj: Any?, field: String): Any? {
        if (obj == null) return null
        return try {
            obj.javaClass.getField(field).get(obj)
        } catch (t: Throwable) {
            null
        }
    }

    private fun pickInt(obj: Any?, field: String, def: Int = 0): Int = when (val v = pick(obj, field)) {
        is Int -> v
        is Number -> v.toInt()
        is String -> v.toIntOrNull() ?: def
        else -> def
    }

    private fun pickStr(obj: Any?, field: String): String? =
        (pick(obj, field) as? String)?.trim()?.takeIf { it.isNotEmpty() }

    @Suppress("unused")
    private val chainAnchor: Class<*> = XposedInterface.Chain::class.java
}
