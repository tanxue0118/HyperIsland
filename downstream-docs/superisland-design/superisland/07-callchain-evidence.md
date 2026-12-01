> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 超级岛准入调用链 · 完整静态证据（本轮实测反编译）

> 分析对象（全部为本机文件，非第三方推测）：
> - `apk/MiuiSystemUI.apk`（3 个 dex，全量反编译产物 `capture/jadx_sui_pkg/`，31158 个 .java）
> - `apk/MIUISystemUIPlugin.apk`（2 个 dex，全量反编译产物 `capture/jadx_plugin_pkg/`，6882 个 .java）
> - `apk/framework/miui-services.jar`（2 个 dex，关键类产物 `capture/jadx_svc/`）
>
> 设备状态：`adb devices -l` 返回空列表（本次再确认），**全部结论均为静态证据，未经真机运行验证**。
> 证据等级标注：`【实证】` = 本次反编译逐字读到；`【推断】` = 由实证推导但未运行验证。

---

## 0. 本轮结论速览（推翻 3 条旧断言）

| 旧文档断言 | 本轮结论 | 依据 |
|---|---|---|
| `focus_notifs` 可能是「焦点通知/超级岛授权白名单」 | **方向相反**：`focus_notifs` 是 SystemUI 主动**写出去**的分组状态，system_server 只读它做分组。它不授予任何上岛资格 | §1 |
| 主 APK `canShowFocusState` / `canShowFocusStateApp` 是「准入闸门」，必须 hook 成 1 | **`canShowFocusState` 全仓库只有统计模块调用**；`canShowFocusStateApp` 在 SystemUI 内**零调用**（仅 Provider 暴露）。hook 它们不会改变上岛结果 | §2 |
| 插件 `NotificationSettingsManager.canShowFocus(Context,String)` 是插件的二次闸门 | **插件内零调用**。它存在但没人调。真正的插件闸门是 `FocusNotifUtils.canShowFocus` → 走 Provider | §3 |
| 必须先过 `SignatureChecker` 才能上岛 | **只在「无 `miui.focus.rv`」这一支**才校验签名；带 `miui.focus.rv` 走的是 `canCustomFocus` + XMS 鉴权，**完全不经 `SignatureChecker`** | §4 |

---

## 1. `focus_notifs` 的真实方向：SystemUI 写 → system_server 读

### 1.1 写入方（SystemUI 主 APK）

`com.android.systemui.statusbar.notification.focus.FocusCoordinator`：

```java
// FocusCoordinator$$ExternalSyntheticLambda12.java:11-14  【实证】
public final void run() {
    Settings.Secure.putString(
        focusCoordinator.mContext.getContentResolver(),
        "focus_notifs",
        focusCoordinator.mCurFocusNotifs);
}
```

`updatable_focus_notifs` 同款（`FocusCoordinator$$ExternalSyntheticLambda11.java:14`）。

触发点 `m1574$$Nest$mupdatableFocusSettings(FocusCoordinator)`（`FocusCoordinator.java:331-363`）【实证】：

```java
JSONArray jSONArray2 = new JSONArray();
Stream map2 = ((ArrayMap) focusCoordinator.mFocusNotifications).values().stream()
        .map(new NotifCollection$$ExternalSyntheticLambda1());   // 取每个 entry 的 key
map2.forEach(...);                                              // 填进 JSONArray
if (TextUtils.equals(jSONArray2.toString(), focusCoordinator.mCurFocusNotifs)) return;
focusCoordinator.mCurFocusNotifs = jSONArray2.toString();
handler2.post(new FocusCoordinator$$ExternalSyntheticLambda12());  // 写 Settings.Secure
```

调用者：`onEntryAdded` / `onEntryRemoved`（`FocusCoordinator$4`，即 `NotifCollectionListener`）【实证】。
也就是说 **通知进/出集合时，SystemUI 把「当前哪些通知是焦点通知」的 key 列表同步给 system_server**。

