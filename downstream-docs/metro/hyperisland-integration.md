# HyperIsland 整合方案（MIT，可整体取用）

> 对象：https://github.com/1812z/HyperIsland （`io.github.hyperisland`）
> 许可：**MIT License, Copyright (c) 2026 1812z** —— 可商用、可闭源、可修改、可再发布。
> **唯一义务**：保留版权声明与许可文本。已在本仓库根目录建立 `THIRD_PARTY_NOTICES.md` 履行。
> 本地副本：`_hi/HyperIsland-main`（完整源码，含 152 个 Xposed 文件 + 128 个 Compose 文件）

---

## 0. 许可结论（先回答你的问题）

| 项 | 结论 |
|---|---|
| 协议 | **MIT**（`LICENSE` 第 1 行 `MIT License`，Copyright (c) 2026 1812z） |
| 能商用吗 | 能 |
| 能闭源吗 | 能（MIT 不要求开源衍生作品） |
| 能改吗 | 能，随便改 |
| 必须做什么 | **保留版权声明 + 许可文本**。若有「substantial portions」再发布，需一并带上 |
| 不用做什么 | 不用公开源码、不用同样协议、不用作者授权 |
| 注意 | MIT 只覆盖 HyperIsland 自己的代码；它依赖的 `hyperisland_kit`（Maven Central 公开包）**AAR 里没带 LICENSE**，严格说需要单独确认。我们在 `THIRD_PARTY_NOTICES.md` §2 已标注，并保留了「不依赖它也能跑」的手写 `IslandPayload` 路线 |

---

## 1. 它的规模（实测）

| 目录 | 文件数 | 体积 | 说明 |
|---|---|---|---|
| `xposed/hook/SystemUI` | 103 | 1.80 MB | 主体：岛的一切视觉/行为/几何/扩展 hook |
| `xposed/template` | 26 | 151 KB | 岛模板 + 渲染器（可复用的展示层） |
| `xposed/islanddispatch` | 9 | 49 KB | **通用岛投递 API**（本项目最需要的地基） |
| `xposed/utils` | 8 | 32 KB | 工具（弱引用缓存、dimen hook、场景行为） |
| `xposed/diagnostics` | 3 | 23 KB | 性能监控、剖面 hook |
| `xposed` 根 | — | 36 KB | `HyperIslandModule`（入口分发）、`ConfigManager`（配置） |
| `compose` | 128 | 1.35 MB | 它自己的 App 界面（Compose + Miuix） |
| 其它 | — | 90 KB | HomeAssistant 岛、录屏、截屏、下载管理 |

作用域声明（`META-INF/xposed/scope.list`）：
```
io.github.hyperisland  com.android.settings  com.android.providers.downloads
com.android.systemui   com.xiaomi.xmsf      com.miui.screenrecorder
com.miui.screenshot    com.miui.securitycenter  com.milink.service
```

---

## 2. 已经拿到手的两件地基（本轮完成）

### 2.1 `hyperisland_kit:0.4.5` —— 岛协议类型库

已加入 `app-superisland/build.gradle.kts`：

```kotlin
implementation("io.github.d4viddf:hyperisland_kit:0.4.5")
```

它提供一套**流式构造器**，`buildJsonParam()` 直接产出 `miui.focus.param`。实测可用的方法（`javap` 全量列举）：

```text
setTimeout(long)  setEnableFloat(boolean)  setShowNotification(boolean)
setIslandFirstFloat(boolean)  setScene(String)  setSmallWindowTarget(String)
setShowSmallIcon  setHideDeco  setPadding  setCancel  setReopen

# 自定义 RemoteViews（10 种，这是「彻底自定义外观」的入口）
setCustomRemoteView / setCustomNightRemoteView / setCustomAodRemoteView
setCustomTinyRemoteView / setCustomTinyNightRemoteView
setCustomDecoLandRemoteView / setCustomDecoLandNightRemoteView
setCustomDecoPortRemoteView / setCustomDecoPortNightRemoteView
setCustomIslandExpandRemoteView

# 图标 / 图片
setTickerIcon(Icon)  setTickerIconDark(Icon)  setAodConfig(String, Icon)
addPicture(HyperPicture)  setPicInfo(int, String)  setBannerIcon(int, String)

# 内容区
setBaseInfo(...)            setCoverInfo(t,t,c,c)        setChatInfo(...)
setHighlightInfo(...)       setHighlightInfoV3(...)      setAnimTextInfo(...)
setIconTextInfo(...)        setHintInfo(...)  setHintAction(...)  setHintTimer(...)
setBackground(String, String, int)  setShareData(...)

# 大岛 / 小岛
setBigIslandInfo(ImageTextInfoLeft, ImageTextInfoRight, TextInfo, PicInfo, ProgressTextInfo)
setBigIslandFixedWidthDigit(int, String, boolean)     # 等宽数字（倒计时/里程）
setBigIslandCountdown(long, String)                   # 倒计时
setBigIslandCountUp(long, String)                     # 正计时
setBigIslandProgressCircle(String, String, int, String, boolean)
setBigIslandAnim(String, boolean, String)
setSmallIsland(String)
setSmallIslandCircularProgress(String, int, String, String, boolean)   # 小岛环形进度！

# 进度
setMultiProgress(String, int, String, int)            # 多段进度（换乘前/后）
setStepProgress(int, int, String)
setProgressBar(8 参数)

# 按钮
addAction(HyperAction)  addHiddenAction(HyperAction)  setTextButtons(vararg HyperAction)

# 岛元信息
setIslandConfig(property, priority, dismiss, closeAnim, timeout, ..., ...)

buildJsonParam(): String                              # ← 产出 miui.focus.param
```

