# 「地铁岛」(com.subwayisland) 0.10.1 地铁上岛机制逆向分析报告

- 分析对象：`D:\subwayisland-0.10.1.apk.1`（package `com.subwayisland`，versionName `0.10.1`，versionCode `54`，minSdk 29 / targetSdk 35 / compileSdk 35）
- 源码基线：`D:\自动上岛\_work\subwayisland_src`（jadx `--no-res`，sources only，类名被 jadx 重命名，`p016g1` = 原 `g1`，`p025j1` = 原 `j1` …）
- 分析方式：静态只读（grep / 逐文件阅读 / `aapt2 dump xmltree` / `aapt2 dump resources` / `7z l`）
- 标注约定：
  - **【实证】** = 代码里直接看到的字面量、方法名、调用链；行号来自 `read` 工具的行号或 `Select-String` 的 `LineNumber`。
  - **【推断】** = 基于实证的语义推断（例如某分支在真机上的实际触发概率），报告内会显式标出。
- 反编译中存在 GBK 被按 UTF-8 解码的乱码（例：`鍦伴搧`=地铁、`鍏氦`=公交、`鍙风嚎`=号线、`鎹箻`=换乘、`涔樺潗`=乘坐、`鍙峰彛`=号口、`浜烘皯骞垮満`=人民广场）。引用原文时保留乱码，并在括号里给出还原。

---

## 0. 结论速览（先回答「我们自己卡在哪」）

1. **它完全不碰高德内部的行程模型**。对我们怀疑的 `Trip.station_left` / `RouteBusResultData#getFocusBusPath` / `BusPathSection#getNearRealTimeBusTrip` / `amtrip.*`，全库 grep **零命中**（第 2 章有命令与命中行）。它拿数据的 5 条通道是：**通知文本正则 → RemoteViews 文本 → 通用导航 getter 反射 → 视图树文本采集 → 路线簿（站点表）学习**。→ 这解释了我们的 (a)：我们押在 `Trip.station_left` 上，而参考实现压根不用它，因为它只是实时公交车辆数据，乘客行程进度不在这里。
2. **它不靠地图发通知来持续更新**。它自己在**地图进程里发一条常驻通知** `subway_island_live`（id `20011`），并用 `IslandKeepAlive` 每 **4000ms** 巡检、**9000ms** 未刷新就 `notifyAsPackage` 重发（第 3、7 章）。→ 这解释了我们的 (b)：被动等通知必然断流，正确做法是「自建通知 + 自己按节奏刷」。
3. **上岛 = 双路注入**：同一份 payload 既写进**地图自己的通知 extras**（`subwayisland.origin="map"`），也写进**自己发的常驻通知 extras**（`origin="live"`）；SystemUI 侧再补一路改 SBN（`origin="systemui"`）（第 4 章）。
4. **协议有两套，且互不兼容**：`protocol=3` 用 `{"param_v2":{...}}` 外壳；`protocol=1` 用 `{"protocol":1,"scene":"template_v2",...}` 直出、**无 param_v2 外壳**（第 5 章，逐键原文）。
5. **准入不是「无条件 return true」**，而是「包名白名单 + 成功注入后 3 秒 arm 窗口 + `setResult(TRUE)/(0)`」（第 6 章）。
6. **ScreenHarvest 不是 OCR/截图**，是 hook `TextView#setText` / `View#setContentDescription` / `Activity#onResume` + 遍历 `decorView` 取文本（第 8 章）。

---

## 1. 它 hook 了谁（全量清单，按宿主进程分类）

### 1.0 入口与分发

`assets/xposed_init` = `com.subwayisland.XposedInit`；`handleLoadPackage` 按包名分发，**只认 4 个包**：

`sources\com\subwayisland\XposedInit.java:103-131`
```java
String str4 = loadPackageParam.packageName;
if (str4 != null) {
    switch (str4.hashCode()) {
        case -103524794:  if (!str4.equals("com.tencent.map")) { return; } break;
        case 744792033:   if (!str4.equals("com.baidu.BaiduMap")) { return; } break;
        case 1254578009:  if (!str4.equals("com.autonavi.minimap")) { return; } break;
        case 1698344559:  if (str4.equals("com.android.systemui")) { installSystemUi(loadPackageParam); return; } return;
        default: return;
    }
    installMap(loadPackageParam);
}
```

- `installMap` → `MapNotifyHook.INSTANCE.install(lpparam)`（`XposedInit.java:31`）
- `installSystemUi` → 先判 Xiaomi（`C0132f.f2622d`，非小米直接 `skip|not_xiaomi`，`XposedInit.java:52-56`），再 `SystemUiHook.INSTANCE.install(classLoader)`（`XposedInit.java:63`）

模块作用域（`array/xposed_scope`，见第 9 章）与上面 switch 完全一致：`com.android.systemui, com.baidu.BaiduMap, com.autonavi.minimap, com.tencent.map`。

### 1.1 宿主 = 地图进程（com.autonavi.minimap / com.baidu.BaiduMap / com.tencent.map）

入口：`MapNotifyHook.install()`，`sources\com\subwayisland\map\MapNotifyHook.java:731-770`
```java
hookNotify(str);            // NotificationManager#notify / notifyAsPackage
hookStartForeground(str);   // Service#startForeground
hookCancel(str);            // NotificationManager#cancel
NavRecon.INSTANCE.installIfEnabled(loadPackageParam);
if (C0128b.f2606g && str.equals("com.baidu.BaiduMap")) { BaiduBusHook.INSTANCE.install(loadPackageParam); }
NaviBridge.INSTANCE.install(loadPackageParam);
ScreenHarvest.INSTANCE.install(loadPackageParam);
mapBoot.ensureLater(str);   // Application#onCreate 兜底
mapBoot.ensureNow(str, (Context) obj);
```

| # | 目标类 | 方法 | 参数签名 | 时机 | 证据 |
|---|---|---|---|---|---|
| 1 | `android.app.NotificationManager` | `notify` | 全部重载（`hookAllMethods`），从 args 里捞 `Notification`、`int`、`String` | **before**（读完即返回，不改结果） | `MapNotifyHook.java:473-500` |
| 2 | `android.app.NotificationManager` | `notifyAsPackage` | 同上 | **before** | `MapNotifyHook.java:501-528` |
| 3 | `android.app.NotificationManager` | `cancel` | 全部重载 | **before**（命中导航 id 时发「已到达」终态） | `MapNotifyHook.java:447-459` |
| 4 | `android.app.Service` | `startForeground` | `(int, Notification)` | **before** | `MapNotifyHook.java:542-569` |
| 5 | `android.app.Application` | `onCreate` | `()` | **after**（兜底初始化 `x.a(ctx)`/`D.a(ctx)`） | `MapBoot.java:54`、`MapBoot.java:87` |
| 6 | 任意导航相关类（见下） | `getGuideList` 等 7 个 | 任意 | **after**（取返回值 `List` 里的站名） | `NaviBridge.java:339`、`NaviBridge.java:81-116` |
| 7 | 任意导航相关类（见下） | `getStationName`/`getNextRoadName`/`getDestination`/`getCurStepRetainDistance` 等 17 个 | 任意 | **after**（只收 `String` 返回值，长度 1..32） | `NaviBridge.java:375`、`NaviBridge.java:117-138` |
| 8 | `android.widget.TextView` | `setText` | `(CharSequence)` | **after**（文本进采集缓冲） | `ScreenHarvest.java:1859` |
| 9 | `android.view.View` | `setContentDescription` | `(CharSequence)` | **after** | `ScreenHarvest.java:1826` |
| 10 | `android.app.Activity` | `onResume` | `()` | **after**（记住当前 Activity 并触发一次快照） | `ScreenHarvest.java:1799` |
| 11 | `r1.a`（百度混淆名） | `onNavEnd` | 全部重载 | **after** → `publishState(true)` 终态 | `BaiduBusHook.java:185-195` |
| 12 | `r1.a` | `onBusNavMgs` | 全部重载 | **after** → 对每个非空 arg 调 `onGuide(arg)` | `BaiduBusHook.java:203-220` |
| 13 | `com.baidu.baidumaps.route.bus.reminder.strategy.BusNaviRemindStrategy2` | `doRemind` | `method.getParameterTypes().length >= 3` | **after** → `onRemind(args)` | `BaiduBusHook.java:245-257` |

NaviBridge 的目标类集合（`NaviBridge.java:42`，`KNOWN_CLASSES`）：
```java
"com.amap.api.navi.model.NaviInfo", "com.amap.api.navi.model.AMapNaviGuide",
"com.amap.api.navi.model.AMapNaviPath", "com.amap.api.navi.model.AMapNaviStep",
"com.baidu.navisdk.adapter.struct.BNaviInfo", "com.baidu.navisdk.adapter.struct.BNRouteGuideInfo",
"com.baidu.navisdk.adapter.struct.BNRouteDetail", "com.baidu.navisdk.comapi.routeguide.RouteGuideParams",
"com.tencent.map.navi.data.NaviInfo", "com.tencent.map.navi.data.RouteData"
```
命中不足时改用 DexScan 全量类名扫描（`NaviBridge.java:433-537`），筛选条件见 `NaviBridge.java:405-413`：类名（去包名后）含 `navi|guide|route|transit`、长度 ≤32、不含 `$`，且类内命中 ≥2 个 getter 名（`NaviBridge.java:505`），最多 48 个类（`MAX_HOOK_CLASSES`，`NaviBridge.java:43`）。

方法名清单（**这是「泛化 hook」的关键**）：

