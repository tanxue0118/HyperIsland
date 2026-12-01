> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 超级岛官方接口字典（从 `Const.java` 逐条反编译，权威）

> 来源：`MIUISystemUIPlugin.apk!classes2.dex` → `miui.systemui.notification.focus.Const`
> 反编译命令：`jadx --no-res --single-class miui.systemui.notification.focus.Const MIUISystemUIPlugin.apk`
> 产物：`capture/jadx_focus/sources/miui/systemui/notification/focus/Const.java`
>
> **这份是官方内部常量类的原文，写代码时直接照抄，不要自己拼字符串。**

---

## 1. 三个参数通道（别混）

| 常量 | 字面值 | 含义 |
|---|---|---|
| `PARAM_PASS_THOUGH` | `miui.focus.param` | **标准通道**（param_v2 外壳） |
| `PARAM_PASS_CUSTOM` | `miui.focus.param.custom` | **自定义通道**（取餐码 / 自绘走这个） |
| `PARAM_META` | `miui.focus.meta` | 元数据 |
| `PARAM_V2` | `param_v2` | 参数外壳版本 2 |
| `PARAM_V3` | `param_v3` | 参数外壳版本 3 |
| `PARAM_VOIP_V2` | `param_voip_v2` | 通话场景 |
| `PARAM_ISLAND` | `param_island` | 岛本体 |

`hasIslandData()` 的真实判定逻辑（`FocusNotifUtils` 原文）：

```java
// 1. 先读 miui.focus.param → 取其 param_v2
JSONObject j = extras.getString("miui.focus.param") != null ? new JSONObject(...) : null;
JSONObject v2 = j != null ? j.optJSONObject("param_v2") : null;

// 2. param_v2 为空 且 有 miui.focus.rv（自定义视图）→ 改读 miui.focus.param.custom
if (v2 == null && hasCustomFocusView(sbn)) {
    String s = extras.getString("miui.focus.param.custom");
    j = s != null ? new JSONObject(s) : null;
}
if (v2 == null) v2 = j;

// 3. 最后必须有 param_island 且非空
JSONObject island = v2 != null ? v2.optJSONObject("param_island") : null;
return island != null && island.toString().length() > 0;
```

> **关键**：`miui.focus.param.custom` 只有在**同时带了 `miui.focus.rv`（RemoteViews）**时才会被读到！
> 这就是取餐码为什么必须走 `voiceassist` 的 `d.notify` —— 它自己会拼好 `rv`。

---

## 2. 全部 ViewId 键（给 RemoteViews 自绘用）

这些是「把 JSON 里的字段绑到 RemoteViews 里某个 View」的桥：

```
miui.focus.iconId              图标 View
miui.focus.aodIconId           AOD 图标
miui.focus.containerId         容器
miui.focus.chronometerId       计时器
miui.focus.progressBarId       进度条
miui.focus.progressThumbId     进度滑块
miui.focus.backprogressId      反向进度
miui.focus.moduleButtonId      模块按钮
miui.focus.textIds             文本组
miui.focus.action_1 / action_2  动作按钮 1/2
```

配套的自适应布局声明：

```
miui.focus.adaptContentLayout / miui.focus.adaptContentIds
miui.focus.adaptTitleLayout   / miui.focus.adaptTitleIds
miui.focus.adaptTitleHighlightLayout / miui.focus.adaptTitleHighlightIds
miui.focus.adaptTitleHintLayout / miui.focus.adaptTitleHintIds
miui.focus.adaptTitleSampleHintLayout / miui.focus.adaptTitleSampleHintIds
```

---

## 3. RemoteViews 布局键（全套）

