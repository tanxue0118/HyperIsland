package io.github.hyperisland.xposed.metro

import android.os.Bundle

/**
 * 地铁取数进程（地图）与渲染进程（SystemUI）之间的私有线协议。
 *
 * 为什么不用上游的 `IslandDispatcher` 广播：上游 receiver 会做 UID 信任校验
 * （`IslandDispatcherReceiver.isTrustedSender`），SDK≥34 上只认
 * `io.github.hyperisland` / `com.miui.securitycenter` / `com.lbe.security.miui`，
 * 或持有 `io.github.hyperisland.SEND_ISLAND` 权限的发送方。
 * 从地图进程发的广播会被直接丢弃，所以这里走**自己的** receiver。
 *
 * 具体推导见 `downstream-docs/metro-port.md` §2。
 */
object MetroContract {

    /** 地图进程 → SystemUI：上报一次行程状态。 */
    const val ACTION_STATE = "io.github.hyperisland.action.METRO_STATE"

    /** 地图进程 → SystemUI：结束行程，撤岛。 */
    const val ACTION_END = "io.github.hyperisland.action.METRO_END"

    /** 任意方 → SystemUI：用假数据跑一遍渲染管线（验证「管线通不通」）。 */
    const val ACTION_SELF_TEST = "io.github.hyperisland.action.METRO_SELF_TEST"

    const val TAG = "HyperIsland[Metro]"

    // ── MetroState 序列化键 ────────────────────────────────────────
    const val K_SRC_PKG = "srcPkg"
    const val K_LINE = "line"
    const val K_NEXT = "next"
    const val K_CURRENT = "current"
    const val K_DEST = "dest"
    const val K_REMAIN = "remain"
    const val K_TOTAL = "total"
    const val K_INDEX = "index"
    const val K_TRANSFER_LINE = "transferLine"
    const val K_TRANSFER_STATION = "transferStation"
    const val K_TERMINAL = "terminal"
    const val K_SOURCE = "source"

    /** 上游投递用的固定通知 id（地铁只占一个槽位，刷新不新增）。 */
    const val NOTIF_ID = 0x4D455452 // 'METR'

    /** 空值哨兵：`Bundle` 不能区分「没放」和「放了 null」，统一用这个。 */
    const val NONE_INT = Int.MIN_VALUE

    fun stateBundle(s: MetroState): Bundle = Bundle().apply {
        putString(K_SRC_PKG, s.srcPkg)
        putString(K_LINE, s.lineName)
        putString(K_NEXT, s.nextStation)
        putString(K_CURRENT, s.currentStation)
        putString(K_DEST, s.destination)
        putInt(K_REMAIN, s.remainStops ?: NONE_INT)
        putInt(K_TOTAL, s.totalStops ?: NONE_INT)
        putInt(K_INDEX, s.stationIndex ?: NONE_INT)
        putString(K_TRANSFER_LINE, s.transferLine)
        putString(K_TRANSFER_STATION, s.transferStation)
        putBoolean(K_TERMINAL, s.isTerminal)
        putString(K_SOURCE, s.source)
    }

    fun stateFrom(b: Bundle): MetroState = MetroState(
        srcPkg = b.getString(K_SRC_PKG).orEmpty(),
        lineName = b.getString(K_LINE).orEmpty(),
        nextStation = b.getString(K_NEXT),
        currentStation = b.getString(K_CURRENT),
        destination = b.getString(K_DEST),
        remainStops = b.getInt(K_REMAIN, NONE_INT).takeIf { it != NONE_INT },
        totalStops = b.getInt(K_TOTAL, NONE_INT).takeIf { it != NONE_INT },
        stationIndex = b.getInt(K_INDEX, NONE_INT).takeIf { it != NONE_INT },
        transferLine = b.getString(K_TRANSFER_LINE),
        transferStation = b.getString(K_TRANSFER_STATION),
        isTerminal = b.getBoolean(K_TERMINAL, false),
        source = b.getString(K_SOURCE).orEmpty(),
    )
}
