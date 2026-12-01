package com.auto.superisland.xposed

import io.github.libxposed.api.XposedModule

/**
 * 从 XMSF 侧**全局**解除超级岛授权限制。
 *
 * ## 来源与许可
 *
 * 思路与实现参考 HyperIsland（`io.github.hyperisland`）的
 * `xposed/hook/XMSF/UnlockFocusAuthHook.kt`，**MIT License**,
 * Copyright (c) 2026 1812z。
 * 本项目按 MIT 条款使用，完整许可与归属见 `THIRD_PARTY_NOTICES.md`。
 *
 * ## 为什么需要它（与 [MetroHook] 的 A2 段并存，不是重复）
 *
 * 0.7.0 先做的是「插件侧」旁路：hook `miui.systemui.notification.auth.AuthManager#auth`，
 * 命中地图包时直接回调 `onAuthSuccess`。**它只放行我们点名的几个包**。
 *
 * 但小米的授权判定发生在更上游：`AuthManager` 只是把请求转给 XMSF，
 * 由 `com.xiaomi.xms.auth.AuthSession` 判断这个包有没有资格。
 * 所以从 XMSF 侧把「验证失败」改成「验证成功」，效果是**所有包都通** ——
 * 这才是「这个模块不只是做地铁岛」需要的地基：
 * 以后不管我们要给哪个 App 上岛，都不用再改白名单。
 *
 * 两者关系：
 * ```
 * 地图/自己包  →  A2 段旁路（插件侧，先命中，最省事）
 * 任意其它包    →  XMSF 全局解锁（本文件，兜底）
 * ```
 *
 * ## 原理（实证，与 HyperIsland 一致）
 *
 * ```
 * com.xiaomi.xms.auth.AuthSession#b(error)
 *   error == null  → 验证通过，原样放行
 *   error != null  → 验证失败。此处：
 *       1. 反射把 error.a（int，错误码）改成 0
 *       2. 调用 AuthSession#h() 拿到成功结果
 *       3. 直接返回该成功结果，跳过原方法
 * ```
 * `a` / `h` 都是混淆后的短名，跨版本可能变化，所以全部走「按名查找 + 找不到就放弃」的容错写法：
 * 装不上等于没装，绝不改变 XMSF 的原有行为。
 *
 * ## 作用域
 *
 * 需要 `META-INF/xposed/scope.list` 里有 `com.xiaomi.xmsf`，
 * 否则 LSPosed 根本不会把本模块加载进 XMSF 进程，`onPackageReady` 也不会被调用。
 */
object XmsUnlockHook {

    /** XMSF 进程包名（小米服务框架）。 */
    const val PKG_XMSF = "com.xiaomi.xmsf"

    /** 授权会话类。【实证】HyperIsland 同名常量。 */
    private const val CLS_AUTH_SESSION = "com.xiaomi.xms.auth.AuthSession"

    /** 验证结果收口方法：参数是 error（可为 null）。 */
    private const val M_ON_AUTH_RESULT = "b"

    /** error 对象里的错误码字段。 */
    private const val F_ERROR_CODE = "a"

    /** AuthSession 里的「成功」继续方法。 */
    private const val M_SUCCESS = "h"

    /**
     * 安装。由 [MetroHook.install] 在 `pkg == com.xiaomi.xmsf` 时调用。
     *
     * 开关：跟随 `gate_enabled`（准入放开）。关掉就等于系统原行为。
     */
    fun install(module: XposedModule, loader: ClassLoader) {
        val flags = RemoteFlags(module)
        val log = HookLog(module) { flags.bool(XposedContract.KEY_VERBOSE_LOG) }

        val cls = try {
            Class.forName(CLS_AUTH_SESSION, false, loader)
        } catch (t: Throwable) {
            log.always("XMS miss $CLS_AUTH_SESSION (${t.javaClass.simpleName}) → 版本不匹配，跳过（属预期）")
            return
        }

        val target = cls.declaredMethods.firstOrNull {
            it.name == M_ON_AUTH_RESULT && it.parameterCount == 1
        }
        if (target == null) {
            // 换名了：把所有单参方法打出来，方便下一轮照着改
            log.warn(
                "XMS 找不到 $CLS_AUTH_SESSION#$M_ON_AUTH_RESULT(?)；单参候选=" +
                    cls.declaredMethods.filter { it.parameterCount == 1 }
                        .joinToString { m -> m.name + "(" + m.parameterTypes.joinToString(",") { p -> p.simpleName } + ")" },
            )
            return
        }
        target.isAccessible = true

        val handle = SafeHook.hook(module, target, "xms:unlock", log) { chain ->
            if (!flagsOf(module).bool(XposedContract.KEY_GATE_ENABLED, false)) {
                return@hook chain.proceed()
            }
            val error = chain.args.getOrNull(0) ?: return@hook chain.proceed()
            val self = chain.thisObject ?: return@hook chain.proceed()

            try {
                val original = getIntField(error, F_ERROR_CODE)
                setField(error, F_ERROR_CODE, 0)
                val success = callNoArg(self, M_SUCCESS)
                if (success == null) {
                    log.detail("xms-noh") { "XMS $M_SUCCESS() 返回 null，回退原逻辑" }
                    chain.proceed()
                } else {
                    log.always("XMS auth unlocked (was errorCode=$original) → success")
                    success
                }
            } catch (t: Throwable) {
                log.detail("xms-err") { "XMS bypass failed: ${t.javaClass.simpleName}: ${t.message}" }
                chain.proceed()
            }
        }

        if (handle != null) {
            log.always("A3段 XMS 全局授权解锁已装（$CLS_AUTH_SESSION#$M_ON_AUTH_RESULT）")
        } else {
            log.warn("A3段 XMS 解锁安装失败")
        }
    }

    // ── 反射小工具（沿继承链找，混淆类常在父类）─────────────────────

    private fun getIntField(instance: Any, name: String): Int {
        var c: Class<*>? = instance.javaClass
        while (c != null) {
            try {
                val f = c.getDeclaredField(name)
                f.isAccessible = true
                return (f.get(instance) as? Int) ?: 0
            } catch (e: NoSuchFieldException) {
                c = c.superclass
            }
        }
        return 0
    }

    private fun setField(instance: Any, name: String, value: Any?) {
        var c: Class<*>? = instance.javaClass
        while (c != null) {
            try {
                val f = c.getDeclaredField(name)
                f.isAccessible = true
                f.set(instance, value)
                return
            } catch (e: NoSuchFieldException) {
                c = c.superclass
            }
        }
    }

    private fun callNoArg(instance: Any, name: String): Any? {
        var c: Class<*>? = instance.javaClass
        while (c != null) {
            try {
                val m = c.getDeclaredMethod(name)
                m.isAccessible = true
                return m.invoke(instance)
            } catch (e: NoSuchMethodException) {
                c = c.superclass
            }
        }
        return null
    }

    private val flagsCache = HashMap<String, RemoteFlags>()

    private fun flagsOf(module: XposedModule): RemoteFlags {
        val key = System.identityHashCode(module).toString()
        return synchronized(flagsCache) {
            flagsCache.getOrPut(key) { RemoteFlags(module) }
        }
    }
}
