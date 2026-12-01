package com.auto.superisland

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Icon
import com.auto.superisland.xposed.IslandIcons
import com.auto.superisland.xposed.IslandPayload
import com.auto.superisland.xposed.MetroState

/**
 * 合成载荷自测：不依赖高德、不依赖真机地铁行程，直接发一条带岛参数的通知。
 *
 * ## 为什么需要它
 *
 * 「地铁上岛」这条链上有两个彼此独立的未知量：
 *
 * 1. **我们的岛载荷（`miui.focus.param` + `miui.focus.pics`）到底能不能被 SystemUI 渲染**；
 * 2. **高德进程里到底能不能取到乘客视角的地铁进度**。
 *
 * 0.5.0 把这两件事混在一次真机测试里，结果失败时无法判断是哪一环断的
 * （见 `docs/metro/NEXT-PROMPT.md` §9：「给出可复现的合成通知协议测试，
 * 与『真实地铁数据』验收分开」）。这个 Receiver 就是第 1 件事的独立验证入口。
 *
 * ## 用法
 *
 * ```powershell
 * # 默认：地铁2号线 · 下一站人民广场 · 还有 3 站 · 换乘 1号线
 * adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver
 *
 * # 自定义（都可不填）
 * adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver `
 *     -e line "地铁1号线" -e next "徐家汇" -e remain 4 -e total 9 -e transfer "9号线"
 *
 * # 撤掉
 * adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver -e action cancel
 * ```
 *
 * 发出的通知 `superisland.origin = selftest`，与地图进程发的 `map`、
 * 发布器发的 `live` 区分开，便于在 logcat 里对齐。
 */
class SelfTestReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.getStringExtra("action")
        if (action == "cancel") {
            Log.i("SELFTEST cancel")
            nm(context)?.cancel(NOTIF_ID)
            return
        }

        val state = MetroState(
            srcPkg = intent.getStringExtra("srcPkg") ?: context.packageName,
            lineName = intent.getStringExtra("line") ?: "地铁2号线",
            nextStation = intent.getStringExtra("next") ?: "人民广场",
            currentStation = intent.getStringExtra("current") ?: "南京东路",
            destination = intent.getStringExtra("dest") ?: "徐家汇",
            remainStops = intent.getStringExtra("remain")?.toIntOrNull() ?: 3,
            totalStops = intent.getStringExtra("total")?.toIntOrNull() ?: 9,
            stationIndex = intent.getStringExtra("index")?.toIntOrNull() ?: 6,
            transferLine = intent.getStringExtra("transfer") ?: "1号线",
            transferStation = intent.getStringExtra("transferStation") ?: "人民广场",
            isTerminal = intent.getBooleanExtra("terminal", false),
            source = "selftest",
        )

        val proto = intent.getStringExtra("proto")?.toIntOrNull()
            ?: IslandPayload.protocolVersion(context, null)

        ensureChannel(context)
        val n = build(context, state)
        val bytes = IslandPayload.inject(n, state, proto, ORIGIN, context, null)
        if (bytes <= 0) {
            Log.i("SELFTEST inject failed (bytes=$bytes)")
            return
        }
        nm(context)?.notify(NOTIF_ID, n)
        Log.i(
            "SELFTEST posted proto=$proto bytes=$bytes " +
                "line=${state.lineName} next=${state.nextStation} remain=${state.remainStops}",
        )
    }

    private fun build(context: Context, state: MetroState): Notification {
        val b = Notification.Builder(context, CHANNEL_ID)
            .setContentTitle(state.notifyTitle())
            .setContentText(state.notifyText())
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setShowWhen(false)
            .setCategory(Notification.CATEGORY_NAVIGATION)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
        val icon = IslandIcons.appIconBitmap(context, context.packageName)
        if (icon != null) b.setSmallIcon(Icon.createWithBitmap(icon))
        val n = b.build()
        n.extras?.let {
            it.putBoolean("superisland.selftest", true)
            it.putString("superisland.source", "selftest")
            it.putInt("superisland.remain", state.remainStops ?: -1)
        }
        return n
    }

    private fun ensureChannel(context: Context) {
        val nm = nm(context) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) != null) return
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_ID, "超级岛自测", NotificationManager.IMPORTANCE_LOW).apply {
                description = "合成载荷渲染自测"
                setShowBadge(false)
                enableVibration(false)
                setSound(null, null)
            },
        )
    }

    private fun nm(context: Context): NotificationManager? =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager

    companion object {
        private const val CHANNEL_ID = "superisland_selftest"
        private const val NOTIF_ID = 20012
        private const val ORIGIN = "selftest"
    }
}
