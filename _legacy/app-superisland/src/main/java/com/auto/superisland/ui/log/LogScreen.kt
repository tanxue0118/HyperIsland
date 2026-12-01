package com.auto.superisland.ui.log

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.unit.sp
import com.auto.superisland.Log
import com.auto.superisland.ui.CardSegment
import com.auto.superisland.ui.IslandDimens
import com.auto.superisland.ui.RowDivider
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.ScrollBehavior
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.SnackbarHost
import top.yukonga.miuix.kmp.basic.SnackbarHostState
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Back
import top.yukonga.miuix.kmp.icon.extended.Delete
import top.yukonga.miuix.kmp.icon.extended.Download
import top.yukonga.miuix.kmp.theme.MiuixTheme

/** 只保留最近这么多行，避免长日志把页面撑爆。 */
private const val MAX_LINES = 500

/**
 * 日志页：顶部工具条（导出 / 清空）+ miuix 卡片列表。
 *
 * 【实证】用到的 miuix API（javap 确认存在）：
 *  - `SmallTopAppBar(title, modifier, color, titleColor, subtitle, subtitleColor,
 *    navigationIcon, actions, scrollBehavior, ...)` —— TopAppBar.kt:187
 *    ⚠ 首页用 `TopAppBar`，二级页统一用 `SmallTopAppBar`（顶部返回键版式）。
 *  - `IconButton(onClick, modifier, enabled, holdDownState, color, minWidth, minHeight,
 *    minHeightInLargeFont, content)` —— IconButton.kt
 *  - `Icon(imageVector, contentDescription, modifier, tint)` —— IconKt.ww6aTOc
 *  - `SnackbarHost(state, modifier, ...)` + `SnackbarHostState.showSnackbar(message)`
 *    —— SnackbarKt / SnackbarHostState.showSnackbar(String, String?, Boolean,
 *    SnackbarDuration, Continuation)
 *
 * 导出走 `ActivityResultContracts.CreateDocument("text/plain")`，零存储权限。
 */
@Composable
fun LogScreen(
    contentPadding: PaddingValues,
    scrollBehavior: ScrollBehavior,
    refreshKey: Int,
    onBack: () -> Unit,
) {
    val ctx = LocalContext.current
    val listState = rememberLazyListState()

    var lines by remember(refreshKey) { mutableStateOf(readLogLines()) }
    var pendingMessage by remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/plain"),
    ) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        val ok = exportLogTo(ctx, uri, lines)
        pendingMessage = if (ok) "已导出 ${lines.size} 行" else "导出失败"
        Log.i("EXPORT ok=$ok lines=${lines.size}")
    }

    LaunchedEffect(pendingMessage) {
        val msg = pendingMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        pendingMessage = null
    }

    Box(Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
            contentPadding = contentPadding,
        ) {
            item(key = "toolbar") {
                Column(Modifier.padding(top = IslandDimens.activityVertical / 2)) {
                    CardSegment(isFirst = true, isLast = true) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = IslandDimens.cardInnerHorizontal, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            ToolbarAction(
                                label = "导出",
                                icon = MiuixIcons.Download,
                                onClick = { exportLauncher.launch("superisland.log") },
                            )
                            Spacer(Modifier.padding(horizontal = 6.dp))
                            ToolbarAction(
                                label = "清空",
                                icon = MiuixIcons.Delete,
                                onClick = {
                                    runCatching { Log.file()?.writeText("") }
                                        .onFailure { Log.e("clear log failed", it) }
                                    lines = readLogLines()
                                    pendingMessage = "日志已清空"
                                    Log.i("LOG cleared")
                                },
                            )
                            Spacer(Modifier.weight(1f))
                            Text(
                                text = "${lines.size} 行",
                                color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                                fontSize = MiuixTheme.textStyles.footnote1.fontSize,
                            )
                        }
                    }
                }
            }

            item(key = "gap") { Spacer(Modifier.height(IslandDimens.groupGap)) }

            if (lines.isEmpty()) {
                item(key = "empty") {
                    CardSegment(isFirst = true, isLast = true) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = IslandDimens.cardInnerHorizontal,
                                    vertical = 18.dp,
                                ),
                        ) {
                            Text("暂无日志", style = MiuixTheme.textStyles.title3)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "模块跑起来之后，这里会出现 hook 命中的记录。",
                                color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                                fontSize = MiuixTheme.textStyles.body2.fontSize,
                            )
                        }
                    }
                }
            } else {
                // 倒序展示：最新一条在最上面
                val ordered = lines.asReversed()
                itemsIndexed(ordered, key = { index, _ -> "line:$index" }) { index, line ->
                    CardSegment(isFirst = index == 0, isLast = index == ordered.lastIndex) {
                        if (index > 0) RowDivider()
                        LogRow(line)
                    }
                }
            }

            item(key = "bottom") { Spacer(Modifier.height(IslandDimens.listBottomPadding)) }
        }

        // Snackbar 浮在内容之上，不占布局高度
        SnackbarHost(
            state = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp),
        )
    }
}

