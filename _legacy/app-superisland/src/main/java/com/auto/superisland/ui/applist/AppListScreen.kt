package com.auto.superisland.ui.applist

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.auto.superisland.Log
import com.auto.superisland.ui.CardSegment
import com.auto.superisland.ui.IslandDimens
import com.auto.superisland.ui.RowDivider
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.ScrollBehavior
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Back
import top.yukonga.miuix.kmp.preference.CheckboxPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 应用白名单页：搜索框 + 复选列表。
 *
 * 【实证】用到的 miuix API（jar 里 javap 出的参数表）：
 *  - `CheckboxPreference(title, checked, onCheckedChange, modifier, titleColor, summary,
 *    summaryColor, checkboxColors, startAction, endActions, checkboxLocation, bottomAction,
 *    insideMargin, holdDownState, enabled)` —— CheckboxPreference.kt:53
 *    ⚠ title 在**第 1 位**，与 SwitchPreference 相反。
 *  - `TextField(value, onValueChange, modifier, ..., label, ...)` —— TextField.kt（String 重载）
 *  - `SmallTopAppBar(title, modifier, color, titleColor, subtitle, ..., navigationIcon,
 *    actions, scrollBehavior, ...)` —— TopAppBar.kt:187
 *
 * 数据来源只用 `queryIntentActivities(ACTION_MAIN + CATEGORY_LAUNCHER)`，
 * 这样不需要 QUERY_ALL_PACKAGES（清单里也没有声明）。
 */
@Composable
fun AppListScreen(
    contentPadding: PaddingValues,
    scrollBehavior: ScrollBehavior,
    refreshKey: Int,
    onBack: () -> Unit,
) {
    val ctx = LocalContext.current
    val listState = rememberLazyListState()

    val allApps = remember(refreshKey) { loadLauncherApps(ctx) }
    var query by remember(refreshKey) { mutableStateOf("") }
    var selected by remember(refreshKey) { mutableStateOf(Config.whitelist(ctx)) }

    val shown = remember(allApps, query) {
        if (query.isBlank()) allApps
        else allApps.filter {
            it.label.contains(query, ignoreCase = true) || it.pkg.contains(query, ignoreCase = true)
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        contentPadding = contentPadding,
    ) {
        item(key = "search") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = IslandDimens.cardMarginEdge,
                        vertical = IslandDimens.activityVertical / 2,
                    ),
            ) {
                TextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = "搜索应用",
                    singleLine = true,
                )
            }
        }

        item(key = "count") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(start = IslandDimens.groupTitleStart, end = IslandDimens.cardMarginEdge, top = 4.dp, bottom = 6.dp),
            ) {
                Text(
                    text = "共 ${allApps.size} 个应用" + if (query.isBlank()) "" else "，匹配 ${shown.size} 个",
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                    fontSize = MiuixTheme.textStyles.body2.fontSize,
                )
            }
        }

        if (shown.isEmpty()) {
            item(key = "empty") {
                CardSegment(isFirst = true, isLast = true) {
                    Column(Modifier.fillMaxWidth().padding(IslandDimens.cardInnerHorizontal)) {
                        Text("没有匹配的应用", style = MiuixTheme.textStyles.title3)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "列表只包含有桌面图标的应用。",
                            color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                            fontSize = MiuixTheme.textStyles.body2.fontSize,
                        )
                    }
                }
            }
        } else {
            itemsIndexed(shown, key = { _, app -> app.pkg }) { index, app ->
                CardSegment(isFirst = index == 0, isLast = index == shown.lastIndex) {
                    if (index > 0) RowDivider()
                    CheckboxPreference(
                        title = app.label,
                        checked = app.pkg in selected,
                        onCheckedChange = { checked ->
                            // 边勾边落盘：避免用户没点「返回」就被系统杀了进程导致丢配置
                            selected = Config.toggleWhitelist(ctx, app.pkg, checked)
                            Log.i("WHITELIST ${app.pkg} -> $checked")
                        },
                        summary = app.pkg,
                    )
                }
            }
        }

        // 底部汇总条：滚到哪都能看见「已选 N 个」。
        item(key = "footer") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(
                        start = IslandDimens.groupTitleStart,
                        end = IslandDimens.cardMarginEdge,
                        top = 8.dp,
                        bottom = IslandDimens.listBottomPadding,
                    ),
            ) {
                Text(
                    text = "已选 ${selected.size} 个",
                    color = MiuixTheme.colorScheme.primary,
                    fontSize = MiuixTheme.textStyles.body2.fontSize,
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}

/** 白名单页顶栏，带返回。 */
@Composable
fun AppListTopBar(scrollBehavior: ScrollBehavior, onBack: () -> Unit) {
    SmallTopAppBar(
        title = "应用白名单",
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(imageVector = MiuixIcons.Back, contentDescription = "返回")
            }
        },
        scrollBehavior = scrollBehavior,
    )
}

/** 列表项：包名 + 显示名。 */
private data class AppEntry(val pkg: String, val label: String)

/** 不该出现在列表里的包：自己、hook 宿主、会死循环或双岛的系统组件。 */
private val EXCLUDED = setOf(
    "com.auto.superisland",
    "com.android.systemui",
    "com.miui.voiceassist",
    "com.xiaomi.xmsf",
    "android",
)

/**
 * 只取有桌面图标的应用，按「已选优先 → 应用名」排序。
 *
 * 排序用 `String.compareTo`：本机缓存里没有拼音库，中文按 Unicode 码位排对
 * 「找一个 App」这个用途已经够用。
 */
private fun loadLauncherApps(ctx: Context): List<AppEntry> {
    val pm = ctx.packageManager
    val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
    val resolved = try {
        // flags 传 0：只要解析结果。没有 QUERY_ALL_PACKAGES 也能查到 ——
        // 带 LAUNCHER 类别的应用是自动可见的。
        pm.queryIntentActivities(intent, 0)
    } catch (t: Throwable) {
        Log.e("loadLauncherApps failed", t)
        emptyList()
    }

    val picked = Config.whitelist(ctx)

    return resolved
        .asSequence()
        .map { it.activityInfo?.packageName.orEmpty() }
        .filter { it.isNotEmpty() && it !in EXCLUDED }
        .distinct()
        .map { pkg ->
            val label = try {
                pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString()
            } catch (t: Throwable) {
                pkg
            }
            AppEntry(pkg, label)
        }
        .sortedWith(compareByDescending<AppEntry> { it.pkg in picked }.thenBy { it.label })
        .toList()
}