### 1.2 读取方（system_server）

`com.android.server.notification.NotificationManagerServiceImpl`【实证】：

```java
// :107
private static final String FOCUS_NOTIF_SETTINGS = "focus_notifs";
// :144
private JSONArray mFocusNotifs = new JSONArray();
// :456-463
public void updateFocusNotifs() {
    String settingsValue = Settings.Secure.getString(cr, FOCUS_NOTIF_SETTINGS);
    this.mFocusNotifs = new JSONArray(settingsValue);
}
// :465-472
private boolean isFocusNotification(String key) {
    for (int i = 0; i < this.mFocusNotifs.length(); i++)
        if (TextUtils.equals(key, this.mFocusNotifs.optString(i, ""))) return true;
    return false;
}
```

`isFocusNotification(String)` 的**全部**调用点（`StrRef` 全 dex 扫描 + JADX 交叉确认）只有 2 处 `【实证】`：

| 行 | 方法 | 行为 |
|---|---|---|
| :445 | `checkUngrouped(ArrayMap)` | 把这些 key 从 ungroup 集合里移除 → **不被自动分组** |
| :974 | `skipGroup(StatusBarNotification)` | `... \|\| isFocusNotification(sbn.getKey())` → **跳过强制分组** |

`updatable_focus_notifs` 只被 `isUpdatableFocusNotification` 读取，调用者是 `skipClearAll`（:416-424）→ **决定「一键清理时是否保留」**。

### 1.3 结论

`focus_notifs` 是 **SystemUI 通知集合状态的镜像**，用于让 system_server 的分组/清理逻辑知道哪些通知是焦点通知。**它的方向是 SystemUI → settings → system_server，不是 settings → 授权**。
手工写入它只会让 system_server 误以为某通知是焦点通知从而改变分组行为，**不会**让 SystemUI 把某条通知当焦点通知渲染。

> 本机 `capture/settings_secure.xml` 里 `focus_notifs = []`、`updatable_focus_notifs = []` 与此一致：设备上当前没有焦点通知在展示。

**已确认的反证**：`voiceassist` 的 31 个 dex 里**不含** `focus_notifs` 字符串（`DexScan strings` 零命中），说明取餐码直达路径与它无关。

---

## 2. 主 APK 的 `canShowFocusState*`：不是上岛闸门

### 2.1 全仓库调用点

| 方法 | 返回 | SystemUI 内调用点 |
|---|---|---|
| `canShowFocusState(Context,String)` | `int` | **仅 1 处**：`NotificationStatImpl$$ExternalSyntheticLambda0:28`（统计上报） |
| `canShowFocusStateApp(Context,String)` | `int` | **零调用**（只在 `NotificationProvider.call` 里被暴露给外部） |
| `canShowFocusMediaState(Context,String)` | `int` | `NotificationStatImpl$$ExternalSyntheticLambda0:38`（统计）+ Provider |
| `isInSupportBlockFocusXmsList(String)` | `boolean` | `canShowFocusState` / `canShowFocusStateApp` 内部 |
| `setShowFocus(Context,String,boolean)` | `void` | Provider `setShowFocus` |

统计侧上下文【实证】：

```java
// NotificationStatImpl$$ExternalSyntheticLambda0.java:27-33
boolean z = !NotificationSettingsHelper.isNotificationsBanned(notificationStatImpl.context, str);
int iCanShowFocusState = settingsManager.canShowFocusState(notificationStatImpl.context, str);
if (-1 == iCanShowFocusState) return null;
return NotificationStatImpl.transformAppList2Map(str, iCanShowFocusState, z);   // 组统计 Map
```

即：**这两个方法只服务于「设置页/统计页展示每个 App 的焦点开关状态」**，不参与渲染判定。

### 2.2 `canShowFocusState` 的真实语义（方法体）

`capture/jadx_sui/sources/com/miui/systemui/notification/NotificationSettingsManager.java:534-587`（JADX 输出为字节码注释形式）【实证】：

