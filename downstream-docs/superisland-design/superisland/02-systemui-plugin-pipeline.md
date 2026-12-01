> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# SystemUI 插件侧 · Focus 渲染管线全解（本地静态分析实证）

> 反编译对象：`apk/MIUISystemUIPlugin.apk`（25MB，2 个 dex）
> 工具：自写 `tools/DexScan.java`（无依赖 dex 解析器，JDK 单文件运行）
> 所有类名/方法名/JSON key 均为**字符串表逐字读出**，非推测。

---

## 1. 插件里到底有什么（包结构）

整个超级岛渲染引擎全在 **插件** 里，不在 SystemUI 主 APK：

```
miui/systemui/notification/focus/                    ← 主引擎（~120 个类）
├─ FocusNotificationController          控制器：注册、增删岛、观察
├─ FocusNotifPreHandler                 预处理：解析参数、inflate、RemoteViews
├─ FocusNotifUtils                      工具：seq、maxSeq
├─ FocusParamChecker                    类存在；JADX 1.5.3 输出只有空类声明和构造器，未发现校验方法
├─ FocusParamsException                 类名存在；与 FocusParamChecker 的实际调用关系未确认
├─ FocusIconCache                       图标缓存
├─ FocusNotificationContentImpl         内容接口实现
├─ SignatureChecker                     ★ OS4 签名校验
├─ SignatureChecker$toSHA256$1           → 说明按 SHA256 比对签名
├─ SignatureChecker$sysUISignature$2     → SystemUI 自身签名作为基准
├─ ExtendLifetimeController             岛存活期延长
├─ HideDeletedFocusController           被删通知的岛隐藏
├─ Const                                 常量池（Param / Scene / Module / Template / DynamicIsland / Actions / AnimType / Pkg / Provider）
├─ model/                                数据模型（19 个）
│   ├─ Template / BaseInfo / PicInfo / TextAndColorInfo
│   ├─ IconTextInfo / ImageTextInfo / HighlightInfo / HighlightInfoV3
│   ├─ ProgressInfo / MultiProgressInfo / TimerInfo / HintInfo
│   ├─ ActionInfo / AnimIconInfo / AnimTextInfo / BgInfo / CoverInfo / ChatInfo
│   └─ CompetitionIconTextInfo
├─ moduleV3/                             ★ 岛内可视模块（可自由组合）
│   ├─ ModuleViewHolder（基类） / ModuleViewHolderAdapter
│   ├─ ModuleTextViewHolder / ModuleTinyTextViewHolder / ModuleDecoPortTextViewHolder …
│   ├─ ModuleButtonViewHolder / ModuleTextButtonViewHolder / ModuleTextButton4/5ViewHolder
│   ├─ ModuleProgressViewHolder / ModuleMultiProgressViewHolder
│   ├─ ModuleImageTextImViewHolder / ModuleImageTextHighlightViewHolder
│   ├─ ModuleMarkViewHolder / ModuleMarkTextImageViewHolder
│   ├─ ModuleCoverViewHolder / ModuleCompetitionIconTextViewHolder
│   ├─ ModuleAnimationTextViewHolder / ModuleTinyAnimationTextViewHolder
│   ├─ ModuleBackgroundViewHolder / ModuleTinyBackgroundViewHolder
│   └─ （每个都有 Port/Land/Tiny/Deco 变体，共 40+ 个）
├─ template/                            旧模板（V2）
│   ├─ FocusTemplate / TemplateBase / TemplateBaseProgress
│   └─ TemplateRevert / TemplateRevertOversize / TemplateRevertProgress
└─ templateV3/                          ★ 新模板（V3，当前主用）
    ├─ TemplateFactoryV3 / TemplateBuilderV3
    ├─ TemplateDecoBuilderV3 / TemplateDecoLandBuilderV3
    └─ TemplateTinyBuilderV3
```

另外还有独立包：

```
miui/systemui/dynamicisland/            UI 层（动画、Binding、View 持有者）
├─ databinding/DynamicIslandModule*Binding   ← 40+ 个 ViewBinding，对应每种模块
└─ *IslandMonitor / *IslandController
```

