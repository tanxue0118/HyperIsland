> [共用] 超级岛 scene 协议调查（本机 APK 静态实证）：scene 白名单、模板映射、v1/v3 分通道的全部实证。

# scene 字段的真实作用与「不存在的 scene」是否被丢弃

> 分析对象：`apk\MIUISystemUIPlugin.apk`（全量反编译产物 `capture\jadx_plugin_pkg\sources\`，6882 .java）
> 辅助：`apk\MiuiSystemUI.apk`（`capture\jadx_sui_pkg\sources\`，31158 .java）
> 标注约定：【实证】= 已直接读到代码/资源；【推断】= 由代码结构推演，未运行验证；【未取得】= 本轮没拿到证据。
> 本文件只做分析，未修改任何源文件。

---

## 0. 结论速览

**写 `"metro"` 会被硬丢弃——但不是"被校验后丢弃"，而是"查不到模板类，`covert()` 直接 `return null`，整条上岛链不启动"。**

一句话链条【实证】：

```
param.optString("scene") = "metro"
  → templateMaps.get("metro") = null
  → FocusTemplateKt.covert() 命中 if (cVar == null) 分支 return null
  → FocusNotifPreHandler.fillParamsFocusNotification:605 if (focusTemplateCovert != null) 为假
  → wrapNotification / onInflateSuccess / onInflateFinish 全部不执行
  → 岛不显示；onInflateSuccess 未调用 ⇒ inflateResult 无记录 ⇒ inflateFinishCallback:582 直接 return
