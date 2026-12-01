package com.auto.superisland.xposed

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.SystemClock

/**
 * 自建常驻通知发布器 —— 解决「地图不发通知时岛就不更新」。
 *
 * ## 为什么必须自己发
 *
 * 0.5.0 的全部注入都挂在 `NotificationManager#notify` / `Service#startForeground` 上，
 * 也就是**等地图 App 自己发通知**。但高德地铁导航期间并不保证持续 notify：
 * 实测没有取数→注入→渲染的成功证据（见 `docs/metro/NEXT-PROMPT.md` §5）。
 *
 * 参考实现「地铁岛」的做法【实证】：
 * - `p016g1\AbstractC0135i.java:236-376` 自己 build 一条通知、注入 `miui.focus.param`、
 *   用**固定 id 20011** 发出去；
 * - `:464-473` 每 **155000ms** 重发一次；
 * - `com.subwayisland\systemui\IslandKeepAlive.java:150-259` 另有 **4000ms** 巡检、
 *   **9000ms** 无更新就原样重发（`notifyAsPackage`）、硬上限 **7200000ms**。
 *
 * 我们照搬这个骨架，但**在地图进程内发**（地图进程就是源数据所在进程，最短路径，
 * 不需要跨进程广播，也不需要给模块 App 加 Service）。
 *
 * ## 为什么要有「自己发的通知不要被自己的 hook 再处理」的守卫
 *
 * 我们的注入 hook 装在 `NotificationManager#notify` 上。自己调 `notify()` 会再次进 hook，
 * 造成递归/重复注入。[posting] 标志就是这件事的闸门。
 *
 * ## 生命周期
 *
 * ```
 * attach()            地图进程装上数据 hook 后调用一次，起 2s 心跳
 *   ↓ 每次心跳
 * snapshot()          读一次当前行程状态（由 MetroHook 提供）
 *   ↓
 *   状态签名变了？  → 重建载荷 + notify（重建动画只播一次）
 *   9s 没发过？    → 原样重发同一条（防系统撤岛）
 *   state == null  → 连续 N 次拿不到 → cancel，等下次行程
 *   isTerminal     → 发最后一帧，然后 cancel
 * ```
 */
object LiveIslandPublisher {

    private const val TAG = "SuperIsland"

    /** 通知渠道 id。参考实现用 `subway_island_live`，我们用模块自己的名字避免撞。 */
    private const val CHANNEL_ID = "superisland_metro"

    /** 固定通知 id，便于「同一趟行程只更新不新增」。 */
    private const val NOTIF_ID = 20011

    /** 心跳间隔。参考实现 4000ms；地铁一站至少几十秒，2s 足够及时又省电。 */
    private const val TICK_MS = 2_000L

    /** 超过这个时间没发过就原样重发。【实证】`IslandKeepAlive.STALE_MS = 9000` */
    private const val STALE_MS = 9_000L

    /** 连续多少次拿不到状态就撤岛（≈ 20s）。 */
    private const val IDLE_TICKS_TO_CANCEL = 10

    /** 硬上限：2 小时必须重新开始，避免异常状态下永久挂着一条通知。 */
    private const val MAX_LIFE_MS = 7_200_000L

    private val main = Handler(Looper.getMainLooper())

    @Volatile private var attached = false
    @Volatile private var startedAt = 0L
    @Volatile private var lastPostAt = 0L
    @Volatile private var lastSig: String = ""
    @Volatile private var lastNotif: Notification? = null
    @Volatile private var idleTicks = 0
    @Volatile private var cancelled = true

    /**
     * 自己发通知时置 true，注入 hook 看到就跳过。
     *
     * 用 ThreadLocal 而不是普通布尔：notify 可能被任意线程调用，
     * 全局布尔会把别的线程的正常通知误判成自己的。
     */
    private val selfPosting = ThreadLocal.withInitial { false }

    /** 当前是否正在由我们自己发通知（供 MetroHook 的注入 hook 查询）。 */
    fun isSelfPosting(): Boolean = try {
        selfPosting.get() == true
    } catch (t: Throwable) {
        false
    }

    /** 状态提供者与上下文提供者，由 [MetroHook] 注入，避免这里直接依赖地图进程细节。 */
    @Volatile private var stateProvider: (() -> MetroState?)? = null
    @Volatile private var ctxProvider: (() -> Context?)? = null
    @Volatile private var logProvider: (() -> HookLog?)? = null

    /** 最近一次成功发布的签名，供诊断/去重。 */
    @Volatile var lastPublishedSig: String = ""
        private set

    /**
     * 装上心跳。同一进程只装一次。
     *
     * @param state 返回当前行程状态；null = 现在没有地铁行程
     * @param ctx   拿到一个可用 Context（地图进程里就是它自己的 Application）
     */
    fun attach(
        state: () -> MetroState?,
        ctx: () -> Context?,
        log: () -> HookLog?,
    ) {
        stateProvider = state
        ctxProvider = ctx
        logProvider = log
        if (attached) return
        attached = true
        startedAt = SystemClock.elapsedRealtime()
        main.post(tick)
        log()?.always("PUB attach ok (tick=${TICK_MS}ms stale=${STALE_MS}ms)")
    }

    private val tick = object : Runnable {
        override fun run() {
            try {
                step()
            } catch (t: Throwable) {
                logProvider?.invoke()?.always("PUB tick_failed ${t.javaClass.simpleName}: ${t.message}")
            } finally {
                main.postDelayed(this, TICK_MS)
            }
        }
    }

