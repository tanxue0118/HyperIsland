package com.auto.superisland.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

/**
 * 品牌主色取自澎湃「超级岛」那几个字的主色调，和系统设置页放一起不突兀。
 * 【实证】Color 只是普通 Compose Color，不需要 miuix 特有 API。
 */
private val KeyBlue = Color(0xFF3482FF)

/**
 * 全局主题：MiuixTheme + ThemeController。
 *
 * 【实证】`ThemeController(colorSchemeMode = ColorSchemeMode.System, keyColor = ...)`
 * 是 miuix 0.9.4 的签名（ThemeController.kt:217）。`ColorSchemeMode.System` 即
 * 「浅色/深色跟随系统」，不需要自己判断 `isSystemInDarkTheme()`。
 *
 * 为什么这样就和 HyperCeiler 的配色对上了：HyperCeiler 的 values/colors.xml 里
 * `color_on_surface = @color/miuix_default_color_on_surface_light`（`values-night` 里换成
 * `_dark`），全工程共 179 处 `miuix_default_color_*` 引用【实证 aapt2 dump resources】。
 * 也就是说它的浅/深两套配色就是 miuix 的两套 token。我们用 `MiuixTheme.colorScheme`
 * 拿到的正是同一套 token，深色模式不需要手写第二份色值。
 *
 * 注意：这里**不要**再套一层 MaterialTheme —— miuix 自带完整的 colorScheme 与
 * textStyles，混 Material 会让 Card/Switch 的取色走到两套系统上。
 */
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val controller = remember {
        ThemeController(
            colorSchemeMode = ColorSchemeMode.System,
            keyColor = KeyBlue,
        )
    }
    MiuixTheme(controller = controller, content = content)
}
