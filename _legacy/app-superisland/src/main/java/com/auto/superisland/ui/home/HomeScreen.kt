package com.auto.superisland.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.auto.superisland.Config
import com.auto.superisland.ui.IslandDimens
import com.auto.superisland.ui.SoloCard
import com.auto.superisland.ui.StatusPill
import com.auto.superisland.ui.group
import top.yukonga.miuix.kmp.basic.ScrollBehavior
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.preference.SwitchPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 主页：状态卡 + 五个开关 + 三个入口。
 *
 * 结构对齐 HyperCeiler 主页的信息层级【实证：设备上 2.10.166 的 layout 与 prefs XML】：
 * 顶部先给「整体结论」（它的是 SwitchView 大胶囊 + 设备信息卡，我们的是状态卡），
 * 然后按主题分组的设置卡，组与组之间用 SmallTitle 小标题隔开，最后留一段说明文字。
 *
 * 【实证】用到的 miuix API：
 *  - `TopAppBar(title, scrollBehavior, ...)` —— TopAppBar.kt:116，
 *    参数名 `title/modifier/color/titleColor/largeTitle/.../scrollBehavior`
 *  - `SwitchPreference(checked, onCheckedChange, title, summary, ...)` —— SwitchPreference.kt:49
 *    参数表：`N(checked,onCheckedChange,title,modifier,titleColor,summary,summaryColor,
 *    startAction,endActions,bottomAction,switchColors,insideMargin,holdDownState,enabled)`
 *    ⚠ checked / onCheckedChange 在 title **前面**，与直觉相反。
 *  - `ArrowPreference(title, modifier, titleColor, summary, ..., onClick, holdDownState, enabled)`
 *    —— ArrowPreference.kt:51
 */
@Composable
fun HomeScreen(
    contentPadding: PaddingValues,
    scrollBehavior: ScrollBehavior,
    /** 每次回到前台自增，用于强制重读模块侧写的自检状态。 */
    refreshKey: Int,
    onOpenAppList: () -> Unit,
    onOpenLog: () -> Unit,
    onOpenDiag: () -> Unit,
) {
    val ctx = LocalContext.current

    var gate by remember(refreshKey) { mutableStateOf(Config.gateEnabled(ctx)) }
    var inject by remember(refreshKey) { mutableStateOf(Config.injectEnabled(ctx)) }
    var metro by remember(refreshKey) { mutableStateOf(Config.metroEnabled(ctx)) }
    var verbose by remember(refreshKey) { mutableStateOf(Config.verboseLog(ctx)) }

    val snapshot = remember(refreshKey) { readSnapshot(ctx) }
    val whitelistSize = remember(refreshKey) { Config.whitelist(ctx).size }
    val listState = rememberLazyListState()

    LazyColumn(
        state = listState,
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        contentPadding = contentPadding,
    ) {
        // 状态卡放在最上面：用户一进来就要看到模块活没活。
        item(key = "status") {
            Column(Modifier.padding(top = IslandDimens.activityVertical)) {
                StatusCard(snapshot, whitelistSize, onOpenDiag)
            }
        }
        item(key = "status:gap") { Spacer(Modifier.height(IslandDimens.groupGap)) }

        group(
            key = "switches",
            title = "功能开关",
            rows = listOf(
                {
                    SwitchPreference(
                        checked = gate,
                        onCheckedChange = {
                            gate = it
                            Config.setGateEnabled(ctx, it)
                        },
                        title = "准入放开",
                        summary = "让白名单应用的普通通知也能上岛",
                    )
                },
                {
                    SwitchPreference(
                        checked = inject,
                        onCheckedChange = {
                            inject = it
                            Config.setInjectEnabled(ctx, it)
                        },
                        title = "岛参数注入",
                        summary = "自动给通知补岛样式参数；外观异常时请关掉",
                    )
                },
                {
                    SwitchPreference(
                        checked = metro,
                        onCheckedChange = {
                            metro = it
                            Config.setMetroEnabled(ctx, it)
                        },
                        title = "地铁导航上岛",
                        summary = "导航换乘信息也走岛显示",
                    )
                },
                {
                    SwitchPreference(
                        checked = verbose,
                        onCheckedChange = {
                            verbose = it
                            Config.setVerboseLog(ctx, it)
                        },
                        title = "详细日志",
                        summary = "调试用，把每条通知处理都写进日志",
                    )
                },
            ),
        )

        group(
            key = "entries",
            title = "配置",
            rows = listOf(
                {
                    ArrowPreference(
                        title = "应用白名单",
                        summary = "已选 $whitelistSize 个应用",
                        onClick = onOpenAppList,
                    )
                },
                {
                    ArrowPreference(
                        title = "运行日志",
                        summary = "查看并导出模块运行记录",
                        onClick = onOpenLog,
                    )
                },
                {
                    ArrowPreference(
                        title = "诊断信息",
                        summary = snapshot.status.shortLabel,
                        onClick = onOpenDiag,
                    )
                },
            ),
        )

        item(key = "footer") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(
                        start = IslandDimens.groupTitleStart,
                        end = IslandDimens.groupTitleStart,
                        top = 4.dp,
                        bottom = IslandDimens.listBottomPadding,
                    ),
            ) {
                Text(
                    text = "本 App 只负责「让更多通知能上岛」，不改取餐码识别。",
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                    fontSize = MiuixTheme.textStyles.body2.fontSize,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "取餐码自动上岛是另一个 App 的功能，两者可以同时安装。",
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                    fontSize = MiuixTheme.textStyles.body2.fontSize,
                )
            }
        }
    }
}

