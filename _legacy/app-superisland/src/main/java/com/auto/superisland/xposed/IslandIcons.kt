package com.auto.superisland.xposed

import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.os.Bundle

/**
 * `miui.focus.pics` 图标包。
 *
 * ## 为什么必须自己造图
 *
 * 【实证 · 反编译 `MIUISystemUIPlugin.apk`】`TemplateFactoryV3.getIcon(pic, sbn, pics)`
 * 只是拿 `pic` 这个字符串去 `pics` Bundle 里查同名的 Parcelable，
 * **查不到就是空，不会回落到 App 图标**。所以载荷里出现的每个 `pic` 名，
 * 都必须在这里塞一个同名的 [Icon]，否则岛上会留一块空白。
 *
 * ## 为什么是 Icon 而不是 Bitmap
 *
 * 【实证 · 参考实现】`p016g1\AbstractC0127a.java:1225-1389`：
 * - `pic_icon_main/light/dark/app/ticker/im_badge/open/stop` 直接放 `notification.getSmallIcon()`（Icon）
 * - `pic_line_badge*` 等放 `Icon.createWithBitmap(bitmap)`
 * `Bundle.putParcelable(key, Icon)` 才是 SystemUI 侧认的类型。
 *
 * ## 我们提供的图
 *
 * - 线路徽章：按线路号取色，画「2」这样的数字圆牌（[badge]）
 * - App 图标：地图 App 自己的 launcher 图标（[appIcon]）
 * - 兜底透明 1×1：`pic_none` / `pic_weak_signal`（参考实现 `:1363` / `:1370-1372` 同款做法）
 */
object IslandIcons {

    const val PIC_ICON_MAIN = "miui.focus.pic_icon_main"
    const val PIC_ICON_LIGHT = "miui.focus.pic_icon_light"
    const val PIC_ICON_DARK = "miui.focus.pic_icon_dark"
    const val PIC_APP = "miui.focus.pic_app"
    const val PIC_TICKER = "miui.focus.pic_ticker"
    const val PIC_AOD = "miui.focus.pic_aod"
    const val PIC_METRO = "miui.focus.pic_metro"
    const val PIC_SUBWAY = "miui.focus.pic_subway"
    const val PIC_BUS = "miui.focus.pic_bus"
    const val PIC_LINE_BADGE = "miui.focus.pic_line_badge"
    const val PIC_LINE_BADGE_NEXT = "miui.focus.pic_line_badge_next"
    const val PIC_LINE_BADGE_CIRCLE = "miui.focus.pic_line_badge_circle"
    const val PIC_WEAK_SIGNAL = "miui.focus.pic_weak_signal"
    const val PIC_NONE = "miui.focus.pic_none"
    const val PIC_FORWARD = "miui.focus.pic_forward"
    const val PIC_MIDDLE = "miui.focus.pic_middle"
    const val PIC_MIDDLE_OFF = "miui.focus.pic_middle_off"
    const val PIC_END = "miui.focus.pic_end"
    const val PIC_END_OFF = "miui.focus.pic_end_off"

    /** 常规线路色板 —— 只用于画徽章底色，不假装是官方线路色。 */
    private val PALETTE = intArrayOf(
        0xFFE2231A.toInt(), // 红
        0xFF009B4C.toInt(), // 绿
        0xFFF7B500.toInt(), // 黄
        0xFF0066B3.toInt(), // 蓝
        0xFF8E44AD.toInt(), // 紫
        0xFF00A0A0.toInt(), // 青
        0xFFE4007F.toInt(), // 洋红
        0xFF8D6E63.toInt(), // 棕
    )

    /**
     * 组装整个 pics Bundle。
     *
     * @param smallIcon 源通知的 smallIcon（Icon）。为 null 时用 App 图标代替。
     */
    fun build(ctx: Context?, state: MetroState, smallIcon: Icon?): Bundle {
        val out = Bundle()
        val badge = badgeBitmap(state.lineName, state.transferLine)
        val app = ctx?.let { appIconBitmap(it, state.srcPkg) }
        val appIcon = app?.let { Icon.createWithBitmap(it) }
        val mainIcon = smallIcon ?: appIcon ?: transparentIcon()
        val badgeIcon = badge?.let { Icon.createWithBitmap(it) } ?: mainIcon
        val transport = transportBitmap()?.let { Icon.createWithBitmap(it) } ?: mainIcon

        // 这几个参考实现都是「= 通知的 smallIcon」
        out.putParcelable(PIC_ICON_MAIN, mainIcon)
        out.putParcelable(PIC_ICON_LIGHT, mainIcon)
        out.putParcelable(PIC_ICON_DARK, mainIcon)
        out.putParcelable(PIC_APP, appIcon ?: mainIcon)
        out.putParcelable(PIC_TICKER, badgeIcon)
        out.putParcelable(PIC_AOD, badgeIcon)
        out.putParcelable(PIC_METRO, transport)
        out.putParcelable(PIC_SUBWAY, transport)
        out.putParcelable(PIC_BUS, mainIcon)
        out.putParcelable(PIC_LINE_BADGE, badgeIcon)
        out.putParcelable(PIC_LINE_BADGE_NEXT, badgeIcon)
        out.putParcelable(PIC_LINE_BADGE_CIRCLE, badgeIcon)
        out.putParcelable(PIC_WEAK_SIGNAL, mainIcon)
        out.putParcelable(PIC_NONE, transparentIcon())
        // 进度条节点图：没画就不引用，这里一并给上，避免模板分支取不到
        out.putParcelable(PIC_FORWARD, badgeIcon)
        out.putParcelable(PIC_MIDDLE, badgeIcon)
        out.putParcelable(PIC_MIDDLE_OFF, mainIcon)
        out.putParcelable(PIC_END, badgeIcon)
        out.putParcelable(PIC_END_OFF, mainIcon)
        return out
    }

