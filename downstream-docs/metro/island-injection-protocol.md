# 地铁导航注入「超级岛」的真实协议（实证版）

> 对象：HyperOS 4 / Android 17 (SDK37) SystemUI 17.03.260226.r + 插件 18.3.2.67.0
> 引用根：`capture\jadx_plugin_pkg\sources\`（插件本体反编译，最全）→ 下文简写为 `PLUGIN\`
> 约定：**【实证】** = 反编译代码原文直接可读；**【推断】** = 由实证组合推出、未在真机验证。
> 本文只读研究，未修改 `app-superisland`，未构建，未改手机设置。

---

## 0. 一句话结论（先给答案）

| 问题 | 结论 | 依据 |
|---|---|---|
| v1 / v3 怎么分流 | **看 JSON 顶层有没有 `param_v2`（或 `param_voip_v2`）对象，与 `scene` 完全无关** | 【实证】`FocusNotifPreHandler.java:572-596` |
| `carHailing` 用错了吗 | 没"用错"，但它只是 v1 的一个 scene 别名，映射到 `TemplateBaseProgress`；真正的两段进度靠 `progressCount=2`，不是靠 scene | 【实证】`FocusTemplateKt.java:44`、`FocusTemplate.java:897-960` |
| `param_island` 键名猜错了吗 | **错了两处**：①`bigIslandArea` 下还有一个平级 `textInfo`（大岛右侧主体文字）我们没写；②`TextInfo` **没有** `desc`/`subTitle`/`content` 之外的字段，只有 `title`/`content`/`frontTitle`/`showHighlightColor`/`narrowFont`/`turnAnim`/`isTitleDigit` | 【实证】`model\BigIslandArea.java`、`model\TextInfo.java`；样本 `recap\notif_island.txt:421` |
| `pic` 是什么 | **`miui.focus.pics` Bundle 里的 key 字符串**，不是资源名、不是 Uri、不是 Icon | 【实证】`TemplateFactoryV3.java:816-826` |
| 不填 `miui.focus.pics` 会回落成什么 | **不回落**，`getIcon()` 返回 null → 该 ImageView 空着。且若 pics 里声明了 `miui.focus.pic_bg` 却取不到 Icon，整条通知被**直接过滤掉** | 【实证】`FocusTemplate.java:259-261`、`FocusNotifPreHandler.java:607-610` |
| `progress` 是百分比还是站数 | **0–100 百分比**（`ProgressBar.setMax(100)`）。站数必须写进文本 | 【实证】`FocusTemplate.java:885-891` |
| 小岛能显示几段文字 | **0 段**（只有一张图）；唯一例外是大岛右侧 `type=6` 时叠 1 段短文字 | 【实证】`IslandTemplateFactory.java:176-178` |
| 大岛能显示几段 | 左区 1 个 `ImageTextInfo`（可含 `title`+`content` 两行）+ 右区 1 个模块 → 实际 2–3 段文本 | 【实证】`IslandTemplateFactory.java:160-213` |
| 岛会自己消失吗 | 会。`islandTimeout` 秒到点删；通知被 cancel 也立刻删 | 【实证】`DynamicIslandWindowViewController.java:2587-2596`、`FocusNotificationController.java:1111-1143` |

---

## 1. A. SystemUI 侧解析链（实证）

### 1.1 `FocusNotifUtils.hasIslandData` 完整分支

`PLUGIN\miui\systemui\notification\focus\FocusNotifUtils.java:282-310`

```java
public final boolean hasIslandData(StatusBarNotification statusBarNotification) {
    Bundle bundle;
    String string;
    if (statusBarNotification == null) {
        return false;
    }
    try {
        Notification notification = statusBarNotification.getNotification();
        JSONObject jSONObject = (notification == null || (bundle = notification.extras) == null
                || (string = bundle.getString("miui.focus.param")) == null) ? null : new JSONObject(string);
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("param_v2") : null;
        if (jSONObjectOptJSONObject == null && hasCustomFocusView(statusBarNotification)) {
            String string2 = statusBarNotification.getNotification().extras.getString("miui.focus.param.custom");
            jSONObject = string2 != null ? new JSONObject(string2) : null;
        }
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = jSONObject;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null
                ? jSONObjectOptJSONObject.optJSONObject("param_island") : null;
        if (jSONObjectOptJSONObject2 == null) {
            return false;
        }
        String string3 = jSONObjectOptJSONObject2.toString();
        l.e(string3, "toString(...)");
        return string3.length() > 0;
    } catch (Exception e2) {
        e2.printStackTrace();
        return false;
    }
}
```

**逐支解读（这是"准入判据"的第一道门）：**

1. `extras.getString("miui.focus.param")` 为 null → 整个方法 false。**没有 `miui.focus.param` 就没有任何后续机会**（`param_v2` 也不能单独存在）。
2. 若 `miui.focus.param` 是合法 JSON 且含 `param_v2` 对象 → `jSONObjectOptJSONObject = param_v2`；随后 **`param_island` 只在 `param_v2` 里面找**，顶层 `param_island` 被完全忽略（因为 `if (jSONObjectOptJSONObject == null) jSONObjectOptJSONObject = jSONObject;` 不会执行）。
3. 若没有 `param_v2`，且 `hasCustomFocusView(sbn)` 为真（即 `extras.getParcelable("miui.focus.rv") instanceof RemoteViews`，见 `:273-280`）→ 改用 `miui.focus.param.custom` 的内容替换 `jSONObject`，再在其中找 `param_island`。
4. `param_island` 必须存在且 `toString().length() > 0`。

**⚠️ 这条对我们最关键**：我们现在写的是「顶层扁平 + 顶层 `param_island`」的 v1 形态，**必须同时满足** `extras["miui.focus.param"]` 有值且能 `new JSONObject(...)` 成功、且（无 `param_v2`，也没有 `miui.focus.rv`）时直接在顶层找 `param_island` —— 这条路径**理论能过 `hasIslandData`**，但没有 `miui.focus.rv` 时走的是 `hasCustomFocusView=false` 分支，仍然 OK。**真正卡死我们的不是 hasIslandData，而是 §1.3 的 `FocusTemplate` 构造强校验。**

### 1.2 `FocusNotifPreHandler` 关键路径

#### 1.2.1 `onNotificationPosted` —— 总入口（`:1755-1781`）

```java
public boolean onNotificationPosted(StatusBarNotification statusBarNotification, boolean z2, Context context,
        Context context2, FocusNotificationContent focusNotificationContent,
        InflateAndAuthCallBack inflateAndAuthCallBack,
        NotificationListenerController.NotificationProvider notificationProvider) {
    NotificationUtil.debugLog(TAG, "plugin preHandleFocusNotification " + statusBarNotification.getKey());
    if (!this.mFocusNotifUtils.isSupportFocusNotification(context)) {
        return false;                                                   // ← ① 总开关
    }
    String sbnTargetPkg = NotificationUtil.getSbnTargetPkg(context2, statusBarNotification);
    Bundle bundle = statusBarNotification.getNotification().extras;
    if (statusBarNotification.getNotification().extras.containsKey("android.progressSegments")
            && !PromotedNotificationParamUtils.isNotificationPromotedOngoing(statusBarNotification)) {
        handleProgressStyle(context, bundle, statusBarNotification, z2); // ← ② 进度段通知被截走
        return false;
    }
    this.mFocusNotifUtils.resetParam(bundle, Const.Param.EXTRA_FOCUS_ENABLE_ALERT);
    if (this.mFocusNotifUtils.hasCustomFocusView(statusBarNotification)) {
        return buildNoParamsFocusNotification(...);                     // ← ③ 有 miui.focus.rv 走「自定义视图」路
    }
    JSONObject focusParam = this.mFocusNotifUtils.parseFocusParam(context2, statusBarNotification,
            "miui.focus.param", focusNotificationContent);              // ← ④ 走「参数」路
    if (focusParam == null) {
        return false;
    }
    return buildParamsFocusNotification(...);
}
```

- ① `isSupportFocusNotification`（`FocusNotifUtils.java:321-324`）：`Settings.System.getInt(cr, "notification_focus_protocol", 0) > 0`。若为 0，**整条链直接 return false，什么都不做**。
- ② 只要 extras 里有 `android.progressSegments` 且不是 promoted-ongoing 通知，就被 `handleProgressStyle` 截走；而该方法体是空的（`:705-706`）：

```java
private void handleProgressStyle(Context context, Bundle bundle, StatusBarNotification statusBarNotification, boolean z2) {
}
```
**【实证】`android.progressSegments` 是"禁区"，写了它反而上不了岛。**
- ③ `hasCustomFocusView` 为真 → 走 `buildNoParamsFocusNotification`，读的是 `miui.focus.param.custom`（`:341`），**不是 `miui.focus.param`**。这条路径必须有 `miui.focus.rv`（RemoteViews），否则 `createCustomView` 抛 `FocusParamsException("remoteviews is null")`（`:431-433`）。
- ④ 否则读 `miui.focus.param`（字面量，`:1770`），走 `buildParamsFocusNotification`。

#### 1.2.2 `isNoPermission` 全文 + `resetAllParam` 删哪些键

`FocusNotifPreHandler.java:1584-1594`

```java
private boolean isNoPermission(Context context, Bundle bundle, JSONObject jSONObject, String str,
        StatusBarNotification statusBarNotification) {
    if (this.mFocusNotifUtils.canShowFocus(context, str, statusBarNotification)) {
        return false;
    }
    this.mFocusNotifUtils.resetAllParam(bundle);
    if (!jSONObject.optBoolean("updatable", false)
            && !jSONObject.optString(Const.Param.SCENE, "").equals(Const.Scene.FOOD_DELIVERY)
            && !jSONObject.optString(Const.Param.SCENE, "").equals(Const.Scene.CAR_HAILING)) {
        return true;
    }
    bundle.putBoolean(Const.Param.EXTRA_FOCUS_ENABLE_ALERT, false);
    return true;
}
```

`resetAllParam`（`FocusNotifUtils.java:460-469`）**只删 7 个键**：

```java
public final void resetAllParam(Bundle extras) {
    resetParam(extras, "miui.focus.rv");                                        // miui.focus.rv
    resetParam(extras, Const.Param.LAYOUT_NIGHT);                               // miui.focus.rvNight
    resetParam(extras, Const.Param.LAYOUT_AOD);                                 // miui.focus.rvAod
    resetParam(extras, Const.Param.LAYOUT_FULL_AOD);                            // miui.focus.rv.fullAod
    resetParam(extras, Const.Param.TICKER);                                     // miui.focus.ticker
    resetParam(extras, Const.Param.IS_FOCUS_LAYOUT);                            // miui.focus.isFocus
    resetParam(extras, Const.Param.EXTRA_FOCUS_DARK_ISLAND_EXPAND_VIEW);        // miui.focus.rv.island.expand
}
```

> **注意**：`resetAllParam` **不删** `miui.focus.param`、`miui.focus.pics`、`miui.focus.actions`。所以"无权限被清"之后 JSON 还在，岛仍可能被读；只是 RemoteViews 没了。

**保活白名单（`isNoPermission` 层面）= `updatable=true` ∪ `scene∈{foodDelivery, carHailing}`。**
但两者都是 `return true`（= 拦住，不让它作为普通通知显示），区别只在于：白名单成员会额外 `putBoolean(miui.focus.enableAlert, false)`。

#### 1.2.3 `buildParamsFocusNotification` / `fillParamsFocusNotification` —— **v1 vs v3 真实分流**

`FocusNotifPreHandler.java:366-375`

```java
private boolean buildParamsFocusNotification(StatusBarNotification statusBarNotification, JSONObject jSONObject,
        Context context, Context context2, String str, boolean z2,
        FocusNotificationContent focusNotificationContent, InflateAndAuthCallBack inflateAndAuthCallBack,
        NotificationListenerController.NotificationProvider notificationProvider) {
    boolean zOptBoolean = jSONObject.optBoolean(Const.Param.FILTER_WHEN_NO_PERMISSION, false);
    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param_v2");
    boolean zOptBoolean2 = jSONObjectOptJSONObject != null
            ? jSONObjectOptJSONObject.optBoolean(Const.Param.FILTER_WHEN_NO_PERMISSION, false) : zOptBoolean;
    if (!isNoPermission(context2, statusBarNotification.getNotification().extras, jSONObject, str, statusBarNotification)) {
        return fillParamsFocusNotification(context2, context, statusBarNotification, jSONObject, z2, zOptBoolean2,
                focusNotificationContent, inflateAndAuthCallBack, notificationProvider);
    }
    statusBarNotification.getNotification().extras.putBoolean(Const.Param.FILTER_WHEN_NO_PERMISSION, zOptBoolean2);
    return zOptBoolean2;
}
```

`FocusNotifPreHandler.java:568-617`（**这是全篇最重要的分流点**）

```java
private boolean fillParamsFocusNotification(Context context, Context context2, StatusBarNotification statusBarNotification,
        JSONObject jSONObject, boolean z2, boolean z3, FocusNotificationContent focusNotificationContent,
        InflateAndAuthCallBack inflateAndAuthCallBack,
        NotificationListenerController.NotificationProvider notificationProvider) {
    if (jSONObject == null) {
        return true;
    }
    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param_v2");            // :572
    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(Const.Param.PARAM_VOIP_V2); // :573 "param_voip_v2"
    JSONObject jSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject
            : jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2 : jSONObject;   // :574
    if (jSONObject2.has(Const.Param.SEQUENCE)) {                                          // :575 "sequence"
        Long orDefault = this.mFocusNotifUtils.getMaxSeq().getOrDefault(statusBarNotification.getKey(), Long.MIN_VALUE);
        long jOptLong = jSONObject2.optLong(Const.Param.SEQUENCE, Long.MIN_VALUE);
        if (jOptLong <= orDefault.longValue()) {
            Log.w(TAG, "filterOut old " + statusBarNotification.getKey() + ", " + jOptLong + "<" + orDefault);
            return true;                                                                  // ← 旧的 sequence 直接丢
        }
        this.mFocusNotifUtils.getMaxSeq().put(statusBarNotification.getKey(), Long.valueOf(jOptLong));
    }
    try {
    } catch (Exception e2) { ... }
    if (jSONObjectOptJSONObject != null || jSONObjectOptJSONObject2 != null) {             // :590  ★ 分流
        if (canRemoveFocusNotification(jSONObject2, statusBarNotification, notificationProvider, "remove focus notification v2")) {
            return true;
        }
        this.mTemplateFactoryV3.createTemplate(context, context2, jSONObject2, statusBarNotification, z2,
                focusNotificationContent, inflateAndAuthCallBack);                          // :594  → V3
        return false;
    }
    if (canRemoveFocusNotification(jSONObject2, statusBarNotification, notificationProvider, "remove focus notification v1")) {
        return true;
    }
    FocusTemplate focusTemplateCovert = FocusTemplateKt.covert(jSONObject2, z2);            // :600  → V1
    if (!this.mFocusNotifUtils.getOS1Template().containsKey(statusBarNotification.getKey())
            || !isSameSceneOrPic(focusTemplateCovert, this.mFocusNotifUtils.getOS1Template().get(statusBarNotification.getKey()))) {
        focusNotificationContent.reset();
    }
    this.mFocusNotifUtils.getOS1Template().put(statusBarNotification.getKey(), focusTemplateCovert);
    if (focusTemplateCovert != null) {
        NotificationUtil.debugLog(TAG, "focusScene=" + focusTemplateCovert);
        if (focusTemplateCovert.bgPicDownloadFail(statusBarNotification.getNotification().extras.getBundle("miui.focus.pics"))) {
            Log.e(TAG, "bgPicDownloadFail filterOut");
            return true;                                                                   // ← 背景图失败 → 整条过滤
        }
        focusTemplateCovert.wrapNotification(context, statusBarNotification, focusNotificationContent);
        inflateAndAuthCallBack.onInflateSuccess(statusBarNotification.getKey(), focusNotificationContent);
        inflateAndAuthCallBack.onInflateFinish(statusBarNotification.getKey(), focusNotificationContent);
        return false;
    }
    return false;
}
```

> **【实证 · 纠正】** v1/v3 的分流条件 **只有一条**：`focusParam` 顶层是否存在 `param_v2` 或 `param_voip_v2` **JSONObject**。
> - 有 → `TemplateFactoryV3.createTemplate()`（结构驱动，Gson）
> - 没有 → `FocusTemplateKt.covert()`（**scene 驱动**，scene→模板类查表）
>
> **推论**：`scene` 在 v3 里**完全不参与分发**。对 `focus\` 目录全量 grep `"scene"|SCENE|getScene`，命中只有 `Const` / `FocusNotifPreHandler` / `FocusTemplate*` / `template\Template*`（v1 体系），`templateV3\` 下**零命中**。

`canRemoveFocusNotification`（`:377-384`）：JSON 里 `"cancel": true` → `FocusNotificationUtil.cancelNotification(sbn)` 并 return true（= 主动撤岛）。

#### 1.2.4 `fillCustomViewNotifiParams` —— `param.custom` 路径如何落到 extras（`:517-566`）

```java
private void fillCustomViewNotifiParams(StatusBarNotification statusBarNotification, Context context,
        JSONObject jSONObject, Notification notification, Bundle bundle) {
    ...
    focusNotifPreHandler.handleAodAndStatusBar(notification, context2, jSONObject);
    int iOptInt = jSONObject.optInt(Const.Param.TIMEOUT_MIN, ResponsivePolicy.THRESHOLD_FOLD_SQUEEZE_WINDOW); // "timeout"
    long j2 = iOptInt < 0 ? 5000L : 60000 * iOptInt;                      // ← timeout 单位 = 分钟
    boolean zOptBoolean = jSONObject.optBoolean(Const.Param.ENABLE_FLOAT, false);   // "enableFloat"
    boolean zOptBoolean2 = jSONObject.optBoolean(Const.Param.IS_FIRST_FLOAT, true); // "islandFirstFloat"
    boolean zOptBoolean3 = jSONObject.optBoolean("updatable", false);
    String strOptString = jSONObject.optString(Const.Param.ORDER_ID, "");
    String strOptString2 = jSONObject.optString(Const.Param.OUT_EFFECT_SRC);
    String strOptString3 = jSONObject.optString("reopen", Const.Param.REOPEN_FALSE);
    bundle.putBoolean(Const.Param.EXTRA_ENABLE_FLOAT, zOptBoolean);       // miui.enableFloat
    bundle.putBoolean(Const.Param.EXTRA_ISLAND_FIRST_FLOAT, zOptBoolean2); // miui.island.firstFloat
    bundle.putString("miui.orderId", strOptString);
    ...
    bundle.putLong(Const.Param.EXTRA_MIUI_TIMEOUT, j2);                   // miui.timeout (ms)
    bundle.putString("miui.effect.src", strOptString2);
    boolean zOptBoolean4 = jSONObject.optBoolean("isShowNotification", true);
    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param_island");
    bundle.putBoolean(Const.Param.SHOW_NOTIFICATION,
            (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt(Const.DynamicIsland.KEY_ISLAND_PROPERTY, -1) != 0)
                    ? zOptBoolean4 : false);                              // ★ islandProperty==0 → 强制不显示普通通知
    if (zOptBoolean3) {
        bundle.putString(Const.Param.EXTRA_FOCUS_REOPEN, strOptString3);      // miui.focus.reopen
        bundle.putBoolean(Const.Param.EXTRA_FOCUS_ENABLE_ALERT, zOptBoolean);// miui.focus.enableAlert
        notification.flags &= -17;                                            // 清 FLAG_AUTO_CANCEL(16)
    } else {
        bundle.remove(Const.Param.EXTRA_FOCUS_REOPEN);
        notification.flags |= 16;
    }
    if (PromotedNotificationParamUtils.isNotificationPromotedOngoing(statusBarNotification)) {
        if (z2) { notification.flags |= 16; } else { notification.flags &= -17; }
    }
}
```

> **★ 关键副作用**：`param_island.islandProperty == 0` → `show_notification = false`，即**岛显示了但通知栏里没有这条通知**（"只上岛不进通知栏"）。这与 `Const.ISLAND_PROPERTY_ONCE = 0`（`Const.java:62`）语义一致。

### 1.3 `FocusTemplateKt.initTemplateMap()` —— 完整 15 条 scene→模板映射

`PLUGIN\miui\systemui\notification\focus\template\FocusTemplateKt.java:36-56`（**原文**）

```java
public static final void initTemplateMap() {
    Map<String, c> map = templateMaps;
    if (map.isEmpty()) {
        map.put(Const.Template.TEMPLATE_BASE, u.a(TemplateBase.class));                       // 1
        map.put(Const.Scene.SMART_HOME_ALERT, u.a(TemplateBase.class));                       // 2
        map.put(Const.Scene.SOS, u.a(TemplateBase.class));                                    // 3
        map.put(Const.Scene.MISSED_CALLS, u.a(TemplateBase.class));                           // 4
        map.put(Const.Template.TEMPLATE_BASE_PROGRESS, u.a(TemplateBaseProgress.class));      // 5
        map.put(Const.Scene.CAR_HAILING, u.a(TemplateBaseProgress.class));                    // 6
        map.put("events", u.a(TemplateBaseProgress.class));                                   // 7
        map.put(Const.Template.TEMPLATE_BASE_REVERT, u.a(TemplateRevert.class));              // 8
        map.put(Const.Scene.VERIFY_CODE, u.a(TemplateRevert.class));                          // 9
        map.put(Const.Scene.RECORDER, u.a(TemplateRevert.class));                             // 10
        map.put("alarm", u.a(TemplateRevert.class));                                          // 11
        map.put(Const.Scene.TIMER, u.a(TemplateRevert.class));                                // 12
        map.put(Const.Template.TEMPLATE_BASE_REVERT_PROGRESS, u.a(TemplateRevertProgress.class)); // 13
        map.put(Const.Scene.FOOD_DELIVERY, u.a(TemplateRevertProgress.class));                // 14
        map.put(Const.Template.TEMPLATE_BASE_REVERT_OVERSIZE, u.a(TemplateRevertOversize.class)); // 15
        NotificationUtil.debugLog(Const.TAG, "v1 all temp=" + map.size() + ", " + map);
    }
}
```

**展开成字符串常量后的完整表**（常量值出处 `Const.java:263-281`）：

| # | scene / template key 字符串 | 常量名 | 模板类 | 该类 `@SceneName` 声明 |
|---|---|---|---|---|
| 1 | `templateBaseScene` | `Const.Template.TEMPLATE_BASE` | `TemplateBase` | `smartHomeAlert, sos, missedCalls, templateBaseScene` |
| 2 | `smartHomeAlert` | `Const.Scene.SMART_HOME_ALERT` | `TemplateBase` | 同上 |
| 3 | `sos` | `Const.Scene.SOS` | `TemplateBase` | 同上 |
| 4 | `missedCalls` | `Const.Scene.MISSED_CALLS` | `TemplateBase` | 同上 |
| 5 | `templateBaseProgressScene` | `Const.Template.TEMPLATE_BASE_PROGRESS` | `TemplateBaseProgress` | `carHailing, events, templateBaseProgressScene` |
| 6 | `carHailing` | `Const.Scene.CAR_HAILING` | `TemplateBaseProgress` | 同上 |
| 7 | `events` | 字面量 | `TemplateBaseProgress` | 同上 |
| 8 | `templateRevertScene` | `Const.Template.TEMPLATE_BASE_REVERT` | `TemplateRevert` | `verifyCode, recorder, alarm, timer, templateRevertScene` |
| 9 | `verifyCode` | `Const.Scene.VERIFY_CODE` | `TemplateRevert` | 同上 |
| 10 | `recorder` | `Const.Scene.RECORDER` | `TemplateRevert` | 同上 |
| 11 | `alarm` | 字面量 | `TemplateRevert` | 同上 |
| 12 | `timer` | `Const.Scene.TIMER` | `TemplateRevert` | 同上 |
| 13 | `templateRevertProgressScene` | `Const.Template.TEMPLATE_BASE_REVERT_PROGRESS` | `TemplateRevertProgress` | `foodDelivery, templateRevertProgressScene` |
| 14 | `foodDelivery` | `Const.Scene.FOOD_DELIVERY` | `TemplateRevertProgress` | 同上 |
| 15 | `templateRevertOversizeScene` | `Const.Template.TEMPLATE_BASE_REVERT_OVERSIZE` | `TemplateRevertOversize` | `anniversary, templateRevertOversizeScene` |

**⚠️ 一处真实缺口【实证】**：`Const.Scene.ANNIVERSARY = "anniversary"`（`Const.java:264`）被 `TemplateRevertOversize` 的 `@SceneName` 声明（`TemplateRevertOversize.java:18`）承认，但 **`initTemplateMap()` 里没有 `"anniversary"` 这个 key**。所以 v1 写 `scene:"anniversary"` → `templateMaps.get()` 返回 null → `covert()` 返回 null（`FocusTemplateKt.java:25-28`）→ 岛不显示。**说明 `@SceneName` 注解与实际查表是两套东西，不能拿注解当映射表。**

### 1.4 每个 v1 模板类读哪些字段

**`TemplateBaseProgress`**（`template\TemplateBaseProgress.java:30-36`）—— `carHailing` / `events` / `templateBaseProgressScene` 用这个：

```java
public TemplateBaseProgress(JSONObject param) {
    super(param);
    l.f(param, "param");
    this.progress = param.optInt("progress", -1);                              // 默认 -1 = 不显示进度条
    this.progressCount = param.optInt(Const.Param.PROGRESS_COUNT, 1);          // "progressCount"，默认 1
    this.showSmallIcon = param.optBoolean(Const.Param.SHOW_SMALL_ICON, true);  // "showSmallIcon"，默认 true
}
```

其余字段全部来自父类 `FocusTemplate`（见 §1.5）。

**`FocusTemplate` 构造函数（`:92-164`）—— 所有 v1 模板的公共必填/选填字段表**

| 键 | 读取方式 | 必填 | 行为 |
|---|---|---|---|
| `protocol` | `param.get("protocol")` → cast Int | **强必填** | 缺失/类型错 → 抛 `JSONException`/`ClassCastException`，`parseFocusParam` 捕获后 `resetAllParam`（`FocusNotifUtils.java:358-367`） |
| `scene` | `param.get("scene")` → cast String | **强必填** | 同上 |
| `title` | `optString("title")` | **必填（除 `TemplateRevert`）** | `:149-151` `if (TextUtils.isEmpty(title) && !(this instanceof TemplateRevert)) throw new FocusParamsException("title is empty")` |
| `content` | `optString("content")` | 与 desc 二选一 | `:126-140` 若 `content` 为空且 `desc1`/`desc2` 都空 → `throw new FocusParamsException("Both content and desc are null")` |
| `desc1` / `desc2` | `optString` | 否 | `:108-115` 两者用 `丨` 拼接成 `desc` |
| `ticker` | `optString("ticker")` | 否 | `:102` |
| `tickerPic` / `tickerPicDark` | `optString` | 否 | `:103-104` |
| `aodTitle` / `aodPic` | `optString` | 否 | `:105-106` |
| `timeout` | `optInt(...,384)` | 否 | **单位分钟**，`<0` → 5000ms（`FocusTemplate.java:107` + `FocusNotifPreHandler.java:534-535`） |
| `colorBg`/`colorTitle`/`colorTitleDark`/`colorContent`/`colorContentDark`/`colorDesc`/`colorDescDark` | `optString` → `safeParseColor` | 否 | `:117-125` |
| `updatable` | `optBoolean` | 否 | **`:141` 见下** |
| `enableFloat` / `islandFirstFloat` | `optBoolean` | 否 | `:142-143`，`islandFirstFloat` 默认 **true** |
| `orderId` / `padding` / `reopen` | `optString`/`optBoolean` | 否 | `:144-148`，`reopen` 默认 `"close"` |
| `progress` / `progressCount` / `showSmallIcon` | 仅 `TemplateBaseProgress` | 否 | 见上 |

**`updatable` 的真实推导（`FocusTemplate.java:141`）—— 我们之前完全没利用这条**：

```java
this.updatable = (param.optBoolean("updatable", false)
        || l.b(this.scene, Const.Scene.FOOD_DELIVERY)
        || l.b(this.scene, Const.Scene.CAR_HAILING))
        && hasPermission();
