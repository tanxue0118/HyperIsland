> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 超级岛模块 · 已确认锚点（本地证据汇总）

> 来源：本工程 `docs/root/*`、`capture/*`、APK 资源、真机 logcat。**只写有证据的**，推测单独标。

---

## 0. 一句话结论（本轮修正版）

超级岛**不是靠「SystemUI 里某个数变成 1」放行的**。真实链路是：主 APK 先用 `FocusUtils.isFocusNotification`
判断「这是不是焦点通知」，插件再用 `FocusNotifUtils.canShowFocus`（走 Provider，读 `<pkg>_focus`，**未设置时默认放行**）
确认资格，最后 `fetchAuthResult` 按「有没有 `miui.focus.rv`」分两条互斥的鉴权路。
外观由 `param_island` JSON + `MemoryBrand` 配色表决定。
完整证据见 [`07-callchain-evidence.md`](07-callchain-evidence.md)。

---

## 1. 真实准入链（本轮静态实证，已推翻旧「三层闸门」图）

```
应用 notify()
   ↓
【第 1 层：主 APK 标记】com.android.systemui.statusbar.notification.utils.FocusUtils
    isFocusNotification(Notification) → boolean
        条件：extras.getBoolean("miui.focus.isFocus") == true
              或 extras.getParcelable("miui.focus.rv") instanceof RemoteViews
        ★ miui.focus.param 不参与此判定
        结果写入 NotificationEntry 构造里的 mIsFocusNotification（NotificationEntry.java:289）
   ↓
【第 2 层：插件入口过滤】FocusNotificationController.onNotificationPosted  (:1044)
    放行条件：hasCustomFocusView(sbn)
              或 extras.containsKey("miui.focus.param")
              或 isPromotedOngoing(sbn)
    不满足 → resetAllParam + removeDynamicIslandView + return false
   ↓
【第 3 层：插件资格查询】FocusNotifUtils.canShowFocus(ctx, targetPkg, sbn) → boolean
    ContentResolver.call("content://statusbar.notification", "canShowFocus", bundle{package})
        ↓ Provider 实现（NotificationProvider.java:195-198）
        canShowFocus = getFocusState(prefs, "<pkg>_focus") != 0
        ★ getFocusState 未设置时返回 -1，-1 != 0 → true，即「新装 App 默认放行」
   ↓
【第 4 层：鉴权分叉】FocusNotificationController.fetchAuthResult  (:512-547)
    ① persist.sys.feature.xms.switcher == true  或  canPassXMSPermission(pkg) → 直接成功
    ② IS_INTERNATIONAL_BUILD → 直接成功
    ③ 无 miui.focus.rv（纯 JSON）：SignatureChecker.checkSignatures(pkg)
              通过 → onAuthSuccess
              不通过 → AuthManager.auth(...) 走 com.xiaomi.xmsf 服务端（scope 20032/22624）
    ④ 有 miui.focus.rv（自绘）：canCustomFocus(pkg)（静态资源白名单）或 isPromotedOngoing
              通过 → onAuthSuccess；否则 resetAllParam + onAuthFailed
   ↓
【第 5 层：参数校验 + 建模板】FocusNotifPreHandler.onNotificationPosted  (:1754)
    isSupportFocusNotification → Settings.System "notification_focus_protocol" > 0（真正的功能总开关）
    → isNoPermission → canShowFocus 再查一次，false 时 resetAllParam 清岛参数
    → buildParamsFocusNotification / buildNoParamsFocusNotification
    → TemplateFactoryV3.createTemplate
   ↓
DynamicIsland* 视图绘制
```

### 1.1 与本轮修正相关的三个要点

1. **`canShowFocusState*` 不是闸门**：全量反编译确认 `canShowFocusState` 只有统计模块
   `NotificationStatImpl` 调用，`canShowFocusStateApp` 在 SystemUI 内零调用。
2. **插件 `NotificationSettingsManager.canShowFocus(Context,String)` 零调用**：它只是同名的镜像方法。
3. **`SignatureChecker` 只在「无 `miui.focus.rv`」这一支生效**：带 `miui.focus.rv` 走 `canCustomFocus`，
   完全不经签名校验。

**关键坑（已在 docs/root/anchors.md 记录，别踩第二次）**