> **当前已确认**：`SignatureChecker` 负责签名判定；`NotificationSettingsManager` 与 `FocusNotifUtils.canShowFocus` 参与资格查询。参数解析由 `FocusNotifUtils` 完成；`FocusParamChecker` 在本机 JADX 结果为空类，职责未确认，不能列作准入 hook 点。外观和组件布局主要由 `moduleV3` / `templateV3` 数据驱动。**

---

## 2. `param_island` 的 19 个 JSON key（插件字符串表逐字确认）

```
param_island            岛参数根
business                业务标识（如 memory）
protocol                协议版本（1）
scene                   场景（template_v2 等）
isShowNotification      是否同时发通知
enableFloat             是否允许悬浮
islandFirstFloat        是否优先悬浮
updatable               是否可更新
reopen                  重开行为（"reopen"）
islandProperty          岛类型：0=中转/轻岛  1=正式岛  2=常驻/特殊（新发现）
islandPriority          优先级
islandTimeout           展示秒数
expandedTime            展开保持秒数
highlightColor          高亮色
bigIslandArea           大岛区域
smallIslandArea         小岛区域
baseInfo                基础信息
decoInfo                装饰信息
aodPic                  AOD 图标
tickerPic               状态栏滚动图标
```

补充（同一常量池里出现的相关 key）：

```
tickerPicDark           滚动图标暗色版
aodTitle                AOD 标题
appContentDescription   无障碍描述
actionIcon              动作图标
```

---

## 3. 岛内可视模块的完整清单（决定"能放什么"）

从 `moduleV3/` 的类名 + `Const$Module` 常量，可放置的模块类型有：

| 模块 | 类 | 作用 |
|---|---|---|
| 纯文本 | `ModuleTextViewHolder` | 单行文字 |
| 动画文字 | `ModuleAnimationTextViewHolder` | 逐字/滚动动画文字 |
| 图标 + 文字 | `ModuleImageTextImViewHolder` | 左图标右文字 |
| 图标文字（高亮） | `ModuleImageTextHighlightViewHolder` | 文字带高亮背景 |
| 标记 | `ModuleMarkViewHolder` | 角标/标记 |
| 标记 + 图文 | `ModuleMarkTextImageViewHolder` | 标记和图文组合 |
| 按钮 | `ModuleButtonViewHolder` | 图标按钮 |
| 文字按钮 | `ModuleTextButtonViewHolder` | 文字按钮 |
| 文字按钮×4/×5 | `ModuleTextButton4ViewHolder` / `5ViewHolder` | 多按钮并排 |
| 进度条 | `ModuleProgressViewHolder` | 单进度 |
| 多段进度 | `ModuleMultiProgressViewHolder` | 分段进度（如充电多阶段） |
| 封面 | `ModuleCoverViewHolder` | 大图封面（音乐专辑等） |
| 背景 | `ModuleBackgroundViewHolder` | 自定义背景层 |
| 竞争图标文字 | `ModuleCompetitionIconTextViewHolder` | 双图标竞技（如球赛比分） |

每种都有 **Port（竖屏）/ Land（横屏）/ Tiny（迷你）/ Deco（装饰）** 四个变体 → 共 40+ 个 ViewHolder。
对应 40+ 个 `DynamicIslandModule*Binding`。

**这是"让岛更好看"的物理上限**：想放视频、想放自定义 Canvas，得走 `RemoteViews`（`miui.focus.rv*`），那是完全自绘的逃生舱。

---

## 4. 模型字段（`model/` 包，JSON 结构对照）

```
Template
├─ baseInfo: BaseInfo
│   ├─ title / content / subContent
│   ├─ colorSubContent / colorSubContentDark
│   ├─ iconTextInfo: IconTextInfo { title, content, subContent, animIconInfo }
│   ├─ picInfo: PicInfo { type, pic, autoplay }
│   └─ textInfo: TextAndColorInfo { title, showHighlightColor }
├─ bigIslandArea
│   ├─ imageTextInfoLeft  { type, textInfo{title}, picInfo{type,pic} }
│   ├─ imageTextInfoRight { type, textInfo{title}, picInfo }
│   └─ textInfo            { title, showHighlightColor }
├─ smallIslandArea { picInfo { type, pic } }
├─ actions: [ ActionInfo { actionIcon, ... } ]
├─ progressInfo / multiProgressInfo
├─ timerInfo / hintInfo / bgInfo / coverInfo / chatInfo
├─ highlightInfo / highlightInfoV3
├─ animIconInfo { src, type } / animTextInfo
└─ competitionIconTextInfo
```

