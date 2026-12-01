> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# Hook 锚点设计

> 所有签名的依据都在 [`../shared/superisland/07-callchain-evidence.md`](../shared/superisland/07-callchain-evidence.md)，
> 每条都标了证据来源。**本文只描述"要 hook 什么、怎么 hook、为什么"**。

---

## 0. 先看这张图：真实准入链路

旧文档写的"4 个闸门"是错的。本机全量反编译（SystemUI 31158 个 .java + 插件 6882 个 .java）
追出来的真实链路是 5 层：

```
【第 1 层 · 主 APK】com.android.systemui.statusbar.notification.utils.FocusUtils
    isFocusNotification(Notification) → boolean
      条件：extras.getBoolean("miui.focus.isFocus") == true
            或 extras.getParcelable("miui.focus.rv") instanceof RemoteViews
      ★ miui.focus.param 不参与此判定
      结果写进 NotificationEntry 构造里的 mIsFocusNotification（NotificationEntry.java:289）
        ↓
【第 2 层 · 插件】FocusNotificationController.onNotificationPosted  (:1044)
    放行条件：hasCustomFocusView(sbn)
              或 extras.containsKey("miui.focus.param")
              或 isPromotedOngoing(sbn)
    不满足 → resetAllParam + removeDynamicIslandView + return false
        ↓
【第 3 层 · 插件】FocusNotifUtils.canShowFocus(ctx, targetPkg, sbn)  (:230-245)
    ContentResolver.call("content://statusbar.notification", "canShowFocus", {package})
        ↓ Provider 侧（NotificationProvider.java:195-198）
        canShowFocus = getFocusState(prefs, "<pkg>_focus") != 0
        ★ getFocusState 未设置 → -1；-1 != 0 → true（新装 App 默认放行）
        ↓
【第 4 层 · 插件】FocusNotificationController.fetchAuthResult  (:512-547)  ← 4 分支
    ① xms.switcher==true || canPassXMSPermission(pkg)  → onAuthSuccess
    ② IS_INTERNATIONAL_BUILD == true                    → onAuthSuccess
    ③ 无 miui.focus.rv：
         SignatureChecker.checkSignatures(pkg) 通过 → onAuthSuccess
         否则 → AuthManager.auth(...) 走 com.xiaomi.xmsf
    ④ 有 miui.focus.rv：
         canCustomFocus(pkg) || isPromotedOngoing → onAuthSuccess
         否则 → resetAllParam + onAuthFailed
        ↓
【第 5 层 · 插件】FocusNotifPreHandler.onNotificationPosted  (:1754-1774)
    isSupportFocusNotification → Settings.System "notification_focus_protocol" > 0  ← 总开关
    → isNoPermission → canShowFocus 再查一次，false 时 resetAllParam 清岛参数
    → buildParamsFocusNotification / buildNoParamsFocusNotification → 建模板
```

**这个图决定了本 App 的 hook 策略**：只有第 3、4 层是可 hook 的"资格判定"，
第 1、2、5 层是"形态判定"，hook 它们的意义不同（详见 §3）。

---

## 1. P0 必 hook（三个，缺一不可）

### 1.1 `FocusNotifUtils.canShowFocus` — 主闸门

```
类     miui.systemui.notification.focus.FocusNotifUtils
方法   canShowFocus(Landroid/content/Context;Ljava/lang/String;Landroid/service/notification/StatusBarNotification;)Z
返回   boolean  → 强制 true
时机   replace（不进原方法）
```

**签名确认来源**：`tools/DexMethod.java` 全量反查（`docs/shared/superisland/03-hook-anchors-table.md` §B0）。

**为什么它是主闸门**：它有 **3 个调用点**，覆盖了插件里所有"资格查询"：

| 调用点 | 位置 | 作用 |
|---|---|---|
| `buildNoParamsFocusNotification` | `FocusNotifPreHandler.java:347` | 自绘路径（带 `rv`）的入场检查 |
| `isNoPermission` | `FocusNotifPreHandler.java:1585` | 参数路径的资格检查，false 时**清掉所有岛参数** |
| `addDynamicIslandView` | `FocusNotificationController.java:374` | 加岛前的最后一次确认 |

**hook 它 = 一次覆盖 3 处**，性价比最高。

**它真实的返回值语义**（必须理解，否则会误判"要不要 hook"）：

