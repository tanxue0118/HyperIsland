package com.auto.superisland.xposed

import android.app.Notification
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.graphics.drawable.Icon
import org.json.JSONObject
import java.util.Collections
import java.util.IdentityHashMap

/**
 * 岛载荷构造 + 注入。
 *
 * ## 协议来源（全部实证，不是猜的）
 *
 * 载荷结构**逐键**取自参考实现「地铁岛」`com.subwayisland` 0.10.1 的反编译产物
 * （`work/../_work/subwayisland_src/sources/p016g1/AbstractC0127a.java`）——
 * 那是一个在 HyperOS 上真实可用的成品，比我们自己按 `scene` 表猜的可靠得多。
 *
 * 两套骨架：
 * - **protocol 3**（默认，:`c()` `:179-463`）：外层 `{"param_v2":{…}}`，带 `param_island`
 *   + `coverInfo` + `multiProgressInfo`，能力面最全。
 * - **protocol 1**（`:d()` `:466-512`）：顶层直出 + `scene:"template_v2"` + `reopen:"reopen"`，
 *   只有 `bigIslandArea`。
 *
 * 选哪套由系统设置 `Settings.System notification_focus_protocol` 决定（非法回落 3）——
 * 我们照抄这个判据，不再自己拍。
 *
 * ## 三个不能省的细节
 *
 * 1. **注入前先清旧键**（`AbstractC0127a.e(Bundle)` `:514-526`）：否则上一帧/地图自己写过的
 *    `miui.focus.*` 会残留，出现「岛内容是上一条路线」。
 * 2. **6000 字节闸门**（`:1212-1215`）：超了直接不注入，免得 SystemUI 解析异常。
 * 3. **`miui.focus.pics` 必须与载荷里的 `pic` 名一一对应**：查不到就空白，不回落。
 *    见 [IslandIcons]。
 *
 * ## 与 0.5.0 的差别
 *
 * 0.5.0 走的是「自己拼的 v1 扁平 JSON + `scene=carHailing` + 半猜的 `param_island`」，
 * 而且从没真机验证过渲染。本版改为照抄成品协议，并支持未知值省略（不填 0）。
 */
object IslandPayload {

    private const val TAG = "SuperIsland"

    /** 载荷体积上限，超了就不注入。【实证】`AbstractC0127a.java:1212-1215` */
    private const val MAX_BYTES = 6000

    /** v1 通道用的 scene。保留给 protocol 1 兜底。【实证】`AbstractC0127a.java:471` */
    const val SCENE_V1 = "template_v2"

    /**
     * 注入一条通知的岛参数。
     *
     * @param origin  来源标记，写进 `superisland.origin`。取值 `map` / `live` / `systemui`。
     * @return 写入的 JSON 字节数；0 = 没注入（超长或异常）。
     */
    fun inject(
        n: Notification,
        state: MetroState,
        proto: Int,
        origin: String,
        ctx: Context?,
        log: HookLog?,
    ): Int {
        val extras = n.extras ?: return 0
        return try {
            strip(extras)

            val json = if (proto >= 3) buildV2(state) else buildV1(state)
            val bytes = json.toByteArray(Charsets.UTF_8)
            if (bytes.size > MAX_BYTES) {
                log?.always("PAY too_large bytes=${bytes.size} limit=$MAX_BYTES")
                return 0
            }

            extras.putString("miui.focus.param", json)
            // 让小米的「出行」类通知分类生效。【实证】`:148`
            extras.putString("miui.focus.param.channeltype", "travel01")
            extras.putString("superisland.origin", origin)
            extras.putBoolean("android.requestPromotedOngoing", true)
            extras.putString("android.shortCriticalText", state.remainText() ?: state.notifyTitle())
            if (Build.VERSION.SDK_INT >= 31) extras.putBoolean("android.colorized", true)

            val smallIcon: Icon? = try {
                n.smallIcon
            } catch (t: Throwable) {
                null
            }
            extras.putBundle("miui.focus.pics", IslandIcons.build(ctx, state, smallIcon))
            bytes.size
        } catch (t: Throwable) {
            log?.always("PAY inject_failed ${t.javaClass.simpleName}: ${t.message}")
            0
        }
    }