**`PicInfo.type` 的取值**（从字符串表与模板 JSON 实证）：

| type | 含义 | `pic` 值的来源 |
|---|---|---|
| `1` | APK 资源名 | 如 `ic_logo_mcdonalds`（需在 `miui.focus.pics` Bundle 里提供 Bitmap/Icon） |
| `2` | 内置图标/动画 | 如 `doubleCharge` |
| `3` | 插件内置系统图 | 如 `miui.focus.pic_liveupdate`、`miui.focus.pic_ticker_pic`、`flash_light_icon` |
| `7` | 小爱动画资源 | 如 `xiaoai_thinking`（`autoplay: true`） |

---

## 5. `islandProperty` 的取值（本轮复核：语义仍未确认）

本地文档里原来只记了 `0`（中转）和 `1`（正式）。插件模板字符串里额外读到 `2`：

```json
"islandProperty": 2,
"bigIslandArea": {"imageTextInfoLeft": {"type": 1, "picInfo": {"type": 3, "pic": "flash_light_icon"}}},
"smallIslandArea": {"picInfo": {"type": 3, "pic": "flash_light_icon"}}
```

`islandProperty=2` 出现在一个手电筒相关模板字符串中。

**本轮复核结果**：`Const` 里只有 `ISLAND_PROPERTY_ONCE = 0` 和 `KEY_ISLAND_PROPERTY = "islandProperty"`，
**没有 `1` / `2` 的常量定义，也没有枚举类**。全量反编译后 grep `islandProperty` 只找到构造 JSON 的写入点
（`FocusNotifUtils.parseCustomIslandData:339`、`parseOS1DefaultIslandData:382`、`parseOS2DefaultIslandData:452`，
以及 HyperIsland 的手写 JSON），**没有任何读取分支**（即没有 `switch(islandProperty)` 或 `if (... == 2)`）。

**结论：`islandProperty` 的语义无法从本机静态代码确认，不要按「0=中转/1=正式/2=常驻」当结论使用。**
目前只能确认：不写它时，`parseCustomIslandData` 与两个 `parseOSxDefaultIslandData` 的默认值都是 `1`。

---

## 6. 参数校验相关（本轮已彻底排除）

`MIUISystemUIPlugin.apk` 里存在这几个类：

- `miui.systemui.notification.focus.FocusParamChecker`
- `miui.systemui.notification.focus.FocusParamsException`
- `miui.systemui.notification.focus.moduleV3.ModuleViewHolder` 及其 15 个子类的 `checkParams(Template)`

### 6.1 `FocusParamChecker` 是空壳类（本轮 DexMethod 全量确认）

```
Lmiui.systemui.notification.focus.FocusParamChecker;   ::  <init>()V        ← 唯一的成员
Lmiui.systemui.notification.focus.FocusParamsException; ::  <init>()V
Lmiui.systemui.notification.focus.FocusParamsException; ::  <init>(Ljava/lang/String;)V
```

**该类没有任何方法**，`checkParams` / `validateParams` 都不在它身上。旧文档建议 hook 它是错的。

### 6.2 `checkParams` 基类实现是空方法，且插件内无外部调用点

基类（`capture/jadx_plugin_pkg/.../moduleV3/ModuleViewHolder.java:768-770`）【实证】：

```java
public void checkParams(Template template) {
    l.f(template, "template");     // 只有 Kotlin 非空断言，然后直接返回
}
```

子类都是 `super.checkParams(template);` + 自己的字段校验。

**外部调用点扫描结果：零**。全量反编译后 `grep '\.checkParams\('` 排除 `super.checkParams` 后，
在 6882 个 .java 中**没有任何一处**调用。它们只在 `checkParams(Template)V` 的声明与 `super` 调用里出现。