```java
// FocusNotifUtils.java:230-245
bundle.putString("package", str);
Bundle r = call(ctx, "canShowFocus", bundle);
return r != null && r.getBoolean("canShowFocus", false);
```

Provider 侧：

```java
// NotificationProvider.java:195-198
bundle4.putBoolean("canShowFocus",
    NotificationSettingsManager.getFocusState(Prefs.getNotif(ctx), Prefs.getFocusKey(string)) != 0);
```

`getFocusState` 未设置时返回 `-1`（`NotificationSettingsManager.java:268-271`），
`-1 != 0` → **true**。

> **结论：对从未在系统设置里碰过焦点开关的包，它本来就返回 true。**
> 所以 hook 它的真实作用是「**把用户显式关掉的重新打开**」，而不是「把默认拒绝改成允许」。
> 这一点必须写进 UI 文案，否则用户会困惑"为什么我不用开也能上岛"。

### 1.2 `SignatureChecker.checkSignatures(String)` — 纯 JSON 路径的签名关

```
类     miui.systemui.notification.focus.SignatureChecker
方法   checkSignatures(Ljava/lang/String;)Z
返回   boolean  → 强制 true
时机   replace
```

**唯一调用点**：`FocusNotificationController.java:528`，位于 `if (!hasCustomFocusView(sbn))` 分支内。

**它只在"通知不带 `miui.focus.rv`"时生效**。带 `rv` 的通知走 `canCustomFocus`，完全不经过它。

`checkSignatures(String)` 内部会调私有的
`checkSignatures(PackageManager, String, Set)`（`SignatureChecker.java:285`），
**hook 公开的那个就够**（私有那个只被它调用）。保险起见两个都 hook 也无害。

### 1.3 `NotificationSettingsManager.canCustomFocus(String)` — 自绘路径的白名单

```
类     miui.systemui.notification.NotificationSettingsManager（插件里的，不是主 APK 的）
方法   canCustomFocus(Ljava/lang/String;)Z
返回   boolean  → 强制 true
时机   replace
```

**调用点 2 处**：

| 位置 | 作用 |
|---|---|
| `FocusNotificationController.java:537` | `fetchAuthResult` 第 ④ 支（有 `rv` 时） |
| `FocusNotifPreHandler.java:694` | `handleNullParam`（`rv` 但没有 `miui.focus.param.custom` 时） |

**它是真正的静态资源白名单**：

```java
// 插件 NotificationSettingsManager.java:120-122
public boolean canCustomFocus(String str) {
    return this.mAllowCustomFocusPkgs.contains(str) || DEBUG;
}
// :22-23
private List<String> mAllowCustomFocusPkgs =
        getStringArray(R.array.config_canShowCustomFocusPackages);
```

下拉资源名已在本机 `MIUISystemUIPlugin.apk!resources.arsc` 里确认存在
（`config_canShowCustomFocusPackages` 偏移 1612835）。

> **P0 阶段可以先不 hook 它**：P0 只做"纯 JSON 上岛"，不走 `rv` 路径。
> 但**建议一并 hook**，因为成本几乎为零，且能让 P1 的自绘能力提前可用。

---

## 2. 明确不 hook（实证无效，hook 只是白折腾）

| 锚点 | 为什么无效 | 证据 |
|---|---|---|
| 主 APK `NotificationSettingsManager.canShowFocusState(Context,String)I` | 全仓库只有 `NotificationStatImpl`（统计上报）调用 | 全量反编译 grep，仅 `NotificationStatImpl$$ExternalSyntheticLambda0.java:28` |
| 主 APK `NotificationSettingsManager.canShowFocusStateApp(Context,String)I` | SystemUI 内**零调用**，只被 Provider 暴露 | 同上 |
| 主 APK `NotificationSettingsManager.isInSupportBlockFocusXmsList(String)Z` | 只被上面两个统计方法内部调用 | 同上 |
| 插件 `NotificationSettingsManager.canShowFocus(Context,String)Z` | 插件内**零调用**，是同名镜像方法 | 插件 6882 个 .java 全量 grep |
| `FocusParamChecker` | **空壳类，只有一个 `<init>()V`** | `DexMethod` 全量反查 |
| `moduleV3.*ViewHolder.checkParams(Template)V` | 6882 个 .java 里**零外部调用点**；基类实现是空方法 | 全量 grep + `ModuleViewHolder.java:768-770` |
| `Settings.Secure.focus_notifs` | **SystemUI 写 → system_server 读**，方向相反 | `FocusCoordinator$$ExternalSyntheticLambda12.java:11-14` |
| scope.list 写 `miui.systemui.plugin` | 该进程**不存在** | 设备 ps 快照 960 行 + 插件 manifest |