| 坑 | 正确做法 | 错误做法 |
|---|---|---|
| `canShowFocusState*` 返回类型 | hook 返回 **int 1** | 返回 boolean true → 框架拒绝/抛异常 |
| 插件类 ClassLoader | 在 `PluginInstance$PluginFactory.createPluginContext` 返回的 Context 上补 hook | 只在 SystemUI 主 Loader hook → 完全 hook 不到 |
| 改 prefs 加白 | 不够 | 改 `app_notification.xml` 会被签名白名单挡住，且要重启 SystemUI |

**已验证能绕过整层 ①②③ 的路径**（本项目 root 版正在用）：

```
com.xiaomi.voiceassistant.memory.island.d.notify(Context, Agent$SuperIsland, ...)
  → 只检查 areNotificationsEnabled + isChannelBlocked
  → 完全不查 canShowFocus
```

这是「不注入 SystemUI 也能上岛」的依据。代价：必须在 voiceassist 进程内调用（要 LSPosed）。

---

## 2. Provider 通道（诊断 / 触发都能用）

> ⚠ **本轮修正**：下表 authority 与权限已用 `capture/axml.py` 解析本机 `AndroidManifest.xml` 逐字确认，
> 与旧文档有两处不同（见下）。

| provider 类 | authority（manifest 实证） | exported | 权限 | 可用方法 |
|---|---|---|---|---|
| `com.android.systemui.statusbar.notification.NotificationProviderPublic` | `miui.statusbar.notification.public` | True | **无** | `canShowFocus` / `getIslandExpanded` |
| `com.android.systemui.statusbar.notification.NotificationProvider` | `keyguard.notification`、`statusbar.notification`、`com.miui.notification.notificationUsage` | True | **`com.android.systemui.permission.NOTIFICATION`** | `canShowFocus` / `canShowFocusState` / `canShowFocusStateApp` / `canShowAllFocus` / `setShowFocus` / `canFloat` / `islandExpanded` / `getIslandExpanded` … |
| `com.android.keyguard.NotificationProvider` | `aod.notification` | **False** | — | **不可外部调用**（本机 manifest 实证为 `exported=False`） |

### 2.1 两条必须记住的约束（本轮实证）

1. **`NotificationProviderPublic` 只能查自己**（`NotificationProviderPublic.java:42-51`）：
   ```java
   String string = bundle.getString("package", "");
   int callingUid = Binder.getCallingUid();
   boolean z = callingUid != 0 && callingUid == MiuiBaseNotifUtil.getPackageUid(getContext(), string);
   boolean z2 = MiuiDebugConfig.DEBUG || (callingUid != 0 &&
           callingUid == MiuiBaseNotifUtil.getPackageUid(context, "com.xiaomi.wearable"));
   if (!z && !z2)
       throw new SecurityException("Package " + string + " is not owned by uid " + callingUid);
   ```
   即：**普通 App 只能查自己；`content call` 查别人包名会被 `SecurityException` 挡回**。
2. **插件用的是 `content://statusbar.notification`**，属于需要 `NOTIFICATION` 权限的 `NotificationProvider`。
   插件在 SystemUI 进程内调用天然持权；**外部 `content call` 到这个 authority 会被权限挡住**，
   能用的是 `keyguard.notification`（需 root 或持同权限）。

### 2.2 返回语义（本轮实证，重要）

`NotificationProvider.call` 里三个焦点相关方法的真实实现（`NotificationProvider.java:195-202`）：

```java
} else if ("canShowFocus".equals(str)) {
    bundle4.putBoolean("canShowFocus", NotificationSettingsManager.getFocusState(
        Prefs.getNotif(getContext()), Prefs.getFocusKey(string)) != 0);
} else if ("canShowFocusState".equals(str)) {
    bundle4.putInt("canShowFocusState", manager.canShowFocusState(getContext(), string));
} else if ("canShowFocusStateApp".equals(str)) {
    bundle4.putInt("canShowFocusStateApp", manager.canShowFocusStateApp(getContext(), string));
}
```

`getFocusState` 在 key 不存在时返回 `-1`（`NotificationSettingsManager.java:268-271`），
而 `-1 != 0` 为 **true**。所以：

