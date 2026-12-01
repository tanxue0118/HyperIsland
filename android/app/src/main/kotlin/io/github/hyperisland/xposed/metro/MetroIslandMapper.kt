package io.github.hyperisland.xposed.metro

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Typeface
import android.graphics.drawable.Icon
import io.github.hyperisland.xposed.islanddispatch.definition.IslandRequest

/**
 * [MetroState] → 上游 [IslandRequest]。
 *
 * ## 为什么先映射成 IslandRequest
 *
 * 上游的 `IslandDispatcher.post()` 已经处理好了：场景规则、静音渠道、图标兜底、
 * 岛参数注入、通知构建。v1 走它最省事，也最不容易踩 SystemUI 的坑。
 *
 * ## v1 的能力上限（诚实说明）
 *
 * `IslandRequest` 只暴露两个文字位：`title`（大岛左）和 `content`（大岛右）。
 * 所以 v1 的表达是：
 * ```
 * 大岛左：地铁2号线
 * 大岛右：还有 3 站
 * 通知正文：下一站 人民广场 · 开往 徐家汇 · 换乘 1号线
 * 小岛：线路徽章图
 * ```
 *
 * v2 会改为在 SystemUI 侧直接构造 `HyperIslandNotification`，就能用上
 * 大岛左右分区、小岛环形进度、岛内按钮、倒计时等全部能力。
 */
object MetroIslandMapper {

    /** 线路色板：只按线路号取色，不假装是官方线路色。 */
    private val PALETTE = intArrayOf(
        0xFFE2231A.toInt(), // 红
        0xFF009B4C.toInt(), // 绿
        0xFFB8860B.toInt(), // 黄
        0xFF0066B3.toInt(), // 蓝
        0xFF8E44AD.toInt(), // 紫
        0xFF00A0A0.toInt(), // 青
        0xFFE4007F.toInt(), // 洋红
        0xFF8D6E63.toInt(), // 棕
    )

    fun toRequest(context: Context, state: MetroState): IslandRequest {
        val icon = badgeIcon(state)
        return IslandRequest(
            title = state.leftText(),
            content = state.remainText() ?: state.notifyText(),
            icon = icon,
            focusIcon = icon,
            notifId = MetroContract.NOTIF_ID,
            // 地铁是长驻行程：超时给足，避免岛自己消失
            timeoutSecs = if (state.isTerminal) 8 else 3600,
            // 不主动弹，只在换乘/到站这种该提醒的时刻弹
            firstFloat = state.isTransferring || state.isTerminal,
            enableFloat = state.isTransferring || state.isTerminal,
            showNotification = true,
            highlightColor = lineColorHex(state.lineName),
            showRightHighlightColor = state.remainStops != null,
            showRightNarrowFont = true,
            showLeftNarrowFont = false,
            sourcePackage = state.srcPkg,
            isOngoing = !state.isTerminal,
            showIslandIcon = true,
            islandEnabled = true,
            // 地铁不走「按应用静音」那套场景规则，否则用户静音了高德就不上岛了
            bypassSceneBehavior = true,
        )
    }

    /** 线路名里能解析出的线路号（「地铁2号线」→ 2），用于取色。 */
    private fun lineNumber(lineName: String): Int? =
        Regex("(\\d{1,2})").find(lineName)?.groupValues?.getOrNull(1)?.toIntOrNull()

    private fun lineColor(lineName: String): Int {
        val key = lineNumber(lineName) ?: lineName.hashCode()
        val idx = ((key % PALETTE.size) + PALETTE.size) % PALETTE.size
        return PALETTE[idx]
    }

    private fun lineColorHex(lineName: String): String = "#%06X".format(lineColor(lineName) and 0xFFFFFF)

    /** 徽章文案：「地铁2号线」→「2」，「机场线」→「机场」。 */
    private fun badgeLabel(lineName: String): String {
        val digits = Regex("(\\d{1,2})").find(lineName)?.groupValues?.getOrNull(1)
        if (!digits.isNullOrEmpty()) return digits
        return lineName.replace("地铁", "").replace("号线", "").replace("线", "").trim().take(2)
    }

    /**
     * 画线路徽章：圆形色底 + 线路号。
     *
     * 不依赖任何资源文件，所以不怕被 R8 收缩掉；没有徽章时上游会自动回落到 App 图标。
     */
    fun badgeIcon(state: MetroState): Icon? = try {
        val size = 144
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val bg = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = lineColor(state.lineName) }
        canvas.drawCircle(size / 2f, size / 2f, size / 2f - 2f, bg)

        val label = badgeLabel(state.lineName)
        if (label.isNotEmpty()) {
            val tp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                textSize = if (label.length > 2) size * 0.38f else size * 0.52f
                textAlign = Paint.Align.CENTER
            }
            val bounds = Rect()
            tp.getTextBounds(label, 0, label.length, bounds)
            canvas.drawText(label, size / 2f, size / 2f + bounds.height() / 2f, tp)
        }
        Icon.createWithBitmap(bmp)
    } catch (t: Throwable) {
        null
    }
}
