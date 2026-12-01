> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 超级岛模块 · Hook 锚点总表（全部本地实证）

> 本文是给写代码用的。每条锚点都有：所在 APK + 类全名 + 方法原型 + 返回类型 + hook 后应返回什么。
> 全部由本地自写 dex 解析器从 `method_ids` / `proto_ids` 逐字读出，不是猜的。
> 验证方式：`tools/DexMethod.java`（按方法名反查）与 `tools/DexClass.java`（按类 dump）。

---

## 0. 一轮分流：你要做的是两件事

| 目标 | 归到哪一层 | 必须注入的进程 |
|---|---|---|
| 「让岛更好看」「自己画岛」 | **voiceassist**（小爱）进程内 | `com.miui.voiceassist` |
| 「让更多应用上岛」（SDK/第三方） | **SystemUI** + 插件 | `com.android.systemui` |
| 两者都要 | 两处都注入 | 两个进程 |

**只注入 voiceassist 就能上任意应用**（本项目已验证，`d.notify` 不查白名单）。
**要给别的 App 开 SDK 通道**，才必须碰 SystemUI。

---

## A. voiceassist 侧（改外观 / 自己发岛）

### A1. 上岛调用链

```java
// Context
com.xiaomi.voiceassistant.n0.getContext() → Context

// DI
com.xiaomi.voiceassistant.n02.e.fromApplication(Context, Class) → Object
co1.a.memorySceneIslandManager() → com.xiaomi.voiceassistant.memory.island.d
co1.a.memoryIslandManager()      → com.xiaomi.voiceassistant.memory.island.b
co1.a.memorySceneConfigRepository() → com.xiaomi.voiceassistant.memory.island.n

// 正式岛（取餐码样式）
memory.island.d.notify(Context, Agent$SuperIsland, PendingIntent, Function2, Function0) → u82.i2
memory.island.d.notify$default(...; I; Object) → u82.i2        // 官方用这个，mask=12
memory.island.d.cancel(Context, int) → void

// 轻岛（样式最自由，不依赖 scene config）
memory.island.b.showRememberedIsland(Context, String title, String summary,
        String jumpUrl, boolean isIslandFloat, Integer timeoutSeconds, Function0) → void
memory.island.b.showRecognitionIsland(Context, String, boolean, Function0) → void
memory.island.b.isIslandSupported() → boolean
```

### A2. `Agent$SuperIsland`（POJO，7 个链式 setter）

```java
com.xiaomi.ai.api.Agent$SuperIsland
  <init>()V
  setTitle(String)        → 自己     // 码号，多码用英文逗号
  setContent(String)      → 自己     // 主文案
  setSubtitle(String)     → 自己     // 副文案
  setScene(String)        → 自己     // 6 个场景值之一
  setBrandName(String)    → 自己     // 48 品牌严格等值；可空
  setProductNames(List)   → 自己     // 商品名 → 产品图标
  setActions(Map)         → 自己     // 动作按钮
```

**场景值（传错静默丢弃）**
```
pickup_food / pickup_drink / delivery / queue / locker / calendar
```

### A3. 改外观的两条路

**路 1：自定义 `MemoryBrand`（推荐，改配色 / 图标）**

```java
com.miui.voiceassist.data.entities.MemoryBrand
  // 14 个字段，见 01-anchors-confirmed.md §5
  brandId / brandName / brandIconUrl / productIconUrls
  titleTextColor / titleTextColorDark
  contentTextColor / contentTextColorDark
  subtitleTextColor / subtitleTextColorDark
  buttonBgColor / buttonBgColorDark / buttonTextColor / rearBgColor

// 用 brand 生成 island JSON
memory.island.d.g(Context, String, memory.island.c, MemoryBrand, int, long) → JSONObject
memory.island.d.i(Context, String, memory.island.c, MemoryBrand, int) → JSONObject
```

**路 2：完全自绘（`RemoteViews`，最高自由度）**

```
miui.focus.rv             主视图
miui.focus.rv.tiny        迷你态
miui.focus.rv.tinyNight   迷你态暗色
miui.focus.rv.fullAod     AOD 全屏
miui.focus.rvNight / rvAod / rvBar
miui.focus.rv.deco.port / .land / .night
```