> 上一轮曾在 `app-root` 里 hook 过 `canShowFocusState*`（`SystemUiHook.java` 现在还有），
> 那段代码**确认无效**。本 App 不要复制它。

---

## 3. 可选 hook（按需，不属于 P0）

### 3.1 `FocusUtils.isFocusNotification(Notification)Z` — 修正"是不是焦点通知"

```
类     com.android.systemui.statusbar.notification.utils.FocusUtils
方法   isFocusNotification(Landroid/app/Notification;)Z
返回   boolean  → 按策略返回
时机   before/after 混合
```

**它决定 `ExpandedNotification.mIsFocusNotification`**，进而影响：

- 状态栏左上角小图标是否被吃掉（`ActiveNotificationsStoreBuilder.toModel` 侧）
- AOD 是否显示（`FocusCoordinator` 的 `mAodFocusNotifications`）
- 通知分组统计
- 状态栏 ticker

**已知问题**：只写 `miui.focus.param`（不带 `rv`、不带 `isFocus`)时，
`isFocusNotification` 返回 false → 岛可能上了，但状态栏小图标/AOD 不配合。

**两种修法**：

| 方案 | 做法 | 优缺点 |
|---|---|---|
| A（推荐） | 注入时同时写 `extras.putBoolean("miui.focus.isFocus", true)` | 不改代码逻辑，只改数据；风险低 |
| B | hook `isFocusNotification` 返回 true | 影响面更大，会连带改统计/AOD 行为 |

**P0 建议用 A**，把 B 留给"用户报告小图标异常"时再评估。

### 3.2 `MiuiBaseNotifUtil.generateInnerNotifBean(StatusBarNotification)` — 注入点

```
类     com.miui.systemui.notification.MiuiBaseNotifUtil
方法   generateInnerNotifBean(Landroid/service/notification/StatusBarNotification;)Lcom/miui/systemui/notification/MiuiBaseNotifUtil$InnerNotifBean;
时机   before（chain.proceed() 之前改 extras）
```

**这是 HyperIsland 用的注入点**（源码注释写得很清楚）：

> 调用链：`onNotificationPosted(sbn)` → `mBgHandler.post` → `generateInnerNotifBean(sbn)`
> ← **此处最先读取 extras，快照进 InnerNotifBean** → `mMainExecutor.execute`
> → `extras.putParcelable("inner_notif_bean", innerNotifBean)` → `NotificationHandler.onNotificationPosted`

**必须在它之前写岛参数**，否则 bean 已用原始 extras 建好，后面改不影响判定。

**⚠ 已知风险**：该方法体在 JADX 里报 `Method not decompiled`
（`capture/jadx_sui_bad/.../MiuiBaseNotifUtil.java:123`），说明它是被高度优化/内联的方法。
**hook 它可能不生效**，需要运行时 `module.deoptimize(method)` 辅助。

**P0 策略**：第一版**先不做注入**，只做准入放开。让用户用现有 App（如 HyperIsland）
或自己写的 Demo 发带岛参数的通知来验证准入是否真的放开了。
这符合"一次只改一个变量"的原则。

---

## 4. ClassLoader 策略（最容易踩坑的地方）

### 4.1 三种 loader 的关系

```
com.android.systemui 进程
├─ 主 APK ClassLoader（Parameter.getClassLoader()）
│   能加载：com.android.systemui.*、com.miui.systemui.notification.NotificationSettingsManager
│   ✗ 加载不了：miui.systemui.notification.focus.FocusNotifUtils（在插件里）
│
└─ 插件 ClassLoader（由 PluginInstance$PluginFactory 创建）
    能加载：miui.systemui.notification.focus.*、miui.systemui.notification.NotificationSettingsManager（插件版）
    ✗ 加载不了主 APK 的类（除非委托）
```

**三个 hook 目标全在插件 loader 上**。在主 loader 上 `loadClass` 必然 `ClassNotFoundException`。

> 上一轮在 `app-root` 的 `SystemUiHook.java` 里就是直接在 `onPackageReady` 用主 loader
> `cl.loadClass("miui.systemui.notification.focus.SignatureChecker")` —— **这条路永远失败**。
> 本 App 不要重犯。