```

**但这条只适用于 v1 通道（payload 里没有 `param_v2` / `param_voip_v2`）。走 v3 通道时 scene 完全不参与任何逻辑。**

scene 的实际影响面只有 5 件事（全部实证）：

| # | 影响 | 位置 | 严重度 |
|---|---|---|---|
| 1 | **v1 模板类选择（唯一的丢弃点）** | `FocusTemplateKt.java:22-29` | 决定性 |
| 2 | **updatable 判定** | `FocusTemplate.java:141` | 高 |
| 3 | **无权限时的"是否保活"判定** | `FocusNotifPreHandler.java:1589` | 高 |
| 4 | **SOS 的大图尺寸特判** | `FocusTemplate.java:746` | 低 |
| 5 | 车机 AOD 文本分支 | `TemplateBaseProgress.java:269` | 低 |

**地铁推荐：`carHailing`。** 三条独立证据同向（模板映射 / updatable 自动置 true / 无权限保活白名单），且语义最贴合"出行中、有进度、会变化"。

**但更稳的做法是走 v3（`param_v2`）**：scene 在 v3 通道里零引用（`templateV3\` 全目录 grep `scene|Scene` 零命中），且 v3 才有 `moduleMultiProgress` 能画"还有 3 站"的分段进度点。

---

## 1. Const.Scene 的 11 个内置值（实证清单）

`capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\Const.java:262-274`【实证】

```java
262:     public static class Scene {
263:         public static final String ALARM = "alarm";
264:         public static final String ANNIVERSARY = "anniversary";
265:         public static final String CAR_HAILING = "carHailing";
266:         public static final String EVENT = "events";
267:         public static final String FOOD_DELIVERY = "foodDelivery";
268:         public static final String MISSED_CALLS = "missedCalls";
269:         public static final String RECORDER = "recorder";
270:         public static final String SMART_HOME_ALERT = "smartHomeAlert";
271:         public static final String SOS = "sos";
272:         public static final String TIMER = "timer";
273:         public static final String VERIFY_CODE = "verifyCode";
274:     }
```

对应 `Const.Template`（5 个"通用骨架名"）`Const.java:276-282`【实证】

```java
276:     public static class Template {
277:         public static final String TEMPLATE_BASE = "templateBaseScene";
278:         public static final String TEMPLATE_BASE_PROGRESS = "templateBaseProgressScene";
279:         public static final String TEMPLATE_BASE_REVERT = "templateRevertScene";
280:         public static final String TEMPLATE_BASE_REVERT_OVERSIZE = "templateRevertOversizeScene";
281:         public static final String TEMPLATE_BASE_REVERT_PROGRESS = "templateRevertProgressScene";
282:     }
```

`Const.Param.SCENE = "scene"`（`Const.java:215`），`Const.Param.UPDATABLE = "updatable"`（`Const.java:241`）【实证】。

voiceassist 侧 6 个 memory 场景（pickup_food / pickup_drink / delivery / queue / locker / calendar）**在插件包内 grep 零命中**，与本节 11 个值是两套体系，互不相通。

---

## 2. scene 的全部读取点（文件:行号 + 代码）

### 2.1 全量 grep 结果（插件包 6882 文件）

对 `Const.Param.SCENE` / `"scene"` / `getScene()` / `.scene` / `String scene` 做全量 Select-String，剔除 `androidx.*`、`dynamicisland\events\*`（埋点事件类，自己的字段同名但无关）、`devicecontrols\eventtracking\*`（同上）之后，**真正参与 Focus 上岛决策的只有 6 处**：

| # | 文件:行 | 代码 | 通道 |
|---|---|---|---|
| A | `template\FocusTemplateKt.java:22` | `String strOptString = focusParam.optString(Const.Param.SCENE);` | v1 |
| B | `template\FocusTemplateKt.java:25` | `c cVar = templateMaps.get(strOptString);` | v1 |
| C | `template\FocusTemplate.java:98` | `Object obj2 = param.get(Const.Param.SCENE);` | v1 |
| D | `template\FocusTemplate.java:141` | `this.updatable = (param.optBoolean("updatable", false) \|\| l.b(this.scene, Const.Scene.FOOD_DELIVERY) \|\| l.b(this.scene, Const.Scene.CAR_HAILING)) && hasPermission();` | v1 |
| E | `template\FocusTemplate.java:746` | `float dimension = l.b(this.scene, Const.Scene.SOS) ? ...mini_height : ...height;` | v1 |
| F | `template\TemplateBaseProgress.java:269` | `if (l.b(getScene(), Const.Scene.CAR_HAILING)) {` | v1 |
| G | `focus\FocusNotifPreHandler.java:1589` | `if (!jSONObject.optBoolean("updatable", false) && !jSONObject.optString(Const.Param.SCENE, "").equals(Const.Scene.FOOD_DELIVERY) && !jSONObject.optString(Const.Param.SCENE, "").equals(Const.Scene.CAR_HAILING))` | 无关通道，权限门 |
| H | `focus\FocusNotifPreHandler.java:298` | `if ("face_recognition".equals(jSONObject.optString(Const.Param.SCENE)))` | 旁路 |

### 2.2 逐条代码

**A/B —— 唯一的路由点**（`template\FocusTemplateKt.java:19-30`）【实证】

```java
19:     public static final FocusTemplate covert(JSONObject focusParam, boolean z2) {
20:         Constructor constructor;
21:         l.f(focusParam, "focusParam");
22:         String strOptString = focusParam.optString(Const.Param.SCENE);
23:         isFlipDevice = z2;
24:         initTemplateMap();
25:         c cVar = templateMaps.get(strOptString);
26:         if (cVar == null || (constructor = k.v(cVar).getConstructor(JSONObject.class)) == null) {
27:             return null;
28:         }
29:         return (FocusTemplate) constructor.newInstance(focusParam);
30:     }
```

**C —— 构造器强读**（`template\FocusTemplate.java:95-100`）【实证】

```java
95:         Object obj = param.get("protocol");
96:         l.d(obj, "null cannot be cast to non-null type kotlin.Int");
97:         this.protocol = ((Integer) obj).intValue();
98:         Object obj2 = param.get(Const.Param.SCENE);
99:         l.d(obj2, "null cannot be cast to non-null type kotlin.String");
100:         this.scene = (String) obj2;
```

> 注意：这里用的是 `get()` 不是 `optString()`，**缺 scene 会抛 `JSONException`**。但因为 B 步 `map.get("")` 已经返回 null 挡在前面，正常路径走不到这里。

**D —— updatable 判定**（`FocusTemplate.java:141`）【实证】

```java
141:         this.updatable = (param.optBoolean("updatable", false) || l.b(this.scene, Const.Scene.FOOD_DELIVERY) || l.b(this.scene, Const.Scene.CAR_HAILING)) && hasPermission();
```

`l` = `kotlin.jvm.internal.l`，`l.b` 实现（`kotlin\jvm\internal\l.java:11-13`）【实证】：

```java
11:     public static boolean b(Object obj, Object obj2) {
12:         return obj == null ? obj2 == null : obj.equals(obj2);
13:     }
```

即 `l.b(a,b)` == `a.equals(b)`（null 安全）。`hasPermission()` 恒为 true（`FocusTemplate.java:471-473`）【实证】：

```java
471:     public final boolean hasPermission() {
472:         return true;
473:     }
```

**E —— SOS 尺寸特判**（`FocusTemplate.java:745-751`）【实证】

```java
745:         if (z2) {
746:             float dimension = l.b(this.scene, Const.Scene.SOS) ? ctx.getResources().getDimension(R.dimen.focus_notify_tiny_large_pic_mini_height) : ctx.getResources().getDimension(R.dimen.focus_notify_tiny_large_pic_height);
747:             if (icon2 != null) {
748:                 int i2 = (int) dimension;
749:                 layoutParams.height = i2;
750:                 layoutParams.width = i2;
751:                 imageView2.setLayoutParams(layoutParams);
```

**F —— 车机 AOD 文本分支**（`template\TemplateBaseProgress.java:261-272`）【实证】

```java
261:     @Override // miui.systemui.notification.focus.template.FocusTemplate
262:     public void handleAodAndStatusBar(StatusBarNotification sbn, Context ctx) {
263:         l.f(sbn, "sbn");
264:         l.f(ctx, "ctx");
265:         if (getAodTitle() != null && !TextUtils.isEmpty(getAodTitle())) {
266:             super.handleAodAndStatusBar(sbn, ctx);
267:             return;
268:         }
269:         if (l.b(getScene(), Const.Scene.CAR_HAILING)) {
270:             sbn.getNotification().extras.putString(Const.Param.TICKER, getTicker());
271:             RemoteViews remoteViews = new RemoteViews(ctx.getPackageName(), R.layout.focus_notification_template_aod_v2);
272:             setAodTextVisibleAndText(remoteViews, getTitle());
```

> `getScene()` 全插件只有 **1 个调用点**，就是这里（`getScene()` 定义在 `FocusTemplate.java:354-356`）。

**G —— 权限门的保活判定**（`FocusNotifPreHandler.java:1584-1594`）【实证】，详见 §5。

**H —— face_recognition 旁路**（`FocusNotifPreHandler.java:296-308`）【实证】

```java
296:         if (jSONObject != null) {
297:             try {
298:                 if ("face_recognition".equals(jSONObject.optString(Const.Param.SCENE))) {
299:                     int i2 = statusBarNotification.getNotification().extras.getInt(Const.FACE_RECOGNITION.FACE_ID);
300:                     String string = jSONObject.getString(Const.FACE_RECOGNITION.FACE_TYPE);
301:                     view.getLayoutParams().width = -2;
302:                     view2.getLayoutParams().width = -2;
303:                     addFaceRecognitionLottie(context, statusBarNotification, string, i2, string, notificationProvider);
304:                 }
305:             } catch (JSONException e2) {
306:                 throw new FocusParamsException("json exception: " + e2.getMessage());
307:             }
308:         }
```

> `"face_recognition"` 是**第 12 个场景值**，但不在 `Const.Scene` 里、也不在 `templateMaps` 里。它只走 `miui.focus.param.custom`（自定义 RemoteViews）通道，不进 v1/v3 模板体系。**可以视为"官方用了白名单外的 scene 值"的活证据。**【实证】

### 2.3 v3 通道：scene 零引用【实证】

```
Get-ChildItem ...\focus\templateV3 -Recurse -Filter *.java | Select-String -Pattern '(?i)scene'
→ (no output)
Get-ChildItem ...\focus\moduleV3   -Recurse -Filter *.java | Select-String -Pattern '(?i)scene'
→ (no output)
```

`templateV3\TemplateFactoryV3.java:1125-1139`（v3 入口，全文无 scene）【实证】：

```java
1125:     public final void createTemplate(Context context, Context sysuicontext, JSONObject focusParam, StatusBarNotification sbn, boolean z2, FocusNotificationContent focusContent, InflateAndAuthCallBack inflateCallBack) {
1126:         l.f(context, "context");
1127:         l.f(sysuicontext, "sysuicontext");
1128:         l.f(focusParam, "focusParam");
1129:         l.f(sbn, "sbn");
1130:         l.f(focusContent, "focusContent");
1131:         l.f(inflateCallBack, "inflateCallBack");
1132:         Template template = (Template) new T.d().c(focusParam.toString(), Template.class);
1133:         l.c(template);
1134:         wrapNotification(context, template, sbn, focusParam);
1135:         checkAreaA(sbn, template);
1136:         this.isFlipDevice = z2;
1137:         AbstractC0258s.o(ConcurrencyModule.INSTANCE.getUiScope(), null, null, new AnonymousClass1(sbn, template, focusContent, inflateCallBack, z2, null), 3);
1138:         sbn.getNotification().extras.putBoolean(Const.Param.IS_FOCUS_LAYOUT, true);
1139:     }
```

`T.d` 是 Gson 2.10.1 的封装（`T\d.java:45-107` 构造函数 + `T\d.java:217-239 c(String, Class)`）【实证】。`Template` 模型类（`model\Template.java:9-44`）**没有 scene 字段**，全类无 `@SerializedName`，Gson 默认 `serializeNulls:false` 且不 fail-on-unknown ⇒ **v3 payload 里多写 `"scene":"metro"` 会被静默忽略**。

**结论：v3 通道 scene 完全无影响，填任何值都不会被丢弃。**【实证】

### 2.4 埋点类的 scene 与本议题无关（排除）

`miui\systemui\dynamicisland\events\*.java`（`DynamicIslandExpandedClick` 等 8 个类）的 `scene` 字段是**上报字段**，来源是 `DynamicIslandEventTracker.java:105-113`【实证】：

```java
105:         private final String resolveServiceScene(StatusBarNotification statusBarNotification) {
106:             JSONObject jSONObjectResolveFocusParam = DynamicIslandUtils.INSTANCE.resolveFocusParam(statusBarNotification);
107:             if (jSONObjectResolveFocusParam == null) {
108:                 return DynamicIslandEventTracker.DEFAULT_ISLAND_STRING_NULL;
109:             }
110:             String strOptString = jSONObjectResolveFocusParam.optString(DynamicIslandEventsConstants.Other.KEY_FOCUS_EXTRA_BUSINESS, "未获取");
111:             l.e(strOptString, "optString(...)");
112:             return strOptString;
113:         }
```

读的是 **`business`**（`DynamicIslandEventsConstants.java:64 = "business"`），不是 `scene`。所以埋点里那个叫 scene 的字段实际装的是 business 值。**不影响上岛。**

---

## 3. scene 影响的事项逐条拆解

### 3.1 模板选择 —— 唯一的决定性作用【实证】

**没有任何 `switch(scene)`，也没有 if-else 链。用的是 `LinkedHashMap<String, Class>` 查表。** 完整映射表（`FocusTemplateKt.java:36-56`）【实证】：

```java
36:     public static final void initTemplateMap() {
37:         Map<String, c> map = templateMaps;
38:         if (map.isEmpty()) {
39:             map.put(Const.Template.TEMPLATE_BASE, u.a(TemplateBase.class));
40:             map.put(Const.Scene.SMART_HOME_ALERT, u.a(TemplateBase.class));
41:             map.put(Const.Scene.SOS, u.a(TemplateBase.class));
42:             map.put(Const.Scene.MISSED_CALLS, u.a(TemplateBase.class));
43:             map.put(Const.Template.TEMPLATE_BASE_PROGRESS, u.a(TemplateBaseProgress.class));
44:             map.put(Const.Scene.CAR_HAILING, u.a(TemplateBaseProgress.class));
45:             map.put("events", u.a(TemplateBaseProgress.class));
46:             map.put(Const.Template.TEMPLATE_BASE_REVERT, u.a(TemplateRevert.class));
47:             map.put(Const.Scene.VERIFY_CODE, u.a(TemplateRevert.class));
48:             map.put(Const.Scene.RECORDER, u.a(TemplateRevert.class));
49:             map.put("alarm", u.a(TemplateRevert.class));
50:             map.put(Const.Scene.TIMER, u.a(TemplateRevert.class));
51:             map.put(Const.Template.TEMPLATE_BASE_REVERT_PROGRESS, u.a(TemplateRevertProgress.class));
52:             map.put(Const.Scene.FOOD_DELIVERY, u.a(TemplateRevertProgress.class));
53:             map.put(Const.Template.TEMPLATE_BASE_REVERT_OVERSIZE, u.a(TemplateRevertOversize.class));
54:             NotificationUtil.debugLog(Const.TAG, "v1 all temp=" + map.size() + ", " + map);
55:         }
56:     }
```

**完整 15 个合法 key（v1 通道，全部实证）**：

| # | Key 字面值 | 来源常量 | 映射到的模板类 | 布局 |
|---|---|---|---|---|
| 1 | `templateBaseScene` | `Const.Template.TEMPLATE_BASE` | `TemplateBase` | `focus_notification_template_base` |
| 2 | `smartHomeAlert` | `Const.Scene.SMART_HOME_ALERT` | `TemplateBase` | 同上 |
| 3 | `sos` | `Const.Scene.SOS` | `TemplateBase` | 同上 |
| 4 | `missedCalls` | `Const.Scene.MISSED_CALLS` | `TemplateBase` | 同上 |
| 5 | `templateBaseProgressScene` | `Const.Template.TEMPLATE_BASE_PROGRESS` | `TemplateBaseProgress` | `focus_notification_template_base_progress` |
| 6 | **`carHailing`** | `Const.Scene.CAR_HAILING` | **`TemplateBaseProgress`** | 同上 |
| 7 | `events` | `Const.Scene.EVENT`（字面量硬写） | `TemplateBaseProgress` | 同上 |
| 8 | `templateRevertScene` | `Const.Template.TEMPLATE_BASE_REVERT` | `TemplateRevert` | `focus_notification_template_revert` |
| 9 | `verifyCode` | `Const.Scene.VERIFY_CODE` | `TemplateRevert` | 同上 |
| 10 | `recorder` | `Const.Scene.RECORDER` | `TemplateRevert` | 同上 |
| 11 | `alarm` | `Const.Scene.ALARM`（字面量硬写） | `TemplateRevert` | 同上 |
| 12 | `timer` | `Const.Scene.TIMER` | `TemplateRevert` | 同上 |
| 13 | `templateRevertProgressScene` | `Const.Template.TEMPLATE_BASE_REVERT_PROGRESS` | `TemplateRevertProgress` | `focus_notification_template_revert_progress` |
| 14 | `foodDelivery` | `Const.Scene.FOOD_DELIVERY` | `TemplateRevertProgress` | 同上 |
| 15 | `templateRevertOversizeScene` | `Const.Template.TEMPLATE_BASE_REVERT_OVERSIZE` | `TemplateRevertOversize` | `focus_notification_template_revert_oversize` |

> 第 45/49 行用的是字面量 `"events"` / `"alarm"`，不是 `Const.Scene.*` 常量 —— 反编译产物如此，逻辑无差别（`Const.Scene.EVENT == "events"`，`Const.Scene.ALARM == "alarm"`）。

**`anniversary` 是坑【实证】**：`Const.Scene.ANNIVERSARY = "anniversary"` 存在（`Const.java:264`），`TemplateRevertOversize` 的注解也写了它（`TemplateRevertOversize.java:18`），但 `initTemplateMap()` **没有 `map.put(Const.Scene.ANNIVERSARY, ...)`**。

全包 grep `anniversary|ANNIVERSARY` 结果（除无关的 `the_anniversary_of_lifting_martial_law` 字符串资源）：

```
Const.java:264: public static final String ANNIVERSARY = "anniversary";
TemplateRevertOversize.java:18: @SceneName(sceneNames = {Const.Scene.ANNIVERSARY, Const.Template.TEMPLATE_BASE_REVERT_OVERSIZE})
```

⇒ **写 `"anniversary"` 走 v1 也会返回 null，不上岛。** `TemplateRevertOversize` 实际只能通过 `templateRevertOversizeScene` 触发。

⇒ 11 个 `Const.Scene` 里 v1 只认 10 个（缺 `anniversary`）；v1 合法 key 共 15 个（10 scene + 5 template）。

### 3.2 updatable 判定（FocusTemplate:141）【实证】

见 §2.2-D。逻辑展开：

```
updatable = ( optBoolean("updatable", false)
             || scene == "foodDelivery"
             || scene == "carHailing" )
            && true   // hasPermission() 恒真
```

触发条件三选一：payload 显式给 `updatable:true`、scene 是 `foodDelivery`、scene 是 `carHailing`。

`updatable` 最终落到两个 Bundle 键（`FocusTemplate.java:1059-1066`）【实证】：

```java
1059:         if (this.updatable) {
1060:             sbn.getNotification().extras.putString(Const.Param.EXTRA_FOCUS_REOPEN, this.reopen);
1061:             sbn.getNotification().extras.putBoolean(Const.Param.EXTRA_FOCUS_ENABLE_ALERT, this.enableFloat);
1062:             sbn.getNotification().flags &= -17;
1063:         } else {
1064:             sbn.getNotification().extras.remove(Const.Param.EXTRA_FOCUS_REOPEN);
1065:             sbn.getNotification().flags |= 16;
1066:         }
```

`flags &= -17` 清掉 FLAG_ONLY_ALERT_ONCE(16)，`flags |= 16` 置上。**这是"能不能原地更新同一条岛"的开关**，详见 §4.3。

### 3.3 尺寸/资源选择（FocusTemplate:746）【实证】

`l.b(this.scene, Const.Scene.SOS)` 真 ⇒ 用 `R.dimen.focus_notify_tiny_large_pic_mini_height`，假 ⇒ `focus_notify_tiny_large_pic_height`。

**只影响 `tiny`（小折叠/背屏）形态下的大图边长**（外层 `if (z2)` 的 z2 是 tiny 标志），且只影响带 `miui.focus.pic_large` 的通知。与地铁场景无关。

### 3.4 截断优先级 —— **与 scene 无关**【实证】

全量 grep `setMaxLines|setMaxEms|ellipsize|Ellipsize` 在 `focus\` 目录内的命中，**没有一处条件表达式含 scene**。

截断规则的实际驱动变量是「**title 字符长度 + 是否 tiny/deco 形态**」，例如 `TemplateBaseProgress.java:44-57`【实证】：

```java
44:         if (z3) {
45:             textView2.setMaxLines(3);
46:             if (getTitle().length() > 10 && textView != null) {
47:                 textView.setMaxLines(2);
48:             }
49:             int length = getTitle().length();
50:             if (5 <= length && length < 11 && textView != null) {
51:                 textView.setMaxLines(3);
52:             }
53:             int length2 = getTitle().length();
54:             if (1 <= length2 && length2 < 6 && textView != null) {
55:                 textView.setMaxLines(4);
56:             }
57:         }
```

`TemplateRevertProgress.java:61-114` 是同一套模式（额外考虑 `subtitle` 是否为空），同样不含 scene。

⇒ **scene 不参与任何截断决策。** 想让"还有 3 站换乘 2 号线"不被截，靠的是控制 title 长度（<6 字给 content 4 行、5-10 字给 3 行、>10 字只给 1-2 行）。

### 3.5 其它隐藏分支

| 分支 | 位置 | 是否 scene 驱动 |
|---|---|---|
| 车机 AOD 用 title 当 ticker | `TemplateBaseProgress.java:269` | 是（仅 carHailing） |
| face_recognition 走 Lottie | `FocusNotifPreHandler.java:298` | 是（`"face_recognition"`，白名单外值） |
| 无权限时是否保活 | `FocusNotifPreHandler.java:1589` | 是（foodDelivery / carHailing） |
| tiny 大图尺寸 | `FocusTemplate.java:746` | 是（sos） |
| progress 是否显示 | `FocusTemplate.java:837`（`i2 < 0`） | 否（`progress` 字段驱动） |
| 进度条分段 | `FocusTemplate.java:900`（`i3 > 1`） | 否（`progressCount` 驱动） |
| 模板对象复用判定 | `FocusNotifPreHandler.java:1596-1617` | **间接**（比 `getClass()`，而 class 由 scene 决定） |

`isSameSceneOrPic` 虽然名字带 Scene，但实现比的是 **class 和 profilePicture**，不读 scene 字符串（`FocusNotifPreHandler.java:1596-1617`）【实证】：

```java
1596:     private boolean isSameSceneOrPic(FocusTemplate focusTemplate, FocusTemplate focusTemplate2) {
1597:         boolean zHas;
1598:         if (focusTemplate == null || focusTemplate2 == null) {
1599:             return false;
1600:         }
1601:         JSONObject param = focusTemplate.getParam();
1602:         JSONObject param2 = focusTemplate2.getParam();
1603:         if (param == null || param2 == null || (zHas = param.has(Const.Param.PROFILE_PICTURE)) != param2.has(Const.Param.PROFILE_PICTURE)) {
1604:             return false;
1605:         }
1606:         if (zHas) {
1607:             String strOptString = param.optString(Const.Param.PROFILE_PICTURE, null);
1608:             String strOptString2 = param2.optString(Const.Param.PROFILE_PICTURE, null);
1609:             if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
1610:                 return TextUtils.equals(strOptString, strOptString2);
1611:             }
1612:             if (!strOptString.equals(strOptString2)) {
1613:                 return false;
1614:             }
1615:         }
1616:         return focusTemplate.getClass().equals(focusTemplate2.getClass());
1617:     }
```

---

## 4. 有没有 scene 白名单校验 / 丢弃分支

### 4.1 结论：唯一丢弃点就是 `FocusTemplateKt.covert` 的 `return null`【实证】

没有 `if (!WHITELIST.contains(scene)) return/throw` 这种显式校验。**"白名单"以 `templateMaps` 这个 Map 的形式存在，未命中就是 null。**

`FocusTemplateKt.java:25-28`：

```java
25:         c cVar = templateMaps.get(strOptString);
26:         if (cVar == null || (constructor = k.v(cVar).getConstructor(JSONObject.class)) == null) {
27:             return null;
28:         }
```

注意 `||` 第二个条件：即使 key 命中，**反射拿不到 `(JSONObject)` 构造器也返回 null**。5 个模板类都有该构造器（见 §7），所以这条实际不触发。

### 4.2 `covert` 返回 null 之后的完整链路【实证】

调用点 `FocusNotifPreHandler.java:597-616`：

```java
597:         if (canRemoveFocusNotification(jSONObject2, statusBarNotification, notificationProvider, "remove focus notification v1")) {
598:             return true;
599:         }
600:         FocusTemplate focusTemplateCovert = FocusTemplateKt.covert(jSONObject2, z2);
601:         if (!this.mFocusNotifUtils.getOS1Template().containsKey(statusBarNotification.getKey()) || !isSameSceneOrPic(focusTemplateCovert, this.mFocusNotifUtils.getOS1Template().get(statusBarNotification.getKey()))) {
602:             focusNotificationContent.reset();
603:         }
604:         this.mFocusNotifUtils.getOS1Template().put(statusBarNotification.getKey(), focusTemplateCovert);
605:         if (focusTemplateCovert != null) {
606:             NotificationUtil.debugLog(TAG, "focusScene=" + focusTemplateCovert);
607:             if (focusTemplateCovert.bgPicDownloadFail(statusBarNotification.getNotification().extras.getBundle("miui.focus.pics"))) {
608:                 Log.e(TAG, "bgPicDownloadFail filterOut");
609:                 return true;
610:             }
611:             focusTemplateCovert.wrapNotification(context, statusBarNotification, focusNotificationContent);
612:             inflateAndAuthCallBack.onInflateSuccess(statusBarNotification.getKey(), focusNotificationContent);
613:             inflateAndAuthCallBack.onInflateFinish(statusBarNotification.getKey(), focusNotificationContent);
614:             return false;
615:         }
616:         return false;
617:     }
```

**null 分支的执行结果**：
- 601 行 `isSameSceneOrPic(null, ...)` → 方法内 1598 行 `focusTemplate == null` 直接 `return false` ⇒ `focusNotificationContent.reset()` 被调用（清空所有 View）。
- 604 行往 `OS1Template` map 里塞了个 `null`。
- 605 判断为假 ⇒ **607-613 全部跳过**：不 `wrapNotification`、不写任何 `miui.focus.rv`、**不调 `onInflateSuccess`**、不调 `onInflateFinish`。
- 616 行 `return false`。

**`return false` 的含义**：沿 `fillParamsFocusNotification` → `buildParamsFocusNotification` → `onNotificationPosted`（`FocusNotifPreHandler.java:1755-1775`）→ `FocusNotificationController.onNotificationPosted`（`:1101`）一路向上，语义是「**本插件没拦截这条通知**」，即允许它继续走普通通知流程。

```java
1101:         boolean zOnNotificationPosted = this.focusNotifPreHandler.onNotificationPosted(sbn, this.isFlipDevice, pluginCtx, sysuiCtx, focusNotificationContent2, this.inflateCallBack, mProvider);
1102:         l.c(sbnTargetPkg);
1103:         fetchAuthResult(sysuiCtx, sbn, sbnTargetPkg, bundle2, this.inflateCallBack);
1104:         if ((sbn.getNotification().extras.getBoolean(Const.Param.IS_FOCUS_LAYOUT) && this.hideDeletedFocusController.suppressDeletedFocus(sbn)) || !sbn.getNotification().extras.getBoolean(Const.Param.SHOW_NOTIFICATION, true)) {
1105:             return true;
1106:         }
1107:         Log.e(Const.TAG, "onNotificationPosted " + this.inflateResult + " " + sbnTargetPkg);
1108:         return zOnNotificationPosted;
```

**`onInflateSuccess` 没被调用 ⇒ 岛上一定不显示**【实证】：
- `FocusNotificationController$inflateCallBack$1$onInflateSuccess$1.java:45` 是唯一往 `inflateResult` 写 `TRUE` 的地方：
  ```java
  44:         Log.e(Const.TAG, "onInflateSuccess " + this.$key);
  45:         this.this$0.inflateResult.put(this.$key, Boolean.TRUE);
  46:         FocusNotificationController.inflateFinishCallback$default(this.this$0, this.$key, this.$content, false, 4, null);
  ```
- `inflateFinishCallback` 第一道门（`FocusNotificationController.java:582-584`）：
  ```java
  582:         if (this.authResult.get(str) == null || this.inflateResult.get(str) == null) {
  583:             return;
  584:         }
  ```
  `inflateResult` 无记录 ⇒ **直接 return，`addDynamicIslandView` / `updateDynamicIslandView` 永不执行**。

**是否抛异常**：`covert` 内部无 try/catch。但 `constructor.newInstance()` 抛的 `InvocationTargetException`（比如构造器里的 `FocusParamsException`）会向上冒到 `fillParamsFocusNotification:584-589` 的 try/catch：

```java
584:         try {
585:         } catch (Exception e2) {
586:             e2.printStackTrace();
587:             Log.e(TAG, "error focusScene=", e2);
588:             inflateAndAuthCallBack.onInflateFailed(statusBarNotification.getKey(), focusNotificationContent);
589:         }
```

> 注：jadx 没能还原 try 体（输出为空块），从 catch 内容看，原 try 应当包住了 590-616 行。**⇒ scene 合法但参数非法（如 title 空）也会走 `onInflateFailed`，净效果同样是"不上岛"。**【推断】

**另一条独立丢弃路径**：`FocusTemplate` 构造器 `:149-151`【实证】

```java
149:         if (TextUtils.isEmpty(this.title) && !(this instanceof TemplateRevert)) {
150:             throw new FocusParamsException("title is empty");
151:         }
```

⇒ 用 `carHailing`（TemplateBaseProgress）时 **title 必须非空**。

### 4.3 v1 / v3 分通道结论（决定性）

`FocusNotifPreHandler.fillParamsFocusNotification:572-596`【实证】：

```java
572:         JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param_v2");
573:         JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(Const.Param.PARAM_VOIP_V2);
574:         JSONObject jSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2 : jSONObject;
...
590:         if (jSONObjectOptJSONObject != null || jSONObjectOptJSONObject2 != null) {
591:             if (canRemoveFocusNotification(jSONObject2, statusBarNotification, notificationProvider, "remove focus notification v2")) {
592:                 return true;
593:             }
594:             this.mTemplateFactoryV3.createTemplate(context, context2, jSONObject2, statusBarNotification, z2, focusNotificationContent, inflateAndAuthCallBack);
595:             return false;
596:         }
```

| 通道 | 判定条件 | scene 作用 |
|---|---|---|
| **v3（OS2）** | payload 顶层存在 `param_v2` **或** `param_voip_v2` | **完全无作用**。`createTemplate` 用 Gson 反序列化到 `model.Template`，该类无 scene 字段 |
| **v1（OS1）** | 两者都不存在，直接拿顶层 JSON | **决定模板类，是硬白名单** |

⇒ **走 `param_v2` 时，`"scene"` 随便填（包括 `"metro"`、空、不填），不会被丢弃。**

### 4.4 资源层白名单：不存在【实证】

`aapt2 dump resources apk\MIUISystemUIPlugin.apk` 全量导出：

- 含 `scene` 的只有 5 个，全是 AOSP/Compose 遗留：`attr/applyMotionScene`、`attr/fromScene`、`attr/toScene`、`id/transition_current_scene`、`id/transition_scene_layoutid_cache`。
- `array/*` 共 91 个，**没有** `config_*Scene*` 之类：与 Focus 相关的只有
  ```
  array/config_canShowCustomFocusPackages     (0x7f030011)
  array/config_canShowFocusPackages           (0x7f030012)
  array/config_pass_xms_permission            (0x7f030018)
  array/config_focus_notification_deleted_blacklist (0x7f030017)
  array/config_dynamic_island_live_update_blacklist (0x7f030014)
  ```
  这些是**包名**白名单（决定哪个 App 能上岛），不是 scene 白名单。
- 正则 `(?i)(config_.*scene|metro|subway)` 在资源表里**零命中**。

⇒ **scene 的"白名单"只存在于 Java 代码的 `templateMaps`，资源层没有第二道。**

---

## 5. FocusNotifPreHandler:1589 完整上下文

原任务给的 `1589` 精确落在 `isNoPermission(...)` 方法体内的 if 条件行。方法完整定义在 **1584-1594 行**【实证】：

```java
1584:     private boolean isNoPermission(Context context, Bundle bundle, JSONObject jSONObject, String str, StatusBarNotification statusBarNotification) {
1585:         if (this.mFocusNotifUtils.canShowFocus(context, str, statusBarNotification)) {
1586:             return false;
1587:         }
1588:         this.mFocusNotifUtils.resetAllParam(bundle);
1589:         if (!jSONObject.optBoolean("updatable", false) && !jSONObject.optString(Const.Param.SCENE, "").equals(Const.Scene.FOOD_DELIVERY) && !jSONObject.optString(Const.Param.SCENE, "").equals(Const.Scene.CAR_HAILING)) {
1590:             return true;
1591:         }
1592:         bundle.putBoolean(Const.Param.EXTRA_FOCUS_ENABLE_ALERT, false);
1593:         return true;
1594:     }
```

> 任务描述里写的"1589 附近只对 updatable / foodDelivery / carHailing 有特殊处理"——确认，就是这里；精确范围 1584-1594。

### 5.1 三个分支各做什么

| 分支 | 条件 | 动作 |
|---|---|---|
| ① 提前返回 | `canShowFocus(...) == true` | `return false`（**有权限**，调用方继续正常上岛流程）。`resetAllParam` **不执行** |
| ② 无权 + 非保活 | `!updatable && scene!=foodDelivery && scene!=carHailing` | 先 `resetAllParam(bundle)`，再 `return true`（**丢弃**） |
| ③ 无权 + 保活 | `updatable \|\| scene==foodDelivery \|\| scene==carHailing` | 先 `resetAllParam(bundle)`，再 `EXTRA_FOCUS_ENABLE_ALERT=false`，再 `return true`（**仍然丢弃**，只是多关掉提醒） |

**关键点：`resetAllParam(bundle)` 在 1588 行、scene 判断之前无条件执行。** 只要 `canShowFocus` 返回 false，注入的所有岛参数就被清空——这时 scene 判断只决定"要不要顺手关掉 alert"，**不能救回上岛**。

分支 ②③ 都 `return true`，调用方 `buildParamsFocusNotification:370-374`【实证】：

```java
370:         if (!isNoPermission(context2, statusBarNotification.getNotification().extras, jSONObject, str, statusBarNotification)) {
371:             return fillParamsFocusNotification(context2, context, statusBarNotification, jSONObject, z2, zOptBoolean2, focusNotificationContent, inflateAndAuthCallBack, notificationProvider);
372:         }
373:         statusBarNotification.getNotification().extras.putBoolean(Const.Param.FILTER_WHEN_NO_PERMISSION, zOptBoolean2);
374:         return zOptBoolean2;
```

⇒ 分支 ②③ 都跳过 371 行的 `fillParamsFocusNotification`，**`covert` 根本不会被调用**。想验证"metro 是否被丢弃"必须先确保 `canShowFocus` 为 true（这正是 hook `canShowFocus` 的必要性）。

### 5.2 `resetAllParam` 的全部调用点与触发条件【实证】

`FocusNotifUtils.java:460-475`（被清 7 个键）：

```java
460:     public final void resetAllParam(Bundle extras) {
461:         l.f(extras, "extras");
462:         resetParam(extras, "miui.focus.rv");
463:         resetParam(extras, Const.Param.LAYOUT_NIGHT);
464:         resetParam(extras, Const.Param.LAYOUT_AOD);
465:         resetParam(extras, Const.Param.LAYOUT_FULL_AOD);
466:         resetParam(extras, Const.Param.TICKER);
467:         resetParam(extras, Const.Param.IS_FOCUS_LAYOUT);
468:         resetParam(extras, Const.Param.EXTRA_FOCUS_DARK_ISLAND_EXPAND_VIEW);
469:     }
470: 
471:     public final void resetParam(Bundle bundle, String param) {
472:         l.f(bundle, "bundle");
473:         l.f(param, "param");
474:         bundle.remove(param);
475:     }
```

| 文件:行 | 触发条件 | 后果 |
|---|---|---|
| `FocusNotifPreHandler.java:349` | `buildNoParamsFocusNotification`：`!canShowFocus(...)` | 自定义 RemoteViews 通道被拦，`return z3`（`filterWhenNoPermission`） |
| `FocusNotifPreHandler.java:695` | `handleNullParam`：`!canCustomFocus(pkg)` | 清岛参数 |
| `FocusNotifPreHandler.java:700` | `handleNullParam`：有自定义 view 且 `z2==false` | 清岛参数 |
| `FocusNotifPreHandler.java:1588` | `isNoPermission`：`!canShowFocus(...)` | **主线**，参数通道被拦 |
| `FocusNotifUtils.java:361` | `parseFocusParam` 捕获 `JSONException` | param JSON 解析失败 ⇒ 全清 + `focusNotificationContent.reset()` |
| `FocusNotificationController.java:542` | `fetchAuthResult`：有自定义 view 且 `!canCustomFocus(pkg)` | 清岛参数 + `onAuthFailed` |
| `FocusNotificationController.java:593` | `inflateFinishCallback`：`authResult` 或 `inflateResult` 为 FALSE | 清岛参数 + `removeByKey` |
| `FocusNotificationController.java:1054` | `onNotificationPosted`：该 key 已不是 focus 通知 | 清岛参数 + 移除岛视图 |
| `FocusNotificationController.java:1078` | `onNotificationPosted`：`miui.focus.isPromoted==true` 且非 CTS | 清岛参数 + 走 Promoted 逻辑 |
| `FocusNotifPreHandler.java:1766` | `onNotificationPosted` 入口：`resetParam(bundle, EXTRA_FOCUS_ENABLE_ALERT)` | **只清单个 alert 键**（每次 post 必执行） |

`FocusNotifPreHandler.java:1766` 是**唯一每帧都跑的一次性重置**【实证】：

```java
1766:         this.mFocusNotifUtils.resetParam(bundle, Const.Param.EXTRA_FOCUS_ENABLE_ALERT);
```

只删 `miui.focus.enableAlert` 一个键，不动我们的 param，无害。

⇒ **实用性结论：`canShowFocus` 返回 false 是地铁方案的第一杀手（param 被全清）。这就是必须 hook `canShowFocus` 强制 true 的原因。** `canShowFocus` 本体是跨进程 `ContentResolver.call`（`FocusNotifUtils.java:230-245`）【实证】：

```java
230:     public final boolean canShowFocus(Context context, String str, StatusBarNotification sbn) {
231:         l.f(context, "context");
232:         l.f(sbn, "sbn");
233:         if (NotificationUtil.PKG_CALLKIT.equals(sbn.getPackageName()) && !NotificationUtil.PKG_CALLKIT.equals(str)) {
234:             return canShowFocusCallKit(context, str, sbn.getUserId());
235:         }
236:         Bundle bundle = new Bundle();
237:         bundle.putString("package", str);
238:         Bundle bundleCall = call(getContextForUser(context, sbn.getUserId()), "canShowFocus", bundle);
239:         boolean z2 = false;
240:         if (bundleCall != null && bundleCall.getBoolean("canShowFocus", false)) {
241:             z2 = true;
```

---

## 6. TemplateBaseProgress 到底能显示什么

### 6.1 三个字段语义【实证】

`template\TemplateBaseProgress.java:30-36`：

```java
30:     public TemplateBaseProgress(JSONObject param) {
31:         super(param);
32:         l.f(param, "param");
33:         this.progress = param.optInt("progress", -1);
34:         this.progressCount = param.optInt(Const.Param.PROGRESS_COUNT, 1);
35:         this.showSmallIcon = param.optBoolean(Const.Param.SHOW_SMALL_ICON, true);
36:     }
```

**`progress`（`"progress"`，默认 -1）—— 负值 = 隐藏进度条 + 恢复标准高度**【实证】
`FocusTemplate.java:837-845`：

```java
837:         if (i2 < 0) {
838:             int dimensionPixelSize = ctx.getResources().getDimensionPixelSize(z5 ? R.dimen.dynamic_island_height : z3 ? R.dimen.focus_notify_deco_port_height : z4 ? R.dimen.focus_notify_deco_port_width : z2 ? R.dimen.focus_notify_normal_height_tiny : R.dimen.focus_notify_normal_height);
839:             View viewFindViewById = v2.findViewById(R.id.focus_container);
840:             if (viewFindViewById == null || (layoutParams = viewFindViewById.getLayoutParams()) == null || (i5 = layoutParams.height) == -1 || i5 == dimensionPixelSize) {
841:                 return;
842:             }
843:             layoutParams.height = dimensionPixelSize;
844:             return;
845:         }
```

`progress >= 0` 时才走 846 行往下的 `progressbar_container.setVisibility(0)`。**取值域 0-100**（`FocusTemplate.java:888 progressBar.setMax(100)`）。

**`progressCount`（`"progressCount"`，默认 1）—— 分段数，不是总数**【实证】
`FocusTemplate.java:895-918`：

```java
895:         ProgressBar progressBar2 = (ProgressBar) v2.findViewById(R.id.focus_progress_info2);
896:         ImageView imageView2 = (ImageView) v2.findViewById(R.id.progress_point2);
897:         if (i2 == 100 && i3 == 1 && imageView != null) {
898:             imageView.setImageResource(i7);
899:         }
900:         if (i3 > 1) {
901:             if (progressBar2 != null) {
902:                 progressBar2.setVisibility(0);
903:             }
904:             ...
907:             if (progressBar != null) {
908:                 progressBar.setMax(50);
909:             }
910:             if (progressBar != null) {
911:                 progressBar.setProgress(i2);
912:             }
913:             if (progressBar2 != null) {
914:                 progressBar2.setMax(50);
915:             }
916:             if (progressBar2 != null) {
917:                 progressBar2.setProgress(i2 - 50);
918:             }
```

⇒ `progressCount == 1`（默认）：单条进度条，0-100。
⇒ `progressCount > 1`：拆成**两条**进度条，物理上 50/50 平分（`setMax(50)`，第二条 = `progress-50`），并点亮 `progress_point2`。**写 2、3、4 都一样，只判 `> 1`。**
⇒ `progress == 100 && progressCount == 1` 时 `progress_point1` 换成 `R.drawable.point_select`（完成态）。

**`showSmallIcon`（`"showSmallIcon"`，默认 true）—— 控制 `focus_small_icon` 那个 ImageView**【实证】
`TemplateBaseProgress.java:78-90`：

```java
78:         if (!this.showSmallIcon) {
79:             View viewFindViewById = view.findViewById(R.id.focus_small_icon);
80:             if (viewFindViewById == null) {
81:                 return;
82:             }
83:             viewFindViewById.setVisibility(8);
84:             return;
85:         }
86:         ImageView imageView = (ImageView) view.findViewById(R.id.focus_small_icon);
87:         if (imageView != null) {
88:             imageView.setVisibility(0);
89:             showAppIcon(context, imageView, statusBarNotification);
90:         }
```

`false` 时置 GONE 并**直接 return**（跳过后续）。`true` 时显示 App 图标。注意 84 行的 `return` 意味着 `showSmallIcon=false` 会**跳过该函数剩余部分**——但该函数到 91 行就结束了，所以无副作用。

### 6.2 `focus_notification_template_base_progress` 布局里的全部 View ID【实证】

`aapt2 dump resources` → `layout/focus_notification_template_base_progress = 0x7f0d00e9 = res/Rxz.xml`；`aapt2 dump xmltree` 解出：

| View 类型 | ID 资源 | 含义 |
|---|---|---|
| FrameLayout | `0x7f0a01fb` = `id/focus_container` | 根容器（高度被 progress 逻辑改写） |
| ImageView | `0x7f0a021f` = `id/focus_notify_bg_image` | 背景图 |
| RelativeLayout | `0x7f0a021c` = `id/focus_main_column` | 主列 |
| LinearLayout | `0x7f0a0233` = `id/focus_title_container` | 标题容器 |
| TextView | `0x7f0a0232` = `id/focus_title` | **title** |
| TextView | `0x7f0a020b` = `id/focus_content` | **content** |
| TextView | `0x7f0a020d` = `id/focus_desc` | **desc（desc1丨desc2 合并）**，初始 `visibility=2`(GONE) |
| LinearLayout | `0x7f0a0220` = `id/focus_pics_container` | 图容器 |
| ImageView | `0x7f0a021b` = `id/focus_large_icon` | 大图标（tini/SOS 尺寸特判针对它） |
| ImageView | `0x7f0a0227` = `id/focus_small_icon` | 小图标（`showSmallIcon` 控制） |
| LinearLayout | `0x7f0a042a` = `id/progressbar_container` | 进度条容器，初始 `visibility=2`(GONE) |
| ProgressBar | `0x7f0a0223` = `id/focus_progress_info1` | 第一段进度条 |
| ImageView | `0x7f0a0421` = `id/progress_point1` | 第一个端点 |
| ProgressBar | `0x7f0a0224` = `id/focus_progress_info2` | 第二段进度条，初始 GONE |
| ImageView | `0x7f0a0424` = `id/progress_point2` | 第二个端点，初始 GONE |

**注意：这个布局里没有 `focus_subtitle`。** `focus_subtitle`(`0x7f0a022e`) 只出现在 `TemplateRevertProgress` 的 `res/XCH.xml`（`layout/focus_notification_template_revert_progress = 0x7f0d00f4`）里。

⇒ **`carHailing` 路线用不了 subtitle，也没法画 N 个站点圆点。**

### 6.3 文本槽位来源【实证】

`FocusTemplate.java:108-115, 126-140`：

```java
108:         String strOptString = param.optString(Const.Param.DESC_1);
110:         this.desc1 = strOptString;
111:         String strOptString2 = param.optString(Const.Param.DESC_2);
113:         this.desc2 = strOptString2;
114:         String strG = (l.b(strOptString, "") || l.b(strOptString2, "")) ? a.g(strOptString, strOptString2) : a.h(strOptString, "丨", strOptString2);
115:         this.desc = strG;
...
126:         String strOptString3 = param.optString(Const.Param.CONTENT);
128:         boolean z2 = strOptString3.length() == 0;
129:         this.isNotHaveContent = z2;
130:         if (!z2) {
131:             strG = param.optString(Const.Param.CONTENT);
132:             l.c(strG);
133:         } else {
134:             if (TextUtils.isEmpty(strG)) {
135:                 throw new FocusParamsException("Both content and desc are null");
136:             }
137:             this.contentColor = numSafeParseColor$default;
138:             this.contentColorDark = numSafeParseColor$default2;
139:         }
140:         this.content = strG;
```

`desc1` / `desc2` 非空时用 `"丨"` 硬拼成 `desc`（`a.h(desc1, "丨", desc2)`）。`content` 为空时**用 `desc` 兜底当 content**，且要求 desc 也不能为空，否则抛 `FocusParamsException("Both content and desc are null")`。

`focus_desc` 在标准（非 tiny/deco）形态下会被显示并赋值为 `this.desc`（`FocusTemplate.java:863-869`）【实证】：

```java
863:                 TextView textView2 = (TextView) v2.findViewById(R.id.focus_desc);
864:                 if (textView2 != null) {
865:                     textView2.setVisibility(0);
866:                 }
867:                 if (textView2 != null) {
868:                     textView2.setText(this.desc);
869:                 }
```

### 6.4 结论：地铁「还有 3 站 + 换乘 2 号线」能不能只靠 `carHailing` 表达？

**能表达信息，但表达不出"站点序列"。**

| 需求 | `carHailing`（v1, TemplateBaseProgress）能做到吗 | 用什么槽位 |
|---|---|---|
| 线路名"2号线" | 能 | `title`（必填，`:149` 校验） |
| "还有 3 站 · 约 7 分钟" | 能 | `content` |
| "换乘 2 号线" | 能 | `desc1`（+ `desc2` 用 `丨` 拼） |
| 进度条"已走 60%" | 能 | `progress: 60` |
| 进度条分两段（如"进站/换乘"两阶段） | 勉强能，但**只支持 2 段**且物理 50/50 平分，不是按站数 | `progressCount: 2` |
| **"●●●○○○" 式 N 个站点圆点** | **不能** | 布局里没有多段点容器；`i3 > 1` 只多一条 bar + 一个 point |
| 站点副标题 | 不能 | 布局无 `focus_subtitle` |
| 3 段以上进度 | 不能 | `setMax(50)` 硬编码两段 |
| 逐站更新同一座岛 | 能 | updatable=false 时 `flags |= 16`，sos/其它需显式 `updatable:true`；`carHailing` 自动 true |

**⇒ 如果只要"地铁进行中 + 一个百分比进度条 + 三段文字"，`carHailing` + v1 完全够用。**
**⇒ 如果要"6 个站点圆点 + 当前站高亮"，必须走 v3 + `moduleMultiProgress`。**

### 6.5 v3 通道的 JSON 骨架（`moduleProgress` / `moduleMultiProgress`）

v3 的模块选择逻辑在 `templateV3\TemplateFactoryV3.java:466-493`【实证】（`chooseModule(template, "area_d", true)` 分支，按优先级判断）：

```java
466:             case -1409553102:
467:                 if (str.equals(AREA_D)) {
468:                     if (template.getTextButton() != null) {
469:                         return Const.Module.MODULE_BUTTON_4;
470:                     }
471:                     if (template.getHighlightInfoV3() != null) {
472:                         return Const.Module.MODULE_BUTTON_5;
473:                     }
474:                     if (template.getMultiProgressInfo() != null) {
475:                         return Const.Module.MODULE_MULTI_PROGRESS;
476:                     }
477:                     if (template.getCompetitionIconTextInfo() != null) {
...
484:                     ProgressInfo progressInfo = template.getProgressInfo();
485:                     HintInfo hintInfo = template.getHintInfo();
486:                     if (progressInfo != null) {
487:                         progressInfo.getProgress();
488:                         if (progressInfo.getProgress() >= 0 && progressInfo.getColorProgress() != null && !TextUtils.isEmpty(progressInfo.getColorProgress())) {
489:                             return Const.Module.MODULE_PROGRESS;
490:                         }
491:                         NotificationUtil.debugLog(Const.TAG, "progressInfo param error");
492:                         return "";
493:                     }
```

**字段约束【实证】**：

- `ProgressInfo`（`model\ProgressInfo.java:9-20`）字段：`colorProgress` / `colorProgressDark` / `colorProgressEnd` / `colorProgressEndDark` / `picEnd` / `picEndUnselected` / `picForward` / `picMiddle` / `picMiddleUnselected` / `progress` / `isCCW` / `isAutoProgress`。
  **`progressInfo` 要在 area_d 生效，必须同时满足 `progress >= 0` 且 `colorProgress` 非空**（`:488`）；否则返回 `""`（= 该 area 不渲染模块）。
- `MultiProgressInfo`（`model\MultiProgressInfo.java:8-11`，继承 `TextAndColorInfo`）字段：`progress` / `color` / `points` + 父类的 `title`/`subTitle`/`content`/`subContent`/`extraTitle`/`specialTitle`/各 color。
  `ModuleMultiProgressViewHolder.java:63-88`【实证】约束：`progress >= 0 && points >= 0`（否则 log error return）；`progress > 100` 截到 100；**`points > 4` 截到 4**（`Log.w "multiProgressInfo points > 4, limited to 4"`）。
  ⇒ **最多 4 个点。**

**v3 骨架（`param_v2` 通道，地铁 4 站以内）**：

```json
{
  "param_v2": {
    "protocol": 1,
    "business": "metro_line",
    "scene": "carHailing",
    "updatable": true,
    "enableFloat": true,
    "islandFirstFloat": false,
    "reopen": "reopen",
    "timeout": 30,
    "ticker": "2号线 还有3站",
    "tickerPic": "miui.focus.pic_ticker_pic",
    "tickerPicDark": "miui.focus.pic_ticker_pic",
    "aodTitle": "2号线 · 还有3站",
    "aodPic": "miui.focus.pic_aod_pic",
    "baseInfo": {
      "title": "2号线 · 往人民广场",
      "colorTitle": "#FFFFFF",
      "content": "还有 3 站 · 约 7 分钟",
      "colorContent": "#7FFFFFFF",
      "subContent": "换乘 2 号线",
      "colorSubContent": "#FFFFFF",
      "type": 2
    },
    "bgInfo": { "colorBg": "#1A1A1A" },
    "multiProgressInfo": {
      "progress": 45,
      "points": 4,
      "color": "#FF3B7BFF",
      "title": "会展中心",
      "subTitle": "即将到站",
      "content": "下一站 世纪大道",
      "colorTitle": "#FFFFFF",
      "colorContent": "#B3FFFFFF"
    },
    "param_island": {
      "appContentDescription": "2号线 还有3站",
      "islandProperty": 0,
      "bigIslandArea": {
        "imageTextInfoLeft": {
          "type": 1,
          "picInfo": { "type": 3, "pic": "metro_icon" }
        },
        "textInfo": { "title": "还有 3 站", "content": "约 7 分钟" }
      },
      "smallIslandArea": {
        "picInfo": { "type": 3, "pic": "metro_icon" }
      }
    }
  }
}
```

> - key 命名依据：`T.d`(Gson) 直接按字段名反序列化 `model\Template`/`BaseInfo`/`TextAndColorInfo`/`MultiProgressInfo`，这些类**无 `@SerializedName`**（grep 结果为空），所以 JSON key 必须与字段名逐字一致。
> - `param_island` 结构参照官方实载荷 `miui\systemui\flashlight\NotificationManager.java:54-57`（`islandProperty` / `bigIslandArea` / `smallIslandArea`）【实证】，具体子键细节属【推断】，需真机迭代。
> - 若走 v1（`miui.focus.param` 顶层直接放这些键，去掉 `param_v2` 外壳），则 `multiProgressInfo` / `progressInfo` **完全无效**（v1 的 `TemplateBaseProgress` 只读 `progress` / `progressCount` / `showSmallIcon`）。
> - 官方真实 v2 载荷的 `scene` 值是 **`"template_v2"`**（`flashlight\NotificationManager.java:54`）——这个值**不在 15 个 v1 合法 key 里**，是铁证：v3 通道确实不看 scene。

---

## 7. scene vs Const.Template 的关系

### 7.1 语法层面：两者是**同一个 namespace 的两类 key**，在同一张 Map 里

`templateMaps` 是 `Map<String, Class<? extends FocusTemplate>>`，**scene 值和 template 值混插在同一个 map 里，地位完全平等**（`FocusTemplateKt.java:39-53`，见 §3.1）。运行时无法区分"这是用户填的场景"还是"这是通用骨架名"。

⇒ **`Const.Template.*` 不是"更底层的一层"，而是"给你 5 个业务无关的兜底 scene 名"。**

### 7.2 语义层面：scene 是业务路由键，Const.Template 是布局骨架别名

5 个 `Const.Template` 值与 5 个模板类一一对应：

| `Const.Template.*` | 值 | 模板类 | 布局 |
|---|---|---|---|
| `TEMPLATE_BASE` | `templateBaseScene` | `TemplateBase` | `focus_notification_template_base` |
| `TEMPLATE_BASE_PROGRESS` | `templateBaseProgressScene` | `TemplateBaseProgress` | `focus_notification_template_base_progress` |
| `TEMPLATE_BASE_REVERT` | `templateRevertScene` | `TemplateRevert` | `focus_notification_template_revert` |
| `TEMPLATE_BASE_REVERT_PROGRESS` | `templateRevertProgressScene` | `TemplateRevertProgress` | `focus_notification_template_revert_progress` |
| `TEMPLATE_BASE_REVERT_OVERSIZE` | `templateRevertOversizeScene` | `TemplateRevertOversize` | `focus_notification_template_revert_oversize` |

### 7.3 有没有 `validate()` / `checkParams()`？—— 没有【实证】

```
grep 'void validate|checkParams' 在 focus\ 目录 → 零命中
FocusParamChecker.java 全文：
  1: package miui.systemui.notification.focus;
  3: /* loaded from: classes2.dex */
  4: public class FocusParamChecker {
  5: }
```

`FocusParamChecker` 是**空类**。没有任何集中式参数校验器。

**唯一的构造期校验**（都是抛 `FocusParamsException`，不是"返回 null"）：

| 位置 | 校验 |
|---|---|
| `FocusTemplate.java:134-136` | `content` 与 `desc` 双空 ⇒ `throw new FocusParamsException("Both content and desc are null")` |
| `FocusTemplate.java:149-151` | `title` 空且非 `TemplateRevert` 子类 ⇒ `throw new FocusParamsException("title is empty")` |
| `FocusTemplate.java:95-97` | `param.get("protocol")` 强转 `Integer`，缺失/类型错 ⇒ `JSONException` / NPE |
| `FocusTemplate.java:98-100` | `param.get("scene")` 强转 `String`，缺失 ⇒ `JSONException` |

### 7.4 `@SceneName` 注解 vs `initTemplateMap` map —— 注解是**死代码**【实证】

5 个 `@SceneName` 声明：

```java
TemplateBase.java:22
@SceneName(sceneNames = {Const.Scene.SMART_HOME_ALERT, Const.Scene.SOS, Const.Scene.MISSED_CALLS, Const.Template.TEMPLATE_BASE})

TemplateBaseProgress.java:22
@SceneName(sceneNames = {Const.Scene.CAR_HAILING, "events", Const.Template.TEMPLATE_BASE_PROGRESS})

TemplateRevert.java:26
@SceneName(sceneNames = {Const.Scene.VERIFY_CODE, Const.Scene.RECORDER, "alarm", Const.Scene.TIMER, Const.Template.TEMPLATE_BASE_REVERT})

TemplateRevertProgress.java:20
@SceneName(sceneNames = {Const.Scene.FOOD_DELIVERY, Const.Template.TEMPLATE_BASE_REVERT_PROGRESS})

TemplateRevertOversize.java:18
@SceneName(sceneNames = {Const.Scene.ANNIVERSARY, Const.Template.TEMPLATE_BASE_REVERT_OVERSIZE})
```

注解定义（`template\SceneName.java:6-10`）：

```java
6: @Retention(RetentionPolicy.RUNTIME)
7: /* loaded from: classes2.dex */
8: public @interface SceneName {
9:     String[] sceneNames();
10: }
```

**全包 grep `getAnnotation|sceneNames` 结果**：`SceneName` 只出现在注解定义 + 5 个类的注解行上，**没有任何一处对 `SceneName.class` 做 `getAnnotation` 反射读取**。

⇒ **`@SceneName` 完全是装饰性声明，运行时零作用。真正生效的是 `initTemplateMap()` 里的 `map.put`。**

**注解与 map 的一致性对照**：

| 模板类 | `@SceneName` 声明 | `initTemplateMap` 实际 | 一致？ |
|---|---|---|---|
| `TemplateBase` | smartHomeAlert, sos, missedCalls, templateBaseScene | 同 4 个 | ✅ |
| `TemplateBaseProgress` | carHailing, events, templateBaseProgressScene | 同 3 个 | ✅ |
| `TemplateRevert` | verifyCode, recorder, alarm, timer, templateRevertScene | 同 5 个 | ✅ |
| `TemplateRevertProgress` | foodDelivery, templateRevertProgressScene | 同 2 个 | ✅ |
| `TemplateRevertOversize` | **anniversary**, templateRevertOversizeScene | **只有 templateRevertOversizeScene** | ❌ **anniversary 丢失** |

⇒ **唯一的不一致就是 `anniversary`**。推测是 `initTemplateMap` 里的 `map.put(Const.Scene.ANNIVERSARY, ...)` 被漏写或后续删掉（无提交历史可查，【未取得】）。

---

## 8. 实证 / 推断 / 未取得 一览表

| # | 结论 | 状态 | 证据 |
|---|---|---|---|
| 1 | `Const.Scene` 有 11 个值，无地铁相关 | 【实证】 | `Const.java:262-274` |
| 2 | `Const.Template` 有 5 个值 | 【实证】 | `Const.java:276-282` |
| 3 | v1 通道 scene 是 `templateMaps` 的查表键 | 【实证】 | `FocusTemplateKt.java:22-25` |
| 4 | 查不到 ⇒ `covert` 返回 null（无异常） | 【实证】 | `FocusTemplateKt.java:26-28` |
| 5 | v1 合法 key 恰为 15 个 | 【实证】 | `FocusTemplateKt.java:39-53` |
| 6 | `"metro"` 走 v1 ⇒ null ⇒ 不上岛 | 【实证】（代码链完整） | `FocusTemplateKt:26` → `PreHandler:605` → `Controller:582` |
| 7 | `anniversary` 不在 map ⇒ 也返回 null | 【实证】 | `Const.java:264` vs `FocusTemplateKt.java:39-53` |
| 8 | v3 通道（`param_v2`/`param_voip_v2`）零 scene 引用 | 【实证】 | `templateV3\`+`moduleV3\` 全目录 grep 零命中；`TemplateFactoryV3.java:1125-1139` |
| 9 | `model.Template` 无 scene 字段、无 `@SerializedName` | 【实证】 | `model\Template.java:9-44`；model 目录 grep `SerializedName` 零命中 |
| 10 | 官方 v2 载荷 scene 写的是 `"template_v2"`（白名单外值） | 【实证】 | `flashlight\NotificationManager.java:54` |
| 11 | 官方另有 `"face_recognition"` 也不在 11 个 Const.Scene 里 | 【实证】 | `FocusNotifPreHandler.java:298` |
| 12 | `updatable` 三选一触发（显式 / foodDelivery / carHailing） | 【实证】 | `FocusTemplate.java:141` |
| 13 | `hasPermission()` 恒 true | 【实证】 | `FocusTemplate.java:471-473` |
| 14 | `updatable` 唯一直接效果：改 `FLAG_ONLY_ALERT_ONCE(16)` + 写 `EXTRA_FOCUS_REOPEN` / `EXTRA_FOCUS_ENABLE_ALERT` | 【实证】 | `FocusTemplate.java:1059-1066` |
| 15 | 无权限时 `resetAllParam` 在 scene 判断之前无条件执行 | 【实证】 | `FocusNotifPreHandler.java:1588` |
| 16 | 分支 ②③ 都 `return true` ⇒ `fillParamsFocusNotification` 被跳过 ⇒ `covert` 不被调用 | 【实证】 | `FocusNotifPreHandler.java:370-374` |
| 17 | `onInflateSuccess` 未调用 ⇒ `inflateResult` 无记录 ⇒ 岛不显示 | 【实证】 | `onInflateSuccess$1.java:45`；`Controller:582-584` |
| 18 | SOS 尺寸特判只影响 tiny 形态大图 | 【实证】 | `FocusTemplate.java:745-751` |
| 19 | 截断规则不含 scene | 【实证】 | `TemplateBaseProgress:44-57`；`TemplateRevertProgress:61-114` |
| 20 | `carHailing` 独有 AOD 分支（用 title 当 ticker） | 【实证】 | `TemplateBaseProgress.java:269-272` |
| 21 | 资源层无 scene 白名单（91 个 array 里没有） | 【实证】 | `aapt2 dump resources` 全量 |
| 22 | `FocusParamChecker` 是空类，无集中校验 | 【实证】 | `FocusParamChecker.java:4-5` |
| 23 | `@SceneName` 注解是死代码，无人反射读取 | 【实证】 | 全包 grep `getAnnotation` |
| 24 | `TemplateBaseProgress` 布局 15 个 ID，无 `focus_subtitle` | 【实证】 | `aapt2 dump xmltree res/Rxz.xml` |
| 25 | `progress < 0` ⇒ 隐藏进度条+恢复标准高度 | 【实证】 | `FocusTemplate.java:837-845` |
| 26 | `progressCount > 1` ⇒ 两段 50/50 平分 | 【实证】 | `FocusTemplate.java:900-918` |
| 27 | `points > 4` 被截到 4 | 【实证】 | `ModuleMultiProgressViewHolder.java:73-76` |
| 28 | `progressInfo` 在 area_d 需 `progress>=0 && colorProgress` 非空 | 【实证】 | `TemplateFactoryV3.java:484-493` |
| 29 | try 块（PreHandler:584）包住了 590-616 行 | 【推断】 | jadx 输出为空 try，从 catch 内容反推 |
| 30 | `constructor.newInstance` 抛的构造器异常 ⇒ `onInflateFailed` ⇒ 同样不上岛 | 【推断】 | `covert:29` 无 try；`PreHandler:584-589` 有 catch |
| 31 | v3 骨架里 `param_island` 子键的精确命名 | 【推断】 | 参照 `flashlight\NotificationManager.java:54-57`，未真机验证 |
| 32 | 地铁实际用 `carHailing`+v1 能在真机出岛 | 【未取得】 | 需真机/模拟器跑一次 |
| 33 | `anniversary` 遗漏的原因（历史提交） | 【未取得】 | 无 git 记录 |

---

## 9. 给地铁方案的可执行建议（排序）

| 排名 | scene 值 | 通道 | 理由 | 风险 |
|---|---|---|---|---|
| **1** | **`carHailing`** | v1 或 v3 均可 | ① `FocusTemplateKt:44` 映射 `TemplateBaseProgress`（有 progress/progressCount/showSmallIcon）② `FocusTemplate:141` 自动 `updatable=true` ③ `PreHandler:1589` 无权限保活白名单 ④ 语义最贴合"出行中、有进度、会变化" ⑤ `TemplateBaseProgress:269` 还有专属 AOD 分支 | 无 |
| 2 | `templateBaseProgressScene` | v1 | 同一模板类（`FocusTemplateKt:43`），布局完全一样 | **不自动 updatable**（`:141` 只认 foodDelivery/carHailing），也不进无权限保活白名单（`:1589`）。必须显式 `"updatable": true` |
| 3 | `template_v2` | v3 | 官方 flashlight 实际在用（`flashlight\NotificationManager.java:54`），已知可用 | 只在 v3 通道有意义 |
| 4 | `events` | v1 | 也映射 `TemplateBaseProgress`（`FocusTemplateKt:45`） | 同上两条特判都没有 |
| 5 | `foodDelivery` | v1 | 也自动 updatable（`:141`）+ 保活（`:1589`） | 映射的是 `TemplateRevertProgress`（`:52`），**布局不同**：有 `focus_subtitle`、有 revert 计时器语义；且 `TemplateRevert` 系不校验 title 非空（`:149`），行为差异大 |
| 6 | `"metro"` / `"subway"` 自造 | — | 无 | **v1 下 100% 返回 null，绝不上岛**；v3 下完全无害（会被忽略） |
| 7 | 空字符串 `""` | — | — | v1 下 `map.get("")` = null ⇒ 不上岛；`FocusTemplate:98 param.get("scene")` 也会抛异常。**最差** |

**最终建议**：
- 走 v1 → `"scene": "carHailing"`，配 `progress` / `progressCount` / `progressCount` / `title` / `content` / `desc1` / `desc2`。
- 走 v3 → `"param_v2"` 外壳 + `"scene": "carHailing"`（兼容性写法，实际不生效），靠 `multiProgressInfo`（`points ≤ 4`）画站点。
- **必须配套 hook `FocusNotifUtils.canShowFocus` 强制返回 true**（`FocusNotifUtils.java:230-245`），否则 `PreHandler:1588 resetAllParam` 会把整份 param 清空。
