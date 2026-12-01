> [共用] 地铁导航上岛 + 横屏双岛 两大任务的结论汇总：可执行实现路径、精确 hook 签名、实证与推断分离、真机待验清单。

# 汇总：地铁导航上岛 & 横屏单岛 —— 结论与实现路径

> 本轮由 5 个并行子 agent 完成，产出：
> [`amap.md`](amap.md)（高德）· [`baidu.md`](baidu.md)（百度）· [`scene.md`](scene.md)（协议）· [`landscape.md`](landscape.md)（横屏）· [`miuix.md`](miuix.md)（UI）
>
> **代码产物**：`app-superisland/`（包名 `com.auto.superisland`，miuix UI，已构建通过）
> **产物 APK**：`build/apk/superisland-0.1.0.apk`（7,850,525 字节）
>
> 标注约定：**【实证】** = 本轮实际从文件/APK 读到 · **【推断】** = 由实证代码演绎 · **【未真机验证】** = `adb devices` 为空，运行时行为未跑

---

## 0. 两个任务的一句话结论

| 任务 | 一句话结论 | 难度 |
|---|---|---|
| **任务 1 地铁导航上岛** | 高德有 `miui.focus.param` 但只给手表/车机焦点卡用且缺 `param_island` 上不了岛；百度 18 dex 全扫零命中。**两家都没做地铁上岛，必须我们注入**。好消息：两家的地铁数据链都已完整定位，字段可直接对应需求 | 中（数据易取，注入点清晰） |
| **任务 2 横屏单岛** | 不是「只允许一个岛」，是**沉浸岛机制**：横屏 + 顶层应用全屏 + 包名不在 5 包豁免名单 → 岛进入沉浸态 + 5 秒后把大小岛一起折叠 → 只剩一个；`canExpanded()` 硬编码 `expanded && !showImmerseIsland` → **结构上不可展开** | 低（一个 hook 切断根因） |

---

## 1. 任务 1：地铁导航上岛

### 1.1 四个关键问题的答案

| # | 问题 | 高德 | 百度 |
|---|---|---|---|
| **1** | 地铁导航通知 extras 里有 `miui.focus.param` 吗 | **有，但不在导航通知上**【实证】。全 8 dex 扫 `miui\.focus` 只在 `classes4.dex` 命中 6 个字符串：`miui.focus.param` / `.pics` / `.pic_large` / `.pic_forward` / `.pic_forward_v2` / `.tickerPicDark`。引用点只有 3 个类（`y28` / `i28` / `j28`），全是 `com.amap.bundle.wearable.connect.sdk.IDevice` 实现，是**手表/车机焦点卡通道**，通知 id 硬编码 1234/1236/1237。而且小米手机上这段代码**根本不跑**（`rv5.getConfig()` 里 `Build.BRAND=XIAOMI` 时直接不注册） | **没有**【实证】。18 个 dex 全扫 `miui\.focus` **零命中** |
| **2** | 集成 `com.xiaomi.island.sdk` 吗 | **没有**【实证】。`uv0` 只有空壳 `Luv0;`（`DexMethod` owner=`^uv0` 反查 **0 个方法**）；`showRawParamV2` / `hasFocusPermission` / `buildParamV2` / `RawParam` / `xiaomi.island` / `param_v2` / `param_island` / `canShowFocus` **8 dex 全零** | **没有**【实证】。`com.xiaomi.island.sdk` / `showRawParamV2` / `hasFocusPermission` 全零命中 |
| **3** | 地铁数据从哪取最稳 | **`Trip.station_left`**（还剩几站）是核心。完整链见 §1.2 | **`OEMGuideData`**（`com.baidu.baidumaps.route.busnavi.OEMGuideData`）字段与需求**1:1 对齐**，见 §1.3 |
| **4** | scene 用什么值 | **`carHailing`**（4 条独立证据同向）或走 v3 时随意。见 §1.4 | 同高德 |

**白名单旁证**【实证】（`aapt2 dump resources apk/MIUISystemUIPlugin.apk`）：
- `config_canShowFocusPackages`（31 包）：`com.autonavi.minimap` **排第一位**，**无百度**
- `config_canShowCustomFocusPackages`（13 包，自绘 rv 路径）：**两家都没有**
- 但 31 包名单被 `NotificationSettingsManager.canShowFocus(Context,String)` 读取，**该方法插件内零调用**，不是真闸门
- 真闸门 `FocusNotifUtils.canShowFocus` → Provider 读 `<pkg>_focus`，**未设置返回 -1，`-1 != 0` → 默认放行**

⇒ **百度虽然一个名单都不在，仍然能上岛**（默认放行的纯 JSON 路径），只是它自己没实现。

### 1.2 高德数据链（实证，可照抄字段名）

```
com.autonavi.minimap.route.bus.localbus.RouteBusResultData          [classes6.dex]
  implements IBusRouteResult
  ├── getFocusBusPath()      : com.autonavi.bundle.routecommon.entity.BusPath   ★ 当前选中路线
  ├── getFocusBusPathIndex() : int
  └── getFocusStationIndex() : int                                   ★ 当前所在站索引

com.autonavi.bundle.routecommon.entity.BusPath                       [classes5.dex]
  ├── mNearTrip       : Trip                    ★ 当前实时进度快照
  ├── mPathSections   : BusPathSection[]        ★ 全部分段
  ├── mSectionNum     : int
  ├── mStartObj / mEndObj : BusDisplayObj
  └── mTotalLength / mRealTimeStatus / etastatus

com.autonavi.bundle.routecommon.entity.BusPathSection                [classes5.dex]
  ├── mStationNum  : int        ★ 本段总站数
  ├── mSectionName : String     ★ 本段线路名（"地铁2号线"）
  ├── mStartName / mEndName     ★ 起终点站名
  ├── mStations    : Station[]  ★ 途经全部站
  ├── mTransferTip : String     ★ 换乘提示文本
  ├── mTransferType: int        ★ 换乘类型
  ├── mBusType     : int        ★ 段类型（地铁 = 2 / 3 / 10）
  ├── mRouteColor  : String
  ├── subway_inport / subway_outport : SubwayPort
  └── tripList     : Vector<Trip>

com.autonavi.bundle.routecommon.entity.Trip                          [classes5.dex]
  ├── station_left : int        ★★★★★ 还剩几站 ← 用户核心需求
  ├── arrival      : int        ★ 到站状态（配合 STATION_LEFT_SHRESHOLD = 1）
  ├── arrival_old  : int
  ├── stationName  : String     ★ 下一站名
  ├── stationID    : String
  ├── lindName     : String     ★★★ 线路名（注意高德把 line 拼成 lind！照抄）
  ├── lindID       : String
  ├── dis / speed / speed_avg / lat / lon / x / y / track
  ├── startSection : boolean
  └── isArriving() : boolean    ★ (= arrival<=60 || station_left<=1)

com.autonavi.bundle.routecommon.entity.Station                       [classes5.dex]
  ├── mName / id / mX / mY
  ├── isNearestStation : boolean   ★ 是否最近站
  └── mStationdirection: int       ★ 站序
```