```
mNotSupportBlockFocusList / ...Local（mDisableCloudData 时用 Local） → contains(pkg)?
  是 → return -1                      // 「这个包不支持屏蔽焦点」
否：
  getFocusState(prefs, "<pkg>_focus")  // prefs 名 app_notification
  mInstalledPkgsSet 为空 → getLauncherAppPkgs(context) 填充
  pkg 在已安装集合？ / isInSupportBlockFocusXmsList(pkg)?
  mSupportBlockFocusList.contains(pkg)?
  ...
  return (r1 == r0) ? 1 : r0 ; 国际版且已安装 → return r0 ; 否则 return -1
```

`canShowFocusStateApp`【实证，源码级可读】：

```java
// :589-609
public final int canShowFocusStateApp(Context context, String str) {
    List list = this.mDisableCloudData ? this.mNotSupportBlockFocusListLocal : this.mNotSupportBlockFocusList;
    if (!list.contains(str)) {
        int focusState = getFocusState(Prefs.getNotif(context), Prefs.getFocusKey(str));  // "<pkg>_focus"
        if (MiuiConfigs.IS_INTERNATIONAL_BUILD) {
            if (isInSupportBlockFocusXmsList(str) && -1 == focusState) return 1;
        } else if (isInSupportBlockFocusXmsList(str)) {
            if (-1 == focusState) return 1;
        }
        return focusState;
    }
    return -1;
}
```

**取值语义【实证 + 推断】**：`-1` = 未设置/不支持屏蔽；`0` = 用户关了；`1` = 放行。
`getFocusState` 在 key 不存在时返回 `-1`（`:268-271`）。

### 2.3 结论

hook `canShowFocusState*` 返回 `1` **不改变上岛结果**，只是让统计/设置页显示「已开启」。原 `docs/root/anchors.md` §2.1、`03-hook-anchors-table.md` B1 把它列为「白名单判定本体」是**过度解读**，本次降级为「UI 状态查询」。

> 注意：`isInSupportBlockFocusXmsList` 确实被 `canShowFocusState*` 内部调用，但既然这两个方法本身不参与上岛，hook `isInSupportBlockFocusXmsList` 同样无意义。

---

## 3. 插件侧真实闸门：`FocusNotifUtils.canShowFocus`（走 Provider）

### 3.1 插件里谁调用 `canShowFocus`

全插件扫描（6882 个 .java）后，`canShowFocus(` 的调用点**只有 3 处**，且**全部是 `FocusNotifUtils.canShowFocus`**，没有一处是插件 `NotificationSettingsManager.canShowFocus(Context,String)`【实证】：

| 位置 | 上下文 |
|---|---|
| `FocusNotificationController.java:374` | `addDynamicIslandView` 开头判定要不要加岛 |
| `FocusNotifPreHandler.java:347` | `buildNoParamsFocusNotification`（带 `miui.focus.rv` 的自绘分支） |
| `FocusNotifPreHandler.java:1585` | `isNoPermission`（带 `miui.focus.param` 的参数分支） |

插件 `miui.systemui.notification.NotificationSettingsManager` 的 22 个方法里，**在插件内部被调用的只有 4 个**【实证】：

```
canPassXMSPermission(String)              → FocusNotificationController:513
canCustomFocus(String)                    → FocusNotificationController:537, FocusNotifPreHandler:694
isDynamicIslandLiveUpdateBlackList(String)→ FocusNotificationController:1043
isFocusNotificationDeletedBlackList(String)→ HideDeletedFocusController:223
```

`canShowFocus(Context,String)` 定义在 `:128-130`：

```java
public boolean canShowFocus(Context context, String str) {
    return this.mAllowFocusPkgs.contains(str) || DEBUG;
}
```

**零调用。** 它只是与主 APK 同名 API 的镜像，hook 它无效。

### 3.2 `FocusNotifUtils.canShowFocus` 的实现【实证】

