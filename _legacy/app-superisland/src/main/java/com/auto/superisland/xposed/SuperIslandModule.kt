package com.auto.superisland.xposed

import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface

/**
 * LSPosed 模块入口。框架按 `META-INF/xposed/java_init.list` 里的全限定名实例化本类。
 *
 * 作用域（scope.list）只有 `com.android.systemui` —— 本模块只改 SystemUI 的通知准入判断，
 * 不碰 voiceassist，所以不勾它会话完全没作用，这是预期行为。
 *
 * **本类目前是空实现**：只在 onPackageLoaded / onPackageReady 打日志，
 * 不装任何 hook。真正的 hook 逻辑（canShowFocus / checkSignatures / canCustomFocus）
 * 由后续轮次补，不要在这里加。
 *
 * 【实证】libxposed api 102.0.0 的真实签名（javap 自
 * `~/.gradle/caches/.../io.github.libxposed/api/102.0.0/api-102.0.0.aar` 的 classes.jar）：
 *
 * ```
 * public class io.github.libxposed.api.XposedInterfaceWrapper implements XposedInterface {
 *   public final int getApiVersion();
 *   public final void log(int, String, String);
 *   public final void log(int, String, String, Throwable);
 *   public final SharedPreferences getRemotePreferences(String);
 * }
 * public interface XposedModuleInterface {
 *   default void onModuleLoaded(ModuleLoadedParam);
 *   default void onPackageLoaded(PackageLoadedParam);
 *   default void onPackageReady(PackageReadyParam);
 *   default void onSystemServerStarting(SystemServerStartingParam);
 * }
 * public interface PackageLoadedParam {
 *   String getPackageName(); ApplicationInfo getApplicationInfo();
 *   boolean isFirstPackage(); ClassLoader getDefaultClassLoader();
 * }
 * public interface PackageReadyParam extends PackageLoadedParam {
 *   ClassLoader getClassLoader(); AppComponentFactory getAppComponentFactory();
 * }
 * ```
 *
 * 注意 `PackageReadyParam` **没有** `getDefaultClassLoader()` 之外的间接层：
 * 拿目标进程的 Loader 必须用 `param.getClassLoader()`（`getDefaultClassLoader()` 也行，
 * 但 `getClassLoader()` 才是 hook 时该用的那个）。
 */
class SuperIslandModule : XposedModule() {

    /**
     * 进程里类加载完成、但 Application 还没创建。SystemUI 的插件化类（dynloader）
     * 此时还没真正 init，所以这里只记日志，不装 hook。
     */
    override fun onPackageLoaded(param: XposedModuleInterface.PackageLoadedParam) {
        try {
            log(
                android.util.Log.INFO,
                TAG,
                "onPackageLoaded pkg=${param.packageName} first=${param.isFirstPackage} api=$apiVersion",
            )
        } catch (t: Throwable) {
            log(android.util.Log.ERROR, TAG, "onPackageLoaded failed", t)
        }
    }

    /**
     * Application 已就绪，可以装 hook 的时机。
     *
     * 本轮只留空实现 + 日志；下一轮在这里调 `SuperIslandHooks(this, cl).install(cl)`。
     */
    override fun onPackageReady(param: XposedModuleInterface.PackageReadyParam) {
        try {
            val pkg = param.packageName
            val cl = param.classLoader
            log(
                android.util.Log.INFO,
                TAG,
                "onPackageReady pkg=$pkg api=$apiVersion loader=${cl.javaClass.name}",
            )

            // 地铁导航上岛：A 段（SystemUI 准入）/ B 段（高德取数+注入）/ C 段（百度，未装则跳过）
            MetroHook.install(this, pkg, cl)

            if (pkg != SYSTEMUI_PKG) {
                log(android.util.Log.INFO, TAG, "skip $pkg (not systemui)")
                return
            }

            // 读 remote prefs 走一遍，确认 App 侧写的开关能被模块侧读到。
            // 读不到不算错 —— 用户可能还没打开过 App。
            val gate = try {
                getRemotePreferences(PREFS_NAME).getBoolean(KEY_GATE_ENABLED, false)
            } catch (t: Throwable) {
                log(android.util.Log.WARN, TAG, "remote prefs unreadable: $t")
                false
            }
            // 【0.6.0 起移除】横屏/视频播放导致音乐岛消失的一组实验 hook 已整体删除
            // （LandscapeHook.kt：showImmerseIsland / applyTempHidden / statusBarAppearance /
            //   WindowState.immerse / hideAllElementSurface）。用户实测 0.2.x~0.5.0 全部无效，
            //   本轮起只做地铁，不再在 SystemUI 的岛显隐路径上叠加试验 hook。
            log(android.util.Log.INFO, TAG, "systemui ready, gate_enabled=$gate, metro only")
        } catch (t: Throwable) {
            log(android.util.Log.ERROR, TAG, "onPackageReady failed", t)
        }
    }

    /**
     * Hook 安装完之后的工具方法：把自检结果写回 remote prefs，App 侧诊断页读它。
     * 本轮不调用，先放着给下一轮直接用 —— 签名已按 XposedInterface 实证过。
     */
    @Suppress("unused")
    private fun publishDiag(key: String, value: String) {
        runCatching {
            getRemotePreferences(PREFS_NAME).edit().putString(key, value).apply()
        }.onFailure {
            log(android.util.Log.WARN, TAG, "publishDiag $key failed: $it")
        }
    }

    /** 未用到的 XposedInterface 引用，只是为了把 import 留住、给下一轮做 hook 时当类型锚点。 */
    @Suppress("unused")
    private val interfaceRef: Class<XposedInterface> = XposedInterface::class.java

    private companion object {
        /** logcat tag，必须与 App 侧 Log.TAG 一致。 */
        const val TAG = "SuperIsland"

        /** prefs 名，必须与 App 侧 Config.PREF_NAME 一字不差。 */
        const val PREFS_NAME = "super_island"

        const val KEY_GATE_ENABLED = "gate_enabled"

        const val SYSTEMUI_PKG = "com.android.systemui"
    }
}