**高德自己也是这么用的**【实证】：`StationDescOverlayView.java:137` → `Integer.parseInt(realTimeBusInfo.station_left)`。

**高德没有独立地铁模型**：【实证】地铁 = `BusPath.isSubway(mBusType)`，`mBusType ∈ {2, 3, 10}`（`BusPath.java:169`）。

### 1.3 百度数据链（★ 比高德更贴合）

**`com.baidu.baidumaps.route.busnavi.OEMGuideData`**（`classes13.dex`）—— 这是百度**主动给 OEM 车机/系统预留**的地铁导航数据 DTO【实证，已反编译全文，`work/baidu_cls/OEMGuideData.java`】：

```java
public class OEMGuideData {
    // 状态常量
    public static final int END = 0, START = 1;
    public static final int NAVI_TRAN = 2, NAVI_WILL = 3, NAVI_WALK = 4;
    public static final int NAVI_END_STATION = 5, NAVI_NEXT_STATION = 6;
    public static final int NAVI_WAIT_STATION = 7, NAVI_YAW_STATION = 8;

    // 核心字段（与需求 1:1 对应）
    public String  remainStopCount;    // ★★★★★ 还剩几站
    public String  lineName;           // ★★★★★ 当前线路名
    public String  stationName;        // ★★★★ 下一站名
    public boolean isSubWay;          // ★★★ 是否地铁
    public boolean isTransfer;        // ★★★ 是否换乘
    public String  transferNameDesc;   // ★★★★★ 换乘提示（"换乘4号线"）
    public String  lastLineName;       // ★★ 上一条线路名
    public String  lastLastLineName;   // ★★ 上上条线路名
    public String  directionDesc;      // ★ 方向描述
    public String  willDesc;           // ★ 即将到站描述
    public String  willStationNameDesc;// ★ 即将到站站名
    public String  mExitPort;          // ★ 出站口
    public String  walkToEndDesc;      // ★ 步行到终点描述
    public String  naviStartDesc;      // ★ 导航开始描述
    public String  lineNameDesc;       // ★ 线路描述
    public String  lineNameColor;      // ★ 线路颜色
    public String  lastStationLineColor / lastLastStationLineColor;
    public String  waiteTime;          // ★ 等待时间
    public int     status;             // ★ 状态（见上面常量）
    public int     lastStationType / lastLastStationType;
    public boolean isVibrate;
    public BusStationBean busStationBean;
}
```

**发现的坑**【实证】：这个类被 `com.baidu.titan.sdk.runtime` **热修复框架插桩**——
每个 getter/setter 都有 `Interceptable $ic` 分支（如 `interceptable.invokeV(1048585, this)`）。
⇒ **hook 字段读取要小心**；但**hook setter 或 hook 数据生产者的出口反而更稳**（插桩点固定）。

**★ OEM 回调接口（百度独有的干净 hook 点）**【实证，`DexMethod` 已确认】：
```
Lcom.baidu.baidumaps.route.busnavi.IBusOEMGuideListener;  ::  onBusNavMgs(Lcom/baidu/baidumaps/route/busnavi/OEMGuideData;)V
Lcom.baidu.baidumaps.route.busnavi.IBusOEMGuideListener;  ::  onNavEnd(Z)V
```
**一个方法就能拿到百度已预处理拼好的 DTO**，不用解析 UI、不用反射挖字段。

**数值权威（可算进度条）**【实证】：
```
Lcom.baidu.baidumaps.route.bus.position.data.BusSolutionBindData;  ::  getRemainStopCountInStep()I   ← 本段还剩几站（int）
Lcom.baidu.baidumaps.route.bus.position.data.BusSolutionBindData;  ::  getTotalStopCountInStep()I    ← 本段总站数
```

**⚠ 修正：`subwayremind` 的真实位置在 `classes13.dex`，不是 classes12.dex**【实证，本轮复核】：
- `classes12.dex` 只有选站 UI 与卡片视图（`poi/page/subwaystation/SubwayStationDetail*`、`BusStationChoosePage`、`SubwayLeftAdapter`、`SubwayRightAdapter`）
- **业务核心全在 `classes13.dex`**：`route/busnavi/duhelper/DuHelperSubwayRemindAssistant`（反编译 915 行）、`DuHelperBusNaviCardAssistant`、`SubwayRemindStrategy`、`SubwayRemindDataUtil`、`TmrUtil`、`SubwayPositionStrategy`

**通知构建链**【实证】：
```
SubwayRemindStrategy.doRemind              （:151-204）
  → doArriveStationRemind
  → BusRemindNewAction.notify4SubwayRemind
  → BusNotificationUtil.showNotification4BusRemind
  → NotificationManager.notify(BUS_REMIND_NOTIFY_ID = 2131558722, ...)
```