```java
// capture/jadx_focus2/.../FocusNotifUtils.java:230-245
public final boolean canShowFocus(Context context, String str, StatusBarNotification sbn) {
    if (NotificationUtil.PKG_CALLKIT.equals(sbn.getPackageName()) && !NotificationUtil.PKG_CALLKIT.equals(str))
        return canShowFocusCallKit(context, str, sbn.getUserId());
    Bundle bundle = new Bundle();
    bundle.putString("package", str);                                    // ★ 入参 key = package
    Bundle bundleCall = call(getContextForUser(context, sbn.getUserId()), "canShowFocus", bundle);
    boolean z2 = false;
    if (bundleCall != null && bundleCall.getBoolean("canShowFocus", false)) z2 = true;   // ★ 返回 key
    NotificationUtil.debugLog(TAG, "canShowFocus: " + z2);
    return z2;
}
```

`call` 的实现（:219-228）：

```java
return context.getContentResolver().call(
    Uri.parse(Const.Provider.NOTIFICATION_PROVIDER),   // "content://statusbar.notification"
    method, (String) null, bundle);
```

### 3.3 Provider 侧真实实现（`NotificationProvider.call`，authority `statusbar.notification`）

```java
// capture/jadx_sui_bad/.../NotificationProvider.java:195-202  【实证】
} else if ("canShowFocus".equals(str)) {
    bundle4.putBoolean("canShowFocus",
        NotificationSettingsManager.getFocusState(
            Prefs.getNotif(getContext()), Prefs.getFocusKey(string)) != 0);
} else if ("canShowFocusState".equals(str)) {
    bundle4.putInt("canShowFocusState", manager.canShowFocusState(getContext(), string));
} else if ("canShowFocusStateApp".equals(str)) {
    bundle4.putInt("canShowFocusStateApp", manager.canShowFocusStateApp(getContext(), string));
}
```

**关键语义【实证】**：`getFocusState` 未设置时返回 `-1`，`-1 != 0` 为 **true**。
所以 **`content://statusbar.notification` 的 `canShowFocus` 在「用户从未设置过该包」时默认返回 true**。

也就是说：对一个**全新安装、从未在系统设置里碰过焦点通知开关**的第三方 App，插件这一层**默认放行**。

### 3.4 公开 Provider（`NotificationProviderPublic`，authority `miui.statusbar.notification.public`）

```java
// capture/jadx_sui/.../NotificationProviderPublic.java:36-59  【实证】
public final Bundle call(String str, String str2, Bundle bundle) {
    if ("getIslandExpanded".equals(str)) { ... }
    String string = bundle.getString("package", "");
    int callingUid = Binder.getCallingUid();
    boolean z = callingUid != 0 && callingUid == MiuiBaseNotifUtil.getPackageUid(getContext(), string);
    boolean z2 = MiuiDebugConfig.DEBUG || (callingUid != 0 &&
            callingUid == MiuiBaseNotifUtil.getPackageUid(context, "com.xiaomi.wearable"));
    if (!z && !z2)
        throw new SecurityException("Package " + string + " is not owned by uid " + callingUid);
    Bundle bundle3 = new Bundle();
    if ("canShowFocus".equals(str)) {
        bundle3.putBoolean("canShowFocus", NotificationSettingsManager.getFocusState(
            Prefs.getNotif(getContext()), Prefs.getFocusKey(string)) != 0);
    }
    return bundle3;
}
```

**约束【实证】**：只能查「自己包名」的焦点状态（UID 归属校验），否则抛 `SecurityException`。返回语义同上（未设置 → true）。

> 这一条修正旧文档：`NotificationProviderPublic` 不是「无权限随便查」，而是**能查但只能查自己**。

### 3.5 Provider 的 authority / 权限（来自 AndroidManifest 实证）

`py -3 capture/axml.py apk/MiuiSystemUI.apk`【实证】：