配合 `miui.focus.param.custom` + `miui.focus.hasCustomBg` / `isSolidBg` / `transparentBg` / `normalHeight`。
⚠ SystemUI 侧对 RemoteViews 有包归属约束（`FocusNotifPreHandler.applyRemoteView` / `getRemoteViewsContext`），需真机验证跨包是否放行。

### A4. 触发侧（复刻三指上滑）

```java
com.xiaomi.voiceassistant.VoiceService
  onStartCommand(Intent, int, int) → int
  processIntent(Intent) → void
  triggerMemoryWithScreenshot(String, String) → void
  handleMemoryIntent(String, String) → void
```

---

## B. SystemUI 侧（让任意应用上岛）

> **⚠ 本节已按本轮静态实证大改（2026-11 复核）。** 旧版把 B1 的 int 方法与插件 `canShowFocus`
> 列成「准入四闸门」，实为**无效锚点**（全仓库调用点扫描证明它们不参与上岛）。
> 完整证据： [`07-callchain-evidence.md`](07-callchain-evidence.md)。
> **真正有效的锚点见 B0。**

### B0. 真正有效的准入锚点（本轮结论）

插件 ClassLoader 上，按 `名字 + 返回类型` 精确筛选：

```java
// ★ 唯一真正生效的「设置白名单」闸门
Lmiui.systemui.notification.NotificationSettingsManager;  ::  canCustomFocus(Ljava/lang/String;)Z     → true
//   ↑ 只对「带 miui.focus.rv」的自绘路径生效（fetchAuthResult 第 ④ 支）

// ★ 插件侧资格查询（走 Provider，读 <pkg>_focus）
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  canShowFocus(Landroid/content/Context;Ljava/lang/String;Landroid/service/notification/StatusBarNotification;)Z  → true
//   ↑ 覆盖 buildNoParamsFocusNotification(:347)、isNoPermission(:1585)、addDynamicIslandView(:374) 三处

// ★ 签名校验（只覆盖「无 miui.focus.rv」的纯 JSON 路径）
Lmiui.systemui.notification.focus.SignatureChecker;  ::  checkSignatures(Ljava/lang/String;)Z                                        → true
Lmiui.systemui.notification.focus.SignatureChecker;  ::  checkSignatures(Landroid/content/pm/PackageManager;Ljava/lang/String;Ljava/util/Set;)Z  → true
```

三者**互不重叠**，覆盖的代码路径如下（`FocusNotificationController.fetchAuthResult:512-547`）：

| 通知形态 | 需要的锚点 |
|---|---|
| 无 `miui.focus.rv`，只有 `miui.focus.param` | `canShowFocus` + `checkSignatures`（失败还会进 `AuthManager`） |
| 有 `miui.focus.rv` | `canShowFocus` + `canCustomFocus`（**不经** `checkSignatures`） |

### B1. 主 APK 的焦点状态查询（★ 不是闸门，不要 hook）

```java
com.miui.systemui.notification.NotificationSettingsManager
  canShowFocusState(Context, String) → int              ← 只有 NotificationStatImpl 调用（统计）
  canShowFocusStateApp(Context, String) → int           ← SystemUI 内零调用，仅 Provider 暴露
  canShowFocusMediaState(Context, String) → int         ← NotificationStatImpl + Provider
  isInSupportBlockFocusXmsList(String) → boolean        ← 只被上面这些统计方法内部调用
  getFocusState(SharedPreferences, String) → int        ← 返回值语义：-1 未设置 / 0 关 / 1 开
  setShowFocus(Context, String, boolean) → void         ← Provider setShowFocus 用，会写 prefs
  setShowFocusMediaState(Context, String, int) → void
```

**签名逐字确认（可放心写，但 hook 了不改变上岛结果）：**

```
Lcom.miui.systemui.notification.NotificationSettingsManager;  ::  canShowFocusState(Landroid/content/Context;Ljava/lang/String;)I
Lcom.miui.systemui.notification.NotificationSettingsManager;  ::  canShowFocusStateApp(Landroid/content/Context;Ljava/lang/String;)I
Lcom.miui.systemui.notification.NotificationSettingsManager;  ::  canShowFocusMediaState(Landroid/content/Context;Ljava/lang/String;)I
Lcom.miui.systemui.notification.NotificationSettingsManager;  ::  isInSupportBlockFocusXmsList(Ljava/lang/String;)Z
Lcom.miui.systemui.notification.NotificationSettingsManager;  ::  setShowFocus(Landroid/content/Context;Ljava/lang/String;Z)V
```