**⚠⚠ 关键修正：不能复用百度现有通知，必须自己发**【实证】。
`SubwayRemindStrategy.doRemind` 拼的文案是：
```java
sb8.append("当前到站");  sb8.append(name);   // → content_one
sb9.append("下一站");    sb9.append(str2);   // → content_two
sb4.append("可换乘");    sb4.append(sb10);   // → "可换乘4号线，10号线"
```
**百度地铁通知里根本没有"还有几站"** —— 它只在 `BindStationStatus.ARRIVE_STATION`（到站那一刻）触发一次。
"还有 N 站"的语义百度放进了 TTS（`REMIND_TTS_WHEN_LAST_2_STATION = "请准备在2站后下车"`）。
⇒ 「在百度现有通知出口补 param」这条路**走不通**：时机（单次到站）与超级岛要的形态（全程常驻 + 实时进度）根本不匹配。
⇒ **必须 hook 取数 + 自己发通知。**

**百度没有可用的对外数据通道**【实证，3 个 Provider 全部反编译确认】：
```java
// OemContentProvider.query()
this.f70545z = BaiduNaviManager.getInstance().isInLightNavi() ? 1 : zU2 ? 2 : 0;
rowBuilderNewRow.add(LocationConst.NaviInfoConst.KEY_NAVI_STATUS);
rowBuilderNewRow.add(Integer.valueOf(this.f70545z));

// MagicContentProvider.query()
int i14 = (... || BusRemindManager.getInstance().isActive() || ...) ? 1 : 0;
rowBuilderNewRow.add("show_magic_status");
```
**只吐一个整数（"是否在导航/是否在地铁提醒中"），拿不到线路名/站名/还剩几站。**
广播 `com.baidu.android.route.action.ARRIVAL_REMIND_ALARM` 是 `exported=False` 的自用闹钟。**这些通道价值为 0。**

**下一步最高优先级（未取得）**：`com.baidu.baidumaps.cluster.service.OpenControlAIDLService`
（`classes11.dex`，`com.baidu.map.permission.OPEN_CONTROL`，exported=True）——
百度对车厂开放的 AIDL 控制接口，若含"订阅导航信息"方法，是比 hook 更干净的官方通道。已确认该类真实存在（5 个内部类）。

**高德 vs 百度 能力对照（百度在 OEM 对接上做得更彻底）**：

| 语义 | 高德 | 百度 |
|---|---|---|
| 还剩几站 | `Trip.station_left`（int） | `getRemainStopCountInStep()`（int）/ `remainStopCount`（**String**） |
| 线路名 | `Trip.lindName`（**错拼**） | `OEMGuideData.lineName` |
| 换乘文案 | `mTransferTip`（**要自己拼**） | `transferNameDesc`（**已拼好**） |
| 线路配色 | 无 | `lineNameColor` **百度独有** |
| 环线判断 | 无 | `isRingSubway()` **百度独有** |
| OEM 回调接口 | 无 | **`IBusOEMGuideListener` 百度独有** |

**讽刺点：百度 OEM 接口比高德完善，小米却只把高德列进了焦点白名单。**

### 1.4 scene 用什么值（协议侧结论）

**核心机制**【实证，`FocusTemplateKt.java` 全文 57 行】：

```java
public static final FocusTemplate covert(JSONObject focusParam, boolean z2) {
    String strOptString = focusParam.optString(Const.Param.SCENE);   // 读 "scene"
    initTemplateMap();
    c cVar = templateMaps.get(strOptString);                          // ★ 按 scene 查表
    if (cVar == null || ...) return null;                            // ★ 查不到 → null → 不上岛
    return (FocusTemplate) constructor.newInstance(focusParam);
}
```

**v1 通道（无 `param_v2` / `param_voip_v2`）合法的 15 个 key**【实证】：
```
templateBaseScene · smartHomeAlert · sos · missedCalls
templateBaseProgressScene · carHailing · events
templateBaseRevertScene · verifyCode · recorder · alarm · timer
templateBaseRevertProgressScene · foodDelivery · templateBaseRevertOversizeScene
```

**⚠ `anniversary` 是个坑**【实证】：`Const.Scene.ANNIVERSARY` 存在，`TemplateRevertOversize` 的 `@SceneName` 注解也写了它，
但 `initTemplateMap` **没有 put 它** → 走 v1 会被丢弃。同理 `@SceneName` 注解**全包无任何反射读取，是无效代码**。

**v3 通道（有 `param_v2` / `param_voip_v2`）完全不看 scene**【实证】：
`TemplateFactoryV3.createTemplate(...)` 里 grep `scene|Scene` **零命中**；`model.Template` 无 scene 字段。
反证：官方自己在 v2 载荷里写 `"scene": "template_v2"`（`flashlight/NotificationManager.java:54`）——**这个值不在 15 个 v1 合法 key 里**。

**推荐排序**：

| 排名 | scene 值 | 理由 |
|---|---|---|
| **1** | **`carHailing`** | 4 条独立证据同向：① `initTemplateMap` 映射 `TemplateBaseProgress`；② `FocusTemplate:141` 自动 `updatable=true`；③ `FocusNotifPreHandler:1589` 保活白名单（与 `foodDelivery` 并列）；④ `TemplateBaseProgress:269` 有 AOD 专属分支 |
| 2 | `templateBaseProgressScene` | 同模板类，但**不自动 updatable、不进保活**，须显式写 `"updatable": true` |
| 3 | `template_v2` | 官方 flashlight 实际在用 |
| 4 | `events` | 同模板类，无特判 |
| 5 | `foodDelivery` | 有特判但映射 `TemplateRevertProgress`，语义不符 |
| 6 | `"metro"` 自造 | v1 下 **100% 丢弃**；v3 下无害被忽略 |
| 7 | `""` 空串 | **最差**（`:98 param.get` 会抛异常） |

**`carHailing` 能显示什么**【实证，`TemplateBaseProgress.java:33-35` + 实测布局 15 个 ID】：
```java
this.progress      = param.optInt("progress", -1);              // <0 隐藏进度条
this.progressCount = param.optInt("progressCount", 1);           // ==1 单条；>1 拆成两条 50/50
this.showSmallIcon = param.optBoolean("showSmallIcon", true);    // false 则 focus_small_icon GONE
```
布局 ID：`focus_container` / `focus_notify_bg_image` / `focus_title_container` / `focus_title` /
`focus_content` / `focus_desc` / `focus_pics_container` / `focus_large_icon` / `focus_small_icon` /
`progressbar_container` / `focus_progress_info1` / `progress_point1` / `focus_progress_info2` / `progress_point2`