`NaviBridge.java:64-68`
```java
List<String> listY = m.Y("getGuideList", "getGuideInfoList", "getGuideInfos", "getRouteGuideList",
        "getNaviGuideList", "getSegments", "getSteps");                       // GUIDE_GETTERS
List<String> listY2 = m.Y("getCurrentRoadName", "getCurRoadName", "getCurrentRoad",
        "getCurrentSegmentName", "getCurSegName", "getNextRoadName", "getNextRoad",
        "getDestination", "getDestName", "getEndPoint", "getCurStepRetainDistance",
        "getPathRetainDistance", "getRemainDistance", "getPathRetainTime", "getRemainTime",
        "getStationName", "getRoadName");                                     // VALUE_GETTERS
NAME_GETTERS = m.Y("getName", "getStationName", "getRoadName", "getGuideName", "getTitle");
```

### 1.2 宿主 = com.android.systemui

入口：`SystemUiHook.install(classLoader)`，`sources\com\subwayisland\systemui\SystemUiHook.java:605-624`
```java
if (installedLoaders.add(classLoader)) {
    if (!hookPipeline(classLoader)) { hookGenericIsland(classLoader); }
    hookNotificationListener(classLoader);
    hookApplicationCreate();
    FocusPermissionBypass.INSTANCE.install(classLoader);
    hookPluginFactory(classLoader);
    ...
}
```

| # | 目标类 | 方法 | 时机 | 作用 | 证据 |
|---|---|---|---|---|---|
| 1 | `com.miui.systemui.notification.MiuiBaseNotifUtil`（+ `miui.systemui.…` / `com.android.systemui.statusbar.notification.…` / `MiuiNotifUtil` 共 4 个候选） | `generateInnerNotifBean` | **before** | 拿到 `StatusBarNotification` 交给 `NotificationEnricher.onSbn` | `SystemUiHook.java:41`、`SystemUiHook.java:457`、`SystemUiHook.java:188-215` |
| 2 | 同上类 | 所有**参数含 `StatusBarNotification`** 的方法（按签名扫） | **before** | 兜底拿到每条 SBN | `SystemUiHook.java:117-186`（`hookBySignature`） |
| 3 | `com.android.systemui.statusbar.notification.MiuiNotificationListener` | `onNotificationPosted` | **before** | 同上 | `SystemUiHook.java:308-336` |
| 4 | 任意 `NotificationListenerService` 子类（DexScan 扫出，≤30 扫、≤4 命中） | `onNotificationPosted` | **before** | 同上 | `SystemUiHook.java:518-571`、`SystemUiHook.java:339-395` |
| 5 | `android.app.Application` | `onCreate` | **after** | 启动期：读配置、注册 `NAV_STATE` 接收器、`D.a`、补装上面的 hook | `SystemUiHook.java:56-104` |
| 6 | `com.android.systemui.shared.plugins.PluginInstance$PluginFactory` | `createPluginContext` | **after** | 拿到插件 classLoader 后**重新 install 一遍**（HyperOS 插件化，类在插件 dex 里） | `SystemUiHook.java:483-506` |
| 7 | `miui.systemui.notification.NotificationSettingsManager` | `canShowFocus`、`canCustomFocus` | **before** | 准入放行 | `FocusPermissionBypass.java:166` |
| 8 | `miui.systemui.notification.focus.SignatureChecker` | `checkSignatures` | **before** | 签名校验放行 | `FocusPermissionBypass.java:167` |

`MiuiBaseNotifUtil` 找不到时的降级链（**实证**，`SystemUiHook.java:419-456`）：先 DexScan 找 simpleName == `MiuiBaseNotifUtil` 的类；再 `hookRealListener` + 置 `reconNeeded=true`，并在 UI 里写死提示「MiuiBaseNotifUtil 未找到|已启用 AOSP 回调兜底」。

### 1.3 宿主 = 自身 App（com.subwayisland）

| # | 组件 | 事件 | 作用 | 证据 |
|---|---|---|---|---|
| 1 | `MapNotifyListener extends NotificationListenerService` | `onListenerConnected` | 建通知渠道 `subway_island_live` | `core\MapNotifyListener.java:145-151` |
| 2 | 同上 | `onNotificationPosted` | **无 Xposed 也能跑**的兜底：解析地图通知 → `AbstractC0135i.c()` 发岛 | `core\MapNotifyListener.java:159-215` |
| 3 | 同上 | `onNotificationRemoved` | 清进度记忆 + 撤岛 | `core\MapNotifyListener.java:217-228` |
| 4 | `LiveIslandReceiver` | 广播 `com.subwayisland.action.NAV_STATE` | App 侧也能发/刷岛（`AbstractC0135i.c`） | `core\LiveIslandReceiver.java:25-38` |
| 5 | `StatusReceiver` | 广播 `com.subwayisland.STATUS` | 只做诊断落盘（`map_loaded/map_parse/navi_direct/screen_harvest/xlog`） | `core\StatusReceiver.java:28`、`:95`、`:109`、`:123`、`:137` |
| 6 | `MainActivity` | 手动自检 | `B.a()` 造 `subway_island_selftest` 通知调协议 | `p016g1\B.java:59`、`:95` |

### 1.4 它是否主动构造并发通知？——**是，而且这是主路径**

【实证】`sources\p016g1\AbstractC0135i.java:236-376`（地图进程里执行）：
```java
Notification.Builder visibility = contentTitle.setContentText(...)
        .setContentIntent(pendingIntent).setOngoing(true).setOnlyAlertOnce(true)
        .setShowWhen(false).setCategory("navigation").setVisibility(1);
Bundle bundle = new Bundle();
bundle.putBoolean("subwayisland.selftest", true);
bundle.putBoolean("subwayisland.live", true);
bundle.putString("subwayisland.srcPkg", str2);        // 真实来源包（高德/百度）
...
Notification notificationBuild = visibility.addExtras(bundle).build();
int iB = AbstractC0127a.b(notificationBuild, pVar, C0132f.a(null), "live", context);   // ← 注入岛参数
notificationManager.notify(20011, notificationBuild);                                  // ← 自己发通知
```
渠道在 `AbstractC0135i.java:104-110` 创建：id `subway_island_live`、名 `地铁岛行程`、importance 3、无声音无振动无角标。

---

## 2. 高德侧数据来源（它到底读什么）

### 2.1 负证据：不 hook 高德内部 trip 类（与我们的实现形成对照）

【实证】全库搜索命令与结果：

```powershell
Get-ChildItem -Recurse -File -Filter *.java 'D:\自动上岛\_work\subwayisland_src\sources' |
  Select-String -Pattern 'station_left|BusPathSection|getNearRealTimeBusTrip|amtrip|RouteBusResultData|FocusBusPath|getFocusBusPath|Trip\.|BusLineItem|minimap'
```
命中仅 4 行，且**全部只是包名字符串**，没有任何类/字段/方法使用：
```
com\subwayisland\XposedInit.java:117      if (!str4.equals("com.autonavi.minimap")) {
p016g1\C0128b.java:17                     public static final List f2601a = m.Y("com.baidu.BaiduMap", "com.autonavi.minimap", "com.tencent.map");
p016g1\C0128b.java:73                     return !str.equals("com.autonavi.minimap") ? str : "高德地图";
p019h1\AbstractC0142g.java:320            new p(zBooleanValue2 ? "com.baidu.BaiduMap" : "com.autonavi.minimap", ...)   // 预览/自检造数据
```
结论【实证】：**没有 `Trip`、没有 `station_left`、没有 `BusPathSection`、没有 `RouteBusResultData`、没有 `getNearRealTimeBusTrip`、没有任何 `com.amap.api.*trip*` 引用。** 它对高德的全部接触面只有：`com.amap.api.navi.model.*`（NaviInfo/AMapNaviGuide/AMapNaviPath/AMapNaviStep，`NaviBridge.java:42`）+ 通知文本 + 视图文本。

→ 直接回答原任务怀疑点 (a)：**参考实现认为 `Trip.station_left` 这类字段不是乘客行程进度，所以根本不取它。** 我们继续在 `RouteBusResultData#getFocusBusPath` / `BusPathSection#getNearRealTimeBusTrip` 上找「还有几站」，方向本身与参考实现相反。

### 2.2 五条取数通道（按优先级/降级顺序）

