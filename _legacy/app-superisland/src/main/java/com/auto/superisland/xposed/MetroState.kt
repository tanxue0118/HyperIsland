package com.auto.superisland.xposed

/**
 * 地铁行程的统一状态对象 —— 岛载荷的唯一输入。
 *
 * ## 为什么要有这一层
 *
 * 0.5.0 之前 `IslandPayload.MetroInfo` 直接把「高德字段」拼成载荷，导致三件语义混乱：
 * 1. 未知值被 `coerceAtLeast(0)` 变成「0 站」；
 * 2. `totalStops` 拿路线段站数冒充实时剩余站数；
 * 3. 换乘线路在拿不到时被猜成下一段的名字。
 *
 * 这里改成「先归一化成乘客视角的状态，再渲染」，每个字段都**允许为 null = 未知**，
 * 渲染层（[IslandPayload]）对 null 一律省略，绝不填 0。
 *
 * ## 字段语义（全部乘客视角）
 *
 * | 字段 | 含义 | 未知时 |
 * |---|---|---|
 * | [lineName] | 当前乘坐线路名，如「地铁2号线」 | 空串（渲染用「地铁」兜底） |
 * | [nextStation] | 下一站名 | null |
 * | [currentStation] | 当前所在站（列车停靠/通过） | null |
 * | [destination] | 本段终点（下车/换乘方向的终点） | null |
 * | [remainStops] | 还有几站（到终点） | null |
 * | [totalStops] | 本段总站数 | null |
 * | [stationIndex] | 当前站序（1 基） | null |
 * | [transferLine] | 要换乘的线路 | null |
 * | [transferStation] | 在哪一站换乘 | null |
 * | [isTerminal] | 行程已结束/已到终点 | false |
 *
 * ## 数据来源标记
 *
 * [source] 只用于日志和诊断：`amap` / `baidu` / `text`（通知文本兜底）。
 */
data class MetroState(
    /** 源进程包名，如 com.autonavi.minimap */
    val srcPkg: String,
    val lineName: String,
    val nextStation: String? = null,
    val currentStation: String? = null,
    val destination: String? = null,
    val remainStops: Int? = null,
    val totalStops: Int? = null,
    val stationIndex: Int? = null,
    val transferLine: String? = null,
    val transferStation: String? = null,
    val isTerminal: Boolean = false,
    val source: String = "amap",
) {

    /** 有没有最起码可显示的内容 —— 没有就别上岛。 */
    val hasCore: Boolean
        get() = lineName.isNotBlank() || !nextStation.isNullOrBlank() || !currentStation.isNullOrBlank()

    /** 正在换乘段：下一站就是换乘站。 */
    val isTransferring: Boolean
        get() = !isTerminal &&
            !transferLine.isNullOrBlank() &&
            !transferStation.isNullOrBlank() &&
            nextStation != null &&
            nextStation == transferStation

    /**
     * 状态签名：只有签名变化才重发通知，避免 SystemUI 反复播动画。
     *
     * 【实证】参考实现 `p016g1\AbstractC0135i.java:145-151` 也是先比签名再决定要不要重建载荷。
     */
    fun signature(): String = buildString {
        append(srcPkg).append('|')
        append(lineName).append('|')
        append(nextStation ?: "").append('|')
        append(currentStation ?: "").append('|')
        append(destination ?: "").append('|')
        append(remainStops ?: -1).append('|')
        append(totalStops ?: -1).append('|')
        append(stationIndex ?: -1).append('|')
        append(transferLine ?: "").append('|')
        append(transferStation ?: "").append('|')
        append(isTerminal).append('|')
        append(source)
    }

    // ── 文案 ─────────────────────────────────────────────────────────

    /** 最新一条通知的标题（Android 通知栏 / 小岛回落文案）。 */
    fun notifyTitle(): String = when {
        isTerminal && !destination.isNullOrBlank() -> "已到达 $destination"
        !nextStation.isNullOrBlank() -> "下一站 $nextStation"
        !currentStation.isNullOrBlank() -> "当前站 $currentStation"
        else -> lineName
    }

    /** 通知正文：「开往 X · 3/9 站 · 换乘 L」。 */
    fun notifyText(): String {
        val parts = ArrayList<String>(3)
        if (!destination.isNullOrBlank()) parts.add("开往 $destination")
        val r = remainStops
        val t = totalStops
        if (r != null && t != null && t > 0) {
            val done = (t - r).coerceIn(0, t)
            parts.add("$done/$t 站")
        } else if (r != null) {
            parts.add("剩余 $r 站")
        }
        if (!transferLine.isNullOrBlank()) parts.add("换乘 $transferLine")
        return if (parts.isEmpty()) lineName else parts.joinToString(" · ")
    }

    /** 大岛右区 / 「还有几站」主文案。null = 不知道，不写。 */
    fun remainText(): String? = when {
        isTerminal -> "已到站"
        remainStops == null -> null
        remainStops <= 0 -> "即将到站"
        !transferLine.isNullOrBlank() -> "还有 $remainStops 站换乘"
        else -> "还有 $remainStops 站"
    }

    /** 小岛短文案（最多几个字）。 */
    fun shortText(): String = when {
        isTerminal -> "到站"
        remainStops != null -> "$remainStops 站"
        !nextStation.isNullOrBlank() -> nextStation
        else -> lineName
    }

    /** ticker / AOD 一行字。 */
    fun tickerText(): String = when {
        isTerminal && !destination.isNullOrBlank() -> "已到达 $destination"
        !nextStation.isNullOrBlank() && remainStops != null -> "下一站 $nextStation · 还有 $remainStops 站"
        !nextStation.isNullOrBlank() -> "下一站 $nextStation"
        !currentStation.isNullOrBlank() -> "当前站 $currentStation"
        else -> lineName
    }

    /**
     * 0-100 百分比；-1 = 未知（不画进度条）。
     *
     * 【实证】`FocusTemplate.java:888-891` 里 `progressBar.setMax(100)`，
     * 所以 `progress` 是百分比而不是站数。
     */
    fun progressPercent(): Int {
        if (isTerminal) return 100
        val idx = stationIndex
        val total = totalStops
        if (idx != null && total != null && total > 1) {
            return (((idx - 1) * 100) / (total - 1)).coerceIn(0, 100)
        }
        val r = remainStops
        if (r != null && total != null && total > 0) {
            return (((total - r) * 100) / total).coerceIn(0, 100)
        }
        return -1
    }
}