### 4.2 三级获取策略（按可靠性排序，全部实现）

#### 第 1 级：hook 插件工厂（首选）

```java
String PLUGIN_FACTORY = "com.android.systemui.shared.plugins.PluginInstance$PluginFactory";

Class<?> factory = systemUiLoader.loadClass(PLUGIN_FACTORY);
for (Method m : factory.getDeclaredMethods()) {
    if (!"createPluginContext".equals(m.getName())) continue;   // 可能有多个重载，全 hook
    module.hook(m).intercept(chain -> {
        Object result = chain.proceed();
        if (result instanceof Context) {
            dispatch(((Context) result).getClassLoader());
        }
        return result;
    });
}
```

**优点**：干净、不侵入。
**缺点**：如果插件在模块装 hook 之前就已加载完，`createPluginContext` 不会再次触发。

#### 第 2 级：hook 所有 Dex ClassLoader 构造器（兜底）

```java
String[] LOADER_CLASSES = {
    "dalvik.system.BaseDexClassLoader",
    "dalvik.system.PathClassLoader",
    "dalvik.system.DexClassLoader",
    "dalvik.system.DelegateLastClassLoader",
};

for (String name : LOADER_CLASSES) {
    Class<?> c = Class.forName(name, false, systemUiLoader);
    for (Constructor<?> ctor : c.getDeclaredConstructors()) {
        module.hook(ctor).intercept(chain -> {
            Object loader = chain.proceed();
            if (loader instanceof ClassLoader) {
                dispatch((ClassLoader) loader);
            }
            return loader;
        });
    }
}
```

`dispatch` 里用 `Class.forName("...FocusNotifUtils", false, loader)` 试探，
能加载才算"岛 loader"。

**这是 HyperIsland 的 `HookUtils.hookDynamicClassLoaders()` 同款做法**，
最暴力也最保险。

#### 第 3 级：懒加载（首次调用时补 hook）

hook 一个**主 APK 里一定会被插件实例调用**的方法，在 intercept 里拿
`chain.getThisObject().getClass().getClassLoader()`。

候选（按调用确定性排序）：

| 方法 | 说明 |
|---|---|
| `PluginInstance.getPluginContext()` | 每次插件交互都可能调 |
| `NotificationProvider.call(...)` | 插件查资格时必经 |
| `FocusNotificationPluginImpl.onNotificationPosted(...)` | 每条通知必经（但这个类本身在插件里，拿不到就没意义） |

**第 3 级只能作为前两级都失败时的最后手段**，因为它的触发有延迟（第一条通知到达时才装）。

### 4.3 `dispatch` 的实现要点

```java
private final List<ClassLoader> handled = new ArrayList<>();

void dispatch(ClassLoader loader) {
    if (loader == null) return;
    synchronized (handled) {
        for (ClassLoader seen : handled) {
            if (seen == loader) return;      // 幂等：同一 loader 只装一次
        }
        handled.add(loader);
    }
    if (!canLoadIsland(loader)) return;      // 试探
    installGateHooks(loader);                // 装 FocusGateHook
}

boolean canLoadIsland(ClassLoader loader) {
    try {
        loader.loadClass("miui.systemui.notification.focus.FocusNotifUtils");
        return true;
    } catch (Throwable t) {
        return false;
    }
}
```

**必须做幂等**：`createPluginContext` 可能被调多次，dyn-loader 更会构造几十个 loader。
不做幂等会导致同一个方法被 hook 十几次，行为不可预期。

---

## 5. 返回值类型纪律（返错会炸 SystemUI）

libxposed 会校验返回值类型。**返错类型直接抛异常**，SystemUI 可能 boot loop。

| 方法 | 返回类型 | 正确返回值 | 错误示范 |
|---|---|---|---|
| `FocusNotifUtils.canShowFocus` | `boolean` | `true` | `1` ← 炸 |
| `SignatureChecker.checkSignatures` | `boolean` | `true` | `1` ← 炸 |
| `NotificationSettingsManager.canCustomFocus` | `boolean` | `true` | `1` ← 炸 |
| 主 APK `canShowFocusState` | `int` | `1` | `true` ← 炸（但反正也不该 hook） |
| `FocusUtils.isFocusNotification` | `boolean` | `true`/`false` | — |