> **返回 int 就别返 boolean**，类型不符会被 libxposed 拒绝。
> 但请注意：**hook 成 1 只影响设置页/统计页显示，不影响岛是否出现。**

### B2. 插件侧其它已验证签名（`MIUISystemUIPlugin.apk` → `classes2.dex`）

**签名校验**

```
Lmiui.systemui.notification.focus.SignatureChecker;  ::  checkSignatures(Ljava/lang/String;)Z                                        ← hook 返回 true（首选，参数最简单）
Lmiui.systemui.notification.focus.SignatureChecker;  ::  checkSignatures(Landroid/content/pm/PackageManager;Ljava/lang/String;Ljava/util/Set;)Z   ← 私有重载，被上面那个内部调用；hook 公开那个即可
```

> `checkSignatures(String)` 的调用点是 `FocusNotificationController.java:528`，**唯一一处**。
> 并且它在 `!hasCustomFocusView(sbn)` 分支内——带 `miui.focus.rv` 的通知不走这里。

**插件版 NotificationSettingsManager**

```
Lmiui.systemui.notification.NotificationSettingsManager;  ::  canShowFocus... / canCustomFocus...      ← hook 返回 true
```
（boolean 版本，与主 APK 的 int 版本不同！运行时用 `getDeclaredMethods()` 按名字+返回类型筛选）

**参数解析入口（观察 / 篡改都在这）**

```
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  parseFocusParam(Context, StatusBarNotification, String, FocusNotificationContent) → JSONObject
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  parseFocusParamObject(Context, StatusBarNotification, String) → JSONObject
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  parseCustomIslandData(StatusBarNotification) → String
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  hasCustomFocusView(StatusBarNotification) → boolean
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  hasIslandData(StatusBarNotification) → boolean
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  isSupportFocusNotification(Context) → boolean
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  canShowFocus(Context, String, StatusBarNotification) → boolean      ← ★ 插件里的二次闸门
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  canShowFocusCallKit(Context, String, int) → boolean
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  call(Context, String, Bundle) → Bundle                          ← ★ provider 通道封装
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  resetAllParam(Bundle) → void
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  resetParam(Bundle, String) → void
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  getOS1Template() → Map
Lmiui.systemui.notification.focus.FocusNotifUtils;  ::  getMaxSeq() → LinkedHashMap
```

**`FocusNotifUtils.canShowFocus` 是插件侧唯一真正的资格查询点**，它内部只有一次 Provider 调用：

```java
// FocusNotifUtils.java:230-245  【本轮实证】
ContentResolver.call(Uri.parse("content://statusbar.notification"), "canShowFocus", null, bundle{package})
→ 返回 Bundle 的 "canShowFocus" 字段
```

而 Provider 侧的实现是 `getFocusState(prefs, "<pkg>_focus") != 0`（`NotificationProvider.java:195-198`）【实证】，
**未设置时 `-1 != 0` → true**。所以：

> 这个锚点不是「把不允许的改成允许」，而是「把用户显式关掉的改回允许」。
> 对绝大多数从未设置过焦点开关的第三方 App，它本来就返回 true，**不需要 hook 也能过**。

它**不包含签名逻辑**（旧文档写「把设置白名单 + 签名都收在内部」是错误的）。
`SignatureChecker` 是 `fetchAuthResult` 里独立的一次调用，与 `canShowFocus` 无嵌套关系。

**控制器（只观察，用来排错）**

```
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  onNotificationPosted(StatusBarNotification, Context, Context, NotificationProvider) → boolean
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  fetchAuthResult(Context, StatusBarNotification, String, Bundle, InflateAndAuthCallBack) → void   ← ★ 鉴权总入口（4 分支，见 B0）
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  parseIslandData(StatusBarNotification, FocusNotificationContent) → String
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  addDynamicIslandView(FocusNotificationContent, StatusBarNotification) → void
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  updateDynamicIslandView(FocusNotificationContent, StatusBarNotification, boolean) → void
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  setUpDynamicIslandDataBundle(StatusBarNotification) → Bundle
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  needExtendLifetime(String) → boolean
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  removeByPkg(String, boolean) → void
Lmiui.systemui.notification.focus.FocusNotificationController;  ::  refreshPromotedNotifications() → void
```

**预处理（inflate / RemoteViews）**