```
miui.focus.rv                   主视图（LAYOUT）
miui.focus.rvNight              暗色
miui.focus.rvAod                AOD
miui.focus.rv.fullAod           全屏 AOD
miui.focus.rv.tiny              翻转迷你态
miui.focus.rv.tinyNight         翻转迷你态暗色
miui.focus.rv.deco.port         竖屏装饰
miui.focus.rv.deco.port.night   竖屏装饰暗色
miui.focus.rv.deco.land         横屏装饰
miui.focus.rv.deco.land.night   横屏装饰暗色
miui.focus.rv.island.expand     岛展开态（EXTRA_FOCUS_DARK_ISLAND_EXPAND_VIEW）
```

> **「让岛更好看」的最高权限就是这套**：全部自己 inflate，颜色/布局/动画完全自由。
> 前提是过了 `SignatureChecker`（否则 `hasCustomFocusView` 那关后面还有签名关）。

---

## 4. 颜色键（JSON 里直接用）

```
colorTitle          标题色              colorTitleDark          标题色暗
colorContent        正文色              colorContentDark        正文色暗
colorDesc           描述色              colorDescDark           描述色暗
colorBg             背景色              colorBgDark             背景色暗
colorProgress       进度色
colorProgressEnd    进度渐变终点色
```

背景图相关：

```
miui.focus.bgImageId               背景图 ViewId
miui.focus.bgImageColorBitmap      背景取色用的 Bitmap
miui.focus.bgImagePartBitmap       背景局部 Bitmap
picBg                              背景图 JSON 字段
miui.focus.hasCustomBg             是否有自定义背景
miui.focus.isSolidBg               是否纯色背景
```

---

## 5. 其它行为开关

```
miui.focus.isFocus              是焦点布局
miui.focus.enableAlert          是否提醒（响铃/震动）
miui.focus.reopen               重开行为（reopen / close）
miui.focus.normalHeight         常规高度
miui.focus.ticker               滚动文本
miui.focus.tickerAutoClose      滚动后自动关
miui.focus.pic_ticker           滚动图标
miui.focus.pic_ticker_dark      滚动图标暗色
miui.focus.removeReason         移除原因
miui.focus.isPromoted           是否提升
miui.focus.lottieView.id        Lottie View
miui.focus.lottieView.isPlay    Lottie 是否播放
miui.focus.lottieView.fake.id   Lottie 假视图
miui.focus.actions              动作 Bundle
miui.focus.pics                 图片 Bundle
miui.effect.color               效果色
miui.effect.src                 效果源
miui.island.glow.src            岛辉光
miui.island.state_callback      岛状态回调（Parcelable）
miui.island.state_callback_filter   回调过滤
miui.island.firstFloat          首帧是否悬浮
miui.island.updateNoFloat       更新时不悬浮
miui.island.densityChanged      密度变化
miui.island.maxBoundsChanged    边界变化
miui.timeout                    超时
miui.orderId                    订单 id
miui.targetPkg                  目标包
miui.enableFloat                允许悬浮
miui.exitFloating               退出悬浮
miui.customHideBorder           隐藏边框
miui.pending.intent             PendingIntent
miui.pkg.name / miui.sbn / miui.user.id   Intent 携带信息
```

---

## 6. `islandProperty` 的官方取值（本轮复核：只有 0 有常量定义）

```java
public static final int ISLAND_PROPERTY_ONCE = 0;   // 一次性（中转岛）
public static final String KEY_ISLAND_PROPERTY = "islandProperty";
```

`Const` 里**仅此两项**。全量反编译后 grep `islandProperty` 的结果：

| 出现位置 | 是读还是写 |
|---|---|
| `FocusNotifUtils.parseCustomIslandData:339` | 写（默认 `1`） |
| `FocusNotifUtils.parseOS1DefaultIslandData:382` | 写（默认 `1`） |
| `FocusNotifUtils.parseOS2DefaultIslandData:452` | 写（默认 `1`） |
| `services.jar` 的 `NightWakeNotificationManager:202` | 写（`1`） |
| HyperIsland 的录屏岛 / 人脸解锁手写 JSON | 写（`2` / `0`） |