⇒ **今天手写的 `IslandPayload` 里那些 JSONObject，全部可以换成它**，而且立刻多出：倒计时、正计时、等宽数字、环形进度（大小岛各一套）、多段进度、多按钮、10 种 RemoteViews。

### 2.2 `XmsUnlockHook` —— XMSF 侧全局授权解锁

已完成并编译通过（`app-superisland/src/main/java/com/auto/superisland/xposed/XmsUnlockHook.kt`）。

- 作用域加了 `com.xiaomi.xmsf`
- hook `com.xiaomi.xms.auth.AuthSession#b(error)`：error 非空时把 `error.a`（错误码）置 0，调用 `h()` 拿成功结果并返回
- 效果：**任意包**都能过小米授权，不再依赖我们逐个点名（A2 段仍是第一道，更省事）

```
A2 段（插件侧 AuthManager）  → 放行地图包 + 模块自身
A3 段（XMSF 全局）           → 放行所有包
```

---

## 3. 剩下要拿的，按优先级排

### 第 1 优先：`islanddispatch`（9 文件 49 KB）—— 「任意内容上岛」的对外 API

这是整个项目从「地铁专用」变成「通用岛工具」的关键。

| 文件 | 作用 |
|---|---|
| `definition/IslandRequest.kt` (13.5KB) | **60+ 字段的投递请求**：标题/内容/图标/超时/浮出/高亮色/外发光/AOD/动作/5 种 RemoteViews/renderer/通知可见性…，自带 `toBundle`/`fromBundle`/`fromIntent` |
| `definition/IslandDispatchContract.kt` | 广播协议：`ACTION_SHOW_ISLAND`、`ACTION_CANCEL_ISLAND`、权限 `SEND_ISLAND`、通知 id `0x48594944`、渠道 id |
| `invoke/IslandDispatcherNotifier.kt` (26KB) | 真正建通知 + 注入岛参数（含 `resolveNotificationId`、图标兜底、高亮注入、文字按钮 JSON 修补） |
| `receiver/IslandDispatcherReceiver.kt` | SystemUI 内注册的广播接收器 |
| `broadcast/IslandDispatcherBroadcaster.kt` | 外部 App 侧发广播的入口 |
| `IslandDispatcher.kt` | 对外门面：`register` / `post` / `sendBroadcast` / `cancel` |
| `core/IslandDispatchState.kt` | 进程内状态 |
| `definition/HeartRateIslandContract.kt` | 心率岛的契约示例（可删） |

**架构**：在 SystemUI 进程 hook `Application.onCreate` 拿到 context → 注册 receiver → 任何 App 发一条广播就能上岛。

**移植成本**：中。依赖 `hyperisland_kit`（已引入）、`R`（需要自带图标资源）、
`FocusNotifStatusBarIconHook`、`MarqueeHook`、`SceneBehavior`、`getAppIcon`、`toRounded`。
建议做法：**只搬 `definition` + `invoke` + `receiver` + `IslandDispatcher`，把依赖项改成我们自己的实现或直接内联**。

**收益**：一旦通了，地铁只是「调用方之一」；以后做外卖、快递、下载、倒计时、心率、音乐频谱，全都是「构造一个 IslandRequest 发出去」。

### 第 2 优先：`template`（26 文件 151 KB）—— 可复用展示层

| 文件 | 作用 |
|---|---|
| `core/contracts/IslandTemplate.kt` | 模板接口 |
| `core/TemplateRegistry.kt` | 模板注册表 |
| `core/models/IslandViewModel.kt` / `NotifData.kt` | 统一视图模型 |
| `renderer/IslandRenderer.kt` + 6 个具体 renderer | `base_text_with_progress`、`image_text_with_progress`、`image_text_with_buttons`、`image_text_with_buttons_wrap`、`image_text_with_right_text_button` |
| `core/customization/*` | **自定义字段注册表 + 表达式求值器**（用户可配「哪个字段显示什么」） |
| `core/filters/*` | 关键词过滤、黑名单过滤 |
| 4 个具体模板 | `AINotification`、`Notification`、`NotificationCount`、`GenericDownLoad` |

**收益**：地铁可以改写成「一个 template」，以后加内容类型只需实现一个 renderer。

### 第 3 优先：`KeepIslandHook`（86 KB）—— 岛防消失

**这与用户反复反馈的「岛消失」直接相关**，而且它比我删掉的横屏实验方法更系统。
建议下一轮**先读它**，再决定要不要重做那部分（这次不是盲试，是照抄别人验证过的）。