```
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  onNotificationPosted(StatusBarNotification, boolean, Context, Context, FocusNotificationContent, InflateAndAuthCallBack, NotificationProvider) → boolean
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  buildParamsFocusNotification(StatusBarNotification, JSONObject, Context, Context, String, boolean, FocusNotificationContent, InflateAndAuthCallBack, NotificationProvider) → boolean
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  buildNoParamsFocusNotification(StatusBarNotification, String, Context, Context, boolean, FocusNotificationContent, InflateAndAuthCallBack, NotificationProvider) → boolean
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  fillParamsFocusNotification(Context, Context, StatusBarNotification, JSONObject, boolean, boolean, FocusNotificationContent, InflateAndAuthCallBack, NotificationProvider) → boolean
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  fillCustomViewNotifiParams(StatusBarNotification, Context, JSONObject, Notification, Bundle) → void
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  createCustomView(StatusBarNotification, Context, Context, boolean, FocusNotificationContent, JSONObject, NotificationProvider, InflateAndAuthCallBack) → void
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  applyRemoteView(RemoteViews, Context, ViewGroup, ViewApplyCallback) → CancellationSignal
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  applyRemoteViewSync(RemoteViews, Context, ViewGroup) → View
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  isNoPermission(Context, Bundle, JSONObject, String, StatusBarNotification) → boolean      ← 内部再查一次 canShowFocus；false 时 resetAllParam 清岛参数
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  handleAodAndStatusBar(Notification, Context, JSONObject) → void
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  handleProgressStyle(Context, Bundle, StatusBarNotification, boolean) → void
Lmiui.systemui.notification.focus.FocusNotifPreHandler;  ::  handleLiveUpdateNotificationLayout(Context, StatusBarNotification, View, View) → void
```

> `isNoPermission` 不是「最终闸门」，而是 `canShowFocus` 结果的**二次使用者**：
> `:1584 if (canShowFocus(...)) return false;` —— 它的返回值只决定「要不要清参数」，
> 真正的判定仍然在 `canShowFocus`。所以 hook `isNoPermission` 返回 false 也可以达到同样效果，
> 但**hook `canShowFocus` 更直接、覆盖点多 1 处**（`addDynamicIslandView:374` 也用它）。

**模块级参数校验（每个 moduleV3 都声明了，但不构成准入）**

```
Lmiui.systemui.notification.focus.moduleV3.ModuleViewHolder;  ::  checkParams(Template) → void
Lmiui.systemui.notification.focus.moduleV3.ModuleImageTextImViewHolder;  ::  checkParams(Template) → void
Lmiui.systemui.notification.focus.moduleV3.ModuleNewImageTextViewHolder;  ::  checkParams(Template) → void
Lmiui.systemui.notification.focus.moduleV3.ModuleCoverViewHolder;  ::  checkParams(Template) → void
... 共 16 个 moduleV3/Module*ViewHolder 都声明了 checkParams(Template)V（本轮 DexMethod 全量反查）
```
对应异常 `Lmiui/systemui/notification/focus/FocusParamsException;`（只有 2 个构造器，无其它成员）

> **`FocusParamChecker` 已彻底排除**：本轮 `DexMethod` 全量反查确认该类**只有一个 `<init>()V`**，
> 是空壳类。`checkParams` 都在 16 个 ViewHolder 上，且它们是 `templateV3` 渲染期的参数合法性检查，
> 与「能不能上岛」无关。

### B3. Provider 通道（不用注入也能诊断）

```
com.android.systemui.statusbar.notification.NotificationProviderPublic
  authority: miui.statusbar.notification.public     exported, 无权限
  call("canShowFocus", pkg, null) → Bundle

com.android.systemui.statusbar.notification.NotificationProvider
  authority: keyguard.notification / statusbar.notification / com.miui.notification.notificationUsage
  权限: com.android.systemui.permission.NOTIFICATION
  call("canShowFocus" | "canShowFocusState" | "canShowFocusStateApp" | "canShowAllFocus"
       | "canShowFocusMedia" | "canShowFocusCallKit" | "canFloat" | "canShowFloat"
       | "islandExpanded" | "getIslandExpanded" | "setShowFocus" | "setShowBadge"
       | "canShowBadge" | "getNotificationSettings" | ..., pkg, bundle) → Bundle
```

---