```

> **【实证】** `scene = "carHailing"` 或 `"foodDelivery"` 会**自动把 `updatable` 置 true**（只要 `hasPermission()`）。
> 这意味着我们现在写 `scene:"carHailing"` 其实已经拿到了"可更新"资格 —— 问题不在这里，在下文 §1.6 的 `progress` 语义与 §2 的样本对照。

`wrapNotification`（`FocusTemplate.java:1046-1073`）—— v1 把 JSON 字段落到 extras 的**唯一出口**：

```java
public void wrapNotification(Context ctx, StatusBarNotification sbn, FocusNotificationContent focusContent) {
    this.bitmapBundle = sbn.getNotification().extras.getBundle("miui.focus.pics");     // ★ pics
    this.actionBundle = sbn.getNotification().extras.getBundle(Const.Param.PARAM_ACTION_BUNDLE); // miui.focus.actions
    handleAodAndStatusBar(sbn, ctx);
    handleTimeout(sbn, this.timeoutMin);
    sbn.getNotification().extras.putBoolean(Const.Param.EXTRA_CUSTOM_HIDE_BORDER, true);   // miui.customHideBorder
    sbn.getNotification().extras.putBoolean(Const.Param.EXTRA_ENABLE_FLOAT, this.enableFloat);      // miui.enableFloat
    sbn.getNotification().extras.putBoolean(Const.Param.EXTRA_ISLAND_FIRST_FLOAT, this.isFirstFloat); // miui.island.firstFloat
    sbn.getNotification().extras.putString("miui.orderId", this.orderId);
    sbn.getNotification().extras.putString(Const.Param.SCENE, this.scene);               // miui.focus.scene? 实际 key = "scene"
    if (this.updatable) {
        sbn.getNotification().extras.putString(Const.Param.EXTRA_FOCUS_REOPEN, this.reopen);      // miui.focus.reopen
        sbn.getNotification().extras.putBoolean(Const.Param.EXTRA_FOCUS_ENABLE_ALERT, this.enableFloat); // miui.focus.enableAlert
        sbn.getNotification().flags &= -17;                                              // 清 FLAG_AUTO_CANCEL
    } else {
        sbn.getNotification().extras.remove(Const.Param.EXTRA_FOCUS_REOPEN);
        sbn.getNotification().flags |= 16;                                               // 加 FLAG_AUTO_CANCEL
    }
    ArrayList<Integer> arrayList = new ArrayList<>();
    arrayList.add(Integer.valueOf(R.id.focus_title));
    arrayList.add(Integer.valueOf(R.id.focus_subtitle));
    arrayList.add(Integer.valueOf(R.id.focus_content));
    sbn.getNotification().extras.putIntegerArrayList(Const.Param.TEXT_VIds, arrayList);  // miui.focus.textIds
    buildRemoteViews(ctx, sbn, focusContent);
}
```

> **★ 最重要的一条机制**：`updatable` 的真身是 **`notification.flags` 上的 `FLAG_AUTO_CANCEL(16)` 被清掉**（`flags &= -17`）。不清这个 flag，通知一旦"完成"就被系统回收，岛跟着消失。
> 注意 `wrapNotification` 里 `putString(Const.Param.SCENE, ...)`，`Const.SCENE = "scene"`（`Const.java:215`）—— **写的是无前缀的 `scene`，不是 `miui.focus.scene`**。

### 1.5 `progress` / `progressCount` 的真实渲染逻辑（`FocusTemplate.java:831-961`）

```java
public final void setRemoteViewsProgress(Context ctx, View v2, int i2, int i3, boolean z2, boolean z3,
        boolean z4, boolean z5, int i4, StatusBarNotification sbn, boolean z6) {
    ...
    if (i2 < 0) {                                                     // progress < 0 → 不显示进度条
        int dimensionPixelSize = ctx.getResources().getDimensionPixelSize(...);
        ...
        layoutParams.height = dimensionPixelSize;
        return;
    }
    View viewFindViewById2 = v2.findViewById(R.id.progressbar_container);
    if (viewFindViewById2 != null) { viewFindViewById2.setVisibility(0); }
    ...
    ProgressBar progressBar = (ProgressBar) v2.findViewById(R.id.focus_progress_info1);
    ImageView imageView = (ImageView) v2.findViewById(R.id.progress_point1);
    if (progressBar != null) { progressBar.setMax(100); }              // ★ 100 刻度
    if (progressBar != null) { progressBar.setProgress(i2); }          // ★ i2 = progress 直接当百分比
    int i7 = R.drawable.point_select;
    int i8 = R.drawable.point_done;
    ProgressBar progressBar2 = (ProgressBar) v2.findViewById(R.id.focus_progress_info2);
    ImageView imageView2 = (ImageView) v2.findViewById(R.id.progress_point2);
    if (i2 == 100 && i3 == 1 && imageView != null) {                   // progressCount==1 且到 100 → 单点选中
        imageView.setImageResource(i7);
    }
    if (i3 > 1) {                                                      // ★ progressCount > 1 → 双段进度条
        if (progressBar2 != null) { progressBar2.setVisibility(0); }
        if (imageView2 != null) { imageView2.setVisibility(0); }
        if (progressBar != null) { progressBar.setMax(50); }           // 前段 max=50
        if (progressBar != null) { progressBar.setProgress(i2); }
        if (progressBar2 != null) { progressBar2.setMax(50); }         // 后段 max=50
        if (progressBar2 != null) { progressBar2.setProgress(i2 - 50); }  // 后段 = progress-50
        if (i2 < 50) {
            imageView.setImageResource(i4);                            // 中间点未达（i4 默认 point_unselect）
            imageView.setImageTintBlendMode(BlendMode.DST);
        } else if (i2 == 50) {
            imageView.setImageResource(i7);                            // 中间点 = point_select
            imageView.setImageTintBlendMode(BlendMode.SRC_IN);
        } else if (i2 >= 51) {
            imageView.setImageResource(i8);                            // 中间点 = point_done
            imageView.setImageTintBlendMode(BlendMode.SRC_IN);
        }
        if (i2 < 99) {
            imageView2.setImageResource(i4);                           // 末端点未达
            imageView2.setImageTintBlendMode(BlendMode.DST);
            return;
        }
        if (i2 >= 100) {
            imageView2.setImageResource(i7);                           // 末端点选中
            imageView2.setImageTintBlendMode(BlendMode.SRC_IN);
        }
    }
}
```

**结论（实证）**：
- `progress` = **0–100 的百分比整数**，直接塞 `ProgressBar.setProgress()`。**它不是站数。**
- `progressCount` = **进度条段数**。`1` → 单段 0–100；`>1` → **双段**（前段 0–50、后段 0–50，中间有 `progress_point1` 标记，末端 `progress_point2`）。
- **双段 + 中间点 = 小米官方给"两阶段任务"（如：去程/换乘后、取餐前/取餐后）的原生表达**。这就是"换乘前/换乘后"能画出来的唯一原生形态。
- `progress < 0` 并非"进度为 0"，而是**彻底不渲染进度条容器**，只改容器高度（`:837-845`）。
- 图标资源固定为 `R.drawable.point_select` / `point_done` / 传入的 `i4`（默认 `R.drawable.point_unselect`）。**没有"●●●○○○"式的多圆点模板** —— 只有 2 个点（中间 + 末端）+ 2 段条。

`progressCount` 无法表达"N 站"圆点串。**若一定要画 `●●●○○○`，最接近的可行表达是：**
1. 把 `progress` 设为 `已过站数/总站数*100`，用双段条的填充长度表达位置（最贴近官方）；
2. 站数用文本承载：大岛右区 `imageTextInfoRight.textInfo.title = "还有3站"`；
3. 若必须"点阵"，唯一路径是 `miui.focus.rv` 自定义 RemoteViews（`hasCustomFocusView` 路），自己画 ImageView 圆点 —— 但那要求我们自己发 RemoteViews，LSPosed 侧成本高得多。

### 1.6 `IslandTemplateFactory.chooseModule` —— `param_island` 的真实解析（**核心**）

`PLUGIN\miui\systemui\dynamicisland\template\IslandTemplateFactory.java:150-214`（**原文**）

```java
private final String chooseModule(IslandTemplate islandTemplate, String str) throws IslandParamsException {
    Integer type; Integer type2; Integer type3; Integer type4;
    ImageTextInfo imageTextInfoRight; Integer type5;
    BigIslandArea bigIslandArea = islandTemplate.getBigIslandArea();
    SmallIslandArea smallIslandArea = islandTemplate.getSmallIslandArea();
    int iHashCode = str.hashCode();
    if (iHashCode == -100870023) {                                   // "area_left"
        if (!str.equals(AREA_LEFT)) { return ""; }
        ImageTextInfo imageTextInfoLeft = bigIslandArea != null ? bigIslandArea.getImageTextInfoLeft() : null;
        if ((imageTextInfoLeft != null ? imageTextInfoLeft.getType() : null) == null
                || (((type = imageTextInfoLeft.getType()) == null || type.intValue() != 1)
                    && ((type2 = imageTextInfoLeft.getType()) == null || type2.intValue() != 5))) {
            throw new IslandParamsException("bigIslandArea.imageTextInfoLeft.type is null or not 1 or 5");
        }
        Integer type6 = imageTextInfoLeft.getType();
        if (type6 != null && type6.intValue() == 1) {
            return DynamicIslandConstants.MODULE_IMAGE_TEXT_1;
        }
        Integer type7 = imageTextInfoLeft.getType();
        return (type7 != null && type7.intValue() == 5) ? DynamicIslandConstants.MODULE_ICON_FIXED_WIDTH_TEXT : "";
    }
    if (iHashCode != 1173657578) {
        if (iHashCode == 1174694613 && str.equals(AREA_SMALL)) {      // "area_small"
            return (smallIslandArea != null ? smallIslandArea.getCombinePicInfo() : null) != null
                    ? DynamicIslandConstants.MODULE_COMBINE_PIC
                    : (bigIslandArea == null || (imageTextInfoRight = bigIslandArea.getImageTextInfoRight()) == null
                        || (type5 = imageTextInfoRight.getType()) == null || type5.intValue() != 6)
                        ? DynamicIslandConstants.MODULE_PIC_SMALL_ISLAND
                        : DynamicIslandConstants.MODULE_SMALL_TEXT_OVER_ICON;
        }
        return "";
    }
    if (!str.equals(AREA_RIGHT)) { return ""; }                       // "area_right"
    ImageTextInfo imageTextInfoRight2 = bigIslandArea != null ? bigIslandArea.getImageTextInfoRight() : null;
    if (imageTextInfoRight2 != null
            && (((type3 = imageTextInfoRight2.getType()) == null || type3.intValue() != 1)
                && ((type4 = imageTextInfoRight2.getType()) == null || type4.intValue() != 5))) {
        ImageTextInfo imageTextInfoRight3 = bigIslandArea.getImageTextInfoRight();
        Integer type8 = imageTextInfoRight3 != null ? imageTextInfoRight3.getType() : null;
        if (type8 != null && type8.intValue() == 2) { return DynamicIslandConstants.MODULE_IMAGE_TEXT_2; }
        if (type8 != null && type8.intValue() == 3) { return DynamicIslandConstants.MODULE_IMAGE_TEXT_3; }
        if (type8 != null && type8.intValue() == 4) { return DynamicIslandConstants.MODULE_IMAGE_TEXT_4; }
        if (type8 != null && type8.intValue() == 6) { return DynamicIslandConstants.MODULE_TEXT_OVER_ICON; }
    }
    if ((bigIslandArea != null ? bigIslandArea.getFixedWidthDigitInfo() : null) != null) {
        return DynamicIslandConstants.MODULE_FIXED_WIDTH_DIGIT;
    }
    if ((bigIslandArea != null ? bigIslandArea.getSameWidthDigitInfo() : null) != null) {
        return DynamicIslandConstants.MODULE_SAME_WIDTH_DIGIT;
    }
    if ((bigIslandArea != null ? bigIslandArea.getProgressTextInfo() : null) != null) {
        return DynamicIslandConstants.MODULE_PROGRESS_TEXT;
    }
    if ((bigIslandArea != null ? bigIslandArea.getTextInfo() : null) != null) {
        return DynamicIslandConstants.MODULE_TEXT;
    }
    return (bigIslandArea != null ? bigIslandArea.getPicInfo() : null) != null
            ? DynamicIslandConstants.MODULE_PIC : "";
}
```

**`MODULE_*` 真实取值**（`DynamicIslandConstants.java:241-254`）

```java
public static final String MODULE_COMBINE_PIC            = "moduleCombinePic";
public static final String MODULE_FIXED_WIDTH_DIGIT      = "moduleFixedWidthDigit";
public static final String MODULE_ICON_FIXED_WIDTH_TEXT  = "moduleIconFixedWidthText";
public static final String MODULE_IMAGE_TEXT_1           = "moduleImageText_1";
public static final String MODULE_IMAGE_TEXT_2           = "moduleImageText_2";
public static final String MODULE_IMAGE_TEXT_3           = "moduleImageText_3";
public static final String MODULE_IMAGE_TEXT_4           = "moduleImageText_4";
public static final String MODULE_PIC                    = "modulePic";
public static final String MODULE_PIC_SMALL_ISLAND       = "modulePicSmallIsland";
public static final String MODULE_PROGRESS_TEXT          = "moduleImageText";     // ★ 注意：不是 moduleProgress
public static final String MODULE_SAME_WIDTH_DIGIT       = "moduleSameWidthDigit";
public static final String MODULE_SMALL_TEXT_OVER_ICON   = "moduleSmallTextOverIcon";
public static final String MODULE_TEXT                   = "moduleText";
public static final String MODULE_TEXT_OVER_ICON         = "moduleTextOverIcon";
```

> **【实证 · 纠正】** `MODULE_PROGRESS_TEXT` 的字符串值是 `"moduleImageText"`，**不是** `"moduleProgress"`。我们之前若照 `Const.MODULE_PROGRESS = "moduleProgress"`（`Const.java:98`）去推，会推错 —— `Const.MODULE_*`（值形如 `"moduleProgress"`）是 v3 体系 `Const.Module.*` 的另一套命名，与 `DynamicIslandConstants.MODULE_*`（`"moduleImageText_1"` 等）**不是同一套**。

**三区域 type→模块 对照表（完整，实证）**

| 区域 | 键路径 | type | 结果模块 |
|---|---|---|---|
| `area_left` | `bigIslandArea.imageTextInfoLeft.type` | **1** | `moduleImageText_1` |
| `area_left` | 同上 | **5** | `moduleIconFixedWidthText` |
| `area_left` | 同上 | null / 其它 | **抛 `IslandParamsException("bigIslandArea.imageTextInfoLeft.type is null or not 1 or 5")`** ← 整个大岛构建失败 |
| `area_right` | `bigIslandArea.imageTextInfoRight.type` | 1 或 5 | **跳过右侧 type 判定**，落到下面的 fallback 链 |
| `area_right` | 同上 | **2** | `moduleImageText_2`（图+文） |
| `area_right` | 同上 | **3** | `moduleImageText_3`（纯图/大图） |
| `area_right` | 同上 | **4** | `moduleImageText_4`（可点） |
| `area_right` | 同上 | **6** | `moduleTextOverIcon`（文叠图） |
| `area_right` fallback 链（顺序执行，先命中先返回） | `bigIslandArea.fixedWidthDigitInfo` | — | `moduleFixedWidthDigit` |
| 〃 | `bigIslandArea.sameWidthDigitInfo` | — | `moduleSameWidthDigit` |
| 〃 | `bigIslandArea.progressTextInfo` | — | `"moduleImageText"` |
| 〃 | `bigIslandArea.textInfo` | — | `moduleText` ← **★ 这就是样本里那个平级 `textInfo` 的去处** |
| 〃 | `bigIslandArea.picInfo` | — | `modulePic` |
| `area_small` | `smallIslandArea.combinePicInfo` != null | — | `moduleCombinePic` |
| `area_small` | 否则若 `bigIslandArea.imageTextInfoRight.type == 6` | — | `moduleSmallTextOverIcon` |
| `area_small` | 否则 | — | `modulePicSmallIsland` |

> **★★ 这条彻底改写我们的方案**：
> 1. **`bigIslandArea` 下必须有一个平级 `textInfo`（或 `imageTextInfoRight` 的 type∈{2,3,4,6}）**，否则 `area_right` 返回 `""`，大岛右侧空白。
> 2. **小岛（折叠态）只能显示 1 张图**（`smallIslandArea.picInfo.pic` → `modulePicSmallIsland`）。**它读不到任何文字字段。** 唯一能上小岛文字的路径是大岛右侧 `type=6`（`moduleSmallTextOverIcon`），且只叠一小段。
> 3. `imageTextInfoLeft.type` **只接受 1 或 5**。我们之前若填过别的值，会直接抛异常把整个大岛打死。

### 1.7 `param_island` 的真实 schema（Gson 反序列化目标）

解析点：`DynamicIslandWindowViewController.java:3027`

```java
return (IslandTemplate) new T.d().c(dynamicIslandData != null ? dynamicIslandData.getTickerData() : null, IslandTemplate.class);
```
（`T.d()` 是 Gson 的 `GsonBuilder`/`Gson` 包装；`DynamicIslandBaseContentView.java:775,778` 同样用它解析。）同样的手法在 v3 模板侧是 `TemplateFactoryV3.java:1132`：`(Template) new T.d().c(focusParam.toString(), Template.class)`

**`IslandTemplate` 顶层字段（`model\IslandTemplate.java:12-26`，Gson 按字段名匹配 JSON key）**

```java
public final class IslandTemplate {
    private String appContentDescription;
    private final BigIslandArea bigIslandArea;
    private final String business;
    private final Boolean clickDirectIntent;
    private final boolean dismissIsland;
    private final int expandedTime;
    @a(NullableColorStringAdapter.class) private String highlightColor;
    private boolean islandOrder;
    private Integer islandPriority;
    private Integer islandProperty;
    private final int islandTimeout;
    private final Boolean maxSize;
    private Boolean needCloseAnimation;
    private final ShareData shareData;
    private final SmallIslandArea smallIslandArea;
```

→ JSON 合法键：`appContentDescription`, `bigIslandArea`, `business`, `clickDirectIntent`, `dismissIsland`, `expandedTime`, `highlightColor`, `islandOrder`, `islandPriority`, `islandProperty`, `islandTimeout`, `maxSize`, `needCloseAnimation`, `shareData`, `smallIslandArea`

**`BigIslandArea`（`model\BigIslandArea.java`）**

```java
private FixedWidthDigitInfo fixedWidthDigitInfo;
private ImageTextInfo imageTextInfoLeft;
private ImageTextInfo imageTextInfoRight;
private final PicInfo picInfo;
private ProgressTextInfo progressTextInfo;
private SameWidthDigitInfo sameWidthDigitInfo;
private TextInfo textInfo;
```

**`ImageTextInfo`（`model\ImageTextInfo.java`）**

```java
private PicInfo picInfo;
private ProgressInfo progressInfo;
private TextInfo textInfo;
private Integer type;
```

**`SmallIslandArea`（`model\SmallIslandArea.java`）**

```java
private CombinePicInfo combinePicInfo;
private PicInfo picInfo;
```

**`PicInfo`（`model\PicInfo.java`）** —— 默认值很关键

```java
private Boolean autoplay;
private String contentDescription;
@a(NullableColorStringAdapter.class) private String effectColor;
private String effectSrc;
private Boolean loop;
private int number;
private String pic;
private Integer type;

public PicInfo() {
    Boolean bool = Boolean.FALSE;
    this.loop = bool;
    this.number = -1;
    this.autoplay = bool;
}
```

**`TextInfo`（`model\TextInfo.java`）** —— **只有 7 个键，没有 `desc` / `subTitle` / `subContent`**

```java
private String content;
private String frontTitle;
private Boolean isTitleDigit;
private Boolean narrowFont;
private Boolean showHighlightColor;
private String title;
private Boolean turnAnim;

public TextInfo() {
    Boolean bool = Boolean.FALSE;
    this.showHighlightColor = bool;
    this.narrowFont = bool;
    this.turnAnim = bool;
    this.isTitleDigit = bool;
}
```

**`ProgressTextInfo` / `ProgressInfo`（`model\ProgressTextInfo.java`, `model\ProgressInfo.java`）**

```java
// ProgressTextInfo
private ProgressInfo progressInfo;
private TextInfo textInfo;

// ProgressInfo
@a(NullableColorStringAdapter.class) private String colorReach;
@a(NullableColorStringAdapter.class) private String colorUnReach;
private Boolean isCCW = Boolean.FALSE;
private Integer progress;
```

**`pic` 到底是什么 —— `TemplateFactoryV3.getIcon`（`:816-826`）**

```java
private final Icon getIcon(String str, StatusBarNotification statusBarNotification, Bundle bundle) {
    String key;
    Icon icon;
    if (bundle != null && (icon = (Icon) CommonUtils.INSTANCE.safeGetParcelable(bundle, str, Icon.class)) != null) {
        return icon;
    }
    if (statusBarNotification == null || (key = statusBarNotification.getKey()) == null) {
        return null;
    }
    return FocusIconCache.INSTANCE.get(key, str);
}
```

**`getBitmapBundle`（`:808-814`）**：`sbn.getNotification().extras.getBundle("miui.focus.pics")`

> **结论（实证）**：`pic` 是 **`miui.focus.pics` Bundle 里的 key（String）**。
> 查找顺序：① `miui.focus.pics.getParcelable(picKey)` 必须是 `Icon` → ② 否则查 `FocusIconCache.get(sbnKey, picKey)`（进程内缓存，由 `wrapNotification` 时预填，`TemplateFactoryV3.java:1074-1084`）。
> **不填 `miui.focus.pics` 不会"回落成某个内置资源名"** —— `getIcon` 返回 `null`，ImageView 留空。资源名形式的 `Icon.createWithResource(...)` 是**发送端自己放进 pics 的 value**（见 `ScreenRecorderHook.kt:1204-1214`：`putParcelable("miui.focus.pic_ticker", Icon.createWithResource(MODULE_PACKAGE, R.drawable.xxx))`）。
> 唯一的"失败即整条丢弃"判据：`FocusTemplate.java:259-261` + `FocusNotifPreHandler.java:607-610` —— 若 `pics` 声明了 `"miui.focus.pic_bg"` 这个 key 但取不到 Icon，`bgPicDownloadFail` 返回 true → `fillParamsFocusNotification` **return true（过滤掉整条通知，岛不显示）**。所以**不要写 `miui.focus.pic_bg` 除非真的塞了 Icon。**

### 1.8 `islandProperty` / `islandPriority` 的真实语义

`DynamicIslandWindowViewController.java:2773-2803`（`addDynamicIslandView`，**权威**）

```java
Integer priority = dynamicIslandData.getPriority();
int iIntValue = priority != null ? priority.intValue() : 1;              // 默认 priority = 1
Integer properties2 = dynamicIslandData.getProperties();
int iIntValue2 = properties2 != null ? properties2.intValue() : 1;       // 默认 properties = 1
Integer islandPriority = islandTemplate.getIslandPriority();
if (islandPriority == null) { islandPriority = Integer.valueOf(iIntValue); }
dynamicIslandData.setPriority(islandPriority);
Integer islandProperty = islandTemplate.getIslandProperty();
if (islandProperty == null) { islandProperty = Integer.valueOf(iIntValue2); }
dynamicIslandData.setProperties(islandProperty);
Integer properties3 = dynamicIslandData.getProperties();
if (properties3 != null && properties3.intValue() == 0
        && ((Boolean) ((b0) this.windowState.getMiPlayShow()).getValue()).booleanValue()) {
    return;                                                              // property==0 且投屏中 → 不上岛
}
if (CommonUtils.INSTANCE.getIS_TABLET()
        && ((Boolean) ((b0) this.windowState.getKidSpaceShow()).getValue()).booleanValue()
        && ((properties = dynamicIslandData.getProperties()) == null || properties.intValue() != 0)) {
    return;                                                              // 平板儿童空间：仅 property==0 可上岛
}
if (checkFlipTiny(dynamicIslandData.getProperties())) {
    Log.d(TAG, "addDynamicIslandView: skip in flip tiny");
    return;
}
DynamicIslandWindowData.addDynamicIslandData$default(getView(), dynamicIslandData, z2, false, 4, null);
...
setCancelTimeout(dynamicIslandData, islandTemplate);
```

`updateDynamicIslandView`（`:3901-3918`）逻辑完全对称。

**`checkFlipTiny`（`:1993-1995`）**

```java
private final boolean checkFlipTiny(Integer num) {
    return num != null && FlipUtils.isFlip() && FlipUtils.isFlipTiny() && num.intValue() != 0;
}
```

**`handleDismissIsland`（`:2202-2216`）—— `dismissIsland` 是"撤岛开关"，不是"可否手动关闭"**

```java
private final boolean handleDismissIsland(IslandTemplate islandTemplate, DynamicIslandData dynamicIslandData) {
    if (!islandTemplate.getDismissIsland()) {
        return false;
    }
    String key = dynamicIslandData.getKey();
    if (key == null) { return true; }
    DynamicIslandCallback dynamicIslandCallback = this.dynamicIslandCallback;
    if (dynamicIslandCallback != null) {
        dynamicIslandCallback.onDynamicIslandTimeoutRemoved(key);
    }
    removeDynamicIslandView(key);
    return true;
}
```

> **【实证】** `param_island.dismissIsland: true` → **立刻移除岛**。它是发送端主动撤岛的信号（`addDynamicIslandView` `:2770` / `updateDynamicIslandView` `:3898` 两处前置调用）。**常驻岛必须 `dismissIsland: false`（或干脆不写，默认 false）。**

**`setCancelTimeout`（`:2587-2596`）—— `islandTimeout` 单位 = 秒**

```java
private final void setCancelTimeout(DynamicIslandData dynamicIslandData, IslandTemplate islandTemplate) {
    if (islandTemplate.getIslandTimeout() != 0) {
        this.dynamicIslandSafeguardsController.delayDeleted(dynamicIslandData.getKey(), islandTemplate.getIslandTimeout());
        return;
    }
    DynamicIslandSafeguardsController dynamicIslandSafeguardsController = this.dynamicIslandSafeguardsController;
    String key = dynamicIslandData.getKey();
    Integer properties = dynamicIslandData.getProperties();
    dynamicIslandSafeguardsController.delayDeleted(key,
            (properties != null && properties.intValue() == 0) ? 5L : 3600L);
}
```

**`islandProperty` 取值语义汇总**

| 值 | 语义 | 实证出处 |
|---|---|---|
| `null` | 取 `DynamicIslandData.getProperties()`，再缺省 `1` | `:2776`, `:2782-2786` |
| **`0`** | **一次性（ONCE）**：`Const.ISLAND_PROPERTY_ONCE = 0`；投屏中不上岛；翻转小屏必跳过；`islandTimeout` 缺省时 **5 秒**就删；`show_notification` 被强制 false | `Const.java:62`、`:2788`、`:1994`、`:2595`、`FocusNotifPreHandler.java:550`、`TemplateFactoryV3.java:1091` |
| **`1`** | 常规 / 可保留（默认值）。骑缝：`islandTimeout` 缺省时 **3600 秒（1 小时）** | `:2774`,`:2776`,`:2595` |
| **`2`** | **常驻长活**。系统自己的实况通知（手电筒、录屏、liveupdate、小爱记忆）**一律用 2** | `flashlight\NotificationManager.java:55`、`PromotedNotificationParamUtils.java:124`、`ScreenRecorderHook.kt:1140` |

`islandPriority`：纯排序权重，缺省 1（`:2773-2781`）。样本里见过 0 和 1。**不参与存活判断。**

### 1.9 `miui.focus.` 前缀 extras 键全清单

来源：`PLUGIN\miui\systemui\notification\focus\Const.java`（逐行）、`FocusTemplate.java`、`TemplateFactoryV3.java`、`FocusNotificationController.java:913-943`。

#### (a) `miui.focus.*`（真正带前缀的键）

| 键 | Const 常量名 / 行号 | 类型 | 作用 |
|---|---|---|---|
| `miui.focus.param` | `PARAM_PASS_THOUGH` 190 | String(JSON) | **v1/v3 主载荷**。顶层含 `param_v2`→v3，否则→v1 |
| `miui.focus.param.custom` | `PARAM_PASS_CUSTOM` 189 | String(JSON) | 自定义视图路载荷；内容应为**只含 `param_island` 的 JSON**（`FocusNotifUtils.java:330-350`），**必须配 `miui.focus.rv`** |
| `miui.focus.param.media` | 插件源码无 Const | String | 媒体通知专用；`HyperIsland\...\IslandOuterGlowHook.kt:222,791` 引用（本仓库插件 dex 未见） |
| `miui.focus.pics` | `PARAM_BITMAP_BUNDLE` 185 | **Bundle<String, Icon>** | **所有 `pic` / `tickerPic` / `aodPic` / `actionIcon` / `picBg` 的取图源** |
| `miui.focus.rv` | `LAYOUT` 164 | RemoteViews | `hasCustomFocusView` 判据；无它则 `param.custom` 路不可用 |
| `miui.focus.rvNight` | `LAYOUT_NIGHT` 173 | RemoteViews | 夜间布局 |
| `miui.focus.rvAod` | `LAYOUT_AOD` 165 | RemoteViews | AOD 布局（`handleAodAndStatusBar` 自动写） |
| `miui.focus.rv.fullAod` | `LAYOUT_FULL_AOD` 172 | RemoteViews | 全屏 AOD |
| `miui.focus.rv.island.expand` | `EXTRA_FOCUS_DARK_ISLAND_EXPAND_VIEW` 141 | RemoteViews | 深色岛展开视图 |
| `miui.focus.rv.tiny` / `.tinyNight` | `LAYOUT_FLIP_TINY` / `_NIGHT` 170-171 | RemoteViews | 折叠屏小屏 |
| `miui.focus.rv.deco.port` / `.port.night` / `.land` / `.land.night` | 166-169 | RemoteViews | 装饰视图 |
| `miui.focus.ticker` | `TICKER` 223 | String | 通知栏 ticker 文本；`TemplateBaseProgress` 在 `carHailing` 下用它 (`TemplateBaseProgress.java:270`) |
| `miui.focus.pic_ticker` | `TICKER_PIC` 224 | String | **是 `pics` 的 key**，不是图片 |
| `miui.focus.pic_ticker_dark` | `TICKER_PIC_DARK` 225 | String | 同上（夜间） |
| `miui.focus.tickerAutoClose` | `EXTRA_TICKER_AUTO_CLOSE` 152 | boolean | v3 `wrapNotification` 按 `updatable` 写 true/false (`:1106`,`:1110`) |
| `miui.focus.aodIconId` | `AOD_ICON_VId` 107 | int | AOD 图标 View id；`pics` 缺 `aodPic` 时写 `R.id.focus_aod_icon` (`TemplateFactoryV3.java:839-844`) |
| `miui.focus.isFocus` | `IS_FOCUS_LAYOUT` 163 | boolean | 标记"这是焦点/岛通知"；`onNotificationPosted` `:1104` 据此决定是否拦通知 |
| `miui.focus.isPromoted` | `EXTRA_IS_PROMOTED` 56 | boolean | `isNotificationPromotedOngoing` 结果回写 (`FocusNotificationController.java:1076`) |
| `miui.focus.reopen` | `EXTRA_FOCUS_REOPEN` 143 | String `"reopen"`/`"close"` | **仅 `updatable=true` 时才写**；`"reopen"`=可重开 |
| `miui.focus.enableAlert` | `EXTRA_FOCUS_ENABLE_ALERT` 142 | boolean | updatable 时随 `enableFloat` 写 (`FocusTemplate.java:1061`) |
| `miui.focus.isSolidBg` | `PARAM_IS_SOLID_BG` 187 | boolean | 纯色背景 |
| `miui.focus.hasCustomBg` | `HAS_CUSTOM_BG` 154 | boolean | 自定义背景 |
| `miui.focus.removeReason` | `REMOVE_REASON` 212 | int | 移除原因（`FocusNotificationController.java:1139` 读） |
| `miui.focus.actions` | `PARAM_ACTION_BUNDLE` 182 | **Bundle<String, Notification.Action>** | 按钮动作源；`HyperIsland` 用 `miui.focus.action_1/2` 作 key（`ScreenRecorderHook.kt:1200-1203`） |
| `miui.focus.action_1` / `_2` | `ACTION_VId_1/2` 105-106 | String | actions 里的 key 名 |
| `miui.focus.meta` | `PARAM_META` 188 | — | 元数据 |
| `miui.focus.textIds` | `TEXT_VIds` 222 | ArrayList\<Integer\> | 自动写：`focus_title`/`focus_subtitle`/`focus_content` (`FocusTemplate.java:1067-1071`) |
| `miui.focus.iconId` | `ICON_VId` 160 | int | 图标 View id |
| `miui.focus.containerId` | `CONTAINER_VId` 126 | int | 容器 View id |
| `miui.focus.moduleButtonId` | `MODULE_BUTTON` 174 | int | 按钮模块 id |
| `miui.focus.progressBarId` / `progressThumbId` / `backprogressId` / `backProgressEnable` | 208/210/207/206 | int/boolean | 进度条 View 映射 |
| `miui.focus.chronometerId` | `CHRONOMETER_VId` 115 | int | 秒表 View id |
| `miui.focus.bgImageId` / `bgImageColorBitmap` / `bgImagePartBitmap` | 113/111/112 | int/Bitmap | 背景图 |
| `miui.focus.normalHeight` | `NORMAL_HEIGHT` 175 | int | 常规高度覆盖 |
| `miui.focus.lottieView.id` / `.fake.id` / `.isPlay` | 66/64/65 | int/int/boolean | Lottie View 映射（`FocusNotificationController.java:923-925` 透传） |
| `miui.focus.adaptContentLayout` / `.adaptContentIds` / `.adaptTitleLayout` / `.adaptTitleIds` / `.adaptTitleHighlightLayout` / `.adaptTitleHighlightIds` / `.adaptTitleHintLayout` / `.adaptTitleHintIds` / `.adaptTitleSampleHintLayout` / `.adaptTitleSampleHintIds` | 128-129, 233-240 | boolean / int[] | 自适应布局开关与 View id 列表 |
| `miui.focus.pic_bg` | **硬编码** `FocusTemplate.java:260` | String（pics 的 key） | ★ 若声明了但取不到 Icon → **整条通知被过滤** |

#### (b) 无 `miui.focus.` 前缀、但同属 focus 通道的关键 extras

| 键 | 出处 | 类型 | 作用 |
|---|---|---|---|
| `miui.timeout` | `EXTRA_MIUI_TIMEOUT` 149 | long(ms) | 岛存活毫秒（`timeout` 分钟 × 60000，`<0`→5000） |
| `miui.enableFloat` | `EXTRA_ENABLE_FLOAT` 139 | boolean | 悬浮 |
| `miui.island.firstFloat` | `EXTRA_ISLAND_FIRST_FLOAT` 145 | boolean | 首帧悬浮，默认 true |
| `miui.island.updateNoFloat` | `EXTRA_ISLAND_UPDATE_NO_FLOAT` 147 | boolean | 更新时不浮动 |
| `miui.island.state_callback` / `_filter` | 54/55 | PendingIntent / String[] | 岛状态回调 |
| `miui.island.glow.src` / `miui.island.densityChanged` / `miui.island.maxBoundsChanged` | 61/144/146 | String/boolean | 光效与尺寸事件 |
| `miui.orderId` | `EXTRA_MIUI_FOCUS_PARAM_ORDER_ID` 148 | String | 订单号（去重/业务关联） |
| `miui.effect.src` / `miui.effect.color` | 53/52 | String | 出入场动效 |
| `miui.customHideBorder` | `EXTRA_CUSTOM_HIDE_BORDER` 138 | boolean | 隐藏边框，focus 路径自动 true |
| `miui.exitFloating` | 140 | PendingIntent | 退出悬浮 |
| `miui.pending.intent` / `miui.pkg.name` / `miui.user.id` / `miui.sbn` / `miui.key` / `miui.source.pkg` | 57-60 + `DynamicIslandConstants` | — | 岛内部透传 |
| `miui.targetPkg` | `EXTRA_TARGET_PKG` 151 | String | 目标包名 |
| `show_notification` | `SHOW_NOTIFICATION` 218 | boolean | 是否同时进通知栏。**被 `param_island.islandProperty==0` 强制 false** |
| `cancel` | `NOTIFICATION_CANCEL` 176 | boolean | JSON 内 `"cancel":true` → 主动撤岛并 cancel 通知 |
| `isShowNotification` | 177 | boolean | JSON 内，同上用途 |
| `filterWhenNoPermission` | 153 | boolean | 无权限时是否静默过滤 |
| `android.progressSegments` | `EXTRA_PROGRESS_SEGMENTS` 150 | — | **★ 陷阱**：写了会被 `handleProgressStyle`（空方法）截走，上不了岛 |

### 1.10 系统自己怎么产生「持续更新」的通知

**`PromotedNotificationParamUtils.updatePromotedNotificationBundle`**（`util\liveupdate\PromotedNotificationParamUtils.java:163-209`）—— 这是系统把**任意普通通知**"提升"成实况岛通知的官方手法：

```java
public final void updatePromotedNotificationBundle(Context context, Bundle bundle, StatusBarNotification sbn, boolean z2) {
    l.f(context, "context"); l.f(bundle, "bundle"); l.f(sbn, "sbn");
    String string = bundle.getString("android.shortCriticalText");
    String string2 = bundle.getString(NotificationCompat.EXTRA_TITLE);
    String string3 = bundle.getString(NotificationCompat.EXTRA_TEXT);
    String string4 = bundle.getString(NotificationCompat.EXTRA_SUB_TEXT);
    if (TextUtils.isEmpty(string)) {
        string = !TextUtils.isEmpty(string2) ? string2 : !TextUtils.isEmpty(string4) ? string4 : !TextUtils.isEmpty(string3) ? string3 : "";
    }
    bundle.putBundle("miui.focus.pics", getSmallIconBundle(sbn));            // ★ pics 只放 smallIcon
    FullAodStyleContext fullAodStyleContext = new FullAodStyleContext(context);
    String str = EXTRA_INNER_NOTIF_BEAN;                                    // "inner_notif_bean"
    Parcelable parcelable = bundle.getParcelable(str);
    bundle.remove(str);
    Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, sbn.getNotification());
    Notification.Builder builderRecoverBuilder2 = Notification.Builder.recoverBuilder(fullAodStyleContext, sbn.getNotification());
    bundle.putString("miui.focus.param.custom", getLiveUpdateJsonString(z2, "", string, getCallExpandTime(builderRecoverBuilder.getStyle())));
    RemoteViews remoteViewsCreateBigContentView = builderRecoverBuilder.createBigContentView();
    ...
    bundle.putParcelable("miui.focus.rv", remoteViews);                     // ★ 自己造 RemoteViews
    bundle.putParcelable(Const.Param.LAYOUT_NIGHT, remoteViews2);
    bundle.putParcelable(Const.Param.LAYOUT_FULL_AOD, new RemoteViews(remoteViews2));
    bundle.putParcelable(Const.Param.EXTRA_FOCUS_DARK_ISLAND_EXPAND_VIEW, remoteViews);
    bundle.putParcelable(Const.Param.LAYOUT_FLIP_TINY, remoteViews3);
    bundle.putParcelable(Const.Param.LAYOUT_FLIP_TINY_NIGHT, remoteViews4);
    bundle.putParcelable(str, parcelable);
}
```

配套 `getSmallIconBundle`（`:130-138`）→ **pics 只放一个 key `miui.focus.pic_liveupdate`，value = 通知的 smallIcon**：

```java
public final Bundle getSmallIconBundle(StatusBarNotification sbn) {
    Bundle bundle = new Bundle();
    Icon smallIcon = sbn.getNotification().getSmallIcon();
    if (smallIcon != null) {
        bundle.putParcelable("miui.focus.pic_liveupdate", smallIcon);
    }
    return bundle;
}
```

触发点（`FocusNotificationController.java:1043-1080`）：

```java
boolean z2 = !this.notificationSettingsManager.isDynamicIslandLiveUpdateBlackList(sbnTargetPkg)
        && PromotedNotificationParamUtils.isNotificationPromotedOngoing(sbn);     // :1043
