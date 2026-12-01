package io.github.hyperisland.xposed.metro

import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import io.github.hyperisland.xposed.ConfigManager
import io.github.hyperisland.xposed.hook.BaseHook
import io.github.hyperisland.xposed.islanddispatch.IslandDispatcher
import io.github.hyperisland.xposed.logDebug
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageLoadedParam

/**
 * SystemUI 侧的地铁桥：接收地图进程上报的 [MetroState]，交给上游岛管线渲染。
 *
 * ## 为什么需要它（而不是直接发上游广播）
 *
 * 上游 `IslandDispatcherReceiver` 对发送方做 UID 信任校验，SDK≥34 只认
 * `io.github.hyperisland` / `com.miui.securitycenter` / `com.lbe.security.miui`
 * 或持有 `SEND_ISLAND` 权限者。地图进程发的广播会被丢弃，所以地铁走自己的私有 action。
 *
 * ## 注册点为什么不用 `Application#onCreate`
 *
 * 上游 `IslandDispatcherHook` 已经 hook 了 `Application#onCreate`。
 * libxposed 对同一方法的二次 hook 是**覆盖**而非叠加，再 hook 一次会把上游的岛投递注册顶掉。
 * 所以这里用 `Application#attachBaseContext`——同样在进程早期、只调一次，且与上游不冲突。
 */
object MetroBridge : BaseHook() {

    private const val TAG = MetroContract.TAG

    /** 本模块包名：自己也允许发（方便调试与将来的 App 内触发）。 */
    private const val MODULE_PKG = "io.github.hyperisland"

    private val MAP_PKGS = setOf(
        "com.autonavi.minimap",
        "com.baidu.BaiduMap",
        "com.tencent.map",
    )

    @Volatile
    private var registered = false

    /** 最近一次上报的签名，用于去重日志。 */
    @Volatile
    private var lastSig: String = ""

    override fun getTag() = TAG

    override fun onInit(module: XposedModule, param: PackageLoadedParam) {
        if (registered) return
        val loader = param.defaultClassLoader
        val appClass = try {
            loader.loadClass("android.app.Application")
        } catch (t: Throwable) {
            logError(module, "Application 类加载失败: ${t.message}")
            return
        }
        val method = try {
            appClass.getDeclaredMethod("attachBaseContext", Context::class.java)
        } catch (t: Throwable) {
            logError(module, "attachBaseContext 未找到，MetroBridge 放弃注册: ${t.message}")
            return
        }
        method.isAccessible = true

        try {
            module.hook(method).setId("metro:bridge:attach").intercept { chain ->
                val result = chain.proceed()
                try {
                    val app = chain.thisObject as? Application
                    if (app != null) register(app, module)
                } catch (t: Throwable) {
                    logError(module, "register failed: ${t.message}")
                }
                result
            }
            log(module) { "attachBaseContext hooked, 等待注册 MetroBridge" }
        } catch (t: Throwable) {
            logError(module, "hook attachBaseContext failed: ${t.message}")
        }
    }

    private fun register(app: Application, module: XposedModule) {
        if (registered) return
        synchronized(this) {
            if (registered) return
            val ctx = app.applicationContext ?: app
            val filter = IntentFilter(MetroContract.ACTION_STATE).apply {
                addAction(MetroContract.ACTION_END)
                addAction(MetroContract.ACTION_SELF_TEST)
            }
            val receiver = buildReceiver(module)
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    ctx.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
                } else {
                    @Suppress("UnspecifiedRegisterReceiverFlag")
                    ctx.registerReceiver(receiver, filter)
                }
                registered = true
                module.logDebug(TAG) { "MetroBridge registered in pid=${android.os.Process.myPid()}" }
            } catch (t: Throwable) {
                logError(module, "registerReceiver failed: ${t.message}")
            }
        }
    }

    private fun buildReceiver(module: XposedModule) = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val appCtx = context.applicationContext ?: context
            if (!isTrustedSender(appCtx, module, this)) return

            when (intent.action) {
                MetroContract.ACTION_STATE -> {
                    val state = try {
                        MetroContract.stateFrom(intent.extras ?: return)
                    } catch (t: Throwable) {
                        logError(module, "stateFrom failed: ${t.message}")
                        return
                    }
                    handleState(appCtx, module, state)
                }

                MetroContract.ACTION_END -> {
                    IslandDispatcher.cancel(appCtx, MetroContract.NOTIF_ID)
                    lastSig = ""
                    module.logDebug(TAG) { "metro end → island cancelled" }
                }

                MetroContract.ACTION_SELF_TEST -> {
                    if (!isEnabled()) {
                        module.logDebug(TAG) { "selftest ignored: pref_metro_island=false" }
                        return
                    }
                    handleState(appCtx, module, MetroState.selfTest(), force = true)
                }
            }
        }
    }

    private fun handleState(context: Context, module: XposedModule, state: MetroState, force: Boolean = false) {
        if (!isEnabled()) {
            module.logDebug(TAG) { "disabled by pref_metro_island, skip" }
            return
        }
        if (!state.hasCore) {
            module.logDebug(TAG) { "state has no core content, skip" }
            return
        }
        val sig = state.signature()
        if (!force && sig == lastSig) return
        lastSig = sig

        try {
            val request = MetroIslandMapper.toRequest(context, state)
            val ok = IslandDispatcher.post(context, request)
            module.logDebug(TAG) {
                "post ok=$ok line=${state.lineName} next=${state.nextStation ?: "-"} " +
                    "remain=${state.remainStops ?: "?"} transfer=${state.transferLine ?: "-"} " +
                    "src=${state.source}"
            }
        } catch (t: Throwable) {
            logError(module, "post failed: ${t.javaClass.simpleName}: ${t.message}")
        }
    }

    /** 开关：`pref_metro_island`，未配置时默认开（方便先验证管线，UI 开关后续接）。 */
    private fun isEnabled(): Boolean = try {
        ConfigManager.getBoolean("pref_metro_island", true)
    } catch (t: Throwable) {
        true
    }

    /**
     * 发送方校验：只接受地图包与本模块自己。
     *
     * 与上游 `IslandDispatcherReceiver.isTrustedSender` 同思路，但白名单不同
     * （我们要收的是地图进程发的）。
     *
     * `BroadcastReceiver#getSentFromUid()` 在部分 SDK 上签名/可见性不同，
     * 所以走反射拿；拿不到就放行并记日志 —— 宁可功能可用，也不要因为一个安全方法
     * 缺失把整个地铁功能打死。
     */
    private fun isTrustedSender(context: Context, module: XposedModule, receiver: BroadcastReceiver): Boolean {
        val uid = senderUid(receiver)
        if (uid < 0) {
            module.logDebug(TAG) { "sender uid unknown, allow (fallback)" }
            return true
        }
        val pkgs = try {
            context.packageManager.getPackagesForUid(uid)
        } catch (t: Throwable) {
            null
        }
        val ok = pkgs?.any { it == MODULE_PKG || it in MAP_PKGS } == true
        if (!ok) {
            module.logDebug(TAG) { "rejected sender uid=$uid pkgs=${pkgs?.joinToString(",") ?: "?"}" }
        }
        return ok
    }

    private fun senderUid(receiver: BroadcastReceiver): Int = try {
        receiver.javaClass.methods.firstOrNull { it.name == "getSentFromUid" && it.parameterCount == 0 }
            ?.invoke(receiver) as? Int ?: -1
    } catch (t: Throwable) {
        -1
    }

    @Suppress("unused")
    private fun unusedPackageManagerRef(pm: PackageManager) = pm
}