## C. 有效锚点清单（本轮修正：从「四个单点」改为「按路径分组」）

旧版这里写的是「三个一次搞定的单点 + `canShowFocusState*` = 四处全 hook 无死角」。
**该结论已作废**：经全量调用点扫描，`canShowFocusState*` 与插件 `canShowFocus(Context,String)`
没有任何准入调用方，hook 它们对上岛无影响。

真实的覆盖关系（`FocusNotificationController.fetchAuthResult:512-547` + 三个 `canShowFocus` 调用点）：

| 通知形态 | 必经锚点 | 可选锚点 |
|---|---|---|
| `miui.focus.param`（无 `rv`） | `FocusNotifUtils.canShowFocus`<br>`SignatureChecker.checkSignatures(String)` | `AuthManager.auth(...)`（签名不过时才会走到） |
| `miui.focus.rv`（自绘） | `FocusNotifUtils.canShowFocus`<br>`NotificationSettingsManager.canCustomFocus(String)` | — |

**结论**：
- **只做纯 JSON 上岛** → hook `canShowFocus` + `checkSignatures` 两个就够。
- **只做自绘上岛** → hook `canShowFocus` + `canCustomFocus` 两个就够（**不需要** `checkSignatures`）。
- 想「全路径无死角」→ 三个都 hook（`canShowFocus`、`checkSignatures`、`canCustomFocus`），
  **不需要**碰 `canShowFocusState*`、`isInSupportBlockFocusXmsList`、插件 `canShowFocus(Context,String)`。

---

## D. 插件 ClassLoader（必须解决的前置问题）

插件类在**独立 ClassLoader**，SystemUI 主 Loader 上 `loadClass` 拿不到。
**但插件不是独立进程**：本轮 `capture/ps.txt`/`ps2.txt`（960 行）里没有 `miui.systemui.plugin` 进程，
`MIUISystemUIPlugin.apk` 的 manifest 组件也没有 `android:process` 声明。
所以 LSPosed scope **只需勾 `com.android.systemui`**。

正确做法：hook 插件实例创建点，事后取 Loader。

```java
// SystemUI 主 APK 侧
com.android.systemui.shared.plugins.PluginInstance$PluginFactory
  createPluginContext(...)  → 方法名匹配，可能有多个重载，全部 hook
```

在 **after** 回调里：
```java
Object result = chain.proceed();                 // after
ClassLoader pcl = (result instanceof Context) ? ((Context) result).getClassLoader() : null;
if (pcl != null) pcl.loadClass("miui.systemui.notification.focus.SignatureChecker");
```

HyperIsland 的原始写法（可对照）：`_hi/HyperIsland-main/android/app/src/main/kotlin/io/github/hyperisland/xposed/hook/SystemUI/extensions/UnlockAllFocusHook.kt:52-75`。

兜底：如果 `createPluginContext` 时机太早拿不到目标类，改用**懒加载 + 首次调用时补 hook**：
先 hook 主 APK 里任何一定会被插件实例调用的方法，在 intercept 里拿
`chain.getThisObject().getClass().getClassLoader()` —— 不依赖插件生命周期。
HyperIsland 另有 `HookUtils.hookDynamicClassLoaders()` 把所有 `BaseDexClassLoader` 构造器都 hook 一遍，
用 `Class.forName` 试探「这个 loader 能不能加载超级岛类」，是最暴力也最保险的兜底。

---

## E. 真机验证命令（不写代码也能验）

> ⚠ 本节命令**全部未在本机执行**（`adb devices -l` 本轮仍为空）。
> 命令形态已按 `NotificationProvider.call` 的 switch 分支与 manifest 权限逐字核对，但**实际输出未取得**。

```bash
# 1. 功能开关（三个独立判定，不要混）
adb shell getprop persist.sys.feature.island                 # 主 APK DynamicFeatureConfig，默认 true
adb shell getprop persist.sys.feature.xms.switcher           # 为 1 时完全跳过 SignatureChecker
adb shell settings get system notification_focus_protocol    # ★ 插件总开关，必须 > 0

# 2. 某应用当前的焦点状态（-1 未设置 / 0 关 / 1 开）
adb shell su -c "content call --uri content://keyguard.notification --method canShowFocusState --arg com.example.app"
adb shell su -c "content call --uri content://keyguard.notification --method canShowFocusStateApp --arg com.example.app"

# 3. 写用户级焦点开关（持久；只改 prefs，不改签名白名单）
adb shell su -c "content call --uri content://keyguard.notification --method setShowFocus --arg com.example.app --extra value:z:true"

# 4. 焦点判定日志（插件 TAG = miui.systemui.notification.focus.Const.TAG）
adb logcat -s FocusNotifUtils:* FocusCoordinator:* FocusNotificationController:*

# 5. 模块日志
adb logcat -s AutoIslandPro:*
```

