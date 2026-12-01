package io.github.hyperisland.xposed.metro

/**
 * 地铁行程状态（乘客视角）—— 岛渲染的唯一输入。
 *
 * 从旧工程 `com.auto.superisland` 原样搬来，语义已在真机/反编译两侧核实过：
 *
 * - **所有数字字段可空**。未知就是 `null`，渲染层省略，绝不填 0
 *   （0 在岛上是「到站」语义，会造假到站）。
 * - `remainStops` 是**乘客还剩几站下车**，不是车辆还剩几站。
 *   高德的 `Trip.station_left` 是车辆语义（「一辆在途车距离某站还隔着几站」，UI 显示还 +1），
 *   不能直接用，详见 `downstream-docs/metro-port.md` §7。
 *
 * 数据来源：[source] 只用于日志与诊断 —— `amap` / `baidu` / `text` / `selftest`。
 */
data class MetroState(
    /** 源进程包名，如 com.autonavi.minimap */
    val srcPkg: String,
    /** 当前线路名，如「地铁2号线」 */
    val lineName: String,
    /** 下一站 */
    val nextStation: String? = null,
    /** 当前所在站（列车停靠/通过） */
    val currentStation: String? = null,
    /** 本段终点（下车或换乘方向） */
    val destination: String? = null,
    /** 还有几站（到本段终点） */
    val remainStops: Int? = null,
    /** 本段总站数 */
    val totalStops: Int? = null,
    /** 当前站序（1 基） */
    val stationIndex: Int? = null,
    /** 要换乘的线路 */
    val transferLine: String? = null,
    /** 在哪一站换乘 */
    val transferStation: String? = null,
    /** 行程已结束 / 已到终点 */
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
     * 状态签名：只有签名变化才重投，避免 SystemUI 反复播动画。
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

    /** 大岛右区主文案：「还有 3 站」/「即将到站」/「已到站」。null = 不知道，不写。 */
    fun remainText(): String? = when {
        isTerminal -> "已到站"
        remainStops == null -> null
        remainStops <= 0 -> "即将到站"
        isTransferring -> "还有 $remainStops 站换乘"
        !transferLine.isNullOrBlank() -> "还有 $remainStops 站换乘"
        else -> "还有 $remainStops 站"
    }

    /** 大岛左区标题：线路名。 */
    fun leftText(): String = lineName.ifBlank { "地铁" }

    /** 通知正文 / 焦点通知内容：「下一站 人民广场 · 开往 徐家汇」。 */
    fun notifyText(): String {
        val parts = ArrayList<String>(3)
        if (!nextStation.isNullOrBlank()) parts.add("下一站 $nextStation")
        else if (!currentStation.isNullOrBlank()) parts.add("当前站 $currentStation")
        if (!destination.isNullOrBlank()) parts.add("开往 $destination")
        if (!transferLine.isNullOrBlank()) parts.add("换乘 $transferLine")
        return if (parts.isEmpty()) lineName else parts.joinToString(" · ")
    }

    /** 通知标题。 */
    fun notifyTitle(): String = when {
        isTerminal && !destination.isNullOrBlank() -> "已到达 $destination"
        !nextStation.isNullOrBlank() -> "下一站 $nextStation"
        !currentStation.isNullOrBlank() -> "当前站 $currentStation"
        else -> lineName.ifBlank { "地铁导航" }
    }

    /** 小岛短文案（最多几个字）。 */
    fun shortText(): String = when {
        isTerminal -> "到站"
        remainStops != null -> "$remainStops 站"
        !nextStation.isNullOrBlank() -> nextStation
        else -> lineName
    }

    /**
     * 0-100 百分比；-1 = 未知（不画进度条）。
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

    companion object {
        /** 自测/演示用的一条假数据。 */
        fun selfTest(): MetroState = MetroState(
            srcPkg = "com.autonavi.minimap",
            lineName = "地铁2号线",
            nextStation = "人民广场",
            currentStation = "南京东路",
            destination = "徐家汇",
            remainStops = 3,
            totalStops = 9,
            stationIndex = 6,
            transferLine = "1号线",
            transferStation = "人民广场",
            source = "selftest",
        )
    }
}