> **`canShowFocus` 对一个从未在系统设置里设置过焦点开关的包，默认返回 `true`。**

这是「很多普通 App 其实已经能上岛，只是没带 island 参数」的直接依据。

### 2.3 root 诊断命令

`keyguard.notification` 需要 `com.android.systemui.permission.NOTIFICATION`，root 下可读：

```bash
su -c "content call --uri content://keyguard.notification --method canShowFocusState --arg <PKG>"
su -c "content call --uri content://keyguard.notification --method canShowFocusStateApp --arg <PKG>"
su -c "content call --uri content://keyguard.notification --method canShowFocus --arg <PKG>"
```

> 这些命令**本轮未真机执行**（adb 无设备）。命令形态来自 `NotificationProvider.call` 的
> `switch` 分支字符串，返回 Bundle 的 key 也已逐字确认，但实际输出未取得。

`NotificationProvider.call` 支持的完整方法表（从字符串表逐字读出）：

```
setShowBadge / canShowBadge / setShowFocus / canShowFocus / canShowFocusState /
canShowFocusStateApp / canShowAllFocus / canShowFocusMedia / canShowFocusMediaState /
canShowFocusCallKit / canShowFocusCallKitState / canFloat / canShowFloat /
islandExpanded / getIslandExpanded / canShowNotify / canShowOngoing / setShowOngoing /
getNotificationSettings / getCustomFold / setCustomFold / getFoldImportance /
canSound / setSound / canVibrate / setVibrate / canLights / setLights /
getKeyguardNotificationSortedNodes / updateNotificationUsageInfo
```

> 注意 `getKeyguardNotificationSortedNodes` 与旧文档 `docs/root/anchors.md` 里的
> `getKeyguardNotificationSortedKeys` 不一致，以本表为准（本轮从字符串表复核）。

---

## 3. 岛的全部参数键（SystemUI 字符串表）

来源：`MiuiSystemUI.apk!classes2.dex` 字符串表。

### 3.1 参数主体

```
miui.focus.param            标准 param_v2
miui.focus.param.custom     取餐码/自定义走这个（不是 param！）
miui.focus.param.media      媒体
```

### 3.2 附加 Bundle

```
miui.focus.pics             图片 Bundle（key = 图标资源名 / brandIconUrl 的 key）
miui.focus.actions          动作 Bundle
miui.rear.param             后置岛参数
```

### 3.3 RemoteViews（自绘岛的关键）

```
miui.focus.rv / rv.tiny / rv.tinyNight / rv.fullAod / rvNight / rvAod / rvBar
miui.focus.rv.deco.port / .land / .night
```

> 这是「岛更好看」的最高权限通道：直接给 RemoteViews，样式完全自己画，不受 MemoryBrand 配色表限制。

### 3.4 行为开关

```
miui.focus.isFocus / isPromoted / iconId / aodIconId / containerId
miui.focus.hasCustomBg / isSolidBg / transparentBg / normalHeight
miui.focus.enableAlert / ticker / textIds / removeReason
miui.focus.lottieView.id / .isPlay / .fake.id
```

---

## 4. `param_island` 结构（真实抓包 + spec.json 双确认）

层级优先级：**`param_v2.param_island` > 根级 `param_island`**（`apk/aicr_assets/spec.json` 原文）。

```json
{
  "protocol": 1,
  "isShowNotification": true,
  "business": "memory",
  "enableFloat": false,
  "islandFirstFloat": false,
  "updatable": false,
  "timeout": 720,
  "reopen": "reopen",
  "param_island": {
    "islandProperty": 1,
    "islandPriority": 1,
    "islandTimeout": 3600,
    "expandedTime": 5,
    "highlightColor": "#FBC607",
    "bigIslandArea": {
      "imageTextInfoLeft": {
        "type": 1,
        "picInfo": { "type": 1, "pic": "ic_logo_mcdonalds" },
        "textInfo": { "title": "取餐码" }
      },
      "textInfo": { "title": "A123", "showHighlightColor": true }
    },
    "smallIslandArea": {
      "picInfo": { "type": 1, "pic": "ic_logo_mcdonalds" }
    }
  }
}
```

### 字段含义

