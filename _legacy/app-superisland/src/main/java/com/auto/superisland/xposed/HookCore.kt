package com.auto.superisland.xposed

import android.content.Context
import android.net.Uri
import android.os.SystemClock
import android.util.Log
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import java.lang.reflect.Executable
import java.lang.reflect.Method
import java.util.Collections
import java.util.WeakHashMap

/**
 * 模块侧公共设施：地铁（MetroHook）专用。
 *
 * 0.6.0 起横屏/视频播放那一路的实验 hook 已全部删除（见 SuperIslandModule 的注释），
 * 这里只保留地铁链路用得到的 loader 发现 / 远程开关 / 安全 hook。
 *
 * 设计前提（全部实证）：
 * 1. `miui.systemui.dynamicisland.*` 全在 **插件 ClassLoader**（com.miui.systemui.plugin 的
 *    PathClassLoader）上，主 APK 的 loader 加载必然 ClassNotFoundException —— 所以必须先找到
 *    插件 loader 才能 hook，见 [IslandLoader]。
 * 2. 模块运行在 SystemUI 进程里，**不能用 App 侧的 Config.kt 读开关**：`Config.prefs()` 走
 *    `Context.getSharedPreferences`，那是 SystemUI 自己的 prefs 目录；模块开关在模块 App
 *    （com.auto.superisland）的 prefs 里，只有 `getRemotePreferences("super_island")` 能读到。
 *    见 [RemoteFlags]。
 * 3. 任何 hook 失败都必须等价于「没装模块」。所有安装点、拦截体都包 try-catch，
 *    catch 里 `chain.proceed()` 走原逻辑。见 [SafeHook]。
 */
object XposedContract {

    /** 作用域里的包名（META-INF/xposed/scope.list）。 */
    const val SYSTEMUI_PKG = "com.android.systemui"

    /** 插件包名，插件 ClassLoader 只服务它。 */
    const val PLUGIN_PKG = "miui.systemui.plugin"

    /** 模块 prefs 名，必须与 Config.PREF_NAME 一字不差。 */
    const val PREFS = "super_island"

    /** logcat tag，必须与 App 侧 Log.TAG 一致。 */
    const val TAG = "SuperIsland"

    // ── App 侧开关 key（只读，名字与 Config.kt 对齐）──

    // ── 跨进程配置通道（ContentProvider）────────────────────────────
    /** 与 App 侧 ConfigProvider.AUTHORITY 一字不差。 */
    const val CONFIG_AUTHORITY = "com.auto.superisland.config"
    const val METHOD_SNAPSHOT = "snapshot"
    const val KEY_VALUE = "value"
    const val KEY_WHITELIST = "whitelist"

    // ── 开关 key（与 App 侧 Config.kt 一字不差）──────────────────────
    const val KEY_GATE_ENABLED = "gate_enabled"
    const val KEY_INJECT_ENABLED = "inject_enabled"
    const val KEY_METRO_ENABLED = "metro_enabled"

    const val KEY_VERBOSE_LOG = "verbose_log"

    // ── 模块侧回写诊断 key（App 只读）──
    const val KEY_DIAG_ALIVE = "diag_module_alive"
    const val KEY_DIAG_LOADER_SOURCE = "diag_loader_source"

    // ── 插件侧类（在插件 ClassLoader 上）──

    /** 就绪探针：插件里稳定存在的一个小类，加载得到就说明这是插件 loader。 */
    const val CLS_FOCUS_UTILS = "miui.systemui.notification.focus.FocusNotifUtils"

    /** 备用探针：动态岛窗口视图（同时也确认 dyn 包在插件里）。 */
    const val CLS_WINDOW_VIEW = "miui.systemui.dynamicisland.window.DynamicIslandWindowView"

    // ── 主 APK 侧类（在 SystemUI 主 loader 上）──
    const val CLS_PLUGIN_FACTORY = "com.android.systemui.shared.plugins.PluginInstance\$PluginFactory"
    const val M_CREATE_CLASS_LOADER = "createClassLoader"
    const val M_CREATE_PLUGIN_CONTEXT = "createPluginContext"

    const val CLS_PLUGIN_INJECTOR = "com.miui.systemui.plugin.PluginInstanceInjector"
    const val M_RELEASE_JAR_FILES = "releaseJarFiles"
    const val F_CLASS_LOADER_CACHE = "sClassLoaders"

