package com.auto.superisland

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import android.os.Bundle

/**
 * 跨进程配置通道。
 *
 * ## 为什么需要它（真机实证）
 *
 * libxposed 的 `XposedModule.getRemotePreferences("super_island")` 在
 * HyperOS 4.0.4.0 / LSPosed（HyperCeiler 同环境）上**读不到 App 侧写的值**：
 *
 * - App 侧 `shared_prefs/super_island.xml` 里 `metro_enabled=true`
 * - 模块侧 `RemoteFlags.bool("metro_enabled")` 原先读出来是 `false`
 *
 * 同一份 prefs 模块侧写入则直接抛
 * `UnsupportedOperationException: Read only implementation`，
 * 说明 libxposed 给的是只读快照，而且这份快照没跟着 App 的写入更新。
 *
 * ## 方案
 *
 * 用 ContentProvider 走 Binder：SystemUI 进程用 ContentResolver 查，
 * 不受 SELinux 对 app_data_file 的读限制，也不需要 App 进程常驻
 * （provider 会在被查询时按需拉起 App 进程）。
 *
 * ## 鉴权
 *
 * `exported=true` 但只暴露**开关布尔值**与**白名单包名集合**，不含任何隐私数据。
 * 用 `call()` 而不是 `query()`，避免被当成数据库表结构探测。
 */
class ConfigProvider : ContentProvider() {

    override fun onCreate(): Boolean = true

    override fun call(method: String, arg: String?, extras: Bundle?): Bundle {
        val ctx = context ?: return Bundle()
        val out = Bundle()
        when (method) {
            // 一次性取全部开关，减少跨进程次数
            METHOD_SNAPSHOT -> {
                out.putBoolean(Config.KEY_GATE_ENABLED, Config.gateEnabled(ctx))
                out.putBoolean(Config.KEY_INJECT_ENABLED, Config.injectEnabled(ctx))
                out.putBoolean(Config.KEY_METRO_ENABLED, Config.metroEnabled(ctx))
                out.putBoolean(Config.KEY_VERBOSE_LOG, Config.verboseLog(ctx))
                out.putStringArrayList(
                    KEY_WHITELIST,
                    ArrayList(Config.whitelist(ctx)),
                )
                out.putInt(KEY_VERSION, VERSION)
            }
            // 单个布尔键：给模块侧的老接口兜底
            METHOD_GET_BOOL -> {
                val key = arg ?: return out
                out.putBoolean(
                    KEY_VALUE,
                    when (key) {
                        Config.KEY_GATE_ENABLED -> Config.gateEnabled(ctx)
                        Config.KEY_INJECT_ENABLED -> Config.injectEnabled(ctx)
                        Config.KEY_METRO_ENABLED -> Config.metroEnabled(ctx)
                        Config.KEY_VERBOSE_LOG -> Config.verboseLog(ctx)
                        else -> false
                    },
                )
            }
        }
        return out
    }

    // 本 provider 不提供表数据；只为让系统认为它是合法 provider
    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?,
    ): Cursor = MatrixCursor(arrayOf("_id"), 0)

    override fun getType(uri: Uri): String? = null

    override fun insert(uri: Uri, values: ContentValues?): Uri? = null

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?,
    ): Int = 0

    companion object {
        /** 与 manifest 里 authorities 保持一致。 */
        const val AUTHORITY = "com.auto.superisland.config"

        const val METHOD_SNAPSHOT = "snapshot"
        const val METHOD_GET_BOOL = "getBool"

        const val KEY_VALUE = "value"
        const val KEY_WHITELIST = "whitelist"
        const val KEY_VERSION = "version"

        /** 协议版本：模块侧校验，避免 App 与模块版本错配时读错 key。 */
        const val VERSION = 1

        fun uri(): Uri = Uri.parse("content://$AUTHORITY")
    }
}