**结论：`checkParams` 不构成准入闸门，也不是我方可用的 hook 点。不要实现旧文档里的 H6。**

### 6.3 参数不合法时的真实行为

不是「被 checkParams 拦下」，而是抛 `FocusParamsException` 后由 `FocusNotifPreHandler` 接住：

```java
// createCustomView 外层（:357-362）
} catch (Exception e2) {
    Log.e(TAG, "createCustomView has some exception: " + e2.getMessage());
    cancelCustomViewInflation(statusBarNotification.getKey());
    inflateAndAuthCallBack.onInflateFailed(statusBarNotification.getKey(), focusNotificationContent);
    return false;
}
```

即：**参数不对 → `onInflateFailed` → 岛不显示，但不崩**。


## 7. `SignatureChecker` —— OS4 签名校验

类：`miui.systemui.notification.focus.SignatureChecker`
内部类揭示实现：
- `SignatureChecker$sysUISignature$2` → 懒加载 SystemUI 自己的签名
- `SignatureChecker$toSHA256$1` → 把签名转 SHA256
- `SignatureChecker$packageManager$2` → 通过 PackageManager 拿目标包签名
- `SignatureChecker$resultCacheMap$1` → 结果缓存

**判定逻辑【实证】**：`目标包签名 SHA256 ∈ SystemUI 签名 SHA256 集合` → 通过。
也就是说：**只有和 SystemUI 同签名的应用才通过这一步**（官方系统应用）。

关键细节（`SignatureChecker.java:267-283`）：

```java
public final boolean checkSignatures(String packageName) {
    if (getSysUISignature().isEmpty()) {           // SystemUI 自身签名取不到 → 一律 false
        Log.d(TAG, "checkSignatures: " + packageName + " , sysUISignature is invalid");
        return false;
    }
    if (this.resultCacheMap.containsKey(packageName)) return this.resultCacheMap.get(packageName);  // 缓存上限 50
    boolean z = checkSignatures(getPackageManager(), packageName, getSysUISignature());
    this.resultCacheMap.put(packageName, z);
    return z;
}
```

失败路径（`FocusNotificationController$inflateCallBack$1` 内部类）：
```
onAuthSuccess → 正常上岛
onAuthFailed  → 岛不出现
onInflateSuccess / onInflateFailed → inflate 阶段结果
```

**hook 位置**：`SignatureChecker.checkSignatures(String)` → 强制 `true`。
⚠ **只有两个重载**（`DexMethod` 全量确认）：公开的 `checkSignatures(String)Z` 与私有的
`checkSignatures(PackageManager,String,Set)Z`。公开那个内部会调私有那个，
**只需要 hook 公开的 `checkSignatures(String)`**；但保险起见两个都 hook 也无副作用。

### 7.1 ⚠ 最重要的前提：它只在一条分支里生效

`checkSignatures` 的**唯一调用点**是 `FocusNotificationController.java:528`，
而它位于 `fetchAuthResult` 的 `if (!hasCustomFocusView(sbn))` **分支内部**。

**带 `miui.focus.rv`（RemoteViews 自绘）的通知不会走到 `checkSignatures`**，
它走的是 `canCustomFocus(pkg)`。详见 [`07-callchain-evidence.md`](07-callchain-evidence.md) §4。

---

## 8. 已证实的准入/渲染关系（本轮调用链已追通）