...
bundle2.putBoolean("miui.focus.isPromoted", z2);                                   // :1076
if (z2 && !l.b(sbnTargetPkg, Const.Pkg.PKG_CTS_VERIFICATION)) {
    this.focusNotifUtils.resetAllParam(bundle2);
    PromotedNotificationParamUtils.INSTANCE.updatePromotedNotificationBundle(this.context, bundle2, sbn, false);  // :1079
}
```

`isNotificationPromotedOngoing`（`:65-95`）是靠**反射调用 `Notification.isPromotedOngoing()`** —— 对应 flag `FLAG_REQUEST_PROMOTED_ONGOING`（发送端置 `EXTRA_REQUEST_PROMOTED_ONGOING = true`）。

> **★★★ 这是全篇最有价值的发现**：我们**不需要**手写 `param_island`！
> 只要：① 通知置 `EXTRA_REQUEST_PROMOTED_ONGOING = true`（`Notification.Builder#setFlag` 或 `extras.putBoolean`）；
> ② 有 `smallIcon`；③ `title` / `text` / `subText` / `android.shortCriticalText` 有内容；
> → SystemUI 自己调 `updatePromotedNotificationBundle`，自动生成 `miui.focus.param.custom` + `miui.focus.pics` + 全套 `miui.focus.rv*`，**手法与系统手电筒/录屏完全一致**，`islandProperty=2` 常驻。
> 缺点：模板是固定的（左图 + 右 title），无法表达双段进度。这是"稳但弱"的路线。

