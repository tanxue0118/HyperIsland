package com.auto.superisland

import android.content.Context
import android.content.SharedPreferences

/**
 * 全部配置读写都收在这一个地方。
 *
 * prefs 文件名固定 `super_island` —— **xposed 模块侧用
 * `getRemotePreferences("super_island")` 读同一份**，两侧名字必须一字不差，
 * 改了这里要同步改 XposedContract 里的常量。
 *
 * 约定：所有开关默认 false。装了模块但不手动打开等于不生效，避免用户装上就
 * 被改了通知行为却不知道为什么。
 */
object Config {

    /** App 侧 SharedPreferences 名。 */
    const val PREF_NAME = "super_island"

    // ── 开关 key（模块侧按名读，不要随手改）──
    const val KEY_GATE_ENABLED = "gate_enabled"
    const val KEY_INJECT_ENABLED = "inject_enabled"
    const val KEY_METRO_ENABLED = "metro_enabled"
    const val KEY_VERBOSE_LOG = "verbose_log"

    /** 白名单：逗号分隔的包名串。用 String 而不是 StringSet，方便模块侧按串解析。 */
    const val KEY_WHITELIST = "whitelist_packages"

    // ── 模块侧回写的自检 key（App 只读）──
    const val KEY_DIAG_ALIVE = "diag_module_alive"
    const val KEY_DIAG_HOOK_CAN_SHOW_FOCUS = "diag_hook_canShowFocus"
    const val KEY_DIAG_HOOK_CHECK_SIGNATURES = "diag_hook_checkSignatures"
    const val KEY_DIAG_HOOK_CAN_CUSTOM_FOCUS = "diag_hook_canCustomFocus"
    const val KEY_DIAG_LOADER_SOURCE = "diag_loader_source"
    const val KEY_DIAG_SYSTEMUI_VERSION = "diag_systemui_version"

    private fun prefs(c: Context): SharedPreferences =
        c.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // ── 五个开关 ──

    /** 准入放开总开关：让勾选应用的普通通知也能上岛。 */
    fun gateEnabled(c: Context) = prefs(c).getBoolean(KEY_GATE_ENABLED, false)
    fun setGateEnabled(c: Context, on: Boolean) = put(c, KEY_GATE_ENABLED, on)

    /** 岛参数注入：自动给通知补岛样式参数（实验）。 */
    fun injectEnabled(c: Context) = prefs(c).getBoolean(KEY_INJECT_ENABLED, false)
    fun setInjectEnabled(c: Context, on: Boolean) = put(c, KEY_INJECT_ENABLED, on)

    /** 地铁导航上岛。 */
    fun metroEnabled(c: Context) = prefs(c).getBoolean(KEY_METRO_ENABLED, false)
    fun setMetroEnabled(c: Context, on: Boolean) = put(c, KEY_METRO_ENABLED, on)

    /** 详细日志。 */
    fun verboseLog(c: Context) = prefs(c).getBoolean(KEY_VERBOSE_LOG, false)
    fun setVerboseLog(c: Context, on: Boolean) = put(c, KEY_VERBOSE_LOG, on)

    // ── 白名单 ──

    fun whitelist(c: Context): Set<String> {
        val raw = prefs(c).getString(KEY_WHITELIST, "") ?: ""
        return raw.split(',').map { it.trim() }.filter { it.isNotEmpty() }.toSet()
    }

    fun setWhitelist(c: Context, pkgs: Set<String>) {
        prefs(c).edit().putString(KEY_WHITELIST, pkgs.joinToString(",")).apply()
        Log.i("CFG whitelist size=${pkgs.size}")
    }

    /** 单个包名的勾选/取消，返回变更后的完整集合。 */
    fun toggleWhitelist(c: Context, pkg: String, checked: Boolean): Set<String> {
        val cur = whitelist(c).toMutableSet()
        if (checked) cur.add(pkg) else cur.remove(pkg)
        setWhitelist(c, cur)
        return cur
    }

    // ── 诊断（模块侧写、App 侧读；模块没跑时全部拿不到）──

    /** 模块是否活着。false 就代表「未生效」，这是主页状态卡片的第一判据。 */
    fun moduleAlive(c: Context) = prefs(c).getBoolean(KEY_DIAG_ALIVE, false)

    fun hookState(c: Context, key: String): String =
        prefs(c).getString(key, "") ?: ""

    fun loaderSource(c: Context): String =
        prefs(c).getString(KEY_DIAG_LOADER_SOURCE, "") ?: ""

    fun systemUiVersion(c: Context): String =
        prefs(c).getString(KEY_DIAG_SYSTEMUI_VERSION, "") ?: ""

    private fun put(c: Context, key: String, value: Boolean) {
        prefs(c).edit().putBoolean(key, value).apply()
        Log.i("CFG $key=$value")
    }
}