```text
应用通知携带 miui.focus.param 和/或 miui.focus.rv
   ↓
【主 APK】FocusUtils.isFocusNotification(Notification) → mIsFocusNotification
   条件：extras["miui.focus.isFocus"]==true  或  extras["miui.focus.rv"] instanceof RemoteViews
   （miui.focus.param 不参与此判定）
   ↓
【插件】FocusNotificationPluginImpl.onNotificationPosted   ← 插件是 SystemUI 进程内独立 ClassLoader
   ↓
FocusNotificationController.onNotificationPosted (:1023-1109)
   → 过滤：hasCustomFocusView(sbn) || containsKey("miui.focus.param") || isPromotedOngoing
   → focusNotifPreHandler.onNotificationPosted(...)      ← 先 preHandle（解析 + 建模板）
   → fetchAuthResult(...)                                ← 再鉴权（4 分支）
   ↓
FocusNotifPreHandler.onNotificationPosted (:1754-1774)
   → isSupportFocusNotification：Settings.System "notification_focus_protocol" > 0  ← 总开关
   → 两条分支：hasCustomFocusView ? buildNoParamsFocusNotification : buildParamsFocusNotification
   → buildParamsFocusNotification → isNoPermission（内部再查 canShowFocus）→ fillParamsFocusNotification
   → TemplateFactoryV3.createTemplate
   ↓
addDynamicIslandView (:367-509)
   → canShowFocus 再判一次 → DynamicIslandData → windowViewController.addDynamicIslandView
   ↓
DynamicIsland* 视图显示
```

### 8.1 候选 hook 锚点（本轮已用本机签名逐一确认）

| # | 层 | 类 | 方法（完整原型） | 返回 | 是否有效闸门 |
|---|---|---|---|---|---|
| H1 | 主 APK | `com.miui.systemui.notification.NotificationSettingsManager` | `canShowFocusState(Landroid/content/Context;Ljava/lang/String;)I` | int | ✗ 只有统计调用 |
| H2 | 主 APK | 同上 | `canShowFocusStateApp(Landroid/content/Context;Ljava/lang/String;)I` | int | ✗ 零调用 |
| H3a | 插件 | `miui.systemui.notification.NotificationSettingsManager` | `canShowFocus(Landroid/content/Context;Ljava/lang/String;)Z` | boolean | ✗ 零调用 |
| H3b | 插件 | 同上 | `canCustomFocus(Ljava/lang/String;)Z` | boolean | ★ **是**（仅自绘路径） |
| H4 | 插件 | `miui.systemui.notification.focus.SignatureChecker` | `checkSignatures(Ljava/lang/String;)Z` | boolean | ★ **是**（仅纯 JSON 路径） |
| H5 | 插件 | `miui.systemui.notification.focus.FocusNotifUtils` | `canShowFocus(Landroid/content/Context;Ljava/lang/String;Landroid/service/notification/StatusBarNotification;)Z` | boolean | ★ **是**（两条路径都必经） |
| H6 | 插件 | `miui.systemui.notification.focus.FocusNotificationController` | `fetchAuthResult(Landroid/content/Context;Landroid/service/notification/StatusBarNotification;Ljava/lang/String;Landroid/os/Bundle;Lmiui/systemui/notification/focus/InflateAndAuthCallBack;)V` | void | 观测点（鉴权总入口） |
| H7 | 插件 | `miui.systemui.notification.focus.FocusNotifPreHandler` | `isNoPermission(Landroid/content/Context;Landroid/os/Bundle;Lorg/json/JSONObject;Ljava/lang/String;Landroid/service/notification/StatusBarNotification;)Z` | boolean | 次级使用者 |
| H8 | 主 APK | `com.android.systemui.statusbar.notification.utils.FocusUtils` | `isFocusNotification(Landroid/app/Notification;)Z` | boolean | ★ **是**（主 APK 判定层） |

**主 APK 的 int 方法必须按 int 处理；插件 boolean 方法必须按 boolean 处理。**
插件类由 `PluginInstance$PluginFactory.createPluginContext` 创建，**在同进程独立 ClassLoader**（非独立进程，见 §9）。

---

## 9. 插件 ClassLoader 获取方式

**先纠正一个前提**：插件**不是独立进程**。

证据【实证】：
1. 设备进程快照 `capture/ps.txt` / `capture/ps2.txt`（共 960 行）里没有 `miui.systemui.plugin` 进程，
   只有 `com.android.systemui`（pid 6125）与 `com.miui.aod`（pid 31061）。
2. `MIUISystemUIPlugin.apk` 的 manifest 里，所有 activity/service/receiver 都没有声明 `android:process`
   （`py -3 capture/axml.py apk/MIUISystemUIPlugin.apk` 实证）。

所以：**LSPosed scope 只需勾 `com.android.systemui`**；插件类是 SystemUI 进程内的**独立 ClassLoader**。