⇒ 能力边界（重要）：
- ✅ 线路名 → `title`；「还有 3 站 · 换乘 2 号线」→ `content`；下一站 → `desc1`
- ✅ 进度百分比 → `progress`（0-100）
- ⚠️ 分 2 段进度只能物理 50/50，**不按站数**
- ❌ **没有 `focus_subtitle`**（只在 `TemplateRevertProgress` 里）
- ❌ **画不出 "●●●○○○" 式 N 站圆点** → 要这个必须走 v3 的 `multiProgressInfo`（`points` 上限 4）

### 1.5 任务 1 推荐实现路径（精确 hook 签名）

**前提**：先 hook 准入三件套，否则 `resetAllParam` 会把整份 param 清空（`FocusNotifPreHandler:1588`，在 scene 判断**之前**无条件执行）。

| # | 目标 | 精确签名（`DexMethod` 实证） | 时机 | 改什么 |
|---|---|---|---|---|
| **G1** | 准入主闸门 | `miui.systemui.notification.focus.FocusNotifUtils` :: `canShowFocus(Landroid/content/Context;Ljava/lang/String;Landroid/service/notification/StatusBarNotification;)Z` | replace | `return true` |
| **G2** | 签名关（纯 JSON 路径） | `miui.systemui.notification.focus.SignatureChecker` :: `checkSignatures(Ljava/lang/String;)Z` | replace | `return true` |
| **G3** | 自绘白名单 | `miui.systemui.notification.NotificationSettingsManager` :: `canCustomFocus(Ljava/lang/String;)Z` | replace | `return true` |
| **M1** | 高德数据抓取 | `com.autonavi.minimap.route.bus.localbus.RouteBusResultData` :: `getFocusBusPath()Lcom/autonavi/bundle/routecommon/entity/BusPath;` | after | 读 `mNearTrip.station_left` / `lindName` / `stationName` |
| **M2** | 高德注入（最稳） | `android.app.NotificationManager` :: `notify(ILandroid/app/Notification;)V` | **before** | 改 extras 写 `miui.focus.param`（覆盖 100%） |
| **M2'** | 高德前台分支补丁 | `android.app.Service` :: `startForeground(ILandroid/app/Notification;)V` | before | 同上 |
| **M3** | 百度数据抓取①（最干净） | `com.baidu.baidumaps.route.busnavi.IBusOEMGuideListener` :: `onBusNavMgs(Lcom/baidu/baidumaps/route/busnavi/OEMGuideData;)V` | before/after | 直接拿拼好的 DTO（`remainStopCount` / `lineName` / `transferNameDesc` / `isSubWay` / `isTransfer`） |
| **M3'** | 百度数据抓取②（兜底，一定通） | `com.baidu.baidumaps.route.bus.reminder.SubwayRemindStrategy` :: `doRemind(...)` | before | 地铁提醒本身就在跑，这条路不依赖 OEM 注册 |
| **M3"** | 百度数值权威 | `com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData` :: `getRemainStopCountInStep()I` / `getTotalStopCountInStep()I` | after | 算进度条：`progress = total - remain` |
| **M4** | 百度注入（**必须自己发**） | `android.app.NotificationManager` :: `notify(ILandroid/app/Notification;)V` | **before** | 改 extras。**不能复用百度现有通知**（只有到站一次，无"还有几站"） |

**JSON 骨架（推断，未真机验证）**：
```json
{
  "protocol": 1,
  "scene": "carHailing",
  "title": "地铁 2 号线",
  "content": "还有 3 站到换乘站 · 换乘 4 号线",
  "desc1": "下一站：人民广场",
  "progress": 60,
  "progressCount": 1,
  "showSmallIcon": true,
  "updatable": true,
  "enableFloat": true,
  "reopen": "reopen",
  "aodTitle": "地铁 2 号线 · 还有 3 站",
  "aodPic": "miui.focus.pic_forward",
  "ticker": "还有 3 站换乘 4 号线",
  "param_island": {
    "islandProperty": 1,
    "islandPriority": 1,
    "bigIslandArea": {
      "imageTextInfoLeft": { "type": 1, "textInfo": { "title": "地铁 2 号线" } },
      "imageTextInfoRight": { "type": 2, "textInfo": { "title": "还有 3 站" } }
    },
    "smallIslandArea": { "picInfo": { "type": 3, "pic": "miui.focus.pic_forward" } }
  }
}
```

**⚠ 三个必须注意的点**：
1. **必须塞 `param_island`**，否则 `hasIslandData()` 返回 false → `removeByKey()` → 岛不显示【实证】
2. **`showSmallIcon` 显式写 `true`** —— 高德官方 `y28.java:126` 写的是 `false`，会隐藏状态栏小图标，别照抄
3. **不要照抄高德的 `scene`** —— `y28.java:115` 用的是 `templateRevertProgressScene`（倒计时语义），不适合地铁

---

## 2. 任务 2：横屏单岛

### 2.1 三个子问题的答案