**没有任何读取分支**（没有 `switch(islandProperty)`，没有 `if (x == 2)`）。

| 值 | 当前可证实的含义 | 证据等级 |
|---|---|---|
| `0` | 常量名 `ISLAND_PROPERTY_ONCE`，字面意思「一次性」 | 【实证】常量定义 |
| `1` | 官方三处默认值；HyperIsland 的 kit builder 也恒为 `1` | 【实证】默认值 |
| `2` | **未确认**。只出现在手写 JSON 里（录屏岛、手电筒模板） | 【仅有写入点，无语义证据】 |

> **不要再把 `2` 说成「常驻/特殊岛」**。本轮全量 grep 证明代码里没有地方按这个值分支。
> 想「常驻」请用 `islandTimeout = Int.MAX_VALUE`（这是 HyperIsland 实际做法，见
> `ScreenRecorderHook.kt:603`）。

---

## 7. 全部 22 个 JSON 字段（`Param` 类里的非 `miui.focus.*` 前缀项）

这些是**直接写在 JSON 里**的字段名：

```
protocol          协议版本
scene             场景
sceneState        场景状态
sequence          序号（多岛排序）
isShowNotification  是否同时发通知
enableFloat       允许悬浮
islandFirstFloat  首帧悬浮
updatable         可更新
ticker            滚动文本
tickerPic         滚动图标
tickerPicDark     滚动图标暗色
aodPic            AOD 图标
aodTitle          AOD 标题
subTitle          副标题
title             标题
content           正文
desc1 / desc2     描述行
orderId           订单号
notificationId    通知 id
progress          进度
progressCount     进度条数
isAutoProgress    自动进度
timerType / timerWhen / timerTotal / timerCurrent / timerSystemCurrent   计时器
outEffectSrc      出场效果
effect_id / effect_type   效果
profilePicture    头像
colorBg ... （见 §4）
padding           内边距
showSmallIcon     显示小图标
```

另外两个易混：

```
cancel            通知 cancel 标记
reopen / close    reopen 字段的两个合法值
filterWhenNoPermission   无权限时是否过滤（true 会直接不显示）
show_notification 
```

---

## 8. PicInfo 的 5 种类型（`PIC_INFO_*`）

```java
PIC_INFO_SMALL_TYPE        = 1   // 小图标（APK 资源名）
PIC_INFO_MIDDLE_TYPE       = 2   // 中图标
PIC_INFO_LARGE_TYPE        = 3   // 大图标 / 系统内置图
PIC_INFO_ACTION_TYPE       = 4   // 动作图标
PIC_INFO_TEXT_IMAGE_TYPE   = 5   // 文字图标
```

（我在本地 `template` 字符串里另外读到 `type: 7` = 小爱动画资源 `xiaoai_thinking` +
`autoplay`，说明还有第 7 种「动画资源」类型，`Const` 里没定义，属于内部扩展。）

---

## 9. 22 个可用模块（`Const.Module`，这是「岛上能放什么」的权威清单）

```
moduleText1                   单行文本
moduleText2                   第二行文本
moduleTextHintInfo            提示文本
moduleAnimationText           动画文字
moduleBackground              背景层
moduleButton1 ~ moduleButton5 按钮 1~5
moduleImageTextIM             图标+文字（IM 风格）
moduleImageTextHighlight      图标+文字（高亮）
moduleImageTextHighlightSport 图标+文字（运动高亮）
moduleImageTextHighlightTime  图标+文字（时间高亮）
moduleNewImageText            新版图标+文字
moduleMark1 ~ moduleMark4     标记 1~4
MODULE_MARK_TEXT_IMAGE        标记+文字+图
moduleProgress                单进度
moduleMultiProgress           多段进度
moduleCover                   封面大图
moduleCompetitionIconText     双图标竞技
```

> 每个模块都有 **Port / Land / Tiny / Deco** 变体 →
> 对应 `moduleV3/` 下 40+ 个 `ModuleViewHolder`。