    // ── loader 来源标记（写进 diag_loader_source）──
    const val SOURCE_NONE = "none"
    const val SOURCE_CACHE = "cache"
    const val SOURCE_FACTORY = "factory"
    const val SOURCE_DYNLOADER = "dynloader"
    const val SOURCE_LAZY = "lazy"
}

/**
 * 按 tag 打日志：首次命中打详细、之后只计数，避免拦截体在每帧路径上刷爆 logcat。
 *
 * `verbose` 是懒求值 lambda：关着开关时连字符串都不拼。
 */
class HookLog(
    private val module: XposedModule,
    private val verbose: () -> Boolean,
) {

    private val counts = HashMap<String, Int>()

    /** 关键节点（装没装上、来源是什么）——每次都打，数量有限。 */
    fun always(msg: String) = raw(Log.INFO, msg)

    fun warn(msg: String) = raw(Log.WARN, msg)

    /** 高频路径用：同一 key 前 3 次打详细，之后只计数；verbose 打开时每次都打。 */
    fun detail(key: String, msg: () -> String) {
        val n = bump(key)
        val verboseOn = try {
            verbose()
        } catch (t: Throwable) {
            false
        }
        if (!verboseOn && n > 3) return
        val text = try {
            msg()
        } catch (t: Throwable) {
            "(msg failed: $t)"
        }
        raw(Log.INFO, "[$key] x$n $text")
    }

    private fun bump(key: String): Int = synchronized(counts) {
        val n = (counts[key] ?: 0) + 1
        // 上限保护：异常情况下 key 也不会无限膨胀
        if (counts.containsKey(key) || counts.size < 256) counts[key] = n
        n
    }

    private fun raw(priority: Int, msg: String) {
        try {
            module.log(priority, XposedContract.TAG, msg)
        } catch (t: Throwable) {
            // 日志失败绝不能影响宿主
        }
    }
}

/**
 * hook 包装：安装失败返回 null，拦截体抛异常时降级 `chain.proceed()`。
 *
 * 【实证】libxposed api 102.0.0 的真实签名：
 * ```
 * XposedInterface.hook(Executable) -> HookBuilder
 * HookBuilder.setId(String) / intercept(Hooker) -> HookHandle
 * Hooker.intercept(Chain) -> Object
 * Chain.proceed() / proceed(Object[]) / args: List<Object> / thisObject: Object
 * ```
 * 返回值纪律：`boolean` 方法必须以 Kotlin `Boolean` 返回（`return false`），返回 Int 会让
 * SystemUI 直接崩（JNI 类型不匹配）。
 */
object SafeHook {

    fun hook(
        module: XposedModule,
        executable: Executable,
        id: String,
        log: HookLog,
        body: (XposedInterface.Chain) -> Any?,
    ): XposedInterface.HookHandle? {
        return try {
            module.hook(executable).setId(id).intercept { chain ->
                try {
                    body(chain)
                } catch (t: Throwable) {
                    log.detail("body-err-$id") { "intercept failed ($id): $t; fallback to original" }
                    chain.proceed()
                }
            }
        } catch (t: Throwable) {
            log.warn(
                "hook install failed id=$id on " +
                    "${executable.declaringClass.name}#${executable.name}: $t",
            )
            null
        }
    }
}

/**
 * 远程开关读取（跨进程）：带 TTL 缓存，避免每帧一次 IPC。
 *
 * 读失败一律回落到默认值 —— 默认值刻意选「不改变系统行为」。
 */