/** 模块状态的四种取值。 */
enum class ModuleStatus(val shortLabel: String) {
    NotRunning("未生效"),
    HookMissing("hook 缺失"),
    ReadyButOff("就绪未开"),
    Running("运行中"),
}

/** 一屏状态卡需要的全部信息，一次读完，避免重组时反复读 prefs。 */
private data class HomeSnapshot(
    val status: ModuleStatus,
    val systemUiVersion: String,
    val loaderSource: String,
)

/**
 * 从 prefs 读模块侧回写的自检结果。模块没跑过就全是默认值 → NotRunning。
 *
 * 判定顺序不能换：先看 alive，再看 hook，最后才看 gate。
 */
private fun readSnapshot(ctx: android.content.Context): HomeSnapshot {
    val systemUi = Config.systemUiVersion(ctx).ifBlank { "未知" }
    val loader = Config.loaderSource(ctx).ifBlank { "none" }

    val status = when {
        !Config.moduleAlive(ctx) -> ModuleStatus.NotRunning
        !allHooksOk(ctx) -> ModuleStatus.HookMissing
        Config.gateEnabled(ctx) -> ModuleStatus.Running
        else -> ModuleStatus.ReadyButOff
    }
    return HomeSnapshot(status, systemUi, loader)
}

private fun allHooksOk(ctx: android.content.Context): Boolean =
    Config.hookState(ctx, Config.KEY_DIAG_HOOK_CAN_SHOW_FOCUS) == "ok" &&
        Config.hookState(ctx, Config.KEY_DIAG_HOOK_CHECK_SIGNATURES) == "ok" &&
        Config.hookState(ctx, Config.KEY_DIAG_HOOK_CAN_CUSTOM_FOCUS) == "ok"

/**
 * 状态卡。单独一张卡而不是走 group()：它比普通行高一截，要放胶囊 + 两行元信息 + 一个入口。
 *
 * 视觉上对应 HyperCeiler 主页最上面那张「设备信息卡」【实证：它的
 * `app_device_card_background_radius = 16dp` + `card_margin_edge = 12dp`】。
 */
@Composable
private fun StatusCard(snapshot: HomeSnapshot, whitelistSize: Int, onOpenDiag: () -> Unit) {
    val scheme = MiuixTheme.colorScheme
    val accent = when (snapshot.status) {
        ModuleStatus.NotRunning, ModuleStatus.HookMissing -> scheme.error
        ModuleStatus.ReadyButOff, ModuleStatus.Running -> scheme.primary
    }

    SoloCard {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(
                    start = IslandDimens.cardInnerHorizontal,
                    end = IslandDimens.cardInnerHorizontal,
                    top = 14.dp,
                    bottom = 12.dp,
                ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                StatusPill(text = snapshot.status.shortLabel, accent = accent)
                Text(
                    text = "SystemUI ${snapshot.systemUiVersion}",
                    color = scheme.onSurfaceVariantSummary,
                    fontSize = MiuixTheme.textStyles.footnote1.fontSize,
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = headlineOf(snapshot.status),
                color = scheme.onSurface,
                fontSize = MiuixTheme.textStyles.title3.fontSize,
                fontWeight = FontWeight.Medium,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = hintOf(snapshot.status, whitelistSize),
                color = scheme.onSurfaceVariantSummary,
                fontSize = MiuixTheme.textStyles.body2.fontSize,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "loader 来源：${snapshot.loaderSource}",
                color = scheme.onSurfaceVariantSummary,
                fontSize = MiuixTheme.textStyles.footnote1.fontSize,
            )
        }
        // 用 ArrowPreference 而不是自绘按钮：miuix 的行点击反馈、按压高亮全都自带
        ArrowPreference(title = "查看诊断信息", onClick = onOpenDiag)
    }
}

private fun headlineOf(status: ModuleStatus): String = when (status) {
    ModuleStatus.NotRunning -> "模块还没有生效"
    ModuleStatus.HookMissing -> "模块已加载，hook 没装上"
    ModuleStatus.ReadyButOff -> "一切就绪，开关还没打开"
    ModuleStatus.Running -> "正在工作"
}

private fun hintOf(status: ModuleStatus, whitelistSize: Int): String = when (status) {
    ModuleStatus.NotRunning -> "请在 LSPosed 中启用本模块，并勾选「系统界面」作用域。"
    ModuleStatus.HookMissing -> "系统界面版本可能变了，去诊断页看 hook 详情。"
    ModuleStatus.ReadyButOff -> "打开下面的「准入放开」，白名单应用的通知才会变成超级岛。"
    ModuleStatus.Running -> "白名单里的 $whitelistSize 个应用，通知会变成超级岛。"
}

/** 主页顶栏。 */
@Composable
fun HomeTopBar(scrollBehavior: ScrollBehavior) {
    TopAppBar(title = "超级岛 Pro", scrollBehavior = scrollBehavior)
}