**通道 1：通知文本正则（主通道）** — `p016g1\o.java`
- 通知字段抽取：`o.e(pkg, notification, 8, "hook")` → `o.d(pkg, notification, source, remoteViewsText)`（`MapNotifyHook.java:186`、`MapNotifyHook.java:205`）
- 正则表（`o.java:33-103`，节选原文）：
```java
33  f2648b = new h("([0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线");
36  f2649c = new h("((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4})\\s*路");
39  f2650d = new h("换乘\\s*(?:地铁)?\\s*([0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线");
43  f      = new h("(?:(?:在|到|至)\\s*)?([^\\s，,。;；|｜、]{2,12}?)站\\s*换乘");
49  f2653h = new h("步行\\s*(?:约|大约)?\\s*([0-9]{1,4})\\s*米");
52  f2654i = new h("步行\\s*(?:约|大约)?\\s*([0-9]{1,2})\\s*分钟");
55  f2655j = new h("(?:下一站|下站|前方到站|即将到达|即将抵达|即将进站|即将到站)[：:，,\\s]*([^\\s，,。;；|｜、]{1,12})");
58  f2656k = new h("(?:当前站|本站|正在通过|即将通过|已经过)[：:，,\\s]*([^\\s，,。;；|｜、0-9]{1,12})");
61  f2657l = new h("([\\u4e00-\\u9fa5]{2,8})站");
64  f2658m = new h("(?:距离|距|离)\\s*([^\\s，,。;；|｜、0-9]{2,12}?)\\s*(?:还|尚)?有?\\s*[0-9]{1,2}\\s*站");
67  f2659n = new h("(?:还)?(?:有)?\\s*([0-9]{1,2})\\s*站\\s*[，,·|\\s]*([0-9]{1,3})\\s*分钟(?:后)?\\s*(?:在)?\\s*([\\u4e00-\\u9fa5A-Za-z0-9]{2,12}?)\\s*站?\\s*下车");
70  f2660o = new h("(?:开往|往|去往)[：:，,\\s]*([^\\s，,。;；|｜、]{1,12}?)(?:方向)?(?:[\\s，,。;；|｜]|$)");
73  f2661p = new h("(?:剩余|还剩|剩|还有|余)\\s*([0-9]{1,2})\\s*站");
76  f2662q = new h("(?:共|全程|一共|计)\\s*([0-9]{1,2})\\s*站");
79  f2663r = new h("([0-9]{1,2})\\s*/\\s*([0-9]{1,2})\\s*站");
82  f2664s = new h("(?:约|预计|还需|还需约)?\\s*([0-9]{1,3})\\s*分钟(?:后)?(?:到达|抵达)?");
88  f2666u = m.Y("已到达", "已抵达", "导航结束", "行程结束", "已结束", "已退出导航", "退出导航", "已停止导航");
103 f2671z = a.P("下一", "本站", "终点", "起始", "换乘", "地铁", "公交", "火车", "高铁", "候车", "站台", "上车", "下车", "进站", "出站", "各站", "每站");
```
- 站名合法性过滤：`o.c(String)`（`o.java:145-171`）：长度 2..10、不含数字、不含标点（`o.java:97` 字符表）、不含业务黑名单（`o.java:100`：剩余/还有/开往/下一站/预计/分钟/…/下车/地铁/公交）。

**通道 2：RemoteViews 文本** — `sources\com\subwayisland\map\RemoteViewsText.java`
```java
16   private static final int MAX_CHARS = 600;
67   RemoteViews[] remoteViewsArr = {notification.contentView, notification.bigContentView, notification.headsUpContentView};
```
`RemoteViews.apply(context, null)` 后递归收集 `TextView.getText()`，用 `｜` 拼接、截 600 字（`RemoteViewsText.java:61-102`）。在地图通知 extras 里没有结构化字段时作为「通道 1」的原料。

**通道 3：通用导航 getter 反射** — `NaviBridge`（第 1.1 节 #6/#7）
- `guideHook`：拿到 `List` 返回值后逐个调 `StationNameOf(obj)`（依次试 `getName/getStationName/getRoadName/getGuideName/getTitle`，`NaviBridge.java:540-564`，长度 2..14、无数字），得到「整条线路的站点序列」`guideStations`（`NaviBridge.java:92-105`）。
- `valueHook`：把 `getStationName/getNextRoadName/getDestination/...` 的字符串塞进 `values` map，`flush(false)` 合并成文本块并交给解析器（`NaviBridge.java:117-138`、`NaviBridge.java:192-210`）。
- 拼接规则（`NaviBridge.java:145-155`）：`destination/destname/endpoint` → 前缀补 `开往`；`nextroad` → 前缀 `下一站：`。

**通道 4：视图树文本采集** — `ScreenHarvest`（第 8 章），通知解析失败但「像导航」时 `arm(null)`。

**通道 5：路线簿（站点表）学习** — `p016g1\x.java`
- 以 `pkg|lineName|dest` 为 key（`x.java:231`）把 `stations` 落盘：`x.java:196-197`（`SharedPreferences("route_book")`，最多 80 条，12 小时 TTL：`x.java:113`）。
- 下次只拿到「下一站」时，用路线簿反推 index：`x.java:289-330`（在 `vVar2.f2707a` 里找 `nextStation` 对应的槽位），再由 index 反推 `total` 与进度（`x.java:343-377`、`x.java:67-90`）。

### 2.3 「当前是第几段 / 还有几站」怎么算

【实证】三个来源，按可信度递降：

1. **直接 index**（最优）：`NaviBridge.flush()` 用「下一站」在 `guideStations` 里定位：
   `NaviBridge.java:223-246`
   ```java
   if (z3) {                                     // guideStations.size() >= 2 && 180s 内
       String str4 = pVar.f2674c;                 // nextStation
       ... 遍历 list 找 i.a(next,str4) || f0(next,str4) || f0(str4,next) → i2
       pVarA = p.a(pVar, ..., Integer.valueOf(list.size()), ..., list, num /*index*/, 1048447);
   }
   ```
2. **从 remainder 反推**：`p016g1\u.java:16-...`：
   ```java
   int iS2 = c.s(iIntValue, 0, num4.intValue());
   int iIntValue2 = ((num4.intValue() - iS2) * 100) / num4.intValue();   // percent
   ```
   即 `progress% = (total - remain) * 100 / total`；有 index 时 `progress% = index*100/size`（`u.java:30-33`）。
3. **纯时间轴记忆**（最差，只有 remain 没有 total）：`u.java` 用 `HashMap f2706b` 记住该 App 历史最大 remain，10 分钟窗口内 `progress% = (max - remain)*100/max`（`u.java:60-85`）。这解释了为什么它能「越跑越准」但初次上车进度可能为 0。

「第几段（换乘段）」判定【实证】`p016g1\p.java:219-223`：
```java
public final boolean d() {           // 是否处于「换乘」状态
    return (this.f2688r || this.f2681k == null || (str = this.f2682l) == null
            || (str2 = this.f2674c) == null || !E1.i.f0(str2, str, false)) ? false : true;
}
```
即：**未到终点 && 有 transferLine && 有 transferStation && 下一站 == 换乘站**。而「换乘站/换乘线」来自文本正则 `o.java:39-46`（`换乘…号线` / `在…站换乘`），百度侧来自 `getmExitPort/getWalkToEndDesc/getBindStatus4DuHelper`（`BaiduBusHook.java:457`、`:559`）。

「还有几站下车」：`p.f2676e`（remain）优先由导航 getter/通知文本给出；百度侧直接读 `getRemainStopCount` / `getRemainStopCountInStep`（`BaiduBusHook.java:443`、`:554`），百度缺失时用 `index` 换算：
`BaiduBusHook.java:609-614`
```java
if (numIndexOfCurrent != null && list.size() >= 3) {
    int size2 = (list.size() - 1) - numIndexOfCurrent.intValue();   // remain = 末站 - 当前
    numValueOf = Integer.valueOf(size2 >= 0 ? size2 : 0);
```

---

## 3. 数据驱动方式（时间线）——为什么它在地图不发通知时也不断

### 3.1 事件驱动（触发点）

| 触发 | 处理 | 证据 |
|---|---|---|
| 地图进程任意 `NotificationManager#notify` / `notifyAsPackage` / `startForeground` | `MapNotifyHook.handle()` → 解析 → 融合 → `n.b(p)` 广播 + 可选原地注入 | `MapNotifyHook.java:470-500`、`:501-528`、`:542-569`、`:143-432` |
| 地图 `NotificationManager#cancel`（导航通知被撤） | `publishTerminal()` 把上一状态标 `terminal=true` 再发一次「已到达」 | `MapNotifyHook.java:689-705` |
| 任意「导航类」getter 被调用（导航中每秒级） | `NaviBridge.valueHook` → `flush(false)`（250ms 节流） | `NaviBridge.java:117-138`、`:174` |
| `getGuideList` 类调用返回站表 | `guideStations` 更新 → `flush(true)` | `NaviBridge.java:81-116` |
| 地图 `TextView#setText` / `View#setContentDescription` | `ScreenHarvest.offer` → 缓冲 | `ScreenHarvest.java:1859`、`:1826`、`:1910-1952` |
| `Activity#onResume` | 记当前 Activity + 请求一次 `decorView` 快照 | `ScreenHarvest.java:1799-1811`、`:1955-2005` |
| 百度 `r1.a#onBusNavMgs` / `doRemind` | `onGuide`/`onRemind` → `publishState` | `BaiduBusHook.java:203-220`、`:245-257` |
| SystemUI 每条通知 `onNotificationPosted` / `generateInnerNotifBean` | `NotificationEnricher.onSbn` → 改 SBN extras | `SystemUiHook.java:457`、`:308-336`、`NotificationEnricher.java:335` |

### 3.2 定时驱动（关键：这是「地图不发通知也不断」的原因）

| 定时器 | 周期/阈值 | 行为 | 证据 |
|---|---|---|---|
| **`IslandKeepAlive`** | tick **4000ms**，stale **9000ms**，硬上限 **7200000ms**，自检 **90000ms** | 岛通知 9s 没更新就 `notifyAsPackage(pkg, tag, id, notification)` **原样重发**触发 SystemUI 重新解析 | `IslandKeepAlive.java:23-26`、`:150`、`:182`、`:126`、`:196-232`、`:237-259` |
| **`AbstractC0135i.e()`** | **155000ms** | 段内无变化时也定期重发（`b(4)` → `d(ctx,p,true)`），防止 SystemUI 超时撤岛 | `AbstractC0135i.java:464-473`；`map\b.java` case 4 |
| **`s` ticker** | 首次 **2000ms** 后启动，段时长 `clamp(eta*60000/remain, 40000, 300000)`（无 eta 时 120s / 90s） | 站点未变时按估算行车间隔推进进度字节（`b(4)` 那条 lambda 会重算 `progressPercent` 再发） | `p016g1\s.java:21`、`:27`；`AbstractC0135i.java:377-424` |
| `ScreenHarvest.flush` | **2000ms**，窗口 **25000ms** | 解析采集到的视图文本 | `ScreenHarvest.java:46`、`:49`、`:75`、`:2022`、`:2044` |
| `x.e()` 路线簿落盘 | 2000ms 节流 | 合并写 `route_book` | `x.java:169-172` |
| `C0128b.d()` 配置重载 | 5000ms 节流 | 重新读 `XSharedPreferences` | `C0128b.java:85-98` |

