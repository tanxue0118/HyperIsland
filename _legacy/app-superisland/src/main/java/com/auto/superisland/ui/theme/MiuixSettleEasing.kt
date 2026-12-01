package com.auto.superisland.ui.theme

import androidx.compose.animation.core.Easing
import androidx.compose.runtime.Immutable
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * miuix 导航的官方程序化过渡缓动。
 *
 * 直接照搬 miuix-nav 的 `NavSettleEasing(response = 0.8f, damping = 0.95f)`（Apache-2.0）：
 * 把欠阻尼弹簧的解析解烘焙成 Easing，再用固定时长 tween 播放。
 * 这样既有弹簧的物理感（中段冲得快、尾巴拖得长），又不会像实时 spring 那样
 * 因为距离/阈值不同而导致时长漂移。
 *
 * 曲线性质：在 0..1 区间单调，不回弹，`transform(1f) ≈ 0.99933`，最后一帧由 tween 收尾。
 *
 * 与 app/ 里的同名文件完全一致，纯 androidx.compose.animation.core API，不依赖 miuix。
 */
@Immutable
class MiuixSettleEasing(
    response: Float = 0.8f,
    damping: Float = 0.95f,
) : Easing {
    private val r: Float
    private val w: Float
    private val c2: Float

    init {
        val omega = 2.0 * PI / response
        val k = omega * omega
        val c = damping * 4.0 * PI / response

        w = (sqrt(4.0 * k - c * c) / 2.0).toFloat()
        r = (-c / 2.0).toFloat()
        c2 = r / w
    }

    override fun transform(fraction: Float): Float {
        val t = fraction.toDouble()
        val decay = exp(r * t)
        return (decay * (-cos(w * t) + c2 * sin(w * t)) + 1.0).toFloat()
    }

    companion object {
        /** 官方默认：一次完整切换 500ms。 */
        const val DURATION_MS: Int = 500

        /** 共享实例，避免每次重组新建。 */
        val Default: MiuixSettleEasing = MiuixSettleEasing()
    }
}
