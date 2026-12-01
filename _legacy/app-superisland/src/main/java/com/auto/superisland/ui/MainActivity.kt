package com.auto.superisland.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import com.auto.superisland.ui.applist.AppListScreen
import com.auto.superisland.ui.applist.AppListTopBar
import com.auto.superisland.ui.diag.DiagScreen
import com.auto.superisland.ui.diag.DiagTopBar
import com.auto.superisland.ui.home.HomeScreen
import com.auto.superisland.ui.home.HomeTopBar
import com.auto.superisland.ui.log.LogScreen
import com.auto.superisland.ui.log.LogTopBar
import com.auto.superisland.ui.theme.AppTheme
import com.auto.superisland.ui.theme.MiuixSettleEasing
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.Scaffold

/**
 * 页面路由。四个页面：主页 + 三个二级页，全部「进入-返回」导航，没有底部导航栏。
 *
 * 为什么不用 androidx.navigation：本机 Gradle 缓存里**没有** navigation-compose，
 * 离线构建会直接失败。参考的 HyperCeiler 也不用它 —— 它走的是
 * `SubSettingLauncher` + Fragment（自管跳转）【实证：BasePreferenceFragment.onHeaderClick】，
 * 我们用 enum + `BackHandler` 是同一个思路的 Compose 版。
 */
enum class Route { Home, AppList, Log, Diag }

/** 唯一入口。 */
class MainActivity : ComponentActivity() {

    private val refreshTick = mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                AppContent(refreshTick.intValue)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // 模块侧写的自检状态只可能在本 App 后台时变化，回前台就重读
        refreshTick.intValue++
    }
}

@Composable
private fun AppContent(refreshKey: Int) {
    var route by remember { mutableStateOf(Route.Home) }
    val scrollBehavior = MiuixScrollBehavior()

    // 系统返回键：不接管的话在二级页按返回会直接退出 App。
    // 只在非 Home 页注册，Home 页放行给系统（走默认的退出行为）。
    BackHandler(enabled = route != Route.Home) {
        route = Route.Home
    }

    Scaffold(
        topBar = {
            when (route) {
                Route.Home -> HomeTopBar(scrollBehavior)
                Route.AppList -> AppListTopBar(scrollBehavior) { route = Route.Home }
                Route.Log -> LogTopBar { route = Route.Home }
                Route.Diag -> DiagTopBar(scrollBehavior) { route = Route.Home }
            }
        },
    ) { innerPadding ->
        // 转场：进二级页从右侧滑入、返回时向右滑出，配 miuix 的官方缓动曲线。
        // 主页之间不做视差，跟 miuix 设置页的子页跳转手感一致。
        // MiuixSettleEasing 是 miuix-nav 官方过渡曲线的等价实现（theme/MiuixSettleEasing.kt）。
        AnimatedContent(
            targetState = route,
            modifier = Modifier.fillMaxSize(),
            transitionSpec = {
                val forward = targetState.ordinal > initialState.ordinal
                val duration = MiuixSettleEasing.DURATION_MS
                val dir = if (forward) 1 else -1
                val enter = slideInHorizontally(
                    animationSpec = tween(duration, easing = MiuixSettleEasing.Default),
                ) { full -> full / 6 * dir } + fadeIn(tween(duration / 2))
                val exit = slideOutHorizontally(
                    animationSpec = tween(duration, easing = MiuixSettleEasing.Default),
                ) { full -> -full / 10 * dir } + fadeOut(tween(duration / 2))
                enter togetherWith exit
            },
            label = "route",
        ) { current ->
            when (current) {
                Route.Home -> HomeScreen(
                    contentPadding = padded(innerPadding),
                    scrollBehavior = scrollBehavior,
                    refreshKey = refreshKey,
                    onOpenAppList = { route = Route.AppList },
                    onOpenLog = { route = Route.Log },
                    onOpenDiag = { route = Route.Diag },
                )

                Route.AppList -> AppListScreen(
                    contentPadding = padded(innerPadding),
                    scrollBehavior = scrollBehavior,
                    refreshKey = refreshKey,
                    onBack = { route = Route.Home },
                )

                Route.Log -> LogScreen(
                    contentPadding = padded(innerPadding),
                    scrollBehavior = scrollBehavior,
                    refreshKey = refreshKey,
                    onBack = { route = Route.Home },
                )

                Route.Diag -> DiagScreen(
                    contentPadding = padded(innerPadding),
                    scrollBehavior = scrollBehavior,
                    refreshKey = refreshKey,
                )
            }
        }
    }
}

/**
 * 列表页底部留白对齐 HyperCeiler 的 `app_home_settings_recyclerview_padding_bottom = 28dp`
 * 【实证：它的 res/values/dimens.xml】。Scaffold 给的 innerPadding 已经含安全区，
 * 这里只加视觉余量。
 *
 * 顶栏背景说明：miuix `TopAppBar` 默认取 `colorScheme.surface`，与 `Scaffold` 的
 * containerColor 相同，所以滚动时不会出现色差；不需要额外给 topBar 传 color。
 */
@Composable
private fun padded(base: PaddingValues): PaddingValues {
    val dir = LocalLayoutDirection.current
    return PaddingValues(
        start = base.calculateStartPadding(dir),
        end = base.calculateEndPadding(dir),
        top = base.calculateTopPadding(),
        bottom = base.calculateBottomPadding() + IslandDimens.listBottomPadding,
    )
}