### 3.3 进程间总线（广播）

- **`com.subwayisland.action.NAV_STATE`**：`n.b(p)` 把状态广播给 `com.android.systemui`（`n.java:151-176`：`d(application, pVar, "com.android.systemui")`），若 `C0128b.f2608i` 再广播给 `com.subwayisland` 自己（由 `LiveIslandReceiver` 落到 `AbstractC0135i.c`）。接收端注册见 `n.java:178-213`（`n.c(context)`，SDK≥33 用 `RECEIVER_NOT_EXPORTED`）。
- **`com.subwayisland.STATUS`**：诊断专用（`StatusReceiver.java:28`），不影响上岛。

### 3.4 时间线（一次真实地铁行程，按代码重建）

```
T0  用户在高德里开「公交/地铁导航」
    └ 高德 startForeground/notify 常驻导航通知
      └ MapNotifyHook(#startForeground/#notify, before)
        ├ MapBoot.ensureNow → x.a(ctx)（路线簿）、D.a(ctx)
        ├ o.e(pkg,n,8,"hook") 解析文本 → 得到 line/next/dest/remain/…
        ├ （缺 next）RemoteViewsText.extract（≤800ms 节流）再解析
        ├ x.d() 融合 + 路线簿反推 index/total
        ├ NaviBridge.latest()（20s 有效）合并（若该通知是「导航载体」）
        ├ ScreenHarvest.decorate() 用视图文本补字段
        └ n.b(p) → 广播 NAV_STATE → SystemUI/自身
          └ AbstractC0135i.c(ctx,p)（地图进程内）
             └ d(ctx,p,false)：造 subway_island_live(id=20011) 通知
                └ AbstractC0127a.b(notification, p, proto, "live", ctx) 写入 miui.focus.param
                └ nm.notify(20011, notification)  → 岛出现（origin="live"）
                └ e(ctx) 预约 155s 后重发
T0+2s   s ticker 启动；段时长 clamp(eta/remain, 40s..300s)
T0..  IslandKeepAlive 每 4s tick：若该通知 9s 没被刷新 → notifyAsPackage 原样重发
      地图每次 notify/导航 getter/setText 都会刷新 seenAt 或产生新状态
站点变化 → 状态签名变化 → 重新 build+notify（≥1200ms 节流）
换乘段 → p.d()==true → 岛左图切 pic_line_badge_next，ticker「换乘 X」
到终点 → cancel 钩子/terminal=true → AbstractC0135i.a("state_end") → cancel(20011) 撤岛
```

---

## 4. 注入方式（对应原任务选项 a/b/c/d）

**答案：a + b 双路，且 SystemUI 侧再补一路（不是 c，不是 d）**。三路的唯一区别是 `subwayisland.origin` 的值和调用点。

### 4.1 路 A：改地图自己的通知 extras（origin=`map`）

`sources\com\subwayisland\map\MapNotifyHook.java:395-420`
```java
if (C0128b.f2604d) {                                        // inApp 开关
    int iA2 = C0132f.a(null);                               // notification_focus_protocol
    objK4 = AndroidAppHelper.currentApplication();
    ...
    iB = AbstractC0127a.b(notification, pVar2, iA2, "map", (Context) obj);   // ← 就地改 extras
    if (iB > 0) { I.d("MAP-07", "inapp_inject|ok|pkg=" + str + "|bytes=" + iB + ...); }
}
```
注意：这是在 `notify` 的 **before** 钩子里改完参数对象，原来的 `notify` 会带着 `miui.focus.param` 发出（**不改返回值、不 setResult**，所以对地图零副作用）。

### 4.2 路 B：自己发一条常驻通知（origin=`live`）——主路径

见第 1.4 节：`AbstractC0135i.d()` 造 `subway_island_live`(20011) 通知 → `AbstractC0127a.b(...,"live",...)` → `nm.notify(20011, ...)`。

### 4.3 路 C：SystemUI 侧改 SBN（origin=`systemui`）

`sources\com\subwayisland\systemui\NotificationEnricher.java:499-519`
```java
Integer numA = u.f2705a.a(pVarD);                       // 进度%
p016g1.p pVarA = (numA == null || numA.equals(pVarD.f2679i)) ? pVarD : p016g1.p.a(...);
String strO = AbstractC0127a.o(notification);            // 该通知是否已被我们注入过（origin）
int iA = C0132f.a(null);
String str11 = z4 ? "live" : (z3 ? "selftest" : "systemui");
int iB = AbstractC0127a.b(notification, pVarA, iA, str11, (Context) objK2);   // ← 改 SBN 的 Notification.extras
```

### 4.4 防重入（很关键的小设计）

`p016g1\AbstractC0127a.java:1435-1445`
```java
public static String o(Notification notification) {
    Bundle bundle = notification.extras;
    String string = bundle.getString("subwayisland.origin");
    if (notification.extras.containsKey("miui.focus.param")
        || notification.extras.containsKey("miui.focus.param.custom")) { return string; }
    return null;                                  // 只有「已注入且带 param」才算我们发的
}
```
配合 `NotificationEnricher.java:373-408`：遇到自己发的 `miui.focus.param` 通知时**先剥掉**（`AbstractC0127a.e(bundle)` + 移除 `subwayisland.origin`/`android.requestPromotedOngoing`/`android.shortCriticalText`），日志 `ENR-13 strip|native_param`，然后 `return`——避免「SystemUI 又给我们的通知注入一次」造成打环。

### 4.5 没有用到的路子

- **没有** hook `FocusNotification`/`NotifBean` 去直接构造岛对象（只是 hook 它们**取 SBN**，见 `SystemUiHook.java:457`）。
- **没有** 任何 AIDL/`MiLiveNotification`/`PromotedNotificationParamUtils`/官方 LiveUpdate API 调用（全库 grep `MiLive|PromotedNotification|LiveUpdate|liveupdate` 无命中）。

---

## 5. 岛参数协议原文（本项目最关键的一节）

### 5.1 两道外壳

`p016g1\AbstractC0127a.java:1184-1216`（选择器）
```java
boolean z2 = C0128b.f2610k && context != null;
objK = z2 ? d(pVar, c0130d) : c(pVar, c0130d);     // d()=protocol 1(旧)  c()=protocol 3(新/param_v2)
...
if (length > 6000) { I.b("PAY-02", "too_large|bytes=" + length + "|limit=6000", null); return null; }
```
- `protocol` 取值来自系统设置：`Settings.System.getInt(cr, "notification_focus_protocol", 0)`，非法（`<1` 或 `>=10`）回落 **3**（`C0132f.java:27-46`）。
- 默认参数 `C0130d`：`protocol`、`actions`、`firstFloat=true`、`targetPage="com.subwayisland.MainActivity"`、`weakSignal=false`、`endName=null`。

### 5.2 骨架 A：`protocol = 3`，外壳 `{"param_v2":{…}}`

生成函数 `AbstractC0127a.c(p, C0130d)`，`AbstractC0127a.java:179-463`。

```jsonc
{
  "param_v2": {                                  // ← 唯一外壳键（:460  new JSONObject().put("param_v2", jSONObject).toString()）
    "protocol": 3,                               // :200
    "business": "subway_navi",                   // :201
    "updatable": true,                           // :202
    "enableFloat": true,                         // :206  = c0130d.f2615c(firstFloat) && (换乘中 || terminal)
    "islandFirstFloat": true,                    // :207  同上
    "isShowNotification": true,                  // :208
    "timeout": 3600,                             // :209  terminal ? 8 : 3600
    "ticker": "当前站 人民广场",                    // :210  = t(p)，见 5.5
    "tickerPic": "miui.focus.pic_ticker",        // :212
    "aodTitle": "当前站 人民广场",                  // :213  = t(p)
    "aodPic": "miui.focus.pic_aod",              // :214
    "outEffectSrc": "",                          // :216
    "smallWindowInfo": { "targetPage": "com.subwayisland.MainActivity" },   // :217-222

    "param_island": {                            // :294 / :326  （仅当 c0130d.f2613a >= 3）
      "islandProperty": 1,                       // :229
      "islandOrder": false,                      // :230
      "dismissIsland": false,                    // :231
      "needCloseAnimation": true,                // :232
      "islandTimeout": 3600,                     // :233  terminal ? 8 : 3600

      "shareData": {                             // :239-245
        "pic": "miui.focus.pic_icon_main",
        "title": "地铁2号线",
        "content": "人民广场 → 徐家汇",             // 有 dest 时 "f(p) + \" → \" + dest"，否则 f(p)
        "shareContent": "人民广场"
      },

      "bigIslandArea": {                         // :285 / :317
        "imageTextInfoLeft": {                   // :277 / :309
          "type": 1,
          "picInfo": {
            "type": 1,
            "pic": "miui.focus.pic_line_badge",  // 换乘中且有 transferStation → "miui.focus.pic_line_badge_next"（:272-276）
            "loop": false,
            "autoplay": false,
            "number": 0
          },
          "textInfo": {
            "title": "下一站",                    // "已到达" | "换乘" | "下一站"(remain==1) | "当前站"（:249-265）
            "content": "",
            "showHighlightColor": false,
            "narrowFont": true
          }
        },
        "textInfo": {                            // :278-284
          "frontTitle": "",
          "title": "人民广场",                     // = f(p)（当前/下一站名）
          "content": "",
          "showHighlightColor": false,
          "narrowFont": false
        }
      },

      "smallIslandArea": {                       // :292 / :324
        "imageTextInfoRight": {
          "type": 6,
          "textInfo": { "title": "人民广场", "showHighlightColor": false, "narrowFont": true },
          "picInfo": { "type": 4, "pic": "miui.focus.pic_icon_main" }
        }
      }
    },

    "coverInfo": {                               // :334-382
      "picCover": "miui.focus.pic_metro",        // BUS 模式 → "miui.focus.pic_bus"（:335）
      "title": "地铁2号线",                       // = l(p)
      "content": "往徐家汇方向·当前人民广场",         // :337-361  terminal:"已到达 徐家汇"/dest:null:"当前 X"
      "subContent": "前方换乘 1号线",               // :362-375  "请拿好您的随身物品"/"本站可换乘 X"/"前方换乘 X"/"后续无换乘 · 直达终点"
      "colorTitle": "#FF3B30",                   // :333/:376 = 线路官方色（AbstractC0142g.f 计算）
      "colorTitleDark": "#FF3B30",               // :377
      "colorContent": "#000000",                 // :378
      "colorContentDark": "#FFFFFF",             // :379
      "colorSubContent": "#8A000000",            // :380
      "colorSubContentDark": "#CCFFFFFF"         // :381
    },

    "multiProgressInfo": {                       // :414-458（numValueOf 非 null 才写）
      "title": "预计 12 分钟到达 · 剩余 3 站",       // :424-446  "剩余 N 站" / "行程进行中" / "已到达 X"
      "progress": 62,                            // :448  0..100
      "color": "#FF3B30",                        // :449
      "points": 1                                // :451
    },

    "picInfo": {                                 // :459
      "type": 1,
      "pic": "miui.focus.pic_app"                // 弱信号时 → "miui.focus.pic_weak_signal"
    }
  }
}
```