    /** 注入前的清理清单。【实证】`AbstractC0127a.e(Bundle)` `:514-526`，共 11 个键。 */
    fun strip(extras: Bundle) {
        STRIP_KEYS.forEach { key ->
            runCatching { extras.remove(key) }
        }
    }

    private val STRIP_KEYS = arrayOf(
        "miui.focus.param",
        "miui.focus.param.custom",
        "miui.focus.param.channeltype",
        "miui.appIcon",
        "miui.focus.pics",
        "miui.focus.actions",
        "miui.focus.rv",
        "miui.focus.rvNight",
        "miui.focus.rv.fullAod",
        "miui.focus.rv.island.expand",
        "miui.focus.ticker",
    )

    // ══════════════════════════════════════════════════════════════════
    // protocol 3：外层 {"param_v2":{…}}
    // 逐键对齐 AbstractC0127a.java:179-463
    // ══════════════════════════════════════════════════════════════════

    /** 纯 JSON（便于日志/自测，不含 protocol 之外的副作用）。 */
    fun buildV2Json(state: MetroState): String = buildV2(state)

    private fun buildV2(s: MetroState): String {
        val terminal = s.isTerminal
        val badgeKey = if (s.isTransferring) IslandIcons.PIC_LINE_BADGE_NEXT else IslandIcons.PIC_LINE_BADGE
        val line = s.lineName.ifBlank { "地铁" }
        val progress = s.progressPercent()

        val v2 = JSONObject().apply {
            put("protocol", 3)
            put("business", "metro_navi")
            put("updatable", true)
            // 首帧浮出：只在换乘/到站这种需要提醒的时刻浮
            put("enableFloat", false)
            put("islandFirstFloat", false)
            put("isShowNotification", true)
            put("timeout", if (terminal) 8 else 3600)
            put("ticker", s.tickerText())
            put("tickerPic", IslandIcons.PIC_TICKER)
            put("aodTitle", s.tickerText())
            put("aodPic", IslandIcons.PIC_AOD)
            put("outEffectSrc", "")
            put("smallWindowInfo", JSONObject().put("targetPage", s.srcPkg))
            put("param_island", paramIslandV2(s, line, badgeKey))
            put("coverInfo", coverInfo(s, line))
            if (progress >= 0) {
                put("multiProgressInfo", JSONObject().apply {
                    put("title", progressTitle(s))
                    put("progress", progress)
                    put("color", lineColorHex(s.lineName))
                    put("points", 1)
                })
            }
            put("picInfo", JSONObject().apply {
                put("type", 1)
                put("pic", IslandIcons.PIC_APP)
            })
        }
        return JSONObject().put("param_v2", v2).toString()
    }