    private fun step() {
        val now = SystemClock.elapsedRealtime()
        if (startedAt > 0 && now - startedAt > MAX_LIFE_MS) {
            logProvider?.invoke()?.always("PUB max_life_reached, restart window")
            startedAt = now
            cancel("max_life")
            return
        }

        val state = try {
            stateProvider?.invoke()
        } catch (t: Throwable) {
            null
        }

        if (state == null || !state.hasCore) {
            idleTicks++
            if (!cancelled && idleTicks >= IDLE_TICKS_TO_CANCEL) {
                cancel("idle")
            }
            return
        }
        idleTicks = 0

        if (state.isTerminal) {
            // 到站：发最后一帧再撤，避免"突然没了"
            publish(state, force = true)
            cancel("terminal")
            return
        }

        val sig = state.signature()
        val stale = now - lastPostAt >= STALE_MS
        if (sig != lastSig) {
            publish(state, force = false)
        } else if (stale) {
            repost()
        }
    }

    /** 重建载荷并发一条新通知。 */
    private fun publish(state: MetroState, force: Boolean) {
        val ctx = ctxProvider?.invoke() ?: run {
            logProvider?.invoke()?.detail("pub-noctx") { "PUB skip: no context" }
            return
        }
        val log = logProvider?.invoke()
        ensureChannel(ctx)

        val n = try {
            buildNotification(ctx, state)
        } catch (t: Throwable) {
            log?.always("PUB build_failed ${t.javaClass.simpleName}: ${t.message}")
            return
        }
        lastNotif = n

        val ok = post(ctx, n)
        if (ok) {
            lastSig = state.signature()
            lastPublishedSig = lastSig
            lastPostAt = SystemClock.elapsedRealtime()
            cancelled = false
            log?.always(
                "PUB ${if (force) "final" else "update"} line=${state.lineName} " +
                    "next=${state.nextStation} remain=${state.remainStops ?: "?"} " +
                    "transfer=${state.transferLine ?: "-"} src=${state.source}",
            )
        }
    }

    /** 状态没变，但已经超过 9s，原样重发（防系统撤岛）。 */
    private fun repost() {
        val n = lastNotif ?: return
        val ctx = ctxProvider?.invoke() ?: return
        if (post(ctx, n)) {
            lastPostAt = SystemClock.elapsedRealtime()
            logProvider?.invoke()?.detail("pub-repost") { "PUB repost (stale>${STALE_MS}ms)" }
        }
    }

    /** 发通知，带自 hook 守卫。 */
    private fun post(ctx: Context, n: Notification): Boolean = try {
        val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        if (nm == null) {
            logProvider?.invoke()?.always("PUB no NotificationManager")
            false
        } else {
            selfPosting.set(true)
            try {
                nm.notify(NOTIF_ID, n)
                true
            } finally {
                selfPosting.set(false)
            }
        }
    } catch (t: Throwable) {
        selfPosting.set(false)
        logProvider?.invoke()?.always("PUB notify_failed ${t.javaClass.simpleName}: ${t.message}")
        false
    }

    /** 撤岛。 */
    fun cancel(reason: String) {
        val ctx = ctxProvider?.invoke()
        if (ctx != null) {
            try {
                selfPosting.set(true)
                val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                nm?.cancel(NOTIF_ID)
            } catch (t: Throwable) {
                // 取消失败不影响宿主
            } finally {
                selfPosting.set(false)
            }
        }
        if (!cancelled) {
            logProvider?.invoke()?.always("PUB cancel reason=$reason")
        }
        cancelled = true
        lastSig = ""
        lastNotif = null
        lastPostAt = 0L
    }

    // ── 通知构造 ─────────────────────────────────────────────────────

    private fun ensureChannel(ctx: Context) {
        try {
            val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
            if (nm.getNotificationChannel(CHANNEL_ID) != null) return
            val ch = NotificationChannel(
                CHANNEL_ID,
                "超级岛地铁导航",
                NotificationManager.IMPORTANCE_LOW,
            ).apply {
                description = "地铁导航实况岛"
                setShowBadge(false)
                enableVibration(false)
                enableLights(false)
                setSound(null, null)
            }
            nm.createNotificationChannel(ch)
        } catch (t: Throwable) {
            logProvider?.invoke()?.detail("pub-chan") { "PUB channel failed: $t" }
        }
    }

    private fun buildNotification(ctx: Context, state: MetroState): Notification {
        val b = Notification.Builder(ctx, CHANNEL_ID)
            .setContentTitle(state.notifyTitle())
            .setContentText(state.notifyText())
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setShowWhen(false)
            .setCategory(Notification.CATEGORY_NAVIGATION)
            .setVisibility(Notification.VISIBILITY_PUBLIC)

        // smallIcon：优先用源包自己的图标，保证岛上的图是我们给的那套 Icon
        val appIcon = IslandIcons.appIconBitmap(ctx, state.srcPkg)
        if (appIcon != null) {
            b.setSmallIcon(android.graphics.drawable.Icon.createWithBitmap(appIcon))
        }

        val n = b.build()
        n.extras?.let { ex ->
            ex.putBoolean("superisland.live", true)
            ex.putString("superisland.srcPkg", state.srcPkg)
            ex.putString("superisland.line", state.lineName)
            ex.putInt("superisland.remain", state.remainStops ?: -1)
            ex.putString("superisland.source", state.source)
        }
        val proto = IslandPayload.protocolVersion(ctx, logProvider?.invoke())
        IslandPayload.inject(n, state, proto, ORIGIN_LIVE, ctx, logProvider?.invoke())
        return n
    }

    /** 来源标记：自己发的。与参考实现 `AbstractC0127a.b(..., "live", ...)` 对齐。 */
    const val ORIGIN_LIVE = "live"

    /** 给诊断用：当前是否已 attach。 */
    fun isAttached(): Boolean = attached
}