```
provider com.android.systemui.statusbar.notification.NotificationProviderPublic
         exported=True  authorities=miui.statusbar.notification.public          （无 permission）
provider com.android.systemui.statusbar.notification.NotificationProvider
         exported=True  permission=com.android.systemui.permission.NOTIFICATION
         authorities=keyguard.notification;statusbar.notification;com.miui.notification.notificationUsage
provider com.android.keyguard.NotificationProvider
         exported=False authorities=aod.notification                           （★ 不可外部调用）
```

**修正**：插件用的是 `content://statusbar.notification`（第三个 authority 属于 `NotificationProvider`，需要 `com.android.systemui.permission.NOTIFICATION` 权限）。插件在 SystemUI 进程内调用，天然持权；**外部 `content call` 到 `statusbar.notification` 会被权限挡住**，能用的是 `keyguard.notification`（需 root 或同权限）。

---

## 4. 鉴权顺序：`fetchAuthResult` 的 4 条分支

`FocusNotificationController.fetchAuthResult`（`capture/jadx_focus2/.../FocusNotificationController.java:512-547`）【实证，源码级可读】：

```java
private final void fetchAuthResult(Context context, StatusBarNotification sbn, String str,
                                   Bundle bundle, InflateAndAuthCallBack cb) {
    // ① XMS 开关或包在放行名单 → 直接成功（完全跳过签名）
    if (DynamicFeatureConfig.INSTANCE.getISLAND_XMS_SWITCHER()
            || this.notificationSettingsManager.canPassXMSPermission(sbn.getPackageName())) {
        cb.onAuthSuccess(sbn.getKey(), str); return;
    }
    // ② 国际版 → 直接成功
    if (NotificationUtil.IS_INTERNATIONAL_BUILD) { cb.onAuthSuccess(sbn.getKey(), str); return; }
    // ③ 没有 miui.focus.rv（纯 JSON 参数路径）
    if (!this.focusNotifUtils.hasCustomFocusView(sbn)) {
        if (!this.signatureChecker.checkSignatures(str)) {
            AuthManager.INSTANCE.auth(context, sbn.getKey(), str, cb);   // 走 XMS 服务端鉴权
            return;
        }
        cb.onAuthSuccess(sbn.getKey(), str); return;
    }
    // ④ 有 miui.focus.rv（RemoteViews 自绘路径）—— 完全不经 SignatureChecker
    if (this.notificationSettingsManager.canCustomFocus(sbn.getPackageName())
            || PromotedNotificationParamUtils.isNotificationPromotedOngoing(sbn)) {
        cb.onAuthSuccess(sbn.getKey(), str);
    } else {
        this.focusNotifUtils.resetAllParam(bundle);
        cb.onAuthFailed(sbn.getKey(), str);
    }
}
```

`SignatureChecker` 的**唯一**调用点就是这里（全插件扫描确认）【实证】。
`DynamicFeatureConfig.INSTANCE.getISLAND_XMS_SWITCHER()` 读 `SystemProperties.getBoolean("persist.sys.feature.xms.switcher", false)`（`capture/jadx_focus2/.../DynamicFeatureConfig.java:13`）【实证】。

### 4.1 由此得出的两条可用路径

| 路径 | 触发条件 | 需要过的关卡 |
|---|---|---|
| **A：纯 JSON**（`miui.focus.param`，无 `rv`） | extras 含 `miui.focus.param` 且 `param_island` 非空 | ① `canShowFocus`（Provider，默认 true）② `SignatureChecker` → 失败则 `AuthManager`（XMS 服务端） |
| **B：自绘**（`miui.focus.rv` + `miui.focus.param.custom`） | extras 含 `miui.focus.rv`（RemoteViews） | ① `canShowFocus` ② `canCustomFocus`（插件资源白名单 `config_canShowCustomFocusPackages`）或 `isNotificationPromotedOngoing` |