    // ── 位图生成 ─────────────────────────────────────────────────────

    /** 线路徽章：圆形色底 + 线路号数字/字母。解析不到线路号就画线路名首字。 */
    private fun badgeBitmap(lineName: String, transferLine: String?): Bitmap? = try {
        val size = 144
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        paint.color = lineColor(lineName)
        canvas.drawCircle(size / 2f, size / 2f, size / 2f - 2f, paint)

        val label = badgeLabel(lineName)
        if (label.isNotEmpty()) {
            val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                textSize = if (label.length > 2) size * 0.38f else size * 0.52f
                textAlign = Paint.Align.CENTER
            }
            val bounds = Rect()
            text.getTextBounds(label, 0, label.length, bounds)
            canvas.drawText(label, size / 2f, size / 2f + bounds.height() / 2f, text)
        }
        // 有换乘线路时在右下角点一个小圆，提示「下一段是另一条线」
        if (!transferLine.isNullOrBlank()) {
            val dot = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = lineColor(transferLine)
                style = Paint.Style.FILL
            }
            canvas.drawCircle(size * 0.80f, size * 0.80f, size * 0.20f, dot)
        }
        bmp
    } catch (t: Throwable) {
        null
    }

    /** 一个极简「地铁车头」剪影，只作 pic_metro 的占位。 */
    private fun transportBitmap(): Bitmap? = try {
        val size = 144
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val body = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFF3482FF.toInt()
            style = Paint.Style.FILL
        }
        val r = RectF(size * 0.16f, size * 0.20f, size * 0.84f, size * 0.76f)
        canvas.drawRoundRect(r, size * 0.14f, size * 0.14f, body)
        val glass = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
        canvas.drawRoundRect(
            RectF(size * 0.26f, size * 0.30f, size * 0.74f, size * 0.52f),
            size * 0.06f, size * 0.06f, glass,
        )
        val wheel = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF202020.toInt() }
        canvas.drawCircle(size * 0.32f, size * 0.80f, size * 0.08f, wheel)
        canvas.drawCircle(size * 0.68f, size * 0.80f, size * 0.08f, wheel)
        bmp
    } catch (t: Throwable) {
        null
    }

    private fun transparentIcon(): Icon {
        val bmp = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
        return Icon.createWithBitmap(bmp)
    }

    /** 地图 App 的 launcher 图标位图。 */
    fun appIconBitmap(ctx: Context, pkg: String): Bitmap? = try {
        drawableToBitmap(ctx.packageManager.getApplicationIcon(pkg))
    } catch (t: Throwable) {
        try {
            drawableToBitmap(ctx.packageManager.getDefaultActivityIcon())
        } catch (t2: Throwable) {
            null
        }
    }

    private fun drawableToBitmap(d: Drawable?): Bitmap? {
        if (d == null) return null
        if (d is BitmapDrawable) {
            val b = d.bitmap
            if (b != null && b.width > 0 && b.height > 0) return b
        }
        val w = d.intrinsicWidth.takeIf { it > 0 } ?: 144
        val h = d.intrinsicHeight.takeIf { it > 0 } ?: 144
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        d.setBounds(0, 0, w, h)
        d.draw(canvas)
        return bmp
    }

    /** 「地铁2号线」→「2」，「10号线」→「10」，「机场线」→「机场」。 */
    private fun badgeLabel(lineName: String): String {
        val digits = Regex("(\\d{1,2})").find(lineName)?.groupValues?.getOrNull(1)
        if (!digits.isNullOrEmpty()) return digits
        val cleaned = lineName
            .replace("地铁", "")
            .replace("号线", "")
            .replace("线", "")
            .trim()
        return cleaned.take(2)
    }

    /** 线路色：能解析出线路号就按号取色（保证同一条线颜色稳定），否则按名字哈希。 */
    private fun lineColor(lineName: String): Int {
        val n = Regex("(\\d{1,2})").find(lineName)?.groupValues?.getOrNull(1)?.toIntOrNull()
        val key = n ?: lineName.hashCode()
        val idx = ((key % PALETTE.size) + PALETTE.size) % PALETTE.size
        return PALETTE[idx]
    }

    /** 仅供诊断：确认某个包名能取到图标。 */
    fun canLoadIcon(ctx: Context, pkg: String): Boolean = try {
        ctx.packageManager.getApplicationIcon(pkg)
        true
    } catch (t: PackageManager.NameNotFoundException) {
        false
    } catch (t: Throwable) {
        false
    }
}