class RemoteFlags(
    private val module: XposedModule,
    private val ttlMs: Long = 800L,
) {

    private val cache = HashMap<String, Pair<Long, Boolean>>()

    /** 最近一次快照来源，诊断用：`provider` / `prefs` / `default`。 */
    @Volatile
    var lastSource: String = "default"
        private set

    /** ContentProvider 不可用时的静默期（毫秒），避免每次取值都跨进程超时。 */
    @Volatile
    private var providerDownUntil: Long = 0L

    fun bool(key: String, def: Boolean = false): Boolean {
        val now = SystemClock.elapsedRealtime()
        synchronized(cache) {
            val hit = cache[key]
            if (hit != null && now - hit.first < ttlMs) return hit.second
        }
        val fromProvider = readProvider()
        val value = fromProvider?.get(key)
            ?: try {
                // 保留 provider 的失败原因（provider-err:...），便于真机定位
                val prev = lastSource
                lastSource = if (prev.startsWith("provider")) "$prev+prefs" else "prefs"
                module.getRemotePreferences(XposedContract.PREFS).getBoolean(key, def)
            } catch (t: Throwable) {
                lastSource = "$lastSource+prefs-err:" + t.javaClass.simpleName
                def
            }
        synchronized(cache) { cache[key] = now to value }
        return value
    }

    /** 白名单：Provider 有效时返回集合，否则空集（= 不过滤）。 */
    fun whitelist(): Set<String> = readProvider()?.whitelist ?: emptySet()

    /** 一次跨进程取全部开关。失败返回 null，由调用方退回 prefs。 */
    private fun readProvider(): Snapshot? {
        val now = SystemClock.elapsedRealtime()
        if (now < providerDownUntil) return null
        return try {
            val ctx = appContext() ?: run {
                lastSource = "provider-err:no-context"
                // 进程早期（onPackageReady 阶段）拿不到 Context 属正常现象，
                // 这里**不**进入静默期，下次取值继续尝试，否则首个 hook 装完后
                // 整个进程生命周期都读不到开关。
                return null
            }
            val out = try {
                ctx.contentResolver.call(
                    Uri.parse("content://" + XposedContract.CONFIG_AUTHORITY),
                    XposedContract.METHOD_SNAPSHOT,
                    null,
                    null,
                )
            } catch (t: Throwable) {
                lastSource = "provider-err:" + t.javaClass.simpleName + ":" + (t.message ?: "")
                providerDownUntil = now + DOWN_MS
                return null
            }
            if (out == null) {
                lastSource = "provider-err:null-bundle"
                providerDownUntil = now + DOWN_MS
                return null
            }
            lastSource = "provider"
            Snapshot(
                bools = mapOf(
                    XposedContract.KEY_GATE_ENABLED to out.getBoolean(XposedContract.KEY_GATE_ENABLED, false),
                    XposedContract.KEY_INJECT_ENABLED to out.getBoolean(XposedContract.KEY_INJECT_ENABLED, false),
                    XposedContract.KEY_METRO_ENABLED to out.getBoolean(XposedContract.KEY_METRO_ENABLED, false),
                    XposedContract.KEY_VERBOSE_LOG to out.getBoolean(XposedContract.KEY_VERBOSE_LOG, false),
                ),
                whitelist = out.getStringArrayList(XposedContract.KEY_WHITELIST)?.toSet() ?: emptySet(),
            )
        } catch (t: Throwable) {
            lastSource = "provider-err-outer:" + t.javaClass.simpleName
            providerDownUntil = now + DOWN_MS
            null
        }
    }

    private data class Snapshot(val bools: Map<String, Boolean>, val whitelist: Set<String>) {
        operator fun get(key: String): Boolean? = bools[key]
    }

    private companion object {
        const val DOWN_MS = 5000L

        /**
         * 拿一个能查 ContentProvider 的 Context。
         *
         * 【实证 · 真机踩坑】只调 `ActivityThread.currentApplication()` 会返回 null
         * （onPackageReady 阶段宿主 Application 还没 attach 完），
         * 真机日志出现过 `src=provider-err:no-context`。
         *
         * 改成三级回退：
         * 1. `currentApplication()`      —— 宿主 App 已就绪时最直接
         * 2. `currentActivityThread().getSystemContext()` —— 进程早期也能用，
         *    拿到的是 system context，ContentResolver 同样能查 exported provider
         * 3. `systemMain()`（若存在）    —— 老版本兜底
         *
         * 全部失败返回 null，调用方退回 remote prefs（此时不进入静默期，
         * 下次取值再试，因为很可能只是进程还没初始化完）。
         */
        fun appContext(): Context? {
            val at = try {
                Class.forName("android.app.ActivityThread")
            } catch (t: Throwable) {
                return null
            }
            // 1) currentApplication
            runCatching {
                val c = at.getMethod("currentApplication").invoke(null) as? Context
                if (c != null) return c
            }
            // 2) currentActivityThread().getSystemContext()
            runCatching {
                val thread = at.getMethod("currentActivityThread").invoke(null)
                if (thread != null) {
                    val m = at.getDeclaredMethod("getSystemContext")
                    m.isAccessible = true
                    val c = m.invoke(thread) as? Context
                    if (c != null) return c
                }
            }
            // 3) systemMain().getSystemContext()
            runCatching {
                val m = at.getDeclaredMethod("systemMain")
                m.isAccessible = true
                val thread = m.invoke(null)
                if (thread != null) {
                    val gm = at.getDeclaredMethod("getSystemContext")
                    gm.isAccessible = true
                    val c = gm.invoke(thread) as? Context
                    if (c != null) return c
                }
            }
            return null
        }
    }
}