**路径 B 反而更难过**：`canCustomFocus` 是 `Arrays.asList(resources.getStringArray(R.array.config_canShowCustomFocusPackages)).contains(pkg)`，是**真正的静态白名单**（`capture/jadx_focus2/.../NotificationSettingsManager.java:120-122, 22-23`）【实证】。

### 4.2 `AuthManager` 的真实行为（XMS 服务端鉴权）

`capture/jadx_focus2/.../auth/AuthManager.java`【实证】：

```
bindService(Intent("com.xiaomi.xms.auth.BIND_AUTH_SERVICE").setPackage("com.xiaomi.xmsf"))
SCOPE = ISLAND_XMS_RELEASE ? 20032 : 22624
auth(): bundle{scope, package_name, notification_key} → IAuthService.J(bundle, callback)
result_code == 0 → onAuthSuccess；否则 onAuthFailed
NO_NETWORK_CODE = -400 也在 syncAuthTimeout 的成功判定里（见 getAuthStatus(String,Bundle,...)）
```

**这是一个跨进程服务端判定**，hook 点应在 `AuthManager.auth(...)` 或 `IAuthService` 回调，而不是 `SignatureChecker`。

---

## 5. 「是不是焦点通知」的真正判定：`FocusUtils.isFocusNotification`

`capture/jadx_sui/.../utils/FocusUtils.java:59-69`【实证，源码级可读】：

```java
public static boolean isFocusNotification(Notification notification) {
    try {
        Parcelable parcelable = notification.extras.getParcelable("miui.focus.rv");
        if (notification.extras.getBoolean("miui.focus.isFocus")) return true;
        return parcelable instanceof RemoteViews;
    } catch (Exception unused) { return false; }
}
```

**只认两个东西**：`miui.focus.isFocus=true` 或 `miui.focus.rv` 是 RemoteViews。
**`miui.focus.param` 完全不参与这个判定。**

调用点是 `NotificationEntry` 构造（`NotificationEntry.java:289`）【实证】：

```java
expandedNotification2.mIsFocusNotification = FocusUtils.isFocusNotification(expandedNotification2.getNotification());
```

### 5.1 为什么只写 `miui.focus.param` 也可能成岛

链路是两层的【实证 + 推断】：

```
【第 1 层：主 APK】FocusUtils.isFocusNotification()  → 决定 mIsFocusNotification
      ↓ （为 false 时进不了 FocusCoordinator 的 mFocusNotifications）
【第 2 层：插件】FocusNotificationPluginImpl.onNotificationPosted
      → FocusNotificationController.onNotificationPosted
      → 判定 hasCustomFocusView(sbn) || extras.containsKey("miui.focus.param") || promoted
      → 任一成立就继续走 PreHandler → buildParamsFocusNotification → 建 Template
```

即：`miui.focus.param` 只影响**插件**这一层（`FocusNotificationController.java:1044`）【实证】：

```java
if (!this.focusNotifUtils.hasCustomFocusView(sbn)
        && ((!bundle2.containsKey("miui.focus.param") || bundle2.get("miui.focus.param") == null) && !z2)) {
    // 不是焦点通知 → 清理并 return false
}
```

而主 APK 层的 `mIsFocusNotification=false` 影响的是**统计、状态栏小图标、AOD、分组**等旁路。

> **这是 HyperIsland 为什么能只写 `miui.focus.param` 就上岛、但可能出现「岛上了但状态栏小图标/AOD 不配合」的原因。本次未真机验证，标为【推断】。**

---

## 6. `FocusNotifPreHandler.onNotificationPosted` 的完整分支

`capture/jadx_focus2/.../FocusNotifPreHandler.java:1754-1774`【实证，源码级可读】：