### 第 4 优先：视觉 / 几何 / 行为类 hook（按需取）

| 需求 | 文件 |
|---|---|
| 改岛尺寸/圆角/位置 | `geometry/IslandDimenHook`、`IslandWidthHook`、`IslandTopOffsetHook`、`IslandCornerHook`、`IslandOfficialMaterialCornerHook` |
| 改字号/对齐/字体 | `text/TextFont/IslandFontTuningHook`、`IslandTextAlignHook`、`geometry/IslandTextSizeHook` |
| 文字颜色（分岛/焦点/媒体/状态栏/计时器） | `text/TextColor/*`（7 个文件） |
| 跑马灯长文字 | `text/MarqueeHook` (37 KB) |
| 外发光 / 描边 | `outline/IslandOuterGlowHook` (82 KB)、`IslandOutlineHook`、`SmallIslandOuterGlow` |
| 毛玻璃 / 液态玻璃 | `BackGround/IslandBlurHook` (60 KB)、`LiqudGlass/*` (71 KB)、`SoftGlass/*` (46 KB) |
| 展开动画（手势跟随/抛物/回弹/按压倾斜） | `animation/*`（8 个文件） |
| 滑动动作 / 单击消岛 | `behavior/IslandSwipeActionHook`、`ActiveIslandDismissHook`、`TempHiddenBehaviorHook` |
| 音乐频谱 | `extensions/MusicIslandSpectrumHook` + `spectrum/*` |
| 充电 / 蓝牙 / 心率 / 人脸 / WiFi / 解锁 岛 | `extensions/*`（各 1 个文件） |
| Toast 接管 | `toast/ToastUiInterceptHook` |
| 通知增强（含 AI 精简） | `notification/NotificationHook` (51 KB) + `template/AINotificationIslandNotification` |
| 锁屏小组件/活动页 | `lockscreen/*`（7 个文件） |

### 不搬的
- `hook/ScreenRecorder`、`hook/Screenshot`、`hook/DownloadManager`、`homeassistant` —— 都是**别的进程**的功能，与本项目目标无关
- `compose/`（1.35 MB，128 文件）—— 它整套 App 界面。我们要的是**能力**，界面自己按 miuix 做
- `diagnostics/IslandPerformanceMonitor` —— 有用但非必要，等有性能问题再说

---

## 4. 建议的推进顺序

| 轮次 | 内容 | 产出判据 |
|---|---|---|
| 本轮（已完成） | 许可确认、`hyperisland_kit` 接入、`XmsUnlockHook`（A3 段） | 编译通过；真机上 XMSF 进程出现 `A3段 XMS 全局授权解锁已装` |
| 下一轮 | 用 kit 重写 `IslandPayload`（地铁载荷 → `HyperIslandNotification` 流式构造） | 自测通知仍能上岛，且多出小岛环形进度 |
| 再下一轮 | 移植 `islanddispatch` 最小闭环（IslandRequest + Receiver + Notifier） | 任意 App 发一条广播即可上岛 |
| 之后 | `template` 化：地铁改成第一个 template | 新增内容类型不再改 MetroHook |
| 之后 | 读 `KeepIslandHook`，重做「岛消失」防线 | 视频播放时岛不消失（用户验收） |
| 按需 | 视觉类 hook（圆角/发光/频谱/Toast） | 逐个开关验证 |

---

## 5. 与本项目既有实现的关系

| 现有 | 移植后 |
|---|---|
| `IslandPayload.kt`（手写 JSONObject，protocol 1/3 双骨架） | 保留为**兜底**；主路径改 `HyperIslandNotification` |
| `IslandIcons.kt`（手绘徽章/剪影） | 保留（`addPicture` / `setPicInfo` 需要用） |
| `LiveIslandPublisher.kt`（自建常驻通知 + 心跳） | 保留，改为调用 `IslandDispatcher.post()` |
| `MetroHook` A2 段（插件侧授权旁路） | 保留为第一道；A3 段做全局兜底 |
| `SelfTestReceiver.kt` | 保留，改成 `IslandRequest` 形态，方便测任意字段组合 |

---

## 6. 风险

1. **版本漂移**：HyperIsland 面向「澎湃 OS 3」，我们设备是 HyperOS 4.0.4 / SystemUI 17.03.260226.r。它 152 个 hook 里的类名/方法名未必都在我们版本存在 —— **每个都必须按「找不到就跳过」写**，不能假设。
2. **混淆短名**：`AuthSession#b` / `#h` / 字段 `a` 这类名字在不同 XMSF 版本会变，所以 `XmsUnlockHook` 全部按名查找 + 失败回退。
3. **多个模块共存**：HyperIsland 如果也装在设备上，两边都会 hook SystemUI，可能互相覆盖（libxposed 对同一方法二次 hook 是覆盖）。**同机不建议同时启用**。
4. **`hyperisland_kit` 许可不明**：AAR 未附 LICENSE。要么确认，要么继续用手写 JSON。
5. **体量**：全量搬进来会让 APK 从 7.9 MB 涨到 20 MB+，且我们用的是 R8 收缩，需确认 keep 规则。