**`multiProgressInfo.progress` 的三条来源**（`AbstractC0127a.java:383-413`，逐条原文语义）
```java
if (z4) { numValueOf = 100; }                          // 已到终点
else if (pVar.f2679i != null) {                        // 显式 progressPercent 优先
    numValueOf = Integer.valueOf(c.s(num3.intValue(), 0, 100));
} else if (pVar.f2692v != null) {                       // 有 stationIndex：按总站数归一
    int iIntValue2 = pVar.f2692v.intValue();
    int iIntValue  = (pVar.f2678h != null) ? pVar.f2678h.intValue() : pVar.f2691u.size();
    numValueOf = (iIntValue <= 1) ? 0 : Integer.valueOf(c.s(((iIntValue2 - 1) * 100) / (iIntValue - 1), 0, 100));
} else { numValueOf = null; }                          // 什么都没有就不写 multiProgressInfo
```

### 5.3 骨架 B：`protocol = 1`，`"scene":"template_v2"`，**无 param_v2 外壳**

生成函数 `AbstractC0127a.d(p, C0130d)`，`AbstractC0127a.java:466-512`。

```jsonc
{
  "protocol": 1,                                 // :470
  "scene": "template_v2",                        // :471
  "islandFirstFloat": true,                      // :484  = 换乘中 || terminal || remain<=0
  "enableFloat": true,                           // :485
  "updatable": true,                             // :486
  "ticker": "当前站 人民广场",                      // :487
  "reopen": "reopen",                            // :488  ← 只有 protocol 1 有
  "aodTitle": "当前站 人民广场",                    // :489
  "aodPic": "miui.focus.pic_aod",                // :490
  "picInfo": {                                   // :491
    "type": 1,
    "pic": "miui.focus.pic_line_badge_circle"    // 弱信号 → "miui.focus.pic_weak_signal"
  },
  "param_island": {                              // :508
    "islandProperty": 1,                         // :493
    "islandTimeout": 7200,                       // :494  terminal ? 8 : 7200
    "bigIslandArea": {                           // :506
      "imageTextInfoLeft": {                     // :499
        "type": 1,
        "picInfo": { "type": 1, "pic": "miui.focus.pic_line_badge" },   // 换乘中 → "miui.focus.pic_line_badge_next"
        "textInfo": { "title": "地铁2号线" }
      },
      "imageTextInfoRight": {                    // :500
        "type": 2,
        "textInfo": { "title": "人民广场" },
        "picInfo": { "type": 1, "pic": "miui.focus.pic_line_badge_next" }   // :502 仅换乘中才加
      }
    },
    "shareData": {                               // :507
      "title": "地铁2号线",
      "pic": "miui.focus.pic_icon_light",
      "content": "人民广场",
      "shareContent": "当前站 人民广场"
    }
  }
}
```

**两套骨架的差异（照抄时最容易踩的坑）**

| 维度 | protocol 3 | protocol 1 |
|---|---|---|
| 外壳 | `{"param_v2":{…}}` | 无外壳，直接顶层（`:509 return jSONObject.toString()`） |
| 场景标识 | `business:"subway_navi"` | `scene:"template_v2"` |
| 重开 | 无 | `reopen:"reopen"` |
| 大小岛布局 | `bigIslandArea`(imageTextInfoLeft+textInfo) + `smallIslandArea`(imageTextInfoRight, type 6) | 只有 `bigIslandArea`(imageTextInfoLeft type1 + imageTextInfoRight type2) |
| 封面/进度 | `coverInfo` + `multiProgressInfo` | **没有** |
| 超时 | `timeout`(顶层) + `islandTimeout`，都 3600/8 | 只有 `islandTimeout` 7200/8 |
| 浮动 | `enableFloat`/`islandFirstFloat`/`isShowNotification` | `enableFloat`/`islandFirstFloat` |

### 5.4 `miui.focus.` / `android.` extras 完整清单（注入层）

写 extras 的唯一入口：`AbstractC0127a.b(Notification, p, int proto, String origin, Context)`，`AbstractC0127a.java:96-170`。

```java
Bundle bundle = notification.extras;
e(bundle);                                                    // :106 先清旧键（见下）
// —— 自定义 RemoteViews 分支（c0133gN.f2626d == true）
new f[]{ new f("miui.focus.rv",            AbstractC0129c.a(context, pVar, pendingIntent, true)),
         new f("miui.focus.rvNight",       AbstractC0129c.a(context, pVar, pendingIntent, false)),
         new f("miui.focus.rv.fullAod",    AbstractC0129c.b(context, pVar)),
         new f("miui.focus.rv.island.expand", AbstractC0129c.a(context, pVar, pendingIntent, false)) };   // :114
bundle.putParcelable(fVar.f3275d, (RemoteViews) fVar.f3276e);  // :121
bundle.putString("miui.focus.ticker", t(pVar));                // :123
// —— 参数本体
bundle.putString("miui.focus.param.custom", c0133gN.f2623a);   // :139 仅 custom 分支
bundle.putParcelable("miui.appIcon", notification.getSmallIcon()); // :142 仅 custom 分支
bundle.putString("miui.focus.param", c0133gN.f2623a);           // :145 常规分支
bundle.putString("miui.focus.param.channeltype", "travel01");   // :148 仅 C0128b.f2609j
bundle.putBundle("miui.focus.pics",    c0133gN.f2624b);         // :152
bundle.putBundle("miui.focus.actions", c0133gN.f2625c);         // :156
bundle.putString("subwayisland.origin", str);                   // :158  "map"/"live"/"systemui"/"selftest"
bundle.putBoolean("android.requestPromotedOngoing", true);      // :161 仅 C0128b.f2605e
bundle.putString("android.shortCriticalText", pVar.f());        // :162
bundle.putBoolean("android.colorized", true);                   // :165 仅 SDK>=31
```

**`miui.focus.pics` 里的位图键**（`AbstractC0127a.n()`，`:1218-1389`）
```java
miui.focus.pic_icon_main / pic_icon_light / pic_icon_dark / pic_app /
miui.focus.pic_ticker / pic_im_badge / pic_open / pic_stop      // :1225-1232（都=通知 smallIcon）
miui.focus.pic_aod                                               // :1239（按模式画的地铁/公交图标）
miui.focus.pic_metro / pic_subway                                // :1243-1244
miui.focus.pic_bus                                               // :1248
miui.focus.pic_line_badge                                        // :1282/:1287（线路徽章位图）
miui.focus.pic_line_badge_circle                                 // :1323
miui.focus.pic_line_badge_next                                   // :1366
miui.focus.pic_walker / pic_weak_signal / pic_none               // :1368-1372
miui.focus.pic_forward / pic_middle / pic_middle_off / pic_end / pic_end_off   // :1385-1389（进度条节点）
```
**`miui.focus.actions`**（`:1398-1432`）：从原通知的 actions 里挑标题含 `结束/退出/停止/End/Stop/Exit` 的那个（`:1072`），改名为「结束行程」，作为
```java
bundle.putParcelable("miui.focus.action_complete", action);      // :1428
```

**`e(Bundle)` 的删除清单**（每次注入前先清，防止地图/上一帧的脏键残留）——`AbstractC0127a.java:514-526`：
```java
bundle.remove("miui.focus.param");
bundle.remove("miui.focus.param.custom");
bundle.remove("miui.focus.param.channeltype");
bundle.remove("miui.appIcon");
bundle.remove("miui.focus.pics");
bundle.remove("miui.focus.actions");
bundle.remove("miui.focus.rv");
bundle.remove("miui.focus.rvNight");
bundle.remove("miui.focus.rv.fullAod");
bundle.remove("miui.focus.rv.island.expand");
bundle.remove("miui.focus.ticker");
```