```java
public boolean onNotificationPosted(sbn, isFlip, pluginCtx, sysuiCtx, content, cb, provider) {
    if (!this.mFocusNotifUtils.isSupportFocusNotification(pluginCtx)) return false;   // Settings.System "notification_focus_protocol" > 0
    String pkg = NotificationUtil.getSbnTargetPkg(sysuiCtx, sbn);
    Bundle extras = sbn.getNotification().extras;
    if (extras.containsKey("android.progressSegments") && !isPromotedOngoing(sbn)) { handleProgressStyle(...); return false; }
    this.mFocusNotifUtils.resetParam(extras, Const.Param.EXTRA_FOCUS_ENABLE_ALERT);
    if (this.mFocusNotifUtils.hasCustomFocusView(sbn))
        return buildNoParamsFocusNotification(sbn, pkg, pluginCtx, sysuiCtx, isFlip, content, cb, provider);
    JSONObject focusParam = this.mFocusNotifUtils.parseFocusParam(sysuiCtx, sbn, "miui.focus.param", content);
    if (focusParam == null) return false;
    return buildParamsFocusNotification(sbn, focusParam, sysuiCtx, pluginCtx, pkg, isFlip, content, cb, provider);
}
```

`isSupportFocusNotification`（`FocusNotifUtils.java:321-324`）【实证】：

```java
return Settings.System.getInt(cr, "notification_focus_protocol", 0) > 0;
```

**这是第一个真正的开关**，读 `Settings.System.notification_focus_protocol`，与 `focus_notifs`（`Settings.Secure`）完全不同的 key。

`isNoPermission`（`:1583-1593`）【实证】：

```java
private boolean isNoPermission(Context context, Bundle bundle, JSONObject json, String str, SBN sbn) {
    if (this.mFocusNotifUtils.canShowFocus(context, str, sbn)) return false;   // 有权限 → 不拦
    this.mFocusNotifUtils.resetAllParam(bundle);                              // 没权限 → 清掉所有岛参数
    if (!json.optBoolean("updatable", false)
        && !json.optString("scene","").equals(Const.Scene.FOOD_DELIVERY)
        && !json.optString("scene","").equals(Const.Scene.CAR_HAILING)) return true;
    bundle.putBoolean(Const.Param.EXTRA_FOCUS_ENABLE_ALERT, false);
    return true;
}
```

即：**`canShowFocus` 返回 false 时一定会清岛参数**，`updatable` / `foodDelivery` / `carHailing` 只影响「要不要关提醒」，不能救回岛。所以 `canShowFocus` 一旦被我们 hooked 成 true，`isNoPermission` 直接返回 false，整段清理不执行。

---

## 7. 插件的类加载位置：不是独立进程

- 设备 `ps` 快照（`capture/ps.txt`、`capture/ps2.txt`，960 行）【实证】里**没有** `miui.systemui.plugin` 进程，只有 `com.android.systemui` 与 `com.miui.aod`。
- `MIUISystemUIPlugin.apk` 的 manifest 包名是 `miui.systemui.plugin`，其 activity/service 均未声明 `android:process`（`py -3 capture/axml.py apk/MIUISystemUIPlugin.apk` 实证）。
- 插件类由 SystemUI 的 `PluginInstance$PluginFactory.createPluginContext` 动态加载（HyperIsland 源码用它取 loader，`_hi/HyperIsland-main/android/app/src/main/kotlin/io/github/hyperisland/xposed/hook/SystemUI/extensions/UnlockAllFocusHook.kt:52-75`）。

**结论**：LSPosed scope 应勾 `com.android.systemui`；插件类与主 APK 类**同进程不同 ClassLoader**。旧文档把 `miui.systemui.plugin` 写进 scope.list 是**无效项**（进程不存在，LSPosed 无从注入）。

---

## 8. 复现命令（全部本轮实跑）