/**
 * 插件 ClassLoader 发现 + 幂等分发。三级策略全上，谁先命中就用谁：
 *
 * 1. `cache`     ：反射读主 APK 里 `PluginInstanceInjector.sClassLoaders`（插件 loader 缓存表），
 *                  插件已经初始化过时一步到位。
 * 2. `factory`   ：hook `PluginInstance$PluginFactory.createClassLoader()` /
 *                  `createPluginContext()`，从返回值拿 loader。这是**唯一注入点**，
 *                  所有插件 loader 都从这里 new 出来【实证：PluginInstance.java:268/289】。
 * 3. `dynloader` ：兜底 hook `BaseDexClassLoader` / `PathClassLoader` / `DexClassLoader` /
 *                  `DelegateLastClassLoader` 的构造器，构造完成后探针判断是不是插件 loader。
 * 4. `lazy`      ：hook 主 APK 里插件必调的 `PluginInstanceInjector.releaseJarFiles(ClassLoader)`，
 *                  参数就是插件 loader【实证：PluginInstance.java:350】。
 *
 * **幂等是硬要求**：同一 loader 只 dispatch 一次，否则同一方法会被 hook 十几次，
 * SystemUI 行为不可预期（HyperIsland 也有同样的 gate）。
 */
class IslandLoader(
    private val module: XposedModule,
    private val log: HookLog,
    private val onLoaderReady: (ClassLoader, String) -> Unit,
) {

    /**
     * 全局共享状态。
     *
     * 【实证 · 真机踩坑】不同 hook 组（准入 / 注入）各自 new 一个 IslandLoader，
     * 多个实例都会 `installDiscovery` → 对同一批 Dex ClassLoader 构造器各 hook 一次。
     * libxposed 对同一 Executable 的二次 hook 是**覆盖**而不是叠加，
     * 于是后装的那个把先装的顶掉 → 只有最后一个实例的回调被触发，
     * 前一个（A 段准入）永远收不到 loader 就绪通知。
     *
     * 真机日志（HyperOS 4.0.4.0 / 插件 18.3.2.67.0，0.5.0 时代）：
     *   A段 已挂三级 loader 发现（cache/factory/dynloader/lazy），等插件就绪
     *   landscape: install start
     *   loader ready via dynloader: PathClassLoader@7c8c354     ← 只有 landscape 收到
     *   landscape: HOOK INSTALLED
     *   （没有任何 A段[插件 loader 就绪] 日志）
     *
     * 修法：dispatched / 回调列表 / 三级发现安装标记全部提到 companion，
     * 所有实例共享；回调改为列表，一次 dispatch 广播给全部消费者。
     */
    private companion object {
        /** 已经 dispatch 过的插件 loader（弱引用，避免拖住 ClassLoader 阻碍 GC）。 */
        val GLOBAL_DISPATCHED: MutableSet<ClassLoader> =
            Collections.newSetFromMap(WeakHashMap<ClassLoader, Boolean>())

        /** 全部消费者回调。每个 IslandLoader 实例在 init 时注册自己的。 */
        val GLOBAL_CALLBACKS = java.util.concurrent.CopyOnWriteArrayList<(ClassLoader, String) -> Unit>()

        /** 三级 loader 发现是否已经装过（全局只装一次，否则构造器 hook 互相覆盖）。 */
        @Volatile
        var DISCOVERY_INSTALLED: Boolean = false

        /** 已发现的 (loader, source) 快照，供后注册的消费者补发。 */
        val GLOBAL_FOUND = java.util.concurrent.CopyOnWriteArrayList<Pair<ClassLoader, String>>()
    }

    init {
        // 注册本实例回调
        GLOBAL_CALLBACKS.add(onLoaderReady)
        // 若 loader 在注册前就已发现，立即补发（Late registration 场景）
        GLOBAL_FOUND.forEach { (loader, src) ->
            runCatching { onLoaderReady(loader, src) }
        }
    }

    @Volatile
    var source: String = XposedContract.SOURCE_NONE
        private set

    /** 已经 dispatch 成功的 loader 数量（诊断用）。 */
    @Volatile
    var dispatchedCount: Int = 0
        private set

    /**
     * 就绪探针：能加载插件里的类，就说明这是插件 loader。
     *
     * 主 loader 上这里必然抛 ClassNotFoundException —— 这是本模块最核心的分叉点。
     */
    fun canLoadIsland(loader: ClassLoader): Boolean {
        if (try {
                loader.loadClass(XposedContract.CLS_FOCUS_UTILS)
                true
            } catch (t: Throwable) {
                false
            }
        ) {
            return true
        }
        // 我们真正要 hook 的类也试一次：探针类缺失时不让整条链路断掉
        return try {
            loader.loadClass(XposedContract.CLS_WINDOW_VIEW)
            true
        } catch (t: Throwable) {
            false
        }
    }

    /** 幂等分发：同一 loader 全局只广播一次，广播给**全部**已注册消费者。 */
    fun dispatch(candidate: ClassLoader?, sourceName: String) {
        val loader = candidate ?: return
        if (loader === javaClass.classLoader) return
        if (loader === IslandLoader::class.java.classLoader) return
        if (!canLoadIsland(loader)) return
        synchronized(GLOBAL_DISPATCHED) {
            if (!GLOBAL_DISPATCHED.add(loader)) return
        }
        source = sourceName
        dispatchedCount = synchronized(GLOBAL_DISPATCHED) { GLOBAL_DISPATCHED.size }
        GLOBAL_FOUND.add(loader to sourceName)
        log.always("loader ready via $sourceName: ${describe(loader)}")
        // 广播给全部消费者（A段准入 / 横屏 / 注入 各自装自己的 hook）
        GLOBAL_CALLBACKS.forEach { cb ->
            try {
                cb(loader, sourceName)
            } catch (t: Throwable) {
                // 单个消费者装失败不影响其它消费者
                log.warn("consumer install failed on loader ($sourceName): $t")
            }
        }
    }

    /** 装全部三级发现。**全局只装一次**，否则构造器 hook 会互相覆盖。 */
    fun installDiscovery(hostLoader: ClassLoader) {
        synchronized(IslandLoader::class.java) {
            if (DISCOVERY_INSTALLED) {
                log.detail("discovery-skip") { "discovery already installed, reuse global hooks" }
                return
            }
            DISCOVERY_INSTALLED = true
        }
        probeCachedLoaders(hostLoader)
        hookPluginFactory(hostLoader)
        hookDexClassLoaderConstructors(hostLoader)
        hookLazyEntryPoints(hostLoader)
    }

    /** 第 0 级（cache）：反射读主 APK 的插件 loader 缓存表。 */
    private fun probeCachedLoaders(hostLoader: ClassLoader) {
        try {
            val injector = Class.forName(XposedContract.CLS_PLUGIN_INJECTOR, false, hostLoader)
            val field = injector.getDeclaredField(XposedContract.F_CLASS_LOADER_CACHE)
            field.isAccessible = true
            val map = field.get(null) as? Map<*, *> ?: run {
                log.detail("cache-null") { "sClassLoaders is null" }
                return
            }
            log.detail("cache-size") { "sClassLoaders size=${map.size}" }
            map.values.toList().forEach { dispatch(it as? ClassLoader, XposedContract.SOURCE_CACHE) }
        } catch (t: Throwable) {
            log.detail("cache-miss") { "cached loader probe unavailable: $t" }
        }
    }

    /** 第 1 级（factory）：插件 loader 的唯一创建点。 */
    private fun hookPluginFactory(hostLoader: ClassLoader) {
        val factory = try {
            Class.forName(XposedContract.CLS_PLUGIN_FACTORY, false, hostLoader)
        } catch (t: Throwable) {
            log.detail("factory-missing") { "PluginFactory not found: $t" }
            return
        }
        var hooked = 0
        factory.declaredMethods.forEach { method ->
            try {
                when {
                    method.name == XposedContract.M_CREATE_CLASS_LOADER && method.parameterCount == 0 -> {
                        SafeHook.hook(module, method, "loader:createClassLoader", log) { chain ->
                            val result = chain.proceed()
                            dispatch(result as? ClassLoader, XposedContract.SOURCE_FACTORY)
                            result
                        }?.let { hooked++ }
                    }

                    method.name == XposedContract.M_CREATE_PLUGIN_CONTEXT && method.parameterCount == 0 -> {
                        SafeHook.hook(module, method, "loader:createPluginContext", log) { chain ->
                            val result = chain.proceed()
                            val ctxLoader = (result as? Context)?.classLoader
                            dispatch(ctxLoader, XposedContract.SOURCE_FACTORY)
                            result
                        }?.let { hooked++ }
                    }
                }
            } catch (t: Throwable) {
                log.detail("factory-hook-err") { "hook ${method.name} failed: $t" }
            }
        }
        log.detail("factory-hooked") { "PluginFactory discovery hooks=$hooked" }
    }

    /** 第 2 级（dynloader）：所有 Dex 系 ClassLoader 构造器兜底。 */
    private fun hookDexClassLoaderConstructors(hostLoader: ClassLoader) {
        val names = arrayOf(
            "dalvik.system.BaseDexClassLoader",
            "dalvik.system.PathClassLoader",
            "dalvik.system.DexClassLoader",
            "dalvik.system.DelegateLastClassLoader",
        )
        var hooked = 0
        names.forEach { name ->
            try {
                val cls = Class.forName(name, false, hostLoader)
                cls.declaredConstructors.forEach { ctor ->
                    try {
                        SafeHook.hook(module, ctor, "loader:dyn-$name", log) { chain ->
                            val result = chain.proceed()
                            // 构造函数链可能嵌套，delegate 探针会失败几次；dispatch 内部幂等 + 探针
                            dispatch(chain.thisObject as? ClassLoader, XposedContract.SOURCE_DYNLOADER)
                            result
                        }?.let { hooked++ }
                    } catch (t: Throwable) {
                        log.detail("dyn-hook-err") { "hook $name ctor failed: $t" }
                    }
                }
            } catch (t: Throwable) {
                log.detail("dyn-missing") { "$name unavailable: $t" }
            }
        }
        log.detail("dyn-hooked") { "Dex classloader constructor hooks=$hooked" }
    }

    /** 第 3 级（lazy）：插件加载完成后一定会调到、且参数里带 loader 的方法。 */
    private fun hookLazyEntryPoints(hostLoader: ClassLoader) {
        try {
            val injector = Class.forName(XposedContract.CLS_PLUGIN_INJECTOR, false, hostLoader)
            val method: Method = injector.declaredMethods.firstOrNull {
                it.name == XposedContract.M_RELEASE_JAR_FILES &&
                    it.parameterCount == 1 &&
                    it.parameterTypes[0] == ClassLoader::class.java
            } ?: run {
                log.detail("lazy-missing") { "releaseJarFiles(ClassLoader) not found" }
                return
            }
            val handle = SafeHook.hook(module, method, "loader:releaseJarFiles", log) { chain ->
                val result = chain.proceed()
                dispatch(chain.args.getOrNull(0) as? ClassLoader, XposedContract.SOURCE_LAZY)
                result
            }
            log.detail("lazy-hooked") { "releaseJarFiles discovery hook=${handle != null}" }
        } catch (t: Throwable) {
            log.detail("lazy-err") { "lazy entry unavailable: $t" }
        }
    }

    private fun describe(loader: ClassLoader): String =
        "${loader.javaClass.name}@${Integer.toHexString(System.identityHashCode(loader))}"
}

/** 诊断回写：App 诊断页读这些 key（Config.moduleAlive / loaderSource 等）。 */
object Diag {

    fun write(
        module: XposedModule,
        log: HookLog,
        source: String,
    ) {
        try {
            module.getRemotePreferences(XposedContract.PREFS).edit()
                .putBoolean(XposedContract.KEY_DIAG_ALIVE, true)
                .putString(XposedContract.KEY_DIAG_LOADER_SOURCE, source)
                .apply()
            log.detail("diag") { "diag written source=$source" }
        } catch (t: Throwable) {
            log.detail("diag-err") { "diag write failed: $t" }
        }
    }
}