    /** `param_island`（protocol 3 版）。【实证】`AbstractC0127a.java:294-326` */
    private fun paramIslandV2(s: MetroState, line: String, badgeKey: String): JSONObject {
        val terminal = s.isTerminal
        return JSONObject().apply {
            // 1 = 常驻（不进通知栏 5 秒后消失的 once 语义）
            put("islandProperty", 1)
            put("islandOrder", false)
            put("dismissIsland", false)
            put("needCloseAnimation", true)
            put("islandTimeout", if (terminal) 8 else 3600)

            put("shareData", JSONObject().apply {
                put("pic", IslandIcons.PIC_ICON_MAIN)
                put("title", line)
                put("content", s.notifyText())
                put("shareContent", s.tickerText())
            })

            put("bigIslandArea", JSONObject().apply {
                // 左区：线路徽章 + 两行文字（站名 / 线路）
                put("imageTextInfoLeft", JSONObject().apply {
                    put("type", 1)
                    put("picInfo", JSONObject().apply {
                        put("type", 1)
                        put("pic", badgeKey)
                        put("loop", false)
                        put("autoplay", false)
                        put("number", 0)
                    })
                    put("textInfo", JSONObject().apply {
                        put("title", leftTitle(s))
                        put("content", line)
                        put("showHighlightColor", false)
                        put("narrowFont", true)
                    })
                })
                // 右区：还有几站（用户三项需求里的核心）
                s.remainText()?.let { remain ->
                    put("imageTextInfoRight", JSONObject().apply {
                        put("type", 2)
                        put("textInfo", JSONObject().apply {
                            put("title", remain)
                            put("showHighlightColor", true)
                            put("narrowFont", false)
                        })
                    })
                }
                // 右区兜底文字（没有 imageTextInfoRight 时用）
                put("textInfo", JSONObject().apply {
                    put("frontTitle", "")
                    put("title", rightFallback(s))
                    put("content", "")
                    put("showHighlightColor", false)
                    put("narrowFont", false)
                })
            })

            // 小岛：图 + 一段极短文字（type=6 是小岛唯一能带字的路径）
            put("smallIslandArea", JSONObject().apply {
                put("imageTextInfoRight", JSONObject().apply {
                    put("type", 6)
                    put("textInfo", JSONObject().apply {
                        put("title", s.shortText())
                        put("showHighlightColor", false)
                        put("narrowFont", true)
                    })
                    put("picInfo", JSONObject().apply {
                        put("type", 4)
                        put("pic", IslandIcons.PIC_ICON_MAIN)
                    })
                })
            })
        }
    }

    /** `coverInfo`。【实证】`AbstractC0127a.java:334-382` */
    private fun coverInfo(s: MetroState, line: String): JSONObject = JSONObject().apply {
        put("picCover", IslandIcons.PIC_METRO)
        put("title", line)
        put("content", coverContent(s))
        put("subContent", coverSubContent(s))
        val color = lineColorHex(s.lineName)
        put("colorTitle", color)
        put("colorTitleDark", color)
        put("colorContent", "#000000")
        put("colorContentDark", "#FFFFFF")
        put("colorSubContent", "#8A000000")
        put("colorSubContentDark", "#CCFFFFFF")
    }

    private fun coverContent(s: MetroState): String = when {
        s.isTerminal && !s.destination.isNullOrBlank() -> "已到达 ${s.destination}"
        !s.destination.isNullOrBlank() && !s.nextStation.isNullOrBlank() ->
            "往${s.destination}方向 · 下一站${s.nextStation}"
        !s.nextStation.isNullOrBlank() -> "下一站${s.nextStation}"
        !s.currentStation.isNullOrBlank() -> "当前${s.currentStation}"
        else -> s.notifyText()
    }

    private fun coverSubContent(s: MetroState): String = when {
        s.isTerminal -> "请拿好您的随身物品"
        s.isTransferring && !s.transferLine.isNullOrBlank() -> "本站可换乘 ${s.transferLine}"
        !s.transferLine.isNullOrBlank() -> "前方换乘 ${s.transferLine}"
        !s.destination.isNullOrBlank() -> "后续无换乘 · 直达${s.destination}"
        else -> s.notifyText()
    }

    private fun progressTitle(s: MetroState): String = when {
        s.isTerminal && !s.destination.isNullOrBlank() -> "已到达 ${s.destination}"
        s.remainStops != null && s.remainStops > 0 -> "还有 ${s.remainStops} 站"
        s.remainStops != null -> "即将到站"
        else -> "行程进行中"
    }

    private fun leftTitle(s: MetroState): String = when {
        s.isTerminal -> "已到达"
        s.isTransferring -> "换乘"
        s.remainStops != null && s.remainStops <= 1 -> "下一站"
        !s.nextStation.isNullOrBlank() -> "下一站"
        !s.currentStation.isNullOrBlank() -> "当前站"
        else -> s.lineName.ifBlank { "地铁" }
    }

    private fun rightFallback(s: MetroState): String =
        s.remainText()
            ?: s.nextStation
            ?: s.currentStation
            ?: s.notifyText()