| 问题 | 结论 | 证据 |
|---|---|---|
| **Q1 横屏显示策略** | **不是「只允许一个岛」**。系统原生**没有**「横屏 → 强制单岛」的开关。真实机制是**沉浸岛（immerse island）**：`横屏 && topAppImmerse && 包名不在 5 包豁免名单` → `showImmerseIsland()` 返回 true → 岛进入沉浸态 + **`delayCollapsedImmerseIsland(5L)` 5 秒后把大岛和小岛一起折叠成 Hidden** → `smallIslandStateHandler.getCurrent()` 变 null → `computeIslandRegion()` 走 `computeBigIslandOnlyRegion()` → 物理上只剩一个岛 | 【实证】`DynamicIslandWindowView.java:2334`、`:1787-1796`、`CollapseEventCoordinator.java:45-49`、`DynamicIslandEventCoordinator.java:843` |
| **Q2 为什么打不开第二个岛** | **「没有可点的对象 + 展不开」，不是「事件被吞」**。三重叠加：<br>(a) `DynamicIslandParams.canExpanded()` = `expanded && !showImmerseIsland` → 沉浸态**恒不可展开**<br>(b) `DynamicIslandTouchInteractor:296-301`：小岛 `getCurrent()==null` → `downInSmallIsland` 恒 false → 点击落空<br>(c) `updateTouchRegion():2810-2812`：状态栏消失且无展开岛时给 `NON_INTERACTIVE_REGION`（空 Region） | 【实证】`DynamicIslandWindowView.java:3895`、`DynamicIslandTouchInteractor.java:296-301`、`EventCoordinator:2810-2812` |
| **Q3 为什么状态栏不显示音乐图标** | **主因与横屏无关**：音乐发的是 MediaStyle 通知，extras 里没有 `miui.focus.isFocus` / `miui.focus.rv` → `mIsFocusNotification == false` → `showOnStatusBar()` **第一行就 return false** → 永远进不了 `mStatusBarFocusNotifications`。横屏只叠加了第二个现象（视频焦点通知占岛 + 音乐岛被沉浸折叠 → 岛里也看不到）。<br>另发现独立候选通道：`com.miui.player` **不在**主 APK `config_media_whitelist(20)` 里 → 不走 `canConvert2SystemMediaNotification` → `statusBarIcon` 可能为 null 被丢弃（**待真机**） | 【实证】`FocusUtils.java:74-90`、`FocusCoordinator.java:266-280`；【未取得】主因确认 |

### 2.2 ★ 白名单矩阵（这是理解全问题的钥匙）

【实证】`aapt2 dump resources apk/MIUISystemUIPlugin.apk`

| 名单 | 数量 | 内容 | 作用 |
|---|---|---|---|
| **`immerse_island_high_priority_apps`** | **5** | `com.android.incallui` / `com.xiaomi.incallui` / `com.os.callservice` / `com.android.deskclock` / `com.google.android.dialer` | **横屏沉浸时仍然显示岛的豁免名单**。**没有任何音乐/视频包** |
| **`config_dynamic_island_miniwindow_media_whitelist`** | **10** | `com.miui.player` / `com.netease.cloudmusic` / `com.tencent.qqmusic` / `com.kugou.android.lite` / `cn.kuwo.player` / `com.kugou.android` / `com.ximalaya.ting.android` / `com.miui.fm` / `com.apple.android.music` / `com.spotify.music` | 允许进小窗的音乐包 |
| `config_canShowFocusPackages` | 31 | 含 `com.autonavi.minimap`（第一）、美团、饿了么、滴滴、哈啰… **无百度** | 被零调用的方法读取，**不是闸门** |
| `config_canShowCustomFocusPackages` | 13 | incallui×2、personalassistant、keyguard、xiaoai.aireco、mishare、updater、aicr、securitycenter、tsmclient、mihomemanager、voiceassistant×2 | **唯一真正生效的白名单**（自绘 rv 路径） |
| `config_dynamic_island_live_update_blacklist` | **0** | 空数组 | 对所有包放行 |
| `config_pass_xms_permission` | 3 | `com.android.keyguard` / `com.xiaomi.mipushdemo` / `com.os.callservice` | 免 XMS 鉴权 |

⇒ **音乐包只在 miniwindow 白名单、不在 immerse 豁免名单** → 横屏全屏视频时 100% 命中 `showImmerseIsland==true` 分支。

### 2.3 完整因果链（Q1+Q2 一并）

```
【触发】isLandscape(ctx) && windowState.getTopAppImmerse() && !isHighPriorityApp(pkg)
   ↓                                  [DynamicIslandWindowView.java:2334]
showImmerseIsland(z2, data) → true    [WindowView.java:2328-2341]
   ↓
DynamicIslandParams.showImmerseIsland = true     [WindowView.java:295, 1189]
   ↓
handleAfterDispatch() →
    contentView.showImmerseIsland()                       [WindowView.java:1793]
    safeguardsController.delayCollapsedImmerseIsland(5L)  [WindowView.java:1794]
   ↓
【5 秒后】collapseImmerseIslands() 把大岛+小岛一起 addState(Hidden)
          [CollapseEventCoordinator.java:45-49, 日志 "collapse immerse small island"]
   ↓
smallIslandStateHandler.getCurrent() == null
   ↓
computeIslandRegion() → computeBigIslandOnlyRegion()    [EventCoordinator.java:843]
   ↓
【结果】
· 岛变沉浸态，canExpanded() = expanded && !showImmerseIsland = false → 结构上不可展开
· Region 只含大岛 → 小岛既不可见也不在命中区域内
· 状态栏岛宽/时钟让位也按单岛算
```

### 2.4 任务 2 推荐实现路径（精确 hook 签名）

| # | 优先级 | 目标类全名 | 精确签名（`DexMethod` 实证） | 时机 | 改什么 | 风险 |
|---|---|---|---|---|---|---|
| **L1** | **P0** | `miui.systemui.dynamicisland.window.DynamicIslandWindowView` | `showImmerseIsland(ZLcom/android/systemui/plugins/miui/dynamicisland/DynamicIslandData;)Z` | replace | **`return false`** | 低 |
| L2 | P2 | 同 | `isHighPriorityApp(Ljava/lang/String;)Z` | replace | `return true` | 低（备选，等价于白名单全放行） |
| L3 | P2 | `miui.systemui.dynamicisland.event.DynamicIslandEventCoordinator` | `computeIslandRegion()Landroid/graphics/Region;` | after | 合入 `computeBigWithSmallRegion` 结果 | 中（**治不了"看不见"**，只让能点到） |
| L4 | P2 | `miui.systemui.dynamicisland.window.DynamicIslandWindowViewController` | `applyTempHidden(ZZ)V` | before | 横屏时不设 tempHidden | 中 |
| **L5** | **P1** | — | 给音乐通知**补数据**：`extras.putBoolean("miui.focus.isFocus", true)` + `extras.putString("miui.focus.ticker", ...)` | 注入点 | 走正常链路，不用 hook 主 APK | 低 |

