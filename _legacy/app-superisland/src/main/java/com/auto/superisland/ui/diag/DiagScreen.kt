package com.auto.superisland.ui.diag

import android.content.Context
import android.os.Build
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.auto.superisland.Config
import com.auto.superisland.Log
import com.auto.superisland.ui.CardSegment
import com.auto.superisland.ui.IslandDimens
import com.auto.superisland.ui.RowDivider
import com.auto.superisland.ui.group
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.ScrollBehavior
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Back
import top.yukonga.miuix.kmp.icon.extended.Copy
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 诊断页：出问题时全靠它定位。
 *
 * 分组按用户要求：运行环境 / Hook 状态 / 开关快照，底部一个「复制诊断报告」。
 *
 * 【实证】用到的 miuix API：
 *  - `ArrowPreference(title, modifier, titleColor, summary, summaryColor, startAction,
 *    endActions, bottomAction, insideMargin, onClick, holdDownState, enabled)`
 *    —— ArrowPreference.kt:51；`endActions: @Composable RowScope.() -> Unit` 用来在行尾
 *    塞 ✓ / ✗ 标记，行本身不可点时不传 onClick。
 *  - `TextButton(text, onClick, modifier, enabled, minWidth, minHeight, cornerRadius,
 *    colors, insideMargin, textStyle, ...)` —— ButtonKt.TextButton-v3dQN_U
 *  - `Icon(MiuixIcons.Copy, contentDescription)` —— extended/CopyKt.getCopy
 */
@Composable
fun DiagScreen(
    contentPadding: PaddingValues,
    scrollBehavior: ScrollBehavior,
    refreshKey: Int,
) {
    val ctx = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    val info = remember(refreshKey) { collect(ctx) }
    val report = remember(info) { buildReport(ctx, info) }

    LazyColumn(
        state = listState,
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        contentPadding = contentPadding,
    ) {
        group(
            key = "env",
            title = "运行环境",
            rows = listOf(
                { InfoRow("设备型号", info.deviceModel) },
                { InfoRow("Android 版本", info.androidVersion) },
                { InfoRow("SystemUI 版本", info.systemUiVersion) },
                { InfoRow("插件版本", info.pluginVersion) },
                { InfoRow("loader 来源", info.loaderSource) },
            ),
        )

        group(
            key = "hooks",
            title = "Hook 状态",
            rows = listOf(
                { HookRow("FocusNotifUtils.canShowFocus", info.hookCanShowFocus) },
                { HookRow("SignatureChecker.checkSignatures", info.hookCheckSignatures) },
                { HookRow("SettingsManager.canCustomFocus", info.hookCanCustomFocus) },
            ),
        )

        group(
            key = "switches",
            title = "开关快照",
            rows = listOf(
                { InfoRow("准入放开", onOff(info.gate)) },
                { InfoRow("岛参数注入", onOff(info.inject)) },
                { InfoRow("地铁导航上岛", onOff(info.metro)) },
                { InfoRow("详细日志", onOff(info.verbose)) },
            ),
        )

        item(key = "copy") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = IslandDimens.cardMarginEdge, vertical = 4.dp),
            ) {
                CardSegment(isFirst = true, isLast = true) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = IslandDimens.cardInnerHorizontal, vertical = 12.dp),
                    ) {
                        TextButton(
                            text = "复制诊断报告",
                            onClick = {
                                clipboard.setText(AnnotatedString(report))
                                Log.i("DIAG copied ${report.length} chars")
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }

        // 报告原文：直接铺在页面上，方便肉眼核对复制出去的内容。
        // 不套 verticalScroll —— LazyColumn 子项高度无界，套了会崩。
        item(key = "report") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = IslandDimens.cardMarginEdge, vertical = IslandDimens.activityVertical / 2),
            ) {
                CardSegment(isFirst = true, isLast = true) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = IslandDimens.cardInnerHorizontal, vertical = 12.dp),
                    ) {
                        Text(
                            text = report,
                            color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                            fontSize = MiuixTheme.textStyles.footnote1.fontSize,
                        )
                    }
                }
            }
        }

        item(key = "gap") { Spacer(Modifier.height(IslandDimens.listBottomPadding)) }
    }
}

/** 诊断页顶栏，带返回。 */
@Composable
fun DiagTopBar(scrollBehavior: ScrollBehavior, onBack: () -> Unit) {
    SmallTopAppBar(
        title = "诊断信息",
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(imageVector = MiuixIcons.Back, contentDescription = "返回")
            }
        },
        scrollBehavior = scrollBehavior,
    )
}