### 5.5 文案生成（照抄时可复用的措辞）

`AbstractC0127a.java:1773-1792`
```java
public static String t(p pVar) {                       // ticker / aodTitle
    if (pVar.f2688r) { return "已到达 ".concat(str == null ? "终点" : str); }
    if (!pVar.d()) {
        return (num != null && num.intValue() == 1) ? "下一站 ".concat(f(pVar)) : "当前站 ".concat(f(pVar));
    }
    return pVar.e() ? ("步行换乘 " + str2) : ("换乘 " + str2);   // e()=有 transferWalkMeters/Minutes
}
```
`AbstractC0127a.java:1128-1143`：`l(p)` = `"地铁"+lineName` / `"公交"+lineName` / 模式默认（`H.a()`：地铁/公交）。
`AbstractC0127a.java:528-543`：`f(p)` 回退链 = 当前站 → nextStation → destination → lineName → 模式名。

---

## 6. 准入绕过（FocusPermissionBypass）

### 6.1 三个 hook 点

`sources\com\subwayisland\systemui\FocusPermissionBypass.java:164-168`
```java
public final void install(ClassLoader classLoader) {
    hookBoolean(classLoader, "miui.systemui.notification.NotificationSettingsManager", "canShowFocus", "canCustomFocus");
    hookBoolean(classLoader, "miui.systemui.notification.focus.SignatureChecker", "checkSignatures");
}
```
（`hookBoolean` 内部 `XposedBridge.hookAllMethods`，`:44`，所有重载都挂。）

### 6.2 放行判定（不是无条件 true）

`FocusPermissionBypass.java:66-104`（核心分支，原文缩排后）
```java
String str3 = <args 里第一个 String>;                    // 通常是被判定包名
boolean z3 = (str3 != null) && C0128b.c(str3);            // ① 是 3 个地图包之一
boolean z4 = (str3 != null) && str3.equals("com.subwayisland") && recentlyArmed();   // ② 自己 + 3s 窗口
boolean z5 = (str3 == null) && recentlyArmed();           // ③ 无包名参数 + 3s 窗口
if (!z3 && !z4 && !z5) { logDecision("PERM-04", "deny|..."); return; }   // 不在白名单 → 原样放行给系统
...
if (i.a(returnType, Boolean.TYPE))      methodHookParam.setResult(Boolean.TRUE);   // :101
else if (i.a(returnType, Integer.TYPE)) methodHookParam.setResult(0);              // :103（0 常被当作「无问题码」）
```
arm 机制（`:19`、`:155-162`）：
```java
private static final long ARM_WINDOW_MS = 3000;
public final boolean recentlyArmed() { long j2 = armedAt.get(); return j2 != 0 && SystemClock.elapsedRealtime() - j2 <= ARM_WINDOW_MS; }
public final void arm() { armedAt.set(SystemClock.elapsedRealtime()); }
```
`arm()` 的调用点：`NotificationEnricher.java:548`（每次成功注入后）——即**「我刚注入了一条岛，接下来 3 秒内的签名/权限查询都放行」**。

### 6.3 与我们「hook 返回 true」的差别

| 维度 | 地铁岛 | 我们（现状） |
|---|---|---|
| 触发条件 | 只有 3 个地图包 + 自己注入后 3s 窗口 | 无条件 |
| 影响面 | 其它 App 的焦点通知照旧受系统策略约束 | 全系统所有 App 全部放行（副作用大、更难定位问题） |
| 返回值处理 | 区分 bool→`TRUE`、int→`0`（不同方法语义不同） | 一刀切 true，int 返回方法会被污染成 1 |
| 可观测性 | 每次判定打 `PERM-03 allow|…|byPkg/bySelf/byWindow` 或 `PERM-04 deny|…` | 通常没有 |

【推断】对一个只在自家场景使用的模块，6.2 的「白名单 + 时间窗口」比「无条件 true」更不容易把系统其它实况通知打坏（比如音乐岛/外卖岛被错误提升）。

---

## 7. 保活 / 防消失（IslandKeepAlive）

### 7.1 常量

`sources\com\subwayisland\systemui\IslandKeepAlive.java:23-26`
```java
private static final long MAX_KEEP_MS = 7200000;      // 2 小时硬上限
private static final long SELF_TEST_KEEP_MS = 90000;  // 自检通知只保 90s
private static final long STALE_MS = 9000;            // 9s 没刷新 → 重发
private static final long TICK_MS = 4000;             // 4s 巡检
```

### 7.2 机制

- `attach(Context)`（`:196-234`）在主线程起一个每 `TICK_MS` 自循环的 Runnable 调 `tick()`。
- `tick()`（`:150-…`）遍历 `slots`：
  - 通知 extras 里**没有** `miui.focus.param` → 直接 `remove` 并打 `KEEP-04 drop|no_param`（`:186-189` 区域）；
  - 超过 `maxKeepMs` → remove；若是自己发的非 live 通知则 `cancelSelfTest`（反射 `NotificationManager#cancelNotificationWithTag`，`:118-126`），打 `KEEP-04 drop|too_long`；
  - `now - seenAt >= STALE_MS(9s)` → **`repost`**：
    `IslandKeepAlive.java:126`
    ```java
    notificationManager.notifyAsPackage(slot.getPkg(), slot.getTag(), slot.getId(), slot.getNotification());
    ```
    即**把同一条通知原样再发一次**，逼 SystemUI 重新走一遍 `generateInnerNotifBean`，岛因此不会因「内容没变化 + 系统超时」而消失。
- `track(sbn, notification)`（`:237-…`）：首次登记时先 `repost(slot, true)` 强制发一次（`:259-…`），之后只刷新 `seenAt`；`untrack(key)` 在 `NotificationEnricher.handleInactive`（`:144`、`:162`）与 `dropSelfTest` 里调用。

### 7.3 与「横屏/音乐岛消失」的关系

【推断】代码里没有针对横屏或音乐岛的直接判定（全库无 orientation / music 相关分支），它靠的是**两层时间机制**兜底：
1. 协议层：`updatable:true` + `timeout/islandTimeout`（3.0/3.6k 秒，终态 8 秒）+（protocol 1 才有）`reopen:"reopen"`；
2. 进程层：9 秒 stale 重发 + 155 秒定期重发 + 2 小时硬上限。
【实证】协议里有 `enableFloat`/`islandFirstFloat` 是「横屏上岛」的前提开关（`AbstractC0127a.java:206-207`、`:484-485`），且 `enableFloat` 在 3.0 里由 `firstFloat && (换乘中 || 终态)` 决定——【推断】这解释了「只有换乘/到站那一刻才会浮出来」的现象。

---

## 8. ScreenHarvest 是什么（135KB 的那个文件）

### 8.1 不是截图、不是 OCR

【实证】
- 没有 `Bitmap` 截屏调用、没有 `MediaProjection`、没有 OCR 引擎/so（apk 里只有 `libandroidx.graphics.path.so`，见第 9 章文件清单）；它 import 的是 `TextView/View/ViewGroup/Activity`。
- 三个 hook 点（`ScreenHarvest.java:1799`、`:1826`、`:1859`）：
```java
XposedHelpers.findAndHookMethod(Activity.class, "onResume", ...)
XposedHelpers.findAndHookMethod(View.class, "setContentDescription", CharSequence.class, ...)
XposedHelpers.findAndHookMethod(TextView.class, "setText", CharSequence.class, ...)
```
- 快照遍历（`ScreenHarvest.java:1981-2005`）：
```java
if (i2 > MAX_DEPTH || (i3 = rVar.f5163d) >= MAX_NODES) return;      // MAX_DEPTH=24, MAX_NODES=600（:47-48）
if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && !o0(text)) INSTANCE.offer(view, text);
CharSequence contentDescription = view.getContentDescription(); ... INSTANCE.offer(view, contentDescription);
if (view instanceof ViewGroup) { for (child...) requestSnapshot$lambda$9$walk(rVar, childAt, i2 + 1); }
```
- 采集条件（`offer`，`:1910-1952`）：去空白后长度 **2..60**，必须含字母或数字，key = `文本|资源id名`（`idNameOf`，`:1889-1900`），LRU 上限 **160** 条（`:60-61`、`:1926`）。

### 8.2 何时作为兜底被 enable

- 开关：`C0128b.f2607h`（`windowOpen()` 里判，`ScreenHarvest.java:2008-2011`）。
- **arm 时机**（`MapNotifyHook.java:272-279`）：
```java
boolean z6 = looksLikeNavigation(notification2) || !E1.i.o0(str4);
if (z6) { dumpExtras(str, notification2, str4); }
if (z6 || isNaviCarrier(notification2, str11)) { ScreenHarvest.INSTANCE.arm(null); return; }
```
即：**解析不出结构化状态（`pVar3 == null`），但这张通知看起来像导航**（标题/文本含 `号线/路/站/地铁/公交/导航/换乘/剩余` 之一，或 channel 含 navi/guide/gps，或 category==navigation）→ 开 25 秒窗口开始采集。
- 窗口与节流：`arm()` 把 `windowUntil = now + WINDOW_MS(25000)`（`:2017-2048`、`:2022`），窗口内每 `FLUSH_MS(2000)` 解析一次（`:75`、`:2044`）；`disarm` 在出现终态/通知被撤时调用（`MapNotifyHook.java:341`、`:390`、`:694`）。
- 消费：`decorate(p)`（`:2058-2063`）
```java
return (C0128b.f2607h && (yVar = lastScreen) != null && System.currentTimeMillis() - lastScreenAt <= 60000)
       ? A.f2542a.h(pVar, yVar, System.currentTimeMillis()) : pVar;
```
即最近 60 秒内抓到过有效屏幕文本，就用它补/改状态（`A` = 58KB 的屏幕文本解析器 `p016g1\A`）。