| 字段 | 含义 | 取值/注意 |
|---|---|---|
| `islandProperty` | 岛类型 | `0` = 中转/轻岛，`1` = 正式岛 |
| `islandPriority` | 优先级 | 多个岛同时存在时谁在前 |
| `islandTimeout` | 展示秒数 | 取餐码用 `3600` |
| `expandedTime` | 展开保持秒数 | 常用 `5` |
| `highlightColor` | 高亮色 | 官方从 config 生成，可覆盖 |
| `bigIslandArea.textInfo.title` | **主体文案**（码号位置） | 多码用英文 `,` 分隔 → 官方切分成多个岛 |
| `bigIslandArea.imageTextInfoLeft.textInfo.title` | 左侧小标题（类型名） | 如「取餐码」 |
| `picInfo.type` | 图标来源 | `1` = 资源名，`7` = 系统内置动画（如 `xiaoai_thinking`） |
| `picInfo.pic` | 图标 key | 对应 `miui.focus.pics` Bundle 里的 key |

---

## 5. 品牌配色表：`MemoryBrand`（外观自由的真正入口）

来源：`capture/memory_scene_config.json`（voiceassist `assets/memory_scene_config.json` 的完整副本，48 个品牌）。

顶层结构：

```json
{
  "islandTimeoutSeconds": 3600,
  "notificationTimeoutMinutes": 720,
  "brands": [ ... ]
}
```

单个 brand 的**全部字段**（逐条列全，14 个）：

| 字段 | 类型 | 作用 |
|---|---|---|
| `brandId` | String | 内部 id |
| `brandName` | String | 显示名，`findBrand` **严格等值**匹配 |
| `brandIconUrl` | String | 大岛图标 URL |
| `productIconUrls` | Map<String,String> | 商品名 → 图标 URL |
| `titleTextColor` | String | 亮色主题标题色 |
| `titleTextColorDark` | String | 暗色主题标题色 |
| `contentTextColor` | String | 亮色正文色 |
| `contentTextColorDark` | String | 暗色正文色 |
| `subtitleTextColor` | String | 亮色副标题色 |
| `subtitleTextColorDark` | String | 暗色副标题色 |
| `buttonBgColor` | String | 亮色按钮背景 |
| `buttonBgColorDark` | String | 暗色按钮背景 |
| `buttonTextColor` | String | 按钮文字色 |
| `rearBgColor` | String | 后置岛背景色 |

示例（麦当劳，与抓包 `highlightColor=#FBC607` 对应）：

```json
{
  "brandId": "mcdonalds",
  "brandName": "麦当劳",
  "titleTextColor": "#DA6500",
  "titleTextColorDark": "#FBC607",
  "rearBgColor": "#FBC607"
}
```

**这就是「让岛更好看」的核心**：`memory.island.d.g(ctx, ..., MemoryBrand, ...)` 的第三个数据参数就是 `MemoryBrand`。
传自定义 brand → 颜色/图标全听你的。传 `null` → 官方 fallback（无图标、用 scene 默认色）。

---

## 6. 场景枚举（6 项，传错会被静默丢弃）

```
pickup_food    餐饮（取餐码/取餐号/取单号）
pickup_drink   茶饮咖啡（取茶号/取茶码）
delivery       快递到店取货（取件码/取货码/提货码/收货码）  ← 不是 pickup_code
queue          排队号
locker         寄存柜
calendar       日程
```

`c.Companion.fromValue(scene)` 返回 null 时小爱打 `notify ignored, unsupported scene=` 然后直接 return。
`SceneMapper.isValid` 在发岛前兜一道，非法值强制改 `pickup_food`。

`pickup_code` 只是 `DELIVERY` 的 `smallIconKey`，**不是场景值** —— 这是最容易踩的坑。

---

## 7. 可直接调用的锚点清单（root 版已在用）

### 7.1 上岛（进程内）

```
com.xiaomi.voiceassistant.memory.island.d
  .notify(Context, Agent$SuperIsland, PendingIntent, Function2, Function0) → u82.i2
  .notify$default(...; I; Object)     ← 官方自己用这个，mask=12
  .cancel(Context, int)
  .g(Context, String, memory.island.c, MemoryBrand, int, long) → JSONObject   ← 需要 brand
  .i(Context, String, memory.island.c, MemoryBrand, int) → JSONObject
  .j(...17 参数..., Continuation) → Object
```