**P0 为什么选 L1（一句话）**：一步切断「横屏+沉浸 → 隐藏岛」的根因，`canExpanded()` 自动恢复为 `expanded`，双岛共存逻辑（`computeBigWithSmallRegion`）自然恢复。

**❌ 明确否决的方案**：hook `ConfigUtils.isLandscape(Context)` 恒 false。
副作用爆炸：桌面动画（`isAdaptDesktopAnimation`）、音量条（`MiuiVolumeDialogMotion` 4 处）、
控制中心（`MiuiControlsUiImpl` 2 处）、设备控制适配（`ControlAdapter`）全都会以为在竖屏。

### 2.5 三个必须知道的坑（同名不同签名）

| 方法名 | 有几种签名 | 要用哪个 |
|---|---|---|
| `showImmerseIsland` | **3 种** | ✅ `DynamicIslandWindowView.showImmerseIsland(Z, DynamicIslandData)Z`<br>❌ `DynamicIslandWindowState.showImmerseIsland()Ljava/lang/Runnable;`（调度器）<br>❌ `DynamicIslandContentView.showImmerseIsland()V`（执行动作） |
| `isTempHidden` | **4 种，分布在 3 个类** | 按需选，别按名字盲 hook |
| `showOnStatusBar` | 1 种 | `FocusUtils.showOnStatusBar(Lcom/android/systemui/statusbar/notification/ExpandedNotification;)Z` ← 参数是 **ExpandedNotification**，不是 NotificationEntry |

**ClassLoader 关键区分**：
- `FocusUtils` 在 **主 APK** ClassLoader → 用 `param.classLoader`
- `miui.systemui.dynamicisland.*` / `miui.systemui.notification.focus.*` 在 **插件** ClassLoader → 用三级策略（factory / dyn-loader / lazy）

---

## 3. 代码产物：app-superisland

### 3.1 已建成并构建通过

```
D:\自动上岛\app-superisland\            20 个文件
├─ build.gradle.kts                     miuix 0.9.4 + activity-compose 1.13.0 + libxposed compileOnly
├─ proguard-rules.pro
├─ src/main/AndroidManifest.xml
├─ src/main/java/com/auto/superisland/
│   ├─ App.kt  Config.kt  Log.kt
│   ├─ ui/ MainActivity.kt · UiKit.kt · AppTheme.kt · MiuixSettleEasing.kt
│   ├─ ui/home/HomeScreen.kt      ui/applist/AppListScreen.kt
│   ├─ ui/log/LogScreen.kt        ui/diag/DiagScreen.kt
│   └─ xposed/SuperIslandModule.kt        ← 当前是空实现（只有日志）
├─ src/main/res/values/{strings,themes}.xml
└─ src/main/resources/META-INF/xposed/{java_init.list, module.prop, scope.list}
```

### 3.2 构建验证（全部通过）

```
> Task :app-superisland:assembleRelease
BUILD SUCCESSFUL
产物：build/apk/superisland-0.1.0.apk   7,850,525 字节
```

| 检查项 | 结果 |
|---|---|
| xposed 三件套合并 | ✅ `java_init.list` → `com.auto.superisland.xposed.SuperIslandModule\n`<br>✅ `module.prop` → `minApiVersion=102\ntargetApiVersion=102\n`<br>✅ `scope.list` → `com.android.systemui\n`<br>三个文件：无 BOM、无 CR、纯 ASCII、末字节 `0x0A` |
| 入口类在 dex 里 | ✅ `Lcom.auto.superisland.xposed.SuperIslandModule; :: onPackageLoaded(...)` / `onPackageReady(...)` |
| libxposed 未被打包（compileOnly 生效） | ✅ `DexScan classes io/github/libxposed` **零命中**（只有 types 引用，无定义） |
| 包名 | ✅ `com.auto.superisland` |
| 桌面名 | ✅ `@string/app_name` = 超级岛 Pro |
| prefs 名 | ✅ `super_island` |
| 日志 tag | ✅ `SuperIsland` |
| 受保护目录未被改动 | ✅ `app/` `app-root/` `app-ledger/` `shared/` `build/build.ps1` 零改动 |

**miuix 仓库地址（实证）**：`https://github.com/compose-miuix-ui/miuix`（tag `v0.9.4`，Apache-2.0）。
用户提到的 `miuix-kotlin-multiplatform/miuix` 是旧组织，会 301 静默重定向。

### 3.3 待接入（本轮未做）

`SuperIslandModule.kt` 现在是**空 hook**，只有日志。下一步按 §1.5 与 §2.4 的表往里填：
- `FocusGateHook`（G1/G2/G3）
- `PluginLoader`（ClassLoader 三级策略）
- `MetroInjector`（M1~M4）
- `LandscapeHook`（L1）

---

## 4. 实证 / 推断 / 未真机验证 一览

### 4.1 【实证】—— 本轮实际从文件/APK 读到，可直接依赖