---

## 10. 5 个模板（`Const.Template`）

```
templateBaseScene               基础
templateBaseProgressScene       基础 + 进度
templateRevertScene             倒计时（revert）
templateRevertOversizeScene     倒计时（超大数字）
templateRevertProgressScene     倒计时 + 进度
```

`scene` 字段填这 5 个之一（或 `template_v2`）。

---

## 11. 11 个内置场景（`Const.Scene`，与 voiceassist 的 6 个 memory 场景不同！）

```
alarm             闹钟
anniversary       纪念日
carHailing        打车
events            日程事件
foodDelivery      外卖
missedCalls       未接来电
recorder          录音
smartHomeAlert    智能家居告警
sos               紧急求助
timer             计时器
verifyCode        验证码
```

> ⚠ **两套场景是分开的**：
> - `miui.systemui.notification.focus.Const.Scene`（SystemUI 侧 11 个通用场景）
> - `com.xiaomi.voiceassistant.memory.island.c`（小爱侧 6 个取码场景）
>
> 取餐码走的是小爱那 6 个（`pickup_food` 等），不是这 11 个。

---

## 12. 24 个动作（`Const.ACTIONS`）

```
action_answer / action_hangup / action_call             接听 / 挂断 / 拨打
action_audio / action_audio_during / action_request_audio   音频 / 通话中 / 请求音频
action_video / action_video_during / action_request_video   视频 / 通话中 / 请求视频
action_speaker / action_speaker_during                  扬声器
action_pause / action_restart / action_end              暂停 / 继续 / 结束
action_pause_record / action_restart_record / action_record_end   录音控制
action_pause_timer / action_restart_timer / action_mark_timer / action_later_timer   计时器
action_copy / action_done / action_retry / action_close / action_later
```

动作类型（`Const.ActionType`）：
```
ACTION_TYPE_NORMAL   = 0  普通
ACTION_TYPE_PROGRESS = 1  进度型
ACTION_TYPE_TEXT     = 2  文字型
```

动画类型（`Const.AnimType`）：
```
ACTION_TYPE_DEFAULT = 0   无
ANIM_TYPE_VIDEO     = 1   视频
ANIM_TYPE_SHADER    = 2   着色器
```

---

## 13. deeplink 三种类型（`DEEPLINK_TYPE_*`）

```
DEEPLINK_TYPE_URL     = 1   → 打开 URL
DEEPLINK_TYPE_ACTION  = 2   → 发 Intent Action
DEEPLINK_TYPE_SERVICE = 3   → 启 Service
```

---

## 14. Provider 通道（`Const.Provider`，官方原文）

```java
NOTIFICATION_PROVIDER       = "content://statusbar.notification"
METHOD_CAN_SHOW_FOCUS       = "canShowFocus"
METHOD_CAN_SHOW_FOCUS_CALLKIT = "canShowFocusCallKit"
PARM_CAN_SHOW_FOCUS         = "canShowFocus"          // 返回 Bundle 里的 key
PARM_CAN_SHOW_FOCUS_CALLKIT = "canShowFocusCallKit"
PARM_PACKAGE                = "package"               // 入参 Bundle 的 key
NOTIFICATION_FOCUS_PROTOCOL = "notification_focus_protocol"   // Settings.System key
URI_CAN_SHOW_FOCUS          = "content://statusbar.notification/canShowFocus"
URI_CAN_SHOW_FOCUS_CALLKIT  = "content://statusbar.notification/canShowFocusCallKit"
```

`isSupportFocusNotification` 的真实实现：

```java
Settings.System.getInt(cr, "notification_focus_protocol", 0) > 0
```

---

## 15. 特判包名（`Const.Pkg`，本轮修正：是 3 个，不是「50 个白名单」）

```java
PKG_CTS_VERIFICATION = "com.android.cts.verifier"
PKG_HYBRID           = "com.miui.hybrid"
PKG_XMSF             = "com.xiaomi.xmsf"
```