**`FocusNotificationController` 的撤岛/超时逻辑**

| 环节 | 出处 | 行为 |
|---|---|---|
| 超时删 | `DynamicIslandWindowViewController.java:2587-2596` → `DynamicIslandSafeguardsController.delayDeleted(key, secs)` | `islandTimeout` 秒到点删；`0` 时 property==0→5s，否则 3600s |
| 主动撤 | `handleDismissIsland` `:2202-2216` | `dismissIsland:true` → 立刻 `removeDynamicIslandView` |
| 通知移除 | `FocusNotificationController.onNotificationRemoved` `:1111-1143` | `removeFocusNotificationByKey`(`:857-883`) + `removeIslandDataByKey`(`:885-904`) → 岛消失 |
| 刷新失败 | `onNotificationPosted` `:1044-1074` | 新通知**既无 `miui.focus.param` 也无 `miui.focus.rv` 且非 promoted** → 打日志 "is not focus notification"，`resetAllParam` + `removeDynamicIslandView`。**★ 所以后续更新必须每次都带 `miui.focus.param`，不能只发一次。** |
| 序列去重 | `FocusNotifPreHandler.java:575-583` | `sequence` 单调递增，旧值被 `filterOut old` |
| 延长存活 | `FocusNotificationController.needExtendLifetime` `:1014-1021` / `removeExtendLifetime` `:1145-1151` | 委托 `DynamicIslandWindowView.needExtendLifetime(key)` |