```powershell
# 1) 全量反编译（用于全仓库 grep，替代慢速 dex 扫描）
tools\jadx-lead\bin\jadx.bat --no-res --no-inline-anonymous -d capture\jadx_sui_pkg apk\MiuiSystemUI.apk
tools\jadx-lead\bin\jadx.bat --no-res -d capture\jadx_plugin_pkg apk\MIUISystemUIPlugin.apk

# 2) 关键单类
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.android.systemui.statusbar.notification.utils.FocusUtils apk\MiuiSystemUI.apk -d capture\jadx_sui
tools\jadx-lead\bin\jadx.bat --no-res --show-bad-code --single-class com.android.systemui.statusbar.notification.NotificationProvider apk\MiuiSystemUI.apk -d capture\jadx_sui_bad
tools\jadx-lead\bin\jadx.bat --no-res --single-class miui.systemui.notification.focus.FocusNotificationController apk\MIUISystemUIPlugin.apk -d capture\jadx_focus2
tools\jadx-lead\bin\jadx.bat --no-res --single-class miui.systemui.notification.focus.FocusNotifPreHandler apk\MIUISystemUIPlugin.apk -d capture\jadx_focus2
tools\jadx-lead\bin\jadx.bat --no-res --single-class miui.systemui.notification.auth.AuthManager apk\MIUISystemUIPlugin.apk -d capture\jadx_focus2
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.android.server.display.NightWakeNotificationManager apk\framework\miui-services.jar -d capture\jadx_svc

# 3) 方法签名反查（按名字+返回类型）
cd tools
java DexMethod.java "..\apk\MiuiSystemUI.apk" "^(canShowFocus|canShowFocusState|canShowFocusStateApp|canShowFocusMedia|canShowFocusMediaState|isInSupportBlockFocusXmsList|getFocusState|setShowFocus|generateInnerNotifBean)$"
java DexMethod.java "..\apk\MIUISystemUIPlugin.apk" "^(checkSignatures|checkParams|canShowFocus|canCustomFocus|isNoPermission|fetchAuthResult|hasIslandData|hasCustomFocusView|call|isSupportFocusNotification)$"

# 4) 字符串→方法 反查（本轮新增工具 tools/StrRef.java）
java StrRef.java "..\apk\framework\miui-services.jar" focus_notifs updatable_focus_notifs
java StrRef.java "..\capture\sui_dex\classes3.dex" focus_notifs

# 5) Provider authority / 权限
py -3 capture\axml.py apk\MiuiSystemUI.apk | Select-String -Pattern 'provider'
py -3 capture\axml.py apk\MIUISystemUIPlugin.apk | Select-String -Pattern 'process|provider'

# 6) 设备连接（本轮结果：空）
adb devices -l
```

---

## 9. 仍然未验证的部分（不要当结论）

1. **所有结论都是静态的**：`adb devices -l` 本轮仍为空，没有任何真机 logcat / 岛的视觉结果。
2. **`miui.focus.param` 只写 JSON 是否能独立上岛**：§5.1 的两层推断未运行验证。需要真机看「岛是否出现」「状态栏小图标是否被吃」「AOD 是否显示」。
3. **`canShowFocus` Provider 返回 true 后，`canShowFocusState*` 是否在别处被消费**：本次全量 grep 只找到统计与 Provider，但不能排除运行时反射/字符串拼接调用（DexKit 类）。
4. **`AuthManager` 的 `IAuthService` 真实判定逻辑**：服务端在 `com.xiaomi.xmsf` 内，本机没有该 APK 的 dex，未分析。
5. **`FocusNotificationPluginImpl` 在 OS4.0.4.0 上的实际加载时机**：静态只能确认它由 `PluginInstance$PluginFactory` 创建，具体早于/晚于哪些 hook 点未验证。
6. **`islandProperty` 的语义**：`Const` 里只有 `ISLAND_PROPERTY_ONCE = 0`，`1`/`2` 没有枚举定义。本次没有新增证据。
7. **`FocusParamChecker`**：`DexMethod` 全量反查确认该类只有 `<init>()V`，`FocusParamsException` 只有两个构造器；`checkParams(Template)V` 都在 `moduleV3.*ViewHolder` 上。**该类是空壳，不存在可用 hook 点**（本次复核，与上轮判断一致）。