### 8.3 值不值得借鉴

【推断】值得，但只作为**最后一道文本兜底**，不建议作为主路径：
- 优点：不依赖任何地图内部实现，地图 UI 改了也还能拿到「下一站：X」这类字；我们的 MetroHook 一旦高德换字段就全哑。
- 代价：必须 hook 全局 `TextView#setText`（对地图进程有性能/兼容风险，`offer` 每次要 `getResources().getResourceEntryName`），且是纯文本猜测，误判率高。
- 建议落点：先做「通知文本解析 + 自建通知驱动」这两步（第 10 章），把 ScreenHarvest 放到 v2，并默认关闭（对齐它的 `f2607h` 默认开关设计）。

---

## 9. 权限 / 清单 / 模块声明（APK 实测）

### 9.1 命令

```powershell
& 'C:\Users\Tanxue0118\AppData\Local\Android\Sdk\build-tools\36.0.0\aapt2.exe' dump xmltree 'D:\subwayisland-0.10.1.apk.1' --file AndroidManifest.xml
& 'C:\Users\Tanxue0118\AppData\Local\Android\Sdk\build-tools\36.0.0\aapt2.exe' dump resources 'D:\subwayisland-0.10.1.apk.1'
& 'D:\7z\7-Zip\7z.exe' l 'D:\subwayisland-0.10.1.apk.1'
```

### 9.2 清单要点（【实证】，aapt2 原文摘录）

| 项 | 值 |
|---|---|
| package / version | `com.subwayisland` / versionCode 54, versionName "0.10.1" |
| SDK | `minSdkVersion=29`，`targetSdkVersion=35`，`compileSdkVersion=35` |
| **uses-permission** | **只有 `android.permission.POST_NOTIFICATIONS`**（+ 自定义 `com.subwayisland.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` protectionLevel=0x2 并自行 uses） |
| queries | `com.android.systemui`、`com.baidu.BaiduMap`、`com.autonavi.minimap`、`com.tencent.map` |
| activity | `com.subwayisland.ui.MainActivity`（exported=true，MAIN/LAUNCHER）、`com.subwayisland.ui.LogActivity`（label「日志」，exported=false） |
| **service** | `com.subwayisland.core.MapNotifyListener`，`android:permission="android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"`，exported=false，action `android.service.notification.NotificationListenerService` |
| **receiver** | `com.subwayisland.core.StatusReceiver`（exported=true，action `com.subwayisland.STATUS`）<br>`com.subwayisland.core.LiveIslandReceiver`（exported=true，action `com.subwayisland.action.NAV_STATE`） |
| meta-data | `xposedmodule=true`；`xposeddescription=@0x7f090049`；`xposedminversion=93`；`xposedscope=@0x7f010000` |
| 其它组件 | `androidx.startup.InitializationProvider`（authorities `com.subwayisland.androidx-startup`）、`androidx.profileinstaller.ProfileInstallReceiver`（DUMP 权限） |

### 9.3 Xposed 声明与作用域

```
assets/xposed_init  =  com.subwayisland.XposedInit
array/xposed_scope  =  ["com.android.systemui", "com.baidu.BaiduMap", "com.autonavi.minimap", "com.tencent.map"]
```
（`aapt2 dump resources` 输出：`resource 0x7f010000 array/xposed_scope  () (array) size=4`。）
没有 `META-INF/xposed/*`（只有 `assets/xposed_init` 这一种声明方式）。

### 9.4 APK 内文件（决定「能不能/需不需要 root」）

`classes.dex`(1.66MB)、`libandroidx.graphics.path.so`（arm64-v8a / armeabi-v7a / x86 / x86_64）、`assets/xposed_init`、`assets/dexopt/baseline.prof[m]`、`resources.arsc`、`res/*.xml`(8)、`META-INF/*.version`、`kotlin/*.kotlin_builtins`。
→ 【实证】**没有** OCR/模型/原生 hook 库；它的能力全部在 Java/Kotlin + Xposed API 内。

---

## 10. 可直接照搬的最小实现清单（落点 = 我们的 app-superisland）

> 下面每一条都给「地铁岛 源文件:行号 → 我们写什么」。顺序即实施顺序；前三步就能打通「地图不发通知也不断」的闭环。

### 第 1 条（最高优先）：自建常驻通知 + 自己按节奏重发

- 来源：`p016g1\AbstractC0135i.java:236-376`（build+notify）、`:97-121`（建渠道）、`:464-473`（155s 重发）、`p016g1\s.java:21-27`（ticker 状态）
- 我们写：**新增 `LiveIslandPublisher`（建议路径 `app-superisland/src/main/java/com/auto/superisland/island/LiveIslandPublisher.kt`）**
```kotlin
object LiveIslandPublisher {
    private const val CHANNEL = "superisland_live"      // 对应 subway_island_live
    private const val NOTIF_ID = 20011                  // 对齐地铁岛，便于对照日志
    fun ensureChannel(ctx: Context) { /* NotificationChannel(CHANNEL, "超级岛行程", IMPORTANCE_DEFAULT) 无声无振动 */ }
    fun publish(ctx: Context, s: MetroState, proto: Int) {
        ensureChannel(ctx)
        val n = Notification.Builder(ctx, CHANNEL)
            .setSmallIcon(R.drawable.ic_metro)
            .setContentTitle(s.titleText())              // 对应 AbstractC0135i.java:298
            .setContentText(s.lineText())                // 对应 :299-342（开往X · 3/5 站 · 12分 · 换乘L）
            .setOngoing(true).setOnlyAlertOnce(true).setShowWhen(false)
            .setCategory("navigation").setVisibility(Notification.VISIBILITY_PUBLIC)
            .addExtras(Bundle().apply {                  // 对应 :343-372（自检/来源字段，便于 SystemUI 侧识别）
                putBoolean("superisland.live", true)
                putString("superisland.srcPkg", s.srcPkg)
                putString("superisland.line", s.lineName)
                putInt("superisland.remain", s.remain ?: -1)
            })
            .build()
        IslandPayload.inject(n, s, proto, origin = "live", ctx)   // 见第 2 条
        (ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).notify(NOTIF_ID, n)
        scheduleRepost(ctx, 155_000L)                             // 对应 AbstractC0135i.e()
    }
}
```

### 第 2 条：payload 注入器（**照抄协议，含 6000 字节闸门 + 先清旧键**）

- 来源：`p016g1\AbstractC0127a.java:96-170`（extras 写入）、`:514-526`（`e(Bundle)` 清理）、`:179-463`（protocol 3）、`:466-512`（protocol 1）、`:1184-1216`（选择器 + 6000 字节上限）
- 我们写：**新增 `IslandPayload`（`.../island/IslandPayload.kt`）**
```kotlin
object IslandPayload {
    private fun strip(b: Bundle) {                       // 逐键照抄 AbstractC0127a.e()
        listOf("miui.focus.param","miui.focus.param.custom","miui.focus.param.channeltype",
               "miui.appIcon","miui.focus.pics","miui.focus.actions","miui.focus.rv",
               "miui.focus.rvNight","miui.focus.rv.fullAod","miui.focus.rv.island.expand",
               "miui.focus.ticker").forEach(b::remove)
    }
    fun inject(n: Notification, s: MetroState, proto: Int, origin: String, ctx: Context?): Int {
        val b = n.extras ?: return 0
        strip(b)
        val json = if (proto >= 3 && ctx != null) buildV2(s) else buildV1(s)   // 对应 c() / d()
        if (json.toByteArray(Charsets.UTF_8).size > 6000) return 0             // 对应 :1212-1215
        b.putString("miui.focus.param", json)
        b.putString("miui.focus.param.channeltype", "travel01")
        b.putString("superisland.origin", origin)                              // 对应 subwayisland.origin
        b.putBoolean("android.requestPromotedOngoing", true)
        b.putString("android.shortCriticalText", s.shortText())
        if (Build.VERSION.SDK_INT >= 31) b.putBoolean("android.colorized", true)
        b.putBundle("miui.focus.pics", IconPacks.build(n, s))                  // 第 2.5 条
        return json.toByteArray(Charsets.UTF_8).size
    }
}
```
`buildV2()` / `buildV1()` 严格按 **第 5.2 / 5.3 节的键序**输出（键名一个都不能改；`param_v2` 外壳只在 protocol 3 加）。

### 第 3 条：驱动源切片（**不要再等地图发通知**）

- 来源：`com\subwayisland\map\MapNotifyHook.java:470-500`（hook `notify`）、`:542-569`（`startForeground`）、`:731-770`（install 顺序）、`p016g1\NaviBridge.java:81-138`（导航 getter）与 `:168-308`（flush 成状态）
- 我们写：在**现有 `MetroHook`**（`app-superisland` 里已在高德进程装 hook 的那个类）追加三件事：
  1. 把现在只「装 hook」改为**产出统一状态对象** `MetroState`（对应 `p` 的 22 个字段，至少要有：`srcPkg/lineName/nextStation/destination/remain/total/index/stations/transferLine/transferStation/progress/mode/terminal`）；
  2. 每次状态变化 → **优先走 `LiveIslandPublisher.publish()`**（自己发），`inject` 到地图通知只作为附加（`origin="map"`，参考 `MapNotifyHook.java:395-420`）；
  3. 追加对**导航 getter** 的泛化 hook（不是只 hook 我们自己猜的那 3 个 amtrip 方法）：`getGuideList/getGuideInfoList/getNaviGuideList/getSegments/getSteps` + `getStationName/getNextRoadName/getDestination/getCurStepRetainDistance/getPathRetainDistance/getRemainDistance`，按 `NaviBridge.java:64-68` 的名字表 + `:310-392` 的「类内命中≥2 才 hook」策略。**这一步就能替代我们对 `getFocusBusPath`/`getNearRealTimeBusTrip` 的押注。**