| # | 事实 | 证据位置 |
|---|---|---|
| 1 | 高德 8 dex 只有 classes4.dex 命中 6 个 `miui.focus.*` 字符串 | `DexScan strings` |
| 2 | 高德 `miui.focus.param` 引用点只有 `y28` / `i28` / `j28`，全是 `wearable.connect.sdk.IDevice` | `work/amap_c4/sources/defpackage/{y28,i28,j28}.java` |
| 3 | 高德 `y28` 的 16 字段 JSON **无 `param_island`** → 过不了 `hasIslandData()` | `y28.java:113-130` + `FocusNotifUtils.java:282-308` |
| 4 | 高德在小米手机（`Build.BRAND=XIAOMI`）上不注册 wearable 焦点卡 | `rv5.getConfig()` 的 `u61.g().contains("XIAOMI")` 分支 |
| 5 | 高德未集成岛 SDK；`Luv0;` 是空壳 | `DexMethod` owner=`^uv0` → 0 方法 |
| 6 | 高德地铁字段全链（`Trip.station_left` 等） | `work/amap_cls/{Trip,BusPath,BusPathSection,Station,RouteBusResultData}.java` |
| 7 | 高德地铁 = `BusPath.isSubway(mBusType)`，`mBusType ∈ {2,3,10}` | `BusPath.java:169` |
| 8 | 高德自己用 `station_left` 算"还有几站" | `StationDescOverlayView.java:137` |
| 9 | 百度 18 dex `miui.focus` **零命中** | `DexScan strings` |
| 10 | 百度未集成岛 SDK | `DexScan classes/strings` 零命中 |
| 11 | 百度 `OEMGuideData` 字段与需求 1:1 对齐，且被 titan 热修复插桩 | `work/baidu_cls/OEMGuideData.java`（`classes13.dex`） |
| 12 | 百度通知链 `SubwayRemindStrategy → ... → showNotification4BusRemind`（**在 classes13.dex**） | `classes13.dex` 反编译，`SubwayRemindStrategy.java:151-204` |
| 12b | 百度地铁通知**只有到站一次触发**，无"还有几站"（该语义在 TTS 里） | 同上，文案 `当前到站/下一站/可换乘` |
| 12c | 百度 `IBusOEMGuideListener.onBusNavMgs(OEMGuideData)V` 签名（`DexMethod` 确认） | `DexMethod classes13.dex "^(onBusNavMgs\|onNavEnd)$"` |
| 12d | 百度 `getRemainStopCountInStep()I` / `getTotalStopCountInStep()I` 存在 | `DexMethod classes13.dex` 实证 |
| 12e | 百度 3 个 Provider 只吐整数；`ARRIVAL_REMIND_ALARM` 是 `exported=False` | 3 个 Provider 反编译全文 |
| 13 | 百度 3 个 exported OEM Provider 只吐"是否在导航"整数 | manifest + 反编译 |
| 14 | 官方 31 包焦点白名单含高德排第一、无百度 | `aapt2 dump resources` |
| 15 | 自绘 13 包白名单两家都没有 | 同上 |
| 16 | `immerse_island_high_priority_apps` 只有 5 个，无音乐包 | 同上 |
| 17 | `miniwindow_media_whitelist` 10 个音乐包 | 同上 |
| 18 | `live_update_blacklist` 是空数组 | 同上 |
| 19 | `FocusTemplateKt.covert` 按 scene 查表，查不到返回 null → 丢弃 | `FocusTemplateKt.java:19-30` |
| 20 | v1 合法 scene/template key 共 15 个；`anniversary` 不在其中 | `FocusTemplateKt.java:36-56` |
| 21 | `@SceneName` 注解全包无反射读取，是无效代码 | 全包 grep `getAnnotation|sceneNames` |
| 22 | v3 通道完全不看 scene；官方自己写 `"scene":"template_v2"` | `TemplateFactoryV3.java` 零命中 + `flashlight/NotificationManager.java:54` |
| 23 | `FocusNotifPreHandler:1588` 的 `resetAllParam` 在 scene 判断**之前**无条件执行 | `FocusNotifPreHandler.java:1584-1601` |
| 24 | `hasPermission()` 是硬编码 `return true` | `FocusTemplate.java:471-473` |
| 25 | `TemplateBaseProgress` 布局无 `focus_subtitle`，无多段圆点容器 | `aapt2 dump xmltree` 实测 15 个 ID |
| 26 | 横屏真实机制是沉浸岛 + 5 秒折叠，不是"只允许一个岛" | `WindowView:2334/1787-1796`、`CollapseEventCoordinator:45-49` |
| 27 | `canExpanded()` = `expanded && !showImmerseIsland` → 沉浸态不可展开 | `WindowView.java:3895` |
| 28 | `showOnStatusBar` 第一关是 `mIsFocusNotification`，第二关是 ticker/rvBar | `FocusUtils.java:74-90` |
| 29 | libxposed 能 hook private final 方法（HyperIsland 真机已成功） | `SingleIslandDispatchHook.kt` hook 了 `computeBigIslandOnlyRegion` |
| 30 | 构建通过、APK 7,850,525 字节、三件套正确、compileOnly 生效 | 本轮构建日志 + 4 项验证命令 |

### 4.2 【推断】—— 由实证代码演绎，未运行验证

| # | 推断 | 依据 | 风险 |
|---|---|---|---|
| 1 | 用 `scene="carHailing"` + `TemplateBaseProgress` 能显示"线路名 + 还有N站 + 换乘提示" | `TemplateBaseProgress` 有 `title/content/desc1/desc2/progress` | 中（布局能力已实证，实际渲染未跑） |
| 2 | `progress` 是进度条百分比（0-100）而不是站数 | `< 0` 隐藏、`setMax(50)` 分段 | 中（`amap.md` §8 已列为首要真机验证项） |
| 3 | 注入 `miui.focus.param` + `param_island` 能让第三方通知上岛 | 准入 5 层链路已实证 + `hasIslandData` 要求 `param_island` | 中 |
| 4 | hook `showImmerseIsland` 恒 false 能恢复横屏双岛 | 因果链已闭合 | 中（可能存在未发现的第二条隐藏路径） |
| 5 | 给音乐补 `miui.focus.isFocus` + `ticker` 能让状态栏出现图标 | `showOnStatusBar` 的两个条件已实证 | 中（音乐走 MediaSession 而非通知，可能压根不查这条） |
| 6 | `com.miui.player` 因不在 `config_media_whitelist(20)` 导致 `statusBarIcon == null` | 未确认列表内容 | 高（**完全未验证**） |

### 4.3 【未真机验证】—— `adb devices` 为空，必须上真机确认