    // ══════════════════════════════════════════════════════════════════
    // protocol 1：顶层直出 + scene=template_v2
    // 逐键对齐 AbstractC0127a.java:466-512
    // ══════════════════════════════════════════════════════════════════

    private fun buildV1(s: MetroState): String {
        val terminal = s.isTerminal
        val badgeKey = if (s.isTransferring) IslandIcons.PIC_LINE_BADGE_NEXT else IslandIcons.PIC_LINE_BADGE
        val line = s.lineName.ifBlank { "地铁" }

        return JSONObject().apply {
            put("protocol", 1)
            put("scene", SCENE_V1)
            val float = s.isTransferring || terminal || (s.remainStops != null && s.remainStops <= 0)
            put("islandFirstFloat", float)
            put("enableFloat", float)
            put("updatable", true)
            put("ticker", s.tickerText())
            put("reopen", "reopen")
            put("aodTitle", s.tickerText())
            put("aodPic", IslandIcons.PIC_AOD)
            put("picInfo", JSONObject().apply {
                put("type", 1)
                put("pic", IslandIcons.PIC_LINE_BADGE_CIRCLE)
            })
            put("param_island", JSONObject().apply {
                put("islandProperty", 1)
                put("islandTimeout", if (terminal) 8 else 7200)
                put("bigIslandArea", JSONObject().apply {
                    put("imageTextInfoLeft", JSONObject().apply {
                        put("type", 1)
                        put("picInfo", JSONObject().apply {
                            put("type", 1)
                            put("pic", badgeKey)
                        })
                        put("textInfo", JSONObject().put("title", line))
                    })
                    put("imageTextInfoRight", JSONObject().apply {
                        put("type", 2)
                        put("textInfo", JSONObject().put("title", rightFallback(s)))
                        if (s.isTransferring) {
                            put("picInfo", JSONObject().apply {
                                put("type", 1)
                                put("pic", IslandIcons.PIC_LINE_BADGE_NEXT)
                            })
                        }
                    })
                })
                put("shareData", JSONObject().apply {
                    put("title", line)
                    put("pic", IslandIcons.PIC_ICON_LIGHT)
                    put("content", rightFallback(s))
                    put("shareContent", s.tickerText())
                })
            })
        }.toString()
    }

    // ══════════════════════════════════════════════════════════════════
    // 其它
    // ══════════════════════════════════════════════════════════════════

    /**
     * 读系统的 focus 协议版本。
     *
     * 【实证】`C0132f.java:27-46`：`Settings.System.getInt(cr, "notification_focus_protocol", 0)`，
     * 结果不在 [1,10) 区间就回落 3。读不到也回落 3。
     */
    fun protocolVersion(ctx: Context?, log: HookLog?): Int {
        if (ctx == null) return 3
        return try {
            val v = android.provider.Settings.System.getInt(
                ctx.contentResolver,
                "notification_focus_protocol",
                0,
            )
            if (v < 1 || v >= 10) 3 else v
        } catch (t: Throwable) {
            log?.detail("proto-err") { "read notification_focus_protocol failed: $t" }
            3
        }
    }

    /** 线路色（十六进制），只用于 coverInfo/multiProgressInfo 的文字色。 */
    private fun lineColorHex(lineName: String): String {
        val n = Regex("(\\d{1,2})").find(lineName)?.groupValues?.getOrNull(1)?.toIntOrNull()
        val palette = intArrayOf(
            0xE2231A, 0x009B4C, 0xB8860B, 0x0066B3, 0x8E44AD, 0x00A0A0, 0xE4007F, 0x8D6E63,
        )
        val key = n ?: lineName.hashCode()
        val idx = ((key % palette.size) + palette.size) % palette.size
        return "#%06X".format(palette[idx])
    }

    /** 只为把类型锚点留住，避免 optimizer 认为 Icon/Log 未使用。 */
    @Suppress("unused")
    private val anchors: List<Class<*>> = listOf(Icon::class.java, Log::class.java)

    @Suppress("unused")
    private val seenCache = Collections.newSetFromMap(IdentityHashMap<MetroState, Boolean>())
}