插件真正加载入口（SystemUI 主 APK 侧）：

```
com.android.systemui.shared.plugins.PluginInstance$PluginFactory
  .createPluginContext(...)  → Context（方法名匹配，可能有多个重载）
```

hook 这个方法的 **after**（`chain.proceed()` 之后），从返回的 `Context` 取 `getClassLoader()`，
再在这个 Loader 上 `loadClass("miui.systemui.notification.focus.SignatureChecker")`。

HyperIsland 的原始写法可对照：
`_hi/HyperIsland-main/android/app/src/main/kotlin/io/github/hyperisland/xposed/hook/SystemUI/extensions/UnlockAllFocusHook.kt:52-75`。

兜底方案（HyperIsland 也用了）：`HookUtils.hookDynamicClassLoaders()` 把
`BaseDexClassLoader` / `PathClassLoader` / `DexClassLoader` / `DelegateLastClassLoader` 的所有构造器都 hook 一遍，
每次构造成功后用 `Class.forName` + 解析 `declaredMethods` 试探「这个 loader 能不能加载目标类」。

> ⚠ 本轮**未验证**：`createPluginContext` 与 SystemUI 通知处理的相对时序。
> 如果插件在 hook 安装前就已经加载完，`createPluginContext` 的 after 回调不会再触发，
> 必须用「懒加载 + 首次调用时补 hook」或 dyn-loader 方案。
> 项目现有实现（`app-root/.../SystemUiHook.java`）是在 `onPackageReady` 里直接 `cl.loadClass(...)` 尝试，
> 这条路径对插件类必然失败（主 Loader 找不到），需要改成上面的做法。

---

## 10. 本次实证的命令（可复现）

```powershell
# 类名扫描
java tools/DexScan.java classes "apk/MIUISystemUIPlugin.apk" "notification/focus"
java tools/DexScan.java classes "apk/MiuiSystemUI.apk" "NotificationSettingsManager"

# JSON key 精确提取
$env:DEXSCAN_ESC="1"
java tools/DexScan.java strings "apk/MIUISystemUIPlugin.apk" '^(islandProperty|islandPriority|islandTimeout|expandedTime|bigIslandArea|smallIslandArea|baseInfo|decoInfo|param_island|scene|enableFloat|updatable|reopen|islandFirstFloat|aodPic|tickerPic|highlightColor|protocol|isShowNotification|business)$'

# 全字符串导出（127887 → 修 bug 后 128067 条）
java tools/DexScan.java strings "apk/MIUISystemUIPlugin.apk" '.' > capture/plugin_allstr.txt

# ★ 本轮新增：全量反编译后按调用点 grep（比 dex 扫描更完整、更快）
tools\jadx-lead\bin\jadx.bat --no-res -d capture\jadx_plugin_pkg apk\MIUISystemUIPlugin.apk
Get-ChildItem capture\jadx_plugin_pkg\sources -Recurse -Filter *.java | Select-String -Pattern '\.canShowFocus\(|\.canCustomFocus\(|checkSignatures\(|\.checkParams\('
```

产物：
- `capture/plugin_allstr.txt`（128067 条字符串）
- `capture/plugin_constparam.txt`（19 个 param 字段）
- `capture/plugin_model_fields.txt`（29 个模型字段）
- `capture/plugin_focus_esc.txt`（focus 相关模板片段）

---

## 11. DexScan.java 的 bug 修复记录

初版 `stringAt` 多读了一个 uleb128（把 `string_data_item` 的 utf16_size 当成两段），
导致每个字符串首字母被吃（`bigIslandArea` → `igArea`），进而 40 个类名全错。

修复：`string_data_item = uleb128 utf16_size + MUTF-8 bytes`，只有一处 uleb128。
修复后类名与官方一致，已用 `NotificationSettingsManager` / `SignatureChecker` 交叉验证。

> 教训：反编译工具自身出错比读错文档更危险 —— 它会让整份报告系统性偏移一字符。
> 交叉验证方法：拿已知正确的类名（如 `com/miui/systemui/notification/NotificationSettingsManager`）反查是否完整匹配。