> **不要再用** `settings put secure focus_notifs ...`：该 key 由 SystemUI 的 `FocusCoordinator`
> 自己维护，手工写入只影响 system_server 的分组行为，不影响上岛（见 `06-services-focus-whitelist.md`）。

---

## F. 版本脆弱性速查

| 锚点 | 混淆名？ | 升级易变性 | 是否有效闸门 |
|---|---|---|---|
| `FocusUtils.isFocusNotification(Notification)` | 否（真名） | 低 | ★ **是**（主 APK 判定层） |
| `FocusNotifUtils.canShowFocus` | 否 | 低 | ★ **是** |
| `SignatureChecker.checkSignatures` | 否 | 低 | ★ **是**（仅纯 JSON 路径） |
| `NotificationSettingsManager.canCustomFocus`（插件） | 否 | 低 | ★ **是**（仅自绘路径） |
| `FocusNotifUtils.parseFocusParam` | 否 | 低 | 观测点，不是闸门 |
| `FocusNotifPreHandler.isNoPermission` | 否 | 低 | 次级使用者，不是独立闸门 |
| `NotificationSettingsManager.canShowFocusState*`（主 APK） | 否 | 低 | ✗ **不是闸门**（统计用） |
| `NotificationSettingsManager.canShowFocus(Context,String)`（插件） | 否 | 低 | ✗ **零调用** |
| `FocusParamChecker` | 否 | — | ✗ **空壳类，只有构造器** |
| `co1.a` / `n02.e` / `n0` | **是** | 高（小爱每次升级都可能变） | voiceassist 侧 |
| `memory.island.d` / `b` | 部分 | 中 | voiceassist 侧 |
| `yg1.p` | **是** | 高 | voiceassist 侧 |

**结论：SystemUI 侧全是真名，稳定；voiceassist 侧混淆名多，必须维护候选表 + 失败回落。**

---

## G. 取证记录

本文件所有签名由以下命令产出（可复现）：

```powershell
cd D:\自动上岛\tools
# 按方法名反查（最可靠）
java DexMethod.java "..\apk\MiuiSystemUI.apk" "^(canShowFocus|canShowFocusState|canShowFocusStateApp|isInSupportBlockFocusXmsList|getFocusState|setShowFocus|canCustomFocus)"
java DexMethod.java "..\apk\MIUISystemUIPlugin.apk" "^(checkSignatures|checkParams|validateParams|parseFocusParam|isFocusNotification|isSupportFocus)$"
java DexMethod.java "..\apk\MIUISystemUIPlugin.apk" "^.{0,60}$" "Lmiui\.systemui\.notification\.focus\.FocusNotifUtils;"
java DexMethod.java "..\apk\MIUISystemUIPlugin.apk" "^.{0,60}$" "Lmiui\.systemui\.notification\.focus\.FocusNotificationController;"
java DexMethod.java "..\apk\MIUISystemUIPlugin.apk" "^.{0,60}$" "Lmiui\.systemui\.notification\.focus\.FocusNotifPreHandler;"

# 全量反编译后 grep（本轮新增，替代慢速 dex 扫描）
tools\jadx-lead\bin\jadx.bat --no-res --no-inline-anonymous -d capture\jadx_sui_pkg apk\MiuiSystemUI.apk
tools\jadx-lead\bin\jadx.bat --no-res -d capture\jadx_plugin_pkg apk\MIUISystemUIPlugin.apk
Get-ChildItem capture\jadx_plugin_pkg\sources -Recurse -Filter *.java | Select-String -Pattern '\.canShowFocus\('
Get-ChildItem capture\jadx_sui_pkg\sources -Recurse -Filter *.java | Select-String -Pattern 'canShowFocusState(App)?\('

# 字符串→方法 反查（本轮新增工具）
java StrRef.java "..\apk\framework\miui-services.jar" focus_notifs updatable_focus_notifs
```
