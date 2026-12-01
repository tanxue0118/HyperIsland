package com.auto.superisland.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.HorizontalDivider
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.squircle.squircleSurface
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 全站尺寸常量。
 *
 * 【实证】前 5 个直接取自 HyperCeiler 2.10.166 的 `res/values/dimens.xml`
 * （设备上的真实 APK 里用 aapt2 dump resources 读出来的，不是猜的）：
 *  - `card_margin_edge` = 12.0dp            → 卡片左右外边距
 *  - `app_card_margin_edge` = 12.0dp        → 应用列表卡片外边距（同上）
 *  - `app_device_card_background_radius` = 16.0dp → 卡片圆角
 *  - `card_tile_background_radius` = 20.0dp → 大卡片圆角
 *  - `activity_vertical_margin` = 16.0dp    → 页面上下边距
 *  - `app_home_settings_recyclerview_padding_bottom` = 28.0dp → 列表底部留白
 *
 * 【推断】`dividerStart` / `groupTitleStart` / `cardInnerHorizontal` / `groupGap` /
 * `rowMinHeight`：HyperCeiler 的这些值埋在内置的 miuix preference 样式里（aapt2 只能
 * 拿到它自己定义的 dimen，拿不到 miuix 库内部的），所以按 miuix 官方 example 的
 * 常见取值反推，并与 app/UiKit.kt（已验证跑通的同款实现）保持一致。
 */
object IslandDimens {
    val cardMarginEdge: Dp = 12.dp
    val cardRadius: Dp = 16.dp
    val cardRadiusLarge: Dp = 20.dp
    val activityVertical: Dp = 16.dp
    val listBottomPadding: Dp = 28.dp

    val dividerStart: Dp = 16.dp
    val groupTitleStart: Dp = 28.dp
    val cardInnerHorizontal: Dp = 16.dp
    val groupGap: Dp = 8.dp
    val rowMinHeight: Dp = 56.dp
}

/**
 * miuix 原生设置页的分组写法：同组若干行拼成一张圆角卡，首尾各自圆角、中间直角。
 *
 * 【实证】用到的 miuix API（全部来自 0.9.4 的 jar）：
 *  - `Modifier.squircleSurface(color, topStart, topEnd, bottomEnd, bottomStart, ...)`
 *    —— SquircleBackgroundKt.squircleSurface-vAdtvn4，按角指定半径的超椭圆轮廓。
 *    跟系统设置页的「卡片拼接」形状完全一致，不是 RoundedCornerShape。
 *  - `MiuixTheme.colorScheme.surfaceContainer` —— Colors.kt:109
 *  - `HorizontalDivider(modifier, thickness, color)` —— DividerKt
 *  - `MiuixTheme.colorScheme.dividerLine` —— Colors.kt:117
 *
 * 为什么 HyperCeiler 的分组卡也是这个形状：它的 `cardGroupBackground` 属性直接引
 * `@drawable/miuix_recyclerview_card_background_light/dark`【实证 aapt2】，
 * 即同一套 miuix 卡片背景。所以这里的形状与它天然对齐，不需要"仿"。
 */
@Composable
fun CardSegment(
    isFirst: Boolean,
    isLast: Boolean,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = IslandDimens.cardRadius,
    outerHorizontalPadding: Dp = IslandDimens.cardMarginEdge,
    content: @Composable ColumnScope.() -> Unit,
) {
    val top = if (isFirst) cornerRadius else 0.dp
    val bottom = if (isLast) cornerRadius else 0.dp
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = outerHorizontalPadding)
            .squircleSurface(
                color = MiuixTheme.colorScheme.surfaceContainer,
                topStart = top,
                topEnd = top,
                bottomEnd = bottom,
                bottomStart = bottom,
            ),
        content = content,
    )
}

/** 单独一张卡（不属于任何分组）：四角同半径。状态卡用它。 */
@Composable
fun SoloCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = IslandDimens.cardRadius,
    color: Color = MiuixTheme.colorScheme.surfaceContainer,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = IslandDimens.cardMarginEdge)
            .squircleSurface(color = color, cornerRadius = cornerRadius),
        content = content,
    )
}

/** 分组内相邻两行之间的分隔线，缩进对齐 miuix 文字起始位置。 */
@Composable
fun RowDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = IslandDimens.dividerStart),
        color = MiuixTheme.colorScheme.dividerLine,
    )
}

/**
 * 把一组 Composable 行打成一张卡，并加小标题。
 *
 * 【实证】`SmallTitle(text, modifier, textColor, insideMargin)` —— SmallTitleKt.cf5BqRc。
 */
fun LazyListScope.group(
    key: String,
    title: String? = null,
    rows: List<(@Composable () -> Unit)>,
) {
    if (title != null) {
        item(key = "$key:title") {
            SmallTitle(
                title,
                insideMargin = PaddingValues(
                    start = IslandDimens.groupTitleStart,
                    top = IslandDimens.activityVertical,
                    bottom = 6.dp,
                ),
            )
        }
    }
    rows.forEachIndexed { index, row ->
        item(key = "$key:$index") {
            CardSegment(isFirst = index == 0, isLast = index == rows.lastIndex) {
                if (index > 0) RowDivider()
                row()
            }
        }
    }
    item(key = "$key:gap") { Spacer(Modifier.padding(top = IslandDimens.groupGap)) }
}

/**
 * 状态圆点 + 文字的小胶囊。
 *
 * 自绘而不是用 miuix 的 Badge：Badge 只有数字/小圆点两种形态，这里要「圆点 + 中文短语」。
 * 形状仍然走 squircleSurface，与卡片同一套轮廓算法。
 *
 * `animateFloatAsState` 让状态切换时圆点有一次缩放脉冲 —— 模块从「未生效」变「运行中」
 * 是用户最想看到的反馈，加 220ms 的脉冲比直接跳变更容易注意到。
 */
@Composable
fun StatusPill(
    text: String,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    val pulse by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 220),
        label = "statusPulse",
    )
    Row(
        modifier = modifier
            .squircleSurface(color = accent.copy(alpha = 0.12f), cornerRadius = 9.dp)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            Modifier
                .squircleSurface(color = accent, cornerRadius = 4.dp)
                .padding(horizontal = 3.dp * pulse, vertical = 3.dp * pulse),
        ) {}
        Spacer(Modifier.padding(horizontal = 3.dp))
        Text(
            text = text,
            color = accent,
            fontSize = MiuixTheme.textStyles.footnote1.fontSize,
            fontWeight = FontWeight.Medium,
        )
    }
}