**`reopen` 键的作用（实证边界）**：`Const.EXTRA_FOCUS_REOPEN = "miui.focus.reopen"`，值 `REOPEN_TRUE="reopen"` / `REOPEN_FALSE="close"`（`Const.java:213-214`）。写入条件严格：**仅当 `updatable == true`**（`FocusTemplate.java:1059-1066`、`FocusNotifPreHandler.java:551-558`、`TemplateFactoryV3.java:1103-1112`）。当 `updatable=false` 时反过来 `extras.remove(miui.focus.reopen)` + `flags |= FLAG_AUTO_CANCEL`。
> **推断**：`reopen="reopen"` 让岛在被用户/系统收起后仍可被后续 update 重新拉出；`"close"` 则收一次就结束。**常驻场景必须 `updatable:true` + `reopen:"reopen"`。**

---

## 2. B. 真实 JSON 样本

### 2.1 检索过程

```
grep 范围：D:\自动上岛\{recap,capture,docs,work,_hi}  全部 *.txt/*.log/*.json/*.md/*.java
关键词：miui.focus.param | param_island | param_v2 | bigIslandArea
```

命中并逐条展开的**真实系统产出**样本：

### 2.2 样本 A —— 小米「取餐码」实况通知（`miui.focus.param.custom`）

**原文**，`D:\自动上岛\recap\notif_island.txt:421`（同一份 JSON 另见 `recap\n2.txt:414`、`recap\n3.txt:117` 与 `:431`、`recap\n4.txt:117`、`recap\n5.txt:117`、`recap\n6.txt:34` 与 `:431`，仅取餐码数字不同：A123 / Q777 / Z999 / K888 / N666 / L888）