### 7.2 轻岛（不依赖 scene config，样式随便）

```
com.xiaomi.voiceassistant.memory.island.b
  .showRememberedIsland(Context, title, summary, jumpUrl, isIslandFloat, Integer timeout, Function0)
  .showRecognitionIsland(Context, String, boolean, Function0)
  .isIslandSupported()Z
```

### 7.3 DI / Context

```
com.xiaomi.voiceassistant.n02.e.fromApplication(Context, Class) → Object
co1.a.memoryIslandManager()         → memory.island.b
co1.a.memorySceneIslandManager()    → memory.island.d
co1.a.memorySceneConfigRepository() → memory.island.n
com.xiaomi.voiceassistant.n0.getContext() → Context
```

### 7.4 触发（复刻三指上滑）

```
com.xiaomi.voiceassistant.VoiceService
  .onStartCommand(Intent, int, int) → int
  .processIntent(Intent)
  .triggerMemoryWithScreenshot(String, String)
  .handleMemoryIntent(String, String)
  .w0(Intent, String, Z, Z, Z, Z, String, jj1.b)
```

### 7.5 数据模型

```
com.xiaomi.ai.api.Agent$SuperIsland      （POJO + 链式 setter，7 个字段）
com.xiaomi.voiceassistant.memory.island.c           （场景枚举，6 项）
com.xiaomi.voiceassistant.memory.island.c$a.fromValue(String) → c
com.miui.voiceassist.data.entities.MemorySceneConfig
com.miui.voiceassist.data.entities.MemoryBrand      ← 自定义外观的关键
```

`Agent$SuperIsland` 的 7 个 setter（全部返回自身，可链式）：

```
setTitle(String)          → 码号，多码用 ,
setContent(String)        → 主文案
setSubtitle(String)       → 副文案
setScene(String)          → 上述 6 个场景值之一
setBrandName(String)      → 严格等值匹配 48 个之一，**可空**
setProductNames(List)     → 商品名，用于选产品图标
setActions(Map)           → 动作按钮
```

---

## 8. 触发器总开关

```
persist.sys.feature.island                       → 主 APK DynamicFeatureConfig.FEATURE_DYNAMIC_ISLAND（默认 true）
persist.sys.feature.island.shader                → FEATURE_DYNAMIC_ISLAND_SHADER（默认 true）
persist.sys.feature.island.animation             → FEATURE_DYNAMIC_ISLAND_ANIMATION（默认 true）
persist.sys.feature.xms.switcher                 → ISLAND_XMS_SWITCHER（默认 false）★ 为 true 时跳过签名校验
persist.sys.feature.xms.release                  → ISLAND_XMS_RELEASE（默认 true）→ 决定 AuthManager 的 SCOPE（20032 / 22624）
Settings.System.notification_focus_protocol      → 插件 FocusNotifUtils.isSupportFocusNotification：> 0 才处理焦点通知
```

主 APK 侧读法（`capture/jadx_focus2/.../dynamicisland/DynamicFeatureConfig.java:8-13`）【实证】：

```java
private static final boolean FEATURE_DYNAMIC_ISLAND = SystemProperties.getBoolean("persist.sys.feature.island", true);
private static final boolean ISLAND_XMS_RELEASE  = SystemProperties.getBoolean("persist.sys.feature.xms.release", true);
private static final boolean ISLAND_XMS_SWITCHER = SystemProperties.getBoolean("persist.sys.feature.xms.switcher", false);
```

插件侧读法（`capture/jadx_focus2/.../focus/FocusNotifUtils.java:321-324`）【实证】：

```java
public final boolean isSupportFocusNotification(Context context) {
    return Settings.System.getInt(context.getContentResolver(), "notification_focus_protocol", 0) > 0;
}
```

> **与旧文档的差异**：旧文档把「`persist.sys.feature.island` = 1」和
> 「`notification_focus_protocol` = 3」当作两个同级的「触发器总开关」。
> 实测表明二者分工不同：前者是**主 APK 的特性位（默认 true）**，后者是**插件侧的功能总开关（默认 0，必须 > 0）**。
> 后者若为 0，`FocusNotifPreHandler.onNotificationPosted` 第一行就 `return false`，整条插件链路不执行。
> `voiceassist` 侧的 `uv0.n.isSupportIsland()` 是第三条独立判定（走 `persist.sys.feature.island` + OS 版本），
> 只影响小爱自己发不发岛，与 SystemUI 准入无关。