/** 诊断页要显示的全部字段，一次性读完。 */
private data class DiagInfo(
    val deviceModel: String,
    val androidVersion: String,
    val systemUiVersion: String,
    val pluginVersion: String,
    val loaderSource: String,
    val hookCanShowFocus: String,
    val hookCheckSignatures: String,
    val hookCanCustomFocus: String,
    val gate: Boolean,
    val inject: Boolean,
    val metro: Boolean,
    val verbose: Boolean,
    val whitelistSize: Int,
)

private fun collect(ctx: Context): DiagInfo = DiagInfo(
    deviceModel = "${Build.BRAND} ${Build.MODEL}",
    androidVersion = "${Build.VERSION.RELEASE}（SDK ${Build.VERSION.SDK_INT}）",
    systemUiVersion = Config.systemUiVersion(ctx).ifBlank { "未知" },
    pluginVersion = pluginVersion(ctx),
    loaderSource = Config.loaderSource(ctx).ifBlank { "none" },
    hookCanShowFocus = Config.hookState(ctx, Config.KEY_DIAG_HOOK_CAN_SHOW_FOCUS),
    hookCheckSignatures = Config.hookState(ctx, Config.KEY_DIAG_HOOK_CHECK_SIGNATURES),
    hookCanCustomFocus = Config.hookState(ctx, Config.KEY_DIAG_HOOK_CAN_CUSTOM_FOCUS),
    gate = Config.gateEnabled(ctx),
    inject = Config.injectEnabled(ctx),
    metro = Config.metroEnabled(ctx),
    verbose = Config.verboseLog(ctx),
    whitelistSize = Config.whitelist(ctx).size,
)

/** 插件自身版本：读自己的 PackageInfo，不需要 BuildConfig（模块没开 buildConfig）。 */
private fun pluginVersion(ctx: Context): String = try {
    val pi = ctx.packageManager.getPackageInfo(ctx.packageName, 0)
    "${pi.versionName}（${pi.longVersionCode}）"
} catch (t: Throwable) {
    "未知"
}

private fun onOff(value: Boolean): String = if (value) "开" else "关"

/**
 * 「名称 / 值」两列行。用 ArrowPreference 的 title + summary 两个槽位，
 * 顺带拿到统一的按压反馈与行高；行本身不可点，所以不传 onClick。
 */
@Composable
private fun InfoRow(name: String, value: String) {
    ArrowPreference(title = name, summary = value)
}

/**
 * Hook 状态行：三态显示。
 *  - 空串 → 「未安装」（模块没跑过或该 hook 没注册）
 *  - "ok" → ✓
 *  - 其他 → ✗ + 实际值
 */
@Composable
private fun HookRow(name: String, state: String) {
    val scheme = MiuixTheme.colorScheme
    val missing = state.isBlank()
    val ok = state == "ok"

    ArrowPreference(
        title = name,
        summary = if (missing) "未安装" else if (ok) null else state,
        endActions = {
            Text(
                text = if (missing) "未安装" else if (ok) "✓" else "✗",
                color = when {
                    missing -> scheme.onSurfaceVariantSummary
                    ok -> scheme.primary
                    else -> scheme.error
                },
            )
        },
    )
}

/**
 * 组装「复制诊断报告」的文本。用户会直接粘到聊天窗口，所以字段名固定、不本地化。
 */
private fun buildReport(ctx: Context, info: DiagInfo): String {
    val now = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date())
    fun hook(v: String) = v.ifBlank { "未安装" }

    return buildString {
        appendLine("=== 超级岛 Pro 诊断报告 ===")
        appendLine("时间: $now")
        appendLine()
        appendLine("[运行环境]")
        appendLine("设备型号 = ${info.deviceModel}")
        appendLine("Android = ${info.androidVersion}")
        appendLine("SystemUI = ${info.systemUiVersion}")
        appendLine("插件版本 = ${info.pluginVersion}")
        appendLine("loader.source = ${info.loaderSource}")
        appendLine()
        appendLine("[Hook 状态]")
        appendLine("hook.canShowFocus = ${hook(info.hookCanShowFocus)}")
        appendLine("hook.checkSignatures = ${hook(info.hookCheckSignatures)}")
        appendLine("hook.canCustomFocus = ${hook(info.hookCanCustomFocus)}")
        appendLine()
        appendLine("[开关快照]")
        appendLine("gate_enabled = ${info.gate}")
        appendLine("inject_enabled = ${info.inject}")
        appendLine("metro_enabled = ${info.metro}")
        appendLine("verbose_log = ${info.verbose}")
        appendLine("whitelist.size = ${info.whitelistSize}")
    }
}