### 第 4 条：路线簿（站点表）学习 —— 解决「只知道下一站、不知道总站数」

- 来源：`p016g1\x.java:213-397`（学习/反推 index）、`:92-160`（读取，12h TTL、≤80 条）、`:162-207`（落盘）
- 我们写：`RouteBook`（`.../island/RouteBook.kt`）：key = `pkg|lineName|dest`，value = `{total, at, slots:{index:stationName}}`；拿到 `stations` 全表就整表覆盖；只拿到 `next` 时用 `indexOf(next)` 反推 `index`（`x.java:289-330`），并用 `index/total` 算 `progress`。

### 第 5 条：图标包（没有这些，岛会显示空白/默认图标）

- 来源：`AbstractC0127a.java:1218-1389`（`miui.focus.pics` 全部键）、`p016g1\q.java`（图标缓存）、`AbstractC0134h`/`AbstractC0142g`（线路徽章位图 + 官方色）
- 我们写：`IconPacks.build(notification, state)` 至少提供：`pic_icon_main/light/dark/app/ticker/open/stop`（= 通知 smallIcon）、`pic_aod`、`pic_metro`/`pic_subway`/`pic_bus`、`pic_line_badge`、`pic_line_badge_next`、`pic_line_badge_circle`、`pic_weak_signal`、`pic_none`（1×1 透明兜底，对应 `:1363`/`:1370-1372`）。

### 第 6 条：看门狗（防系统撤岛）

- 来源：`com\subwayisland\systemui\IslandKeepAlive.java:150-259`
- 我们写：`IslandKeepAlive`（若我们不做 SystemUI 侧，则改为在**发通知的进程**里做）：
  - 每 **4000ms** 检查上次 `notify` 时间；`>= 9000ms` 就**原样重发同一条通知**（同 id、同 extras，注意：进程内可直接 `notify(id,n)`，跨包场景用 `notifyAsPackage`）；
  - 状态字段签名不变时**不要重建 payload**，只重发，避免 SystemUI 反复播动画；
  - 硬上限 2 小时；到终点立刻 `cancel(id)` 并把 `terminal=true` 发最后一帧（对应 `MapNotifyHook.java:689-705`）。

### 第 7 条（可选，SystemUI 侧）：准入放行 + SBN 补注入

- 来源：`com\subwayisland\systemui\FocusPermissionBypass.java:164-168`、`:66-104`；`NotificationEnricher.java:373-408`（剥自己的 param 防环）、`:499-519`（改 SBN）
- 我们写：把我们现在的「无条件 return true」改成**白名单 + 3 秒 arm 窗口**：
```kotlin
val MAP_PKGS = setOf("com.autonavi.minimap", "com.baidu.BaiduMap", "com.tencent.map")
fun allow(pkg: String?): Boolean =
    (pkg != null && pkg in MAP_PKGS) || (pkg == "com.auto.superisland" && armedWithin(3000)) || (pkg == null && armedWithin(3000))
// bool 返回 → setResult(true)；int 返回 → setResult(0)
```
并在成功注入后调用 `arm()`（对应 `NotificationEnricher.java:548`）。

### 第 8 条：不建议照抄的部分

- **不要**照抄 `AbstractC0129c`（89KB RemoteViews 皮肤）——它只在 `miui.focus.param.custom` 分支用，收益低、维护成本高。
- **不要**照抄 `AbstractC0127a.g(Context)`（诊断大字符串）与 `StatusReceiver` 的落盘体系——那是给作者排障用的，我们有自己的 log。
- `ScreenHarvest`（第 8 章）留到 v2、默认关闭。

---

## 附录 A：日志 tag 索引（排障时按这些 tag 抓，字段名可对齐我们的实现）

| tag | 含义 | 证据 |
|---|---|---|
| `INIT-01..07` | 模块装载/SystemUI 装载/包名分发 | `XposedInit.java:39`、`:48`、`:54`、`:58`、`:70`、`:97`、`:101` |
| `MAP-01..13` | 地图侧 hook 安装、解析、注入、终态 | `MapNotifyHook.java:769`、`:323`、`:428`、`:256`、`:535`、`:576`、`:372`/`:417`、`:111`、`:646`、`:129`、`:224`、`:699`、`:466` |
| `NAV-00..09` | 导航 getter 泛化 hook 与扫描 | `NaviBridge.java:577`、`:590`、`:528`、`:289`、`:104`、`:350`、`:113`、`(无)`、`(无)`、`:455`/`:523` |
| `BD-01..07` | 百度公交/地铁专属 | `BaiduBusHook.java:239`、`:263`、`:534`、`:690`、`:630`、`:192`、`:226` |
| `SCR-01..06` | 视图文本采集 | `ScreenHarvest.java:2032`（`:2074` 也是 SCR-02）、`:1978`、`:1819`、`:1852`、`:1885` |
| `ENR-02..13` | SystemUI 侧富化/跳过/剥除 | `NotificationEnricher.java:291`、`:214`、`:540`、`:165`、`:486`、`:496`、`:629`、`:99`、`:206`、`:404` |
| `HOOK-01..10` | SystemUI hook 安装/降级 | `SystemUiHook.java:468`、`:448`、`:335`、`:310`、`:105`、`:494`、`:167`/`:174`、`:589`、`:302`、`:568` |
| `LIVE-01..06` | 自建通知发布/撤销/重发 | `AbstractC0135i.java:445`、`:204`、`:84`、`:92`、`:119`、`:83`/`LiveIslandReceiver.java:52` |
| `KEEP-01..06` | 看门狗 | `IslandKeepAlive.java:236`、`:134`、`:140`、`:178`/`:186`、`:220`、`:112` |
| `PERM-01..04` | 准入判定 | `FocusPermissionBypass.java:141`、`:44`、`:112`、`:95` |
| `PAY-01..07` | 协议构建/注入体积 | `AbstractC0127a.java:1194`、`:1214`、`:1380`、`:1396`、`:126`、`:1202`、`:129` |

## 附录 B：关键常量总表

| 常量 | 值 | 出处 |
|---|---|---|
| 通知 id（live） | `20011` | `AbstractC0135i.java:376` |
| 渠道 id（live） | `subway_island_live` | `AbstractC0135i.java:104-105` |
| 通知 id（自检） | `20001` / `20002` | `B.java`（`b(Context)`）、`B.java:59` 渠道 `subway_island_selftest` |
| 协议上限字节 | `6000` | `AbstractC0127a.java:1212` |
| protocol 缺省 | `3`（`notification_focus_protocol` 非法时） | `C0132f.java:40-46` |
| island 能力探测 | `persist.sys.feature.island` | `C0132f.java:56` |
| `timeout`/`islandTimeout`(v3) | `3600` / terminal `8` | `AbstractC0127a.java:209`、`:233` |
| `islandTimeout`(v1) | `7200` / terminal `8` | `AbstractC0127a.java:494` |
| 重发周期 | `155000ms` | `AbstractC0135i.java:472` |
| KeepAlive | tick `4000` / stale `9000` / max `7200000` / 自检 `90000` | `IslandKeepAlive.java:23-26` |
| ScreenHarvest | flush `2000` / window `25000` / depth `24` / nodes `600` / texts `160` / 单条 `2..60` 字 | `ScreenHarvest.java:46-49`、`:60`、`:1913` |
| ticker 初发/间隔 | `2000ms` / `clamp(eta*60000/remain, 40000, 300000)` | `AbstractC0135i.java:423`、`:415` |
| 去抖 | 发布 `1200ms` | `AbstractC0135i.java:152` |
| NaviBridge 时效 | `latest()` 20s、guideStations 180s、values 30s | `NaviBridge.java:616`、`:201`、`:184` |
| 路线簿 | 12h TTL、≤80 条、落盘节流 2s | `x.java:113`、`:177`、`:169` |
| 准入 arm 窗口 | `3000ms` | `FocusPermissionBypass.java:19` |

## 附录 C：本报告的局限（明确标注未验证项）

1. 【未验证】上述 SystemUI 类名（`MiuiBaseNotifUtil`、`generateInnerNotifBean`、`MiuiNotificationListener`、`NotificationSettingsManager#canShowFocus`、`SignatureChecker#checkSignatures`）来自**参考实现的候选/直连名单**，未在真机上用 `dexdump` 对 HyperOS 版本逐一确认；不同 HyperOS 版本类名可能不同（参考实现自己也写了 DexScan 兜底）。
2. 【未验证】`protocol 3` 与 `protocol 1` 在目标机型上哪个真正生效——参考实现是**按系统设置 `notification_focus_protocol` 选择**的，我们在自己模块里应同样读取该设置，而不是写死。
3. 【推断】`enableFloat` 与「横屏/音乐岛消失」的因果关系（第 7.3 节）没有真机日志支撑，仅为协议字段语义推断。
4. 【推断】`progress` 初始为 0 复现（第 2.3 节第 3 条）是基于 `u.java` 时间轴记忆代码的推演，未经真机对照。