只有这 3 个特别对待的包名。

**官方白名单的实际位置（本轮实证，分两层）**：

| 层 | 位置 | 内容 |
|---|---|---|
| 插件静态资源白名单 | `miui.systemui.plugin` 的 `R.array.config_canShowFocusPackages` | 插件 `NotificationSettingsManager.canShowFocus` 读它，但**该方法零调用** |
| 插件静态资源白名单（自绘） | `R.array.config_canShowCustomFocusPackages` | `canCustomFocus` 读它，**这是唯一真正生效的插件白名单** |
| 主 APK prefs | `/data/data/com.android.systemui/shared_prefs/app_notification.xml` 的 `<pkg>_focus` | 用户级开关，`-1`（未设置）/ `0` / `1` |

> 旧标题写「白名单的 50 个包」是错的：`Const.Pkg` 只有 3 个常量，与「50 个」无关。
> 真正有 50 条量级的是 `capture/memory_scene_config.json` 的 48 个**品牌**（`brandName`），
> 那是 voiceassist 的配色配置，**不是 SystemUI 准入名单**。两件事不要混。

---

## 16. 表情识别（`Const.FACE_RECOGNITION`）

```
face_recognition / face_recognition_success / face_recognition_failed
face_id / face_type
```
配合 `FocusNotifPreHandler.addFaceRecognitionLottie(...)` 用。

---

## 17. 调试后门（重大发现）

`FocusNotifUtils.parseFocusParamObject` 原文：

```java
String string = sbn.getNotification().extras.getString(str, "");
String logged = (CommonUtils.isUserRoot() || CommonUtils.isUserDebug())
        ? string
        : CommonUtils.encodeDataToBase64(string);
LoggerKt.logfileAsync$default(context, TAG, A1.a.h(str, " plugin param= ", logged), false, 8, null);
NotificationUtil.debugLog(TAG, str + " plugin param= " + logged);
```

**含义**：
- 设备 **有 root** 或 **userdebug 版本** → `param` JSON **明文写进 logcat 和日志文件**
- 否则 → Base64 编码（也能解）

**用法**：
```bash
adb logcat -s FocusNotifUtils:* FocusPlugin:*
# 能看到：miui.focus.param custom plugin param= {"param_island":{...}}
```

这是**不写一行代码就能拿到官方完整岛参数**的方法。反过来，我们自己发岛时
也可以靠它核对 JSON 结构。

---

## 18. liveupdate 的固定结构（插件内模板实证）

```json
{
  "aodPic": "miui.focus.pic_liveupdate",
  "param_island": {
    "islandProperty": 2,
    "expandedTime": 5,
    "bigIslandArea": {
      "imageTextInfoLeft": {
        "type": 1,
        "textInfo": { "title": "" },
        "picInfo": { "type": 3, "pic": "miui.focus.pic_liveupdate" }
      },
      "imageTextInfoRight": {
        "type": 2,
        "textInfo": { "title": "..." }
      }
    },
    "smallIslandArea": {
      "picInfo": { "type": 3, "pic": "miui.focus.pic_liveupdate" }
    },
    "iconTextInfo": {
      "title": "", "content": "", "subContent": "",
      "colorSubContent": "", "colorSubContentDark": "",
      "animIconInfo": { "src": "doubleCharge", "type": "2" }
    },
    "actions": ""
  }
}
```

`aodPic` / `tickerPic` 的取值格式统一为 `miui.focus.pic_xxx`。

---

## 19. 一句话总结

- 「参数怎么填」→ 查本文 §1、§2、§4、§5、§7、§8
- 「岛上能放什么」→ 查 §9（22 个模块）+ §3（RemoteViews）
- 「怎么让它上岛」→ 查 §14（provider）+ `03-hook-anchors-table.md`
- 「怎么不写代码看官方参数」→ 查 §17（root/userdebug 明文日志）