| # | 待验项 | 验证方法 |
|---|---|---|
| 1 | 注入后第三方通知是否真的上岛 | `adb shell dumpsys notification --noredact \| findstr miui.focus` |
| 2 | `progress` / `progressCount` 到底是进度条还是站数 | 先试 `progress=已过站数, progressCount=总站数`，把"还剩N站"放 `content` |
| 3 | `carHailing` 场景下的实际渲染效果 | 截图对比 `templateBaseProgressScene` |
| 4 | hook `showImmerseIsland` 后横屏双岛是否真的恢复 | 横屏播视频 + 放音乐，观察是否有两个岛 |
| 5 | 音乐岛在横屏下是否可点击展开 | 同上，点击测试 |
| 6 | 状态栏音乐图标是否出现 | 补 `isFocus` 后 `dumpsys statusbar` 观察 |
| 7 | `FocusUtils.showOnStatusBar` 的实际返回值 | hook 里打日志 |
| 8 | 高德/百度地铁导航时能否真的取到 `station_left` / `remainStopCount` | hook 数据方法打日志 |
| 9 | 百度 `OEMGuideData` 的 titan 插桩是否影响 hook | 先 hook setter 试 |
| 10 | LSPosed 是否能正常识别本模块 | 模块列表看 `com.auto.superisland` |

### 4.4 【未取得】—— 本轮确实没查到，如实记录

| # | 未取得项 | 下一步命令 |
|---|---|---|
| 1 | 高德公交/地铁 `TYPE_BUS_NAVI=1` 的 `notify(...)` 调用点 | AJX3 页面发起，`bundles.oajx` 71MB 编译态搜不到；需 hook `NotificationManager.notify` 运行时抓 |
| 2 | 高德 `BusRideRemindService` 类体 | manifest 注册了但 8 dex types 扫 0 命中，疑似热修复/残留声明 |
| 3 | 高德 `Trip.station_left` 的写入者 | POJO，极可能 native 回填；`fieldrefs.py` 按字段名反查 iget/iput |
| 4 | 百度 `IBusOEMGuideListener` 的**注册方**（`BusRemindManager.setOEMListener` 存在但未定位调用方）→ 若百度只在识别到华为 HiCar / 荣耀车机时才注册，普通小米手机上这条通道不通 | 见下面「双保险」 |
| 5 | 百度 `OpenControlAIDLService`（`classes11.dex`，exported=True，`com.baidu.map.permission.OPEN_CONTROL`）内部方法表 | `jadx --single-class com.baidu.baidumaps.cluster.service.OpenControlAIDLService apk/baidumap.apk` |
| 6 | 主 APK `config_media_whitelist`（20）的实际内容 | `aapt2 dump resources apk/MiuiSystemUI.apk \| findstr media_whitelist` |
| 7 | 横屏沉浸的第二条隐藏路径 | 需真机 hook 全链路打日志 |
| 8 | **所有运行时行为** | `adb devices` 为空，**零真机验证** |

> **百度取数的双保险**：Hook 点 1 = `IBusOEMGuideListener.onBusNavMgs`（干净但可能未注册）；
> Hook 点 2 = `SubwayRemindStrategy.doRemind`（**一定通**，因为地铁提醒本身就在跑）。
> 实施时先试 1，**无输出就切 2**。

---

## 5. 建议的执行顺序

| 阶段 | 内容 | 判据 | 依赖 |
|---|---|---|---|
| **S0** | 装 `superisland-0.1.0.apk` + LSPosed 勾选「系统界面」 | LSPosed 模块列表能看到 `com.auto.superisland`；logcat 有 `SuperIsland` 日志 | — |
| **S1** | 填 `FocusGateHook`（G1/G2/G3）+ `PluginLoader` 三级策略 | logcat 显示三个 hook 都 `ok`；诊断页显示绿 | S0 |
| **S2** | 填 `LandscapeHook`（L1）—— **优先做这个，改动最小、收益最直接** | 横屏播视频 + 音乐，两个岛都能看见、都能点开 | S1 |
| **S3** | 填 `MetroInjector`（M1/M2 高德先做） | 高德地铁导航时岛上出现「2号线 · 还有3站换乘4号线」 | S1 |
| **S4** | 补百度（M3/M4） | 百度地铁导航同上 | S3 |
| **S5** | 补 L5（音乐状态栏图标） | 横屏时状态栏也能看到音乐图标 | S2 |

**为什么 S2 排在 S3 前面**：横屏问题只需 1 个 hook 就能验证「模块是否真的能改系统行为」，
而地铁方案需要 5~6 个 hook 联动。先用 S2 打通链路，风险最低。

---

## 6. 五份详细报告索引

| 报告 | 内容 | 行数/大小 |
|---|---|---|
| [`amap.md`](amap.md) | 高德：XAPK 解包、8 dex 全扫、`y28`/`i28`/`j28` 源码全文、地铁数据链、通知入口、19 个 provider、hook 建议 | 1405 行 / 92 KB |
| [`baidu.md`](baidu.md) | 百度：18 dex 全扫零命中、`OEMGuideData` 全文、`subwayremind` 包、通知链、3 个 OEM Provider、高德 vs 百度对照 | ~93 KB |
| [`scene.md`](scene.md) | scene 协议：15 个合法 key、`anniversary` 坑、`@SceneName` 无效、v1/v3 分通道、`TemplateBaseProgress` 布局 15 个 ID、推荐排序 | 1097 行 / 63 KB |
| [`landscape.md`](landscape.md) | 横屏：沉浸岛机制、`canExpanded` 结构禁用、白名单矩阵（21 包 × 5 名单）、`showOnStatusBar` 全文、4 个精确签名、3 个坑 | 916 行 / 79 KB |
| [`miuix.md`](miuix.md) | miuix：真实仓库地址、0.9.4 API 清单（`jar tf`+`javap`）、组件用法、Gradle 版本锁定、6 类常见坑、构建验证 | 43 KB |

**辅助产物**：
- `work/amap_cls/` — 高德 11 个关键类的反编译产物
- `work/baidu_cls/OEMGuideData.java` — 百度核心 DTO 全文
- `work/amap_dex/` `work/baidu_dex/` — 拆分的 dex（快速扫描用）
- `docs/metro/_scratch/` — 子 agent 的辅助脚本（`amap_scan.py` 有 `refs` 能力、`fieldrefs.py` 按字段名反查 iget/iput）