**统一做法**：筛选时就按「名字 + 返回类型」双重判定，不要只按名字：

```java
for (Method m : cls.getDeclaredMethods()) {
    if (!"canShowFocus".equals(m.getName())) continue;
    if (m.getReturnType() != boolean.class) continue;      // ★ 必须有这一行
    ...
}
```

**为什么必须这么做**：插件里的 `NotificationSettingsManager` 同时有
`canShowFocus(Context,String)Z` 和主 APK 里同名的 `canShowFocusState(...)I`。
不筛返回类型，很可能 hook 错方法。

---

## 6. 降级与容错

### 6.1 每一层失败都不能影响系统

```java
try {
    installEverything();
} catch (Throwable t) {
    log("install failed: " + t);      // 只记日志
    // 不抛、不 return 异常值、不改变任何原方法行为
}
```

**原则**：hook 装不上 = 系统行为与未安装模块完全一致。

### 6.2 hook 内部异常也要吞

```java
module.hook(m).intercept(chain -> {
    try {
        return true;                  // 或改动后的值
    } catch (Throwable t) {
        log("intercept failed: " + t);
        return chain.proceed();       // 出问题就走原方法
    }
});
```

**不要**在 intercept 里抛异常 —— 会穿透到 SystemUI 的通知处理链。

### 6.3 版本变化检测

系统 OTA 后方法签名可能变。做法：

1. 启动时（`onPackageReady`）做一次自检，把结果写进 remote prefs：
   ```
   diag_gate_canShowFocus    = "ok" / "missing"
   diag_sig_checker          = "ok" / "missing"
   diag_canCustomFocus       = "ok" / "missing"
   diag_loader_source        = "factory" / "dynloader" / "lazy" / "none"
   ```
2. App 主页读这些值，缺失的显示红色 + 提示"系统版本可能已变，hook 需更新"。

---

## 7. 实现注意（上一轮踩过的坑，已实测）

以下都是上一轮在 `app-root` 里真实遇到过的问题（代码已回滚，经验保留）：

| 坑 | 现象 | 正确做法 |
|---|---|---|
| 在主 loader 上 `loadClass` 插件类 | 静默 `ClassNotFoundException`，看起来"模块没生效" | 必须用 §4 的 loader 策略 |
| hook 没做幂等 | `createPluginContext` 多次触发 → 同一方法被 hook 多次 | `handled` 列表去重 |
| 日志刷爆 | 每条通知都打，logcat 被冲掉 | 首次命中才打详细日志，其余只计数 |
| `compileOnly` 写成 `implementation` | APK 里打包了 libxposed 类，与框架冲突 | 必须 `compileOnly` |
| scope.list 写了不存在的进程 | LSPosed 里勾不上，或勾了无效果 | 只写 `com.android.systemui` |
| `appcompat` 版本取缓存里没有的 | 离线构建失败 `Could not resolve` | 用 `1.6.1`（缓存已有） |
| `build/build.ps1` 直接跑 | PowerShell 解析失败（UTF-8 无 BOM + 中文） | 手工执行 gradle 步骤，或给脚本加 BOM（见 `build.md`） |

---

## 8. 与 HyperIsland 的差异（避免照抄）

| 项 | HyperIsland | 本 App | 为什么不同 |
|---|---|---|---|
| scope.list | 9 个包（含 `miui.systemui.plugin`、`com.xiaomi.xmsf`） | 只有 `com.android.systemui` | 我们不做代发、不做 XMS 鉴权、不做录屏/截图/设置页入口 |
| hook 数 | 36 条 | 3 条（P0） | 我们只做准入 + 外观，不做 View/GLSL/动画 |
| 上岛方式 | A 路改 extras + B 路代发通知 | 只做准入放开，注入留到 P0 后期 | 一次只改一个变量 |
| 白名单 | 自己的 CSV（`pref_generic_whitelist`） | 直接用系统的每包开关 + 本 App 的 StringSet | 不重复造轮子 |
| 插件 loader | factory + dyn-loader | factory + dyn-loader + lazy（三级） | 多一层兜底更稳 |

**可以借鉴**：`PluginLoader` 的三级策略、`fixTextButtonJson` 的 `action` vs `actionIntent` 坑、
`BoostedLifecycle` 的弱引用纪律。**不要照抄**：36 条 hook 里的 View 层部分（风险高、维护成本大）。