---

## 9. 各能力对应要 hook 哪一层（本轮修正版）

> ⚠ 旧的「让任意 App 用 SDK 上岛 → hook `canShowFocus`(int→1) + `SignatureChecker`」一行已作废：
> int 版没有调用方，`SignatureChecker` 只覆盖一条分支。见 §1 与 [`07-callchain-evidence.md`](07-callchain-evidence.md)。

| 想要的能力 | hook 层 | 具体锚点（已验证签名） | 难度 | 证据状态 |
|---|---|---|---|---|
| 换岛外观（颜色/图标） | voiceassist 进程内 | `MemoryBrand` 构造 + `d.g/d.i` | 低 | 签名已确认，未真机 |
| 完全自绘岛 | 自己发通知 | `miui.focus.rv*` + `miui.focus.param.custom` | 中 | 需过 `canCustomFocus` 静态白名单 |
| 让任意 App 通知上岛（纯 JSON 路径） | SystemUI（插件 loader） | `FocusNotifUtils.canShowFocus` → true，或 `SignatureChecker.checkSignatures` → true | 中 | 签名与调用点已确认 |
| 让任意 App 通知上岛（自绘路径） | SystemUI（插件 loader） | `NotificationSettingsManager.canCustomFocus(String)` → true | 中 | 签名已确认，**这是唯一真正生效的插件白名单** |
| 绕 XMS 服务端鉴权 | SystemUI（插件 loader） | `AuthManager.auth(...)` 或 `IAuthService` 回调 | 高 | 仅静态，未验证 |
| 不注入 SystemUI 上岛 | voiceassist | `d.notify` 直达 | 低 | 项目内已用 |
| 岛内加按钮 | voiceassist | `SuperIsland.setActions(Map)` + `miui.focus.actions` | 中 | 签名已确认 |
| 多岛并存 | voiceassist | `islandPriority` + 不同 `title`（`,` 分隔） | 低 | 语义未验证 |
| 常驻岛 | voiceassist | `islandTimeout` 调大 + `updatable=true` | 低 | 语义未验证 |

### 9.1 不要再 hook 的东西（本轮确认无效）

| 锚点 | 为什么无效 |
|---|---|
| 主 APK `canShowFocusState(Context,String):int` | 全仓库只有 `NotificationStatImpl`（统计）调用 |
| 主 APK `canShowFocusStateApp(Context,String):int` | SystemUI 内零调用，只被 Provider 暴露 |
| 主 APK `isInSupportBlockFocusXmsList(String):boolean` | 只被上面两个统计方法调用 |
| 插件 `NotificationSettingsManager.canShowFocus(Context,String):boolean` | 插件内零调用 |
| `Settings.Secure.focus_notifs` | 方向是 SystemUI 写 → system_server 读，不参与准入 |

---

## 10. 待验证项（不要当结论用）

1. `title` 用 `,` 分隔切分成多岛的**确切上限**（官方代码里是 `split(",")`，是否有数量限制未确认）。
2. `updatable=true` 时如何更新同一个岛（是否需要固定 id）—— `d$h` 的 notify id 是 `currentTimeMillis()+atomic`，不稳定，更新需要记录实参。
3. 自定义 `brandIconUrl` 是否是**下载**还是**本地资源**（config 里全是 https URL，说明是下载；离线时行为未测）。
4. `miui.focus.rv` RemoteViews 方案的实际可行性：`FocusNotifPreHandler.getRemoteViewsContext` 在 `remoteViews.mApplication` 的包名/uid 与自身不一致时，会去 `createPackageContext` 目标包——**本机未运行验证它是否真的能跨包 inflate**。相关代码位置：`FocusNotifPreHandler.java:618-640`。
5. `MemoryBrand` 的 Kotlin 合成默认构造器（`MemoryBrand.java:285-287`）只允许第 1 个参数（`brandId`）使用默认值（`(i13 & 1) != 0 ? null : str`），**业务上想只传部分字段必须给全 14 个位置参数或用 `copy`**。这一条是从字节码读出的，未实跑。