```
miui.focus.param.custom=String ({"isShowNotification":true,"updatable":false,"filterWhenNoPermission":false,
"business":"memory","enableFloat":false,"islandFirstFloat":false,"timeout":720,"reopen":"reopen",
"param_island":{"islandProperty":1,"islandPriority":1,"islandTimeout":3600,"expandedTime":5,
"highlightColor":"#FF6900",
"bigIslandArea":{
  "imageTextInfoLeft":{"type":1,"picInfo":{"type":1,"pic":"food"},"textInfo":{"title":"取餐码"}},
  "textInfo":{"title":"A123","showHighlightColor":true}},
"smallIslandArea":{"picInfo":{"type":1,"pic":"food"}}}})
```

（为便于阅读加了换行；原始为单行 560 字符。原文严格无换行。）

**这个样本的三个颠覆性信息：**

1. **`bigIslandArea` 里有一个平级 `textInfo`** —— 这是大岛右区主体文字（`chooseModule(AREA_RIGHT)` 的 fallback 链命中 `MODULE_TEXT`）。**我们当前实现完全没有这个键** → 大岛右侧空白。
2. `imageTextInfoLeft` 同时带 `picInfo` 和 `textInfo` → 命中 `moduleImageText_1`，左区是"图标 + 标题"。
3. `smallIslandArea` 只有 `picInfo`，`pic` = `"food"`（`pics` 的 key）→ 小岛只显示一张图，**没有任何文字字段**。
4. `islandTimeout: 3600`（1 小时）+ `islandProperty: 1` + `timeout: 720`（分钟，= 12h 的 `miui.timeout`）。
5. `updatable: false` 但有 `reopen: "reopen"` —— 说明 `param.custom` 路的 `reopen` 是**发送端手写**的，不经过 `FocusTemplate` 的 `updatable` 推导（那是 v1 专有逻辑）。

### 2.3 样本 B —— 小爱「记忆中」（`param_v2` 结构）

**原文**，`D:\自动上岛\capture\param_v2_memory.json:1`（单行）

```json
{"param_v2":{"protocol":1,"isShowNotification":false,"business":"memory","enableFloat":true,"islandFirstFloat":false,"updatable":false,"reopen":"reopen","param_island":{"islandProperty":0,"islandPriority":0,"islandTimeout":10,"expandedTime":5,"highlightColor":"#3482FF","bigIslandArea":{"imageTextInfoLeft":{"type":1,"picInfo":{"type":7,"pic":"xiaoai_thinking","autoplay":true}},"textInfo":{"title":"记忆中"}},"smallIslandArea":{"picInfo":{"type":7,"pic":"xiaoai_thinking","autoplay":true}}}}}
```

**看点：**
1. **v3 载荷 = `{"param_v2": { ... 与 v1 同层级的字段 ... }}`**。`param_island` 在 `param_v2` 内部，与 v1 的 `param_island` **平级位置相同**（只是外面多套一层 `param_v2`）。
2. `picInfo.type = 7`（Lottie 动画图，配 `autoplay: true`）。**这说明 `picInfo.type` 不只 1/2/3** —— 1=小图 2=中图 3=大图（`Const.java:199-203` 的 `PIC_INFO_*`），7 是 Lottie。
3. `islandProperty: 0`（一次性）+ `islandTimeout: 10`（10 秒）+ `isShowNotification: false` → 10 秒后自动消失，且不进通知栏。**正是"短暂提示"型岛。**
4. `bigIslandArea.textInfo.title = "记忆中"` —— 再次确认这个平级 `textInfo` 是大岛主文字。

### 2.4 样本 C —— 系统手电筒（`param_v2` + `scene:"template_v2"` + `baseInfo` + `iconTextInfo` + `actions`）

**这是系统自己拼的完整 v3 载荷**，`PLUGIN\miui\systemui\flashlight\NotificationManager.java:54-57`（`StringBuilder` 拼接，已还原）

```json
{"param_v2": {
   "protocol": 1,
   "business": "miui_flashlight",
   "ticker": "<flashlight_notification_content_text>",
   "tickerPic": "miui.focus.pic_ticker_pic",
   "tickerPicDark": "miui.focus.pic_ticker_pic",
   "aodTitle": "<同 ticker>",
   "aodPic": "miui.focus.pic_ado_pic",
   "scene": "template_v2",
   "enableFloat": false,
   "updatable": true,
   "reopen": "reopen",
   "islandFirstFloat": false,
   "param_island": {
     "appContentDescription": "<flashlight_notification_content_title>",
     "islandProperty": 2,
     "bigIslandArea": {"imageTextInfoLeft": {"type": 1,"picInfo": {"type": 3,"pic": "flash_light_icon"} } },
     "smallIslandArea": { "picInfo": { "type": 3, "pic": "flash_light_icon" } }
   },
   "baseInfo": {
     "title": "<title>",
     "colorTitle": "#FFFFFF",
     "content": "<text>",
     "colorContent": "#7FFFFFFF",
     "subContent": "",
     "colorSubContent": "#FFFFFF",
     "type": 2
   },
   "bgInfo": { "colorBg": "#1A1A1A" },
   "iconTextInfo" : {
      "title": "<title>",
      "content": "<text>",
      "subContent": "",
      "colorSubContent": "",
      "colorSubContentDark": "",
      "animIconInfo": { "src": "doubleCharge","type": "2" }
   },
   "actions": [
     {"type": 2,"actionTitle": "<关闭>","actionTitleColor": "#FFFFFF","actionBgColor": "#1EFFFFFF",
      "actionBgPressColor": "#24FFFFFF","actionIntentType": 2,
      "actionIntent": "<intent.toUri(1)>","actionIcon": "miui.focus.pic_mark_v2"}
   ]
}}
```

配套的 pics 塞法（**这是"怎么填 `miui.focus.pics`"的官方答案**，`NotificationManager.java:80-95`）：

```java
Bundle bundle = new Bundle();
bundle.putString("miui.focus.param", getExtraMiuiFocusParam(context));      // 上面的 JSON
Bundle bundle2 = new Bundle();
Bitmap bitmapFromDrawable = getBitmapFromDrawable(context, R.drawable.mi_flashlight_on_ticker_pic);
if (bitmapFromDrawable != null) {
    bundle2.putParcelable("miui.focus.pic_ticker_pic", Icon.createWithBitmap(bitmapFromDrawable));  // ← tickerPic 的 key
    bundle.putParcelable("miui.appIcon", Icon.createWithBitmap(bitmapFromDrawable));
    bitmapFromDrawable.recycle();
}
Bitmap bitmapFromDrawable2 = getBitmapFromDrawable(context, R.drawable.mi_flashlight_on_notification_icon);
if (bitmapFromDrawable2 != null) {
    bundle2.putParcelable("miui.focus.pic_ado_pic", Icon.createWithBitmap(bitmapFromDrawable2));    // ← aodPic 的 key
    bundle2.putParcelable("miui.focus.pic_mark_v2", Icon.createWithBitmap(bitmapFromDrawable2));    // ← actionIcon 的 key
    bitmapFromDrawable2.recycle();
}
bundle.putBundle("miui.focus.pics", bundle2);
builder.addExtras(bundle);
```

> **★ 关键**：`pics` 的 key **完全由发送端自己定义**（`miui.focus.pic_ticker_pic`、`miui.focus.pic_ado_pic`、`flash_light_icon`、`food`、`xiaoai_thinking` 都是任意字符串）。**约定是"名字长得像资源名"，但系统不解析名字，只做 Bundle 查找。** 但要注意：`flash_light_icon` / `food` / `xiaoai_thinking` 这些**没有 `.` 前缀的短名**是系统内的 module 自带资源兜底，**第三方 App 用短名会取不到 Icon（必须自己在 pics 里放）**。
> `miui.appIcon` 是另一条独立键：`Icon.createWithBitmap(smallIcon)`。

### 2.5 样本 D —— 系统 liveupdate（`miui.focus.param.custom` 的自产模板）

`PromotedNotificationParamUtils.java:122-127`（`getLiveUpdateJsonString` 拼出的完整模板，已还原）

```json
{"enableFloat": false,
 "islandFirstFloat": false,
 "aodTitle": "<title> <text>",
 "aodPic": "miui.focus.pic_liveupdate",
 "param_island": {
   "islandProperty": 2,
   "expandedTime": <callExpandTime>,
   "bigIslandArea": {
     "imageTextInfoLeft": {
       "type": 1,
       "textInfo": {"title": ""},
       "picInfo": {"type": 3,"pic": "miui.focus.pic_liveupdate"}
     },
     "imageTextInfoRight": {
       "type": 2,
       "textInfo": {"title": "<android.shortCriticalText>"}
     }
   },
   "smallIslandArea": {"picInfo": {"type": 3,"pic": "miui.focus.pic_liveupdate"}}
 },
 "iconTextInfo": {"title": "","content": "","subContent": "","colorSubContent": "",
                  "colorSubContentDark": "", "animIconInfo": {"src": "doubleCharge","type": "2"}},
 "actions": ""}
```

**这份模板是"TWIN"型（左图+右文）的唯一官方范式**：`imageTextInfoLeft.type=1` + `imageTextInfoRight.type=2` + `smallIslandArea.picInfo`，`islandProperty=2` 常驻。**这就是我们该抄的骨架。**

### 2.6 没找到的：导航/地图类官方实况岛样本

**明确结论：没有找到。** 具体原因（可复核）：