/**
 * 工具条上的一个按钮：图标 + 文字。
 *
 * 图标的取法是 miuix 的标准写法：`MiuixIcons.Download` 是 `MiuixIcons` 上的**扩展属性**，
 * 定义在 `icon/extended/DownloadKt.getDownload(MiuixIcons)`【实证 javap】。
 * 所以 import 的是 `icon.extended.Download`（属性名），不是类名。
 */
@Composable
private fun ToolbarAction(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
) {
    IconButton(onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MiuixTheme.colorScheme.primary,
            )
            Spacer(Modifier.padding(horizontal = 3.dp))
            Text(
                text = label,
                color = MiuixTheme.colorScheme.primary,
                fontSize = MiuixTheme.textStyles.button.fontSize,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

/**
 * 一行日志。原始格式由 Log.kt 产出：`MM-dd HH:mm:ss.SSS L 内容`
 * （索引 0..17 时间、18 空格、19 等级、20 空格、21 起内容）。
 */
@Composable
private fun LogRow(line: String) {
    val level = if (line.length > 19) line[19] else 'I'
    val time = if (line.length >= 18) line.substring(6, 18) else "--:--:--.---"
    val body = if (line.length > 21) line.substring(21) else line

    val color = when (level) {
        'E' -> MiuixTheme.colorScheme.error
        'W' -> MiuixTheme.colorScheme.error.copy(alpha = 0.8f)
        else -> MiuixTheme.colorScheme.onSurface
    }

    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = IslandDimens.cardInnerHorizontal, vertical = 8.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = time,
                color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                fontSize = 11.sp,
            )
            Spacer(Modifier.padding(horizontal = 4.dp))
            Text(
                text = level.toString(),
                color = color,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
            )
        }
        Spacer(Modifier.height(2.dp))
        Text(
            text = body,
            color = color,
            fontSize = 13.sp,
            lineHeight = 19.sp,
            fontWeight = if (level != 'I') FontWeight.Medium else null,
        )
    }
}

/** 日志页顶栏：返回 + 标题。导出/清空在页面内的工具条里，避免两个入口语义重复。 */
@Composable
fun LogTopBar(onBack: () -> Unit) {
    SmallTopAppBar(
        title = "运行日志",
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(imageVector = MiuixIcons.Back, contentDescription = "返回")
            }
        },
    )
}

/** 倒序读，最多 MAX_LINES 行。文件不存在或读失败返回空表。 */
private fun readLogLines(): List<String> {
    return try {
        val f = Log.file() ?: return emptyList()
        if (!f.exists()) return emptyList()
        f.readLines().takeLast(MAX_LINES)
    } catch (t: Throwable) {
        listOf("读取日志失败：$t")
    }
}

/** 把当前展示的行写进用户选定的 Uri。失败返回 false，不抛。 */
private fun exportLogTo(ctx: Context, uri: Uri, lines: List<String>): Boolean {
    return try {
        ctx.contentResolver.openOutputStream(uri)?.use { out ->
            out.write(lines.joinToString("\n").toByteArray(Charsets.UTF_8))
            out.flush()
        } != null
    } catch (t: Throwable) {
        Log.e("export failed", t)
        false
    }
}