1. **历史日志全量搜完**：`recap\` + `capture\` + `docs\` 下所有 `*.txt/*.log/*.json` 命中 `param_island|bigIslandArea|miui.focus.param` 的记录，只覆盖 3 类业务：
   - `business:"memory"`（小爱「记忆中」/ 取餐码）→ 样本 A、B
   - `business:"miui_flashlight"`（手电筒）→ 样本 C
   - liveupdate 通用模板（`PromotedNotificationParamUtils`）→ 样本 D
   **零条** 高德/百度/滴滴/外卖类导航实况通知。
2. **真机只读探测为空**：
   ```
   adb -s 952af712 shell dumpsys notification --noredact | Select-String 'miui\.focus'
   ```
   返回 **0 行** —— 采样时刻设备上没有任何通知携带 `miui.focus.*`（没有在跑的地图导航、没有手电筒/录屏岛）。`capture\notifdump.txt:277` 与 `capture\notifsvc.txt:200` 虽有 `miui.focus.param.custom=String [length=537]` 记录，但**值被 dumpsys 截断成 `[length=537]`，看不到内容**（`--noredact` 才会展开）。
3. **高德/百度自身的 APK 未在本地**：`apk\` 下只有 `MIUISystemUIPlugin.apk`。`docs\metro\amap.md` / `baidu.md` 里对 `miui.focus` 的命中均为**我们自己调查文档的引用**，非 App 原始样本。

**【推断】** 地图 App 的导航岛很可能**不走 `miui.focus.param`** 而走：
- ① Android 16+ 标准 **Live Update / promoted ongoing 通知**（`EXTRA_REQUEST_PROMOTED_ONGOING`） → 由 SystemUI 侧 `updatePromotedNotificationBundle` 自动生成（样本 D 形态）；
- ② 或走**专有通道**（`miui.systemui` 的 device notification / `com.miui.hybrid` 直连），完全绕开 focus 参数体系。

→ **验证方法（下次真机抓到导航岛时执行）**：
```
adb -s 952af712 shell dumpsys notification --noredact > capture\nav_dump.txt
Select-String -Path capture\nav_dump.txt -Pattern 'miui\.focus|shortCriticalText|promoted' -Context 0,3
```
若能拿到，可以 100% 确定高德用的是哪条通道。

---

## 3. C. 地铁导航的正确载荷方案

### 3.1 三条可选路径（按"稳"排序）

| 路径 | 机制 | 能表达什么 | 需要什么 |
|---|---|---|---|
| **P1 promoted ongoing（最稳）** | 置 `EXTRA_REQUEST_PROMOTED_ONGOING=true` + 有 smallIcon + title/text → SystemUI 自己生成样本 D 那份 custom 载荷 | 左图 + 右一段文字 + 小岛一张图 | **零 JSON 手写**。只需正常 `notify()` |
| **P2 v3 `param_v2` + `param_island`（推荐）** | 自己写 `miui.focus.param` = `{"param_v2":{...}}` | 左 `imageTextInfo_1`（图+双行文字）+ 右 `imageTextInfo_2`（文字）/ `type:3`（图）/ `textInfo`（主文字）+ 小岛一张图 | 精确键名 + `pics` 塞 Icon |
| **P3 v1 `carHailing` + `progressCount:2`（唯一能画双段进度）** | `scene:"carHailing"` → `TemplateBaseProgress` | **双段进度条 + 中间换乘点**（`progress` 0-50 前段，50-100 后段）+ 通知栏 ticker | 严格满足 `FocusTemplate` 构造校验；小岛无文字 |

### 3.2 推荐：**P2（主）+ P1（兜底）双写**

理由（全实证）：
- P1 是系统自用手法（`FocusNotificationController.java:1077-1080`），**最不容易因版本变动失效**，但模板固定，无法表达"还有 N 站"以外的信息。
- P2 是官方 `param_island` 的完整能力面（`IslandTemplateFactory.chooseModule`），能精确控制左右两区。
- P3 虽有双段进度（最贴"换乘前/换乘后"），但 ①小岛完全无文字 ②`progress` 是百分比不是站数 ③v1 构造函数强校验多（`title` 必填、`content`/`desc` 必填、`protocol`+`scene` 必填）。

**建议：`miui.focus.param` 写 P2 的 `param_v2` 结构，同时把 `EXTRA_REQUEST_PROMOTED_ONGOING=true` 也置上**（让 P1 作为 SystemUI 内部兜底/刷新触发器）。但**注意二者互斥风险**：`FocusNotificationController.java:1077-1080` 若判定 promoted-ongoing，会 `resetAllParam` 后**覆盖** `miui.focus.param.custom`（不是覆盖 `miui.focus.param`）。所以 P2 的 `miui.focus.param` 不会被冲掉 —— **可以共存**。【推断，需真机验证】

### 3.3 推荐骨架（P2，键名精确到 SystemUI 真读的那一层）

```json
{
  "param_v2": {
    "protocol": 1,
    "business": "metro_nav",
    "scene": "template_v2",
    "isShowNotification": false,
    "updatable": true,
    "reopen": "reopen",
    "enableFloat": false,
    "islandFirstFloat": false,
    "timeout": 720,
    "ticker": "1号线 往机场 · 还有3站",
    "tickerPic": "miui.focus.pic_ticker",
    "tickerPicDark": "miui.focus.pic_ticker",
    "aodTitle": "1号线 · 还有3站",
    "aodPic": "miui.focus.pic_ticker",
    "param_island": {
      "islandProperty": 2,
      "islandPriority": 1,
      "islandTimeout": 3600,
      "expandedTime": 5,
      "dismissIsland": false,
      "highlightColor": "#3482FF",
      "appContentDescription": "地铁导航：1号线 往机场，还有3站",
      "bigIslandArea": {
        "imageTextInfoLeft": {
          "type": 1,
          "picInfo": { "type": 3, "pic": "miui.focus.pic_ticker" },
          "textInfo": { "title": "1号线", "content": "往机场" }
        },
        "imageTextInfoRight": {
          "type": 2,
          "textInfo": { "title": "还有3站", "showHighlightColor": true }
        }
      },
      "smallIslandArea": {
        "picInfo": { "type": 3, "pic": "miui.focus.pic_ticker" }
      }
    },
    "baseInfo": {
      "type": 2,
      "title": "1号线 往机场",
      "content": "还有3站 · 换乘2号线",
      "colorTitle": "#FFFFFF",
      "colorContent": "#7FFFFFFF"
    },
    "iconTextInfo": {
      "title": "1号线",
      "content": "还有3站",
      "subContent": "",
      "colorSubContent": "",
      "colorSubContentDark": "",
      "animIconInfo": { "src": "doubleCharge", "type": "2" }
    }
  }
}
```

配套 `miui.focus.pics`（**必须填，且 key 与上面 `pic` 完全一致**）：

```kotlin
val pics = Bundle().apply {
    putParcelable("miui.focus.pic_ticker", Icon.createWithBitmap(tickerBitmap))
}
extras.putBundle("miui.focus.pics", pics)
```

**每个键被哪一行读（回指表）**

| JSON 键 | 读者 | 行号 |
|---|---|---|
| `param_v2` | `FocusNotifPreHandler.fillParamsFocusNotification` | `:572` → 分流到 v3 `:594` |
| `param_v2.*` 全部 | `TemplateFactoryV3.createTemplate` → `new T.d().c(focusParam.toString(), Template.class)` | `:1132` |
| `isShowNotification` | `TemplateFactoryV3.wrapNotification` → `extras[show_notification]` | `:1091` |
| `updatable` | `TemplateFactoryV3.wrapNotification` → 决定 `miui.focus.reopen` + `flags &= -17` | `:1093`, `:1103-1112` |
| `reopen` | 同上 | `:1095-1098`, `:1104` |
| `enableFloat` | 同上 → `miui.enableFloat` + `miui.focus.enableAlert` | `:1092`, `:1100`, `:1105` |
| `islandFirstFloat` | 同上 → `miui.island.firstFloat` | `:1094`, `:1101` |
| `timeout` | `TemplateFactoryV3.handleTimeout` → `miui.timeout`（**分钟 × 60000**） | `:1085`, `:848-852` |
| `ticker` | `handleAodAndStatusBar` → `miui.focus.ticker` | `:1089`, `:829` |
| `tickerPic` / `tickerPicDark` | 同上 → `miui.focus.pic_ticker(_dark)`（**是 pics 的 key**） | `:830-831` |
| `aodTitle` / `aodPic` | 同上 → AOD RemoteViews | `:1086-1087`, `:832-845` |
| `param_island.islandProperty` | `FocusNotifPreHandler` `:550`（影响 `show_notification`）；`DynamicIslandWindowViewController` `:2782-2786` | 见左 |
| `param_island.islandTimeout` | `DynamicIslandWindowViewController.setCancelTimeout`（**秒**） | `:2587-2596` |
| `param_island.islandPriority` | `addDynamicIslandView` / `updateDynamicIslandView` | `:2777-2781`, `:3905-3909` |
| `param_island.dismissIsland` | `handleDismissIsland`（**true=立刻撤岛**） | `:2202-2216` |
| `param_island.expandedTime` | `IslandTemplate.getExpandedTime()`（自动展开时长） | `model\IslandTemplate.java:12-26` |
| `param_island.highlightColor` | `IslandTemplate.highlightColor`（配 `showHighlightColor`） | 〃 |
| `param_island.bigIslandArea.imageTextInfoLeft.type` | `IslandTemplateFactory.chooseModule(AREA_LEFT)` → **必须 1 或 5** | `:164-173` |
| `param_island.bigIslandArea.imageTextInfoLeft.textInfo.title` | `moduleImageText_1` 左区主标题 | 同上 + `model\ImageTextInfo.java` |
| `param_island.bigIslandArea.imageTextInfoLeft.textInfo.content` | `TextInfo.content` 第二行 | `model\TextInfo.java` |
| `param_island.bigIslandArea.imageTextInfoLeft.picInfo.pic` | `getIcon(pic, sbn, pics)` | `TemplateFactoryV3.java:816-826` |
| `param_island.bigIslandArea.imageTextInfoRight.type` | `chooseModule(AREA_RIGHT)` → 2/3/4/6 | `:184-200` |
| `param_island.bigIslandArea.imageTextInfoRight.textInfo.title` | `moduleImageText_2` 右区文字 | 〃 |
| `param_island.bigIslandArea.textInfo` | `chooseModule(AREA_RIGHT)` fallback → `moduleText` | `:210-212` |
| `param_island.smallIslandArea.picInfo.pic` | `chooseModule(AREA_SMALL)` → `modulePicSmallIsland` | `:176-178` |
| `pick`（`pics` bundle） | `getBitmapBundle` → `getIcon` / `FocusIconCache.put` | `:808-814`, `:1074-1084` |
| `baseInfo.*` | `TemplateFactoryV3.chooseDecoModule(AREA_A)` / `AREA_A` 模块 | `:388-410` |
| `iconTextInfo.*` | `chooseDecoModule(AREA_A)` → `MODULE_NEW_IMAGE_TEXT` | `:401-403` |

### 3.4 明确回答三个问题

**Q1：小岛（折叠态）能显示几段文字？**

**0 段。** 【实证】`IslandTemplateFactory.chooseModule(AREA_SMALL)`（`:176-178`）只返回 3 个可能：
- `smallIslandArea.combinePicInfo != null` → `moduleCombinePic`（组合图，无文字）
- `bigIslandArea.imageTextInfoRight.type == 6` → `moduleSmallTextOverIcon`（**唯一的小岛文字路径**，1 段短文字叠在图标上）
- 否则 → `modulePicSmallIsland`（**纯图**）

`SmallIslandArea` 模型只有 `combinePicInfo` 和 `picInfo` 两个字段（`model\SmallIslandArea.java`），**完全没有 textInfo 可放**。

> 我们之前担心的"折叠态显示不了三项信息"—— **不是实现问题，是协议限制。小岛永远最多 1 张图 + 可选 1 段短字。**

**Q2：大岛能显示几段？**

- **左区**：1 个 `ImageTextInfo` → `textInfo` 里可放 `title` + `content`（**两行**），配一张 `picInfo` 小图 → `moduleImageText_1`
- **右区**：1 个模块。`imageTextInfoRight`（type 2/3/4/6）**或** `bigIslandArea.textInfo`（单行 `title` + `content`）**或** `progressTextInfo`（进度+文字）**或** `sameWidthDigitInfo` / `fixedWidthDigitInfo`（等宽数字，适合倒计时/里程）
- **结论：大岛实际可放 2–3 段文本**（左 title、左 content、右 title）。再塞更多只能靠 `baseInfo`（`title`/`content`/`subContent` 三段，`type:2`）渲染装饰区。

**Q3：`progress` 是百分比还是站数？**

**百分比，0–100 整数。**【实证】`FocusTemplate.java:888-891`：
```java
if (progressBar != null) { progressBar.setMax(100); }
if (progressBar != null) { progressBar.setProgress(i2); }
```
`progressCount` 才是"段数"。**站数必须写进 `textInfo.title`（如 `"还有3站"`）。**

**Q4（附）：如果模板画不出 `●●●○○○`，最接近的可行表达？**

三选一，按可行性排序：
1. **双段进度条 + 中间点**（P3，`scene:"carHailing"` + `progressCount:2`）：`progress` 0→50 走前段（换乘前），50 时中间点变 `point_select`，51-100 走后段（换乘后），100 时末端点 `point_select`。**这是官方唯一"两阶段"原生视觉，语义上完全对应"换乘前/换乘后"。**
2. **大岛左 title + 右 "还有N站"**（P2）：最简、最稳，纯文本承载计数。
3. **自定义 `miui.focus.rv` RemoteViews**（`hasCustomFocusView` 路）：自己画 N 个圆点 ImageView。**成本最高**（要构造 RemoteViews + 处理 `miui.focus.param.custom` + 权限），不推荐给 LSPosed 注入场景。

---

## 4. D. 参考项目可借鉴点

### 4.1 `work\dsha_module.java` —— `generateInnerNotifBean(StatusBarNotification)` 这条 hook 线索

**hook 点**：`work\dsha_module.java:114-146`（`hookPipeline`）

```java
private boolean hookPipeline(ClassLoader cl) {
    try {
        Class<?> util = Class.forName("com.miui.systemui.notification.MiuiBaseNotifUtil", false, cl);
        Method m = util.getDeclaredMethod("generateInnerNotifBean", StatusBarNotification.class);
        hook(m).setExceptionMode(XposedInterface.ExceptionMode.PROTECTIVE).intercept(chain -> {
            List<Object> args = chain.getArgs();
            Object arg = args.isEmpty() ? null : args.get(0);
            if (arg instanceof StatusBarNotification) {
                StatusBarNotification sbn = (StatusBarNotification) arg;
                if (LITE.equals(sbn.getPackageName())) {
                    try { captureBridge(sbn); }
                    catch (Throwable t) { log(Log.ERROR, TAG, "bridge capture failed", t); }
                } else if (DSHA.equals(sbn.getPackageName())) {
                    armedAt = SystemClock.elapsedRealtime();
                    try { enrich(sbn); }
                    catch (Throwable t) { log(Log.ERROR, TAG, "enrich failed", t); }
                }
            }
            return chain.proceed();
        });
        log(Log.INFO, TAG, "hooked MiuiBaseNotifUtil.generateInnerNotifBean");
        return true;
    } catch (Throwable t) {
        log(Log.ERROR, TAG, "pipeline hook missing: " + t);
        return false;
    }
}
```

**它 hook 在哪、做了什么、为什么这样做：**

- **定位**：`com.miui.systemui.notification.MiuiBaseNotifUtil.generateInnerNotifBean(StatusBarNotification)` —— 这是 **SystemUI（不是插件）** 内部把 `StatusBarNotification` 转成"内部通知 bean"的**必经收口**方法。所有要进入岛/焦点通道的通知都要过这里。
- **做什么**：`intercept` **前置**（在 `chain.proceed()` 之前）拿到 `sbn`，若是目标包名（`DSHA`）就调 `enrich(sbn)` —— **直接改 `sbn.getNotification().extras`**；若是 `LITE`（另一个 App）则 `captureBridge(sbn)` 抓取它渲染好的参数当作模板样本。
- **为什么选这里而不是别处（核心优势）**：
  1. **一次性覆盖全链路**：比 hook `onNotificationPosted` 更靠近渲染点，改完立刻生效，不存在"改了 extras 但某个缓存副本没更新"的问题。
  2. **拿到的是 `StatusBarNotification` 实体**（不是 copies），`enrich` 里 `extras.putString(...)` 是**原地修改同一对象**，SystemUI 后续读到的就是改后的值。
  3. **`setExceptionMode(ExceptionMode.PROTECTIVE)`**：hook 抛异常不会拖死 SystemUI（关键，因为这是系统进程）。
  4. **有兜底**：`hookBridgeListener`（`:174-207`）再 hook `com.android.systemui.statusbar.notification.MiuiNotificationListener.onNotificationPosted` 做同一件事，注释写明 "Fallback for builds where generateInnerNotifBean moves class loaders"；`hookPluginFactory`（`:148-172`）hook `PluginInstance$PluginFactory.createPluginContext` 在拿到插件 Context 时执行 `install(pluginLoader)`，**用来 hook 插件（`miui.systemui.plugin`）的 classloader** —— 因为 `generateInnerNotifBean` 可能在 SystemUI 主 classloader，而 `FocusNotifPreHandler` 在插件 classloader，两边都要装。

**`enrich(sbn)` 的具体动作（`work\dsha_module.java:289-306`）—— 这就是"改 extras"的模板：**

```java
extras.remove("miui.focus.param");
extras.remove("miui.focus.pics");
extras.remove("miui.focus.actions");

// The focus card may render the original title/text as well as baseInfo.
// Replace them with detail-only text so the phase/time is not repeated.
extras.putCharSequence(Notification.EXTRA_TITLE, "DSHA");
extras.putCharSequence(Notification.EXTRA_TEXT, "任务进行中");
extras.putBoolean(Notification.EXTRA_COLORIZED, true);
extras.putBoolean(Notification.EXTRA_REQUEST_PROMOTED_ONGOING, true);      // ★★ P1 通道的开关
extras.putString("android.shortCriticalText", model.shortText);
if (json != null) {
    extras.putString("miui.focus.param", json);
    Bundle pics = IslandPayload.pics(n.getSmallIcon());
    if (!pics.isEmpty()) extras.putBundle("miui.focus.pics", pics);
    Bundle acts = IslandPayload.actions(stop, open);
    if (!acts.isEmpty()) extras.putBundle("miui.focus.actions", acts);
}
```

**"它比「改 extras」好在哪" —— 严格说：它就是改 extras，但赢在三点：**
1. **改的位置**：改在 `generateInnerNotifBean` 入参上（SystemUI 侧），而不是在 App 侧或 `NotificationManager.notify` 之前。这样**对原始 App 零侵入**，不需要 hook 地图 App 本身，也不需要它有通知权限的配合。
2. **`EXTRA_REQUEST_PROMOTED_ONGOING = true` + `android.shortCriticalText`**：这两个是 P1 通道的钥匙（`PromotedNotificationParamUtils.isNotificationPromotedOngoing` 反射 `Notification.isPromotedOngoing()`，`updatePromotedNotificationBundle` 优先取 `android.shortCriticalText` 作右侧文字 —— `PromotedNotificationParamUtils.java:167-173`）。**先置这两个，再叠 `miui.focus.param`，等于"既让系统自动生成一份兜底岛，又用自己的 JSON 覆盖"**。
3. **`json.getBytes(UTF_8).length > 3_000` 就放弃自写 JSON，回退到 promoted only**（`:284-287`）—— Binder transaction 上限的实战防御，直接可抄。
4. **过滤守卫**（`:240-249`）：不 islandify `FLAG_FOREGROUND_SERVICE` 的通知、跳过固定 id `1001`、只处理特定 channel `dsh_task_progress`。**避免把"App 在后台运行"的常驻通知误当任务态上岛。**

### 4.2 `_hi\HyperIsland-main` 的通知拦截/富化/注入

**① 注入点与结构构建 —— `ScreenRecorderHook.kt:1119-1214`（`hook\ScreenRecorder\`）**

这是 HyperIsland 里**最完整的一份 `param_v2` 手写样本**，比文档更有价值：

```kotlin
val param = JSONObject().apply {
    put("protocol", 1)
    put("updatable", true)
    put("enableFloat", false)
    put("business", "screen_recording")
    put("scene", "recorder")
    put("content", if (isPaused) text.notificationPausedTitle else text.notificationRecordingTitle)
    put("notifyId", "${context.packageName}$RECORDING_NOTIFICATION_ID")
    put("islandFirstFloat", false)
    put("ticker", if (isPaused) ... else ...)
    put("tickerPic", tickerKey)          // tickerKey = "miui.focus.pic_ticker"
    put("tickerPicDark", tickerKey)
    put("param_island", JSONObject().apply {
        put("islandPriority", 1)
        put("islandTimeout", Int.MAX_VALUE)     // ★ 永不过期
        put("islandProperty", 2)                // ★ 常驻
        put("highlightColor", HIGHLIGHT_COLOR)
        put("bigIslandArea", JSONObject().apply {
            put("imageTextInfoLeft", JSONObject().apply {
                put("type", 1)
                put("picInfo", JSONObject().apply { put("type", 1); put("pic", tickerKey) })
            })
            put("sameWidthDigitInfo", JSONObject().apply { put("timerInfo", timerInfo) })  // ★ 右区等宽数字=计时
        })
        put("smallIslandArea", JSONObject().apply {
            put("picInfo", JSONObject().apply { put("type", 1); put("pic", tickerKey) })
        })
    })
    put("animTextInfo", JSONObject().apply { ... })
    put("actions", JSONArray().apply { ... })
}
```

落地（`:1198-1214`）：

```kotlin
return Bundle().apply {
    putString("miui.focus.param", JSONObject().put("param_v2", param).toString())   // ★ 外面套 param_v2
    putBundle("miui.focus.actions", Bundle().apply {
        putParcelable("miui.focus.action_1", pauseAction)
        putParcelable("miui.focus.action_2", stopAction)
    })
    putBundle("miui.focus.pics", Bundle().apply {
        putParcelable(tickerKey, Icon.createWithResource(MODULE_PACKAGE, screenRecorderTickerIconResource()))
        putParcelable("miui.focus.pic_pause", Icon.createWithResource(MODULE_PACKAGE, R.drawable.ic_focus_pause_light))
        putParcelable("miui.focus.pic_resume", ...)
    })
}
```

> **可直接借鉴的 4 点**：
> 1. **`islandTimeout = Int.MAX_VALUE` + `islandProperty = 2`** 是"永不过期常驻岛"的组合 —— 比我们的 `3600` 更彻底（对应 `DynamicIslandWindowViewController.java:2588-2590`，非 0 就用该值当秒数，`Int.MAX_VALUE` ≈ 68 年）。
> 2. **`put("param_v2", param)`** 确认了 v3 载荷的包裹方式。
> 3. **`pics` 的 value 用 `Icon.createWithResource(MODULE_PACKAGE, ...)`** —— 模块自己的包里出图，证明 `pics` 支持跨包 Icon。
> 4. **右区用 `sameWidthDigitInfo`** 承载计时（`chooseModule(AREA_RIGHT)` fallback 命中 `MODULE_SAME_WIDTH_DIGIT`，`IslandTemplateFactory.java:204-206`）—— **地铁到站倒计时可以用同一招**。

**② 代理通知分发（最值得抄的架构）—— `xposed\islanddispatch\invoke\IslandDispatcherNotifier.kt:123-163`**

```kotlin
// 小岛 + 大岛（islandEnabled=false 时不构建，param_island 自然不存在）
if (request.islandEnabled) {
    islandBuilder.setSmallIsland("key_island_icon")
    val bigIslandLeft = if (request.showIslandIcon) {
        ImageTextInfoLeft(
            type = 1,
            picInfo = PicInfo(type = 1, pic = "key_island_icon"),
            textInfo = TextInfo(title = request.title, narrowFont = ..., showHighlightColor = ...),
        )
    } else {
        ImageTextInfoLeft(type = 1, textInfo = TextInfo(title = request.title, ...))
    }
    val bigIslandRight = request.rightIcon?.let {
        ImageTextInfoRight(
            // SystemUI's right-side image-only module is type 3.
            type = 3,
            picInfo = PicInfo(type = 1, pic = "key_right_island_icon"),
        )
    } ?: ImageTextInfoRight(
        type = 2,
        textInfo = TextInfo(title = request.content, narrowFont = ..., showHighlightColor = ...),
    )
    islandBuilder.setBigIslandInfo(left = bigIslandLeft, right = bigIslandRight)
}
```

**可直接借鉴**：
1. **左 `type:1`（图+文）+ 右 `type:2`（文）或 `type:3`（纯图）** —— 与我们 §3.3 骨架完全一致，**独立佐证了我们的键名是对的**。
2. 代码注释 `// SystemUI's right-side image-only module is type 3.` —— 与 `IslandTemplateFactory.java:191-193`（type==3 → `moduleImageText_3`）完全对上。
3. **`islandEnabled=false` 时不写 `param_island` 任何字段**（`:131` 注释 + `:473-480`）—— 即"要不要岛"是一个总开关，关掉就整个 `param_island` 不存在，`hasIslandData` 立刻 false。**这给我们一个干净的关岛方式。**
4. **动作走 `setTextButtons` + `addHiddenAction`**（`:165-177`），`actionIntentType = 2`（= `DEEPLINK_TYPE_ACTION`，`Const.java:130`）。

**③ 拦截/富化准入 —— `hook\SystemUI\notification\NotificationHook.kt:357-393`**

```kotlin
(extras.containsKey("miui.focus.param") || extras.containsKey("miui.focus.param.custom"))
...
extras.remove("miui.focus.param")
...
if (extras.containsKey("miui.focus.param") && !forceRefresh) return
```

**可借鉴**：`forceRefresh` 这个开关 —— **同一条通知反复 `notify()` 时，如果 `miui.focus.param` 已存在就 `return`（不重复注入），除非显式要求刷新**。这是防止"自己的注入被自己重复处理"的实用守卫。

**④ 关键键常量清单**（可直接抄进我们的模块）：

`hook\SystemUI\outline\IslandOuterGlowHook.kt:222,791,1104,1162` 与 `IslandSwipeActionHook.kt:210` 证明还有：
- `miui.focus.param.media` —— 媒体类岛专用（插件 dex 中未见，说明是 SystemUI 主侧或更高版本）
- `miui.focus.param` / `miui.focus.param.custom` —— 两者并列存在（与 `FocusNotifUtils.hasIslandData` 的分支完全一致）

---

## 5. 我们当前实现的具体问题定位（供修复参考，未改代码）

对照 `app-superisland\src\main\java\com\auto\superisland\xposed\IslandPayload.kt`：

| # | 我们的写法 | 真实情况 | 后果 | 依据 |
|---|---|---|---|---|
| 1 | 顶层扁平 JSON，无 `param_v2` | 合法（走 v1） | 走 `FocusTemplateKt.covert()`，**scene 决定一切** | `FocusNotifPreHandler.java:572-596` |
| 2 | `scene="carHailing"` | 映射到 `TemplateBaseProgress` | **不是错**，但该模板只画进度条+标题，`bigIslandArea` 里的 `param_island` **在 v1 路径下被完全忽略** | `FocusTemplateKt.java:44`；v1 的 `wrapNotification`（`FocusTemplate.java:1046-1073`）**从不读 `param_island`** |
| 3 | 手写 `param_island` | v1 路径根本不消费它 | **白写**。`param_island` 只在 `hasIslandData`（准入判断）里被看一眼 | `FocusNotifUtils.java:299`、`FocusTemplate.java:1046-1073` |
| 4 | 无 `miui.focus.pics` | `tickerPic`/`aodPic` 是 pics 的 key | v1 的 `handleAodAndStatusBar` 取不到 Icon → `aodIconId` 回落成 `R.id.focus_aod_icon`（不给图） | `FocusNotifPreHandler.java:661-667` |
| 5 | `progress`/`progressCount` 有传 | 需在 **`TemplateBaseProgress` 能读到的那一层**（即 `param_v2`/顶层 v1 JSON 的**直接子键**） | 若我们塞进了 `param_island` 里，模板读不到 | `TemplateBaseProgress.java:33-34` |
| 6 | `updatable` 有传 | `carHailing` 会自动 updatable（`FocusTemplate.java:141`） | 不致命，但 `reopen` 只在 updatable 时写 | `FocusTemplate.java:1059-1066` |
| 7 | 等地图发通知才注入 | 注入时机没问题（`generateInnerNotifBean` 就是通知发出后） | **真正的问题是"更新必须每次都重发 `miui.focus.param`"**，否则 `onNotificationPosted:1044-1074` 判定"不是 focus 通知"→ 撤岛 | `FocusNotificationController.java:1044-1074` |
| 8 | `scene="carHailing"` 期望画"还有N站+换乘" | `TemplateBaseProgress` 只有 `title`/`content`/`desc`/`progress`/`progressCount` | **画不出**，除非 `progressCount=2` 用双段条表达两阶段，站数写进 `content`/`desc` | `TemplateBaseProgress.java:33-35`、`FocusTemplate.java:897-960` |

**最小可行修复方向（不改代码，仅建议）**：
1. **二选一，别混**：要么纯 v1（`scene:"carHailing"` + 顶层 `progress`/`progressCount:2` + `title`/`content`/`desc1`/`desc2`，**丢掉 `param_island`**）；要么纯 v3（`param_v2` 包裹 + `param_island` 里的 `bigIslandArea.imageTextInfoLeft/Right` + `smallIslandArea.picInfo` + `miui.focus.pics`）。
2. **v3 是推荐**：只有它能同时表达"左线路+右还有N站"+小岛图标。
3. **`miui.focus.pics` 必须填**，key 与 JSON 里 `pic` 严格一致。
4. **每次 `notify()` 都要重写 `miui.focus.param`**，并递增 `sequence`（`FocusNotifPreHandler.java:575-583`）。
5. **`islandProperty:2` + `islandTimeout:3600`（或 `Int.MAX_VALUE`）+ `dismissIsland:false` + `updatable:true` + `reopen:"reopen"`** 是防消失的正确组合。
6. **绝对不要写 `android.progressSegments`**（`FocusNotifPreHandler.java:1762-1765` 会被空方法截走）。
7. **绝对不要只写 `miui.focus.pic_bg` 而不给 Icon**（`FocusTemplate.java:259-261` → 整条过滤）。

---

## 6. 引用文件索引

| 路径 | 用途 |
|---|---|
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\Const.java` | 全部键名常量（1-281 行） |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\FocusNotifUtils.java` | `hasIslandData`:282-310、`hasCustomFocusView`:273-280、`resetAllParam`:460-469、`parseFocusParam`:352-369 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\FocusNotifPreHandler.java` | `onNotificationPosted`:1755-1781、`isNoPermission`:1584-1594、`fillParamsFocusNotification`:568-617、`buildParams`:366-375、`buildNoParams`:335-364、`fillCustomViewNotifiParams`:517-566、`handleAodAndStatusBar`:644-669、`handleProgressStyle`:705-706（空） |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\FocusNotificationController.java` | `onNotificationPosted`:1023-1109、`onNotificationRemoved`:1111-1143、`removeFocusNotificationByKey`:857-883、`setUpDynamicIslandDataBundle`:913-943、`needExtendLifetime`:1014-1021 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\template\FocusTemplateKt.java` | `initTemplateMap`:36-56（15 条映射）、`covert`:19-30 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\template\FocusTemplate.java` | 构造:92-164、`updatable` 推导:141、`setRemoteViewsProgress`:831-961、`wrapNotification`:1046-1073、`bgPicDownloadFail`:259-261 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\template\TemplateBaseProgress.java` | 字段读取:30-36、`handleAodAndStatusBar`:262-276 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\templateV3\TemplateFactoryV3.java` | `createTemplate`:1125-1139、`wrapNotification`:1073-1115、`chooseDecoModule`:384-505、`getBitmapBundle`:808-814、`getIcon`:816-826、`handleTimeout`:848-852、`handleAodAndStatusBar`:828-846、`checkAreaA`:376-381 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\dynamicisland\template\IslandTemplateFactory.java` | `chooseModule`:150-214（**核心**）、`removeBig/SmallIslandTemplate`:268-311 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\dynamicisland\DynamicIslandConstants.java` | `MODULE_*`:241-254 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\dynamicisland\model\` | `IslandTemplate` / `BigIslandArea` / `ImageTextInfo` / `SmallIslandArea` / `PicInfo` / `TextInfo` / `ProgressInfo` / `ProgressTextInfo` |
| `capture\jadx_plugin_pkg\sources\miui\systemui\dynamicisland\window\DynamicIslandWindowViewController.java` | `addDynamicIslandView`:2751-2804、`updateDynamicIslandView`:3874-3921、`setCancelTimeout`:2587-2596、`handleDismissIsland`:2202-2216、`checkFlipTiny`:1993-1995、`getIslandTemplate`:3027 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\util\liveupdate\PromotedNotificationParamUtils.java` | `getLiveUpdateJsonString`:114-128、`getSmallIconBundle`:130-138、`isNotificationPromotedOngoing`:65-95、`updatePromotedNotificationBundle`:163-209 |
| `capture\jadx_plugin_pkg\sources\miui\systemui\flashlight\NotificationManager.java` | 系统自产完整 v3 载荷:50-58、pics 塞法:80-95 |
| `recap\notif_island.txt:421` | **真实样本 A**（取餐码 `param.custom`） |
| `capture\param_v2_memory.json:1` | **真实样本 B**（`param_v2` 小爱记忆中） |
| `capture\plugin_allstr.txt:69000` | `islandProperty:2` + `picInfo.type:3` 字符串残片 |
| `work\dsha_module.java` | `hookPipeline`:114-146、`hookBridgeListener`:174-207、`hookPluginFactory`:148-172、`enrich`:240-318 |
| `_hi\HyperIsland-main\android\app\src\main\kotlin\io\github\hyperisland\xposed\hook\ScreenRecorder\ScreenRecorderHook.kt` | v2 载荷手写样本:1119-1214 |
| `_hi\HyperIsland-main\android\app\src\main\kotlin\io\github\hyperisland\xposed\islanddispatch\invoke\IslandDispatcherNotifier.kt` | 岛结构构建:109-180、`param_island` 开关:473-480 |
| `_hi\HyperIsland-main\android\app\src\main\kotlin\io\github\hyperisland\xposed\hook\SystemUI\notification\NotificationHook.kt` | 拦截守卫:357-393 |

---

*本文所有【实证】结论均可在上表路径 + 行号处复核。标【推断】的两处：①`miui.focus.param` 与 promoted-ongoing 可共存；②地图 App 走 promoted/专有通道而非 focus 参数 —— 均需真机抓包验证。*
