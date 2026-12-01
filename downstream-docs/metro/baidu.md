> [共用] 百度地图地铁导航上岛分析（本机 APK 静态实证）：miui.focus 零命中、OEMGuideData 数据源、通知构建链。

# 百度地图（com.baidu.BaiduMap）地铁导航上岛分析

> 分析 agent：B（分包：百度地图）
> 目标：百度地图地铁/公交导航 → 小米超级岛（HyperOS Dynamic Island）上岛可行性
> 环境：Windows + PowerShell 7，无真机（`adb devices` 长期为空），全部结论**未真机验证**
> 分析对象：`D:\自动上岛\apk\baidumap.apk`（206576488 字节，18 dex）

---

## 0. 结论速览

| # | 问题 | 结论 | 实证/推断 | 证据位置 |
|---|---|---|---|---|
| Q1 | 地铁导航通知 extras 有没有 `miui.focus.param`？ | **没有。18 个 dex 全扫 `miui\.focus` 零命中**，百度从未集成小米焦点通知/超级岛协议 | 【实证】 | §2 |
| Q2 | 有没有集成小米超级岛 SDK？ | **没有。** `com.xiaomi.island.sdk` / `showRawParamV2` / `hasFocusPermission` / `island` 类名全部零命中；`uv0/` 前缀类只有 2 个且与岛无关 | 【实证】 | §3 |
| Q3 | 地铁数据从哪取最稳？ | **`OEMGuideData`**（`com.baidu.baidumaps.route.busnavi.OEMGuideData`）是百度**主动为 OEM 车机/系统预留**的地铁导航数据 DTO，字段直接对齐上岛需求：`lineName` / `stationName` / `remainStopCount` / `isSubWay` / `isTransfer` / `transferNameDesc` / `status` | 【实证】类与字段；【推断】运行时取值 | §4 |
| Q4 | 通知构建入口在哪？ | `SubwayRemindStrategy.doRemind` → `doArriveStationRemind` → `BusRemindNewAction.notify4SubwayRemind` → `BusNotificationUtil.showNotification4BusRemind` → `NotificationManager.notify(BUS_REMIND_NOTIFY_ID=2131558722, …)` | 【实证】 | §5 |
| Q5 | ContentProvider / 广播 / 其它数据通道 | 3 个 **exported** OEM Provider（华为 / 荣耀 / Magic）但只吐"是否在导航"一个整数；广播 `com.baidu.android.route.action.ARRIVAL_REMIND_ALARM` 是 exported=False 的自家闹钟；`content://statusbar.notification` 出现在 classes6.dex（小米推送 SDK 侧，非岛协议） | 【实证】 | §6 |
| — | 官方焦点通知包白名单 | **百度不在任何名单里**：`config_canShowFocusPackages`(31 包) 无百度、`config_canShowCustomFocusPackages`(13 包) 无百度；高德 `com.autonavi.minimap` 在 31 包名单第一位 | 【实证】（lead 用 aapt2 从 MIUISystemUIPlugin.apk 读出） | §2.3 |

### 一句话结论

> **百度地铁上岛，百度自己一条代码都没写过；但百度给 OEM 车机留了现成的 `OEMGuideData` 全套字段。**
> 所以我们既不需要去啃它的地铁爬虫，也不需要伪造通知图标 —— 直接 hook `IBusOEMGuideListener.onBusNavMgs`
> （或 `SubwayRemindStrategy.doRemind`）拿到结构化数据，**再自己发一条常驻通知携带 `miui.focus.param`**，是最短路径。

> ⚠️ 重要修正（§5.3 实证）：**不能复用百度自己的地铁通知**。
> 百度现有通知只在 `ARRIVE_STATION`（到站那一瞬）触发一次，文案是「当前到站XX站」，
> 而超级岛要的是「全程常驻 + 实时进度」，**时机形态完全不匹配** → 必须我们自己发通知、自己控生命周期。
> 详见 §5.3 与 §7.1 方案对比。

---

## 1. APK 基本信息

| 项 | 值 | 来源 |
|---|---|---|
| 包名 | `com.baidu.BaiduMap` | manifest |
| 文件大小 | 206576488 字节 | `Get-Item` |
| 形态 | 标准单 APK（非 XAPK、非 split） | zipfile 列条目 |
| dex 数量 | **18 个** | zipfile |
| zip 条目数 | 23870 | zipfile |
| `AndroidManifest.xml` | 380576 字节（二进制 AXML） | zipfile |
| `resources.arsc` | 9404840 字节 | zipfile |
| 加固 | 百度自研 **Titan** 运行时（`com.baidu.titan.sdk.runtime.*`，每个类都有 `$ic` / `Interceptable` 拦截桩） | jadx 反编译产物 |

### 18 个 dex 及大小

```
classes.dex     9224308      classes10.dex     621488
classes2.dex   10462872      classes11.dex   10972748
classes3.dex    9948792      classes12.dex   11388616
classes4.dex    8545720      classes13.dex   12012088
classes5.dex    9012572      classes14.dex    7375024
classes6.dex    9632600      classes15.dex   10126864
classes7.dex   11024760      classes16.dex   11611804
classes8.dex   10070064      classes17.dex   11248976
classes9.dex    9850940      classes18.dex   10235144
```

### 关键 dex 分工（本次分析实证）

| dex | 承载内容 |
|---|---|
| `classes12.dex` | 地图业务主模块：`poi.page.subwaystation.*`（地铁站详情 UI）、`route.bus.bean.*`（公交/地铁路径 bean）、`route.bus.duhelper.subwayremind.*`（地铁提醒 UI）、`base.util.BMNotificationBuilder` |
| `classes13.dex` | **公交/地铁导航 + 提醒核心**：`route.busnavi.*`（含 `OEMGuideData`、`IBusOEMGuideListener`、`OEMUtil`）、`route.bus.reminder.*`（`BusRemindManager`、`BusRemindConst`、`BusNaviForegroundService`、`BusArrivalRemindReceiver`）、`route.bus.reminder.strategy.SubwayRemindStrategy`、`route.bus.position.data.*`（`RouteCache`、`BusSolutionBindData`、`SubwayRemindDataUtil`） |
| `classes14/15.dex` | protobuf 实体：`com.baidu.entity.pb.Bus$Routes$Legs$Steps$Step$Vehicle`、`Subways`、`Tmr$…SubwayRecognitionResult` |
| `classes16.dex` | `com.baidu.navisdk.*`（驾车导航 SDK） |
| `classes17.dex` | `com.baidu.platform.comapi.*`（地图引擎 comapi） |

### 生态集成（佐证"深度合作"范围仅限登录/推送，不含超级岛）

```
service   com.baidu.sofire.push.MIUIPushActivity
receiver  com.baidu.android.pushservice.PushPatchMessageReceiver  → com.xiaomi.mipush.RECEIVE_MESSAGE / MESSAGE_ARRIVED / ERROR
service   com.xiaomi.push.service.XMPushService
service   com.xiaomi.mipush.sdk.MessageHandleService
service   com.baidu.android.pushservice.ach.service.CloudSettingsService → miui.action.CLOUD_BACKUP_SETTINGS / CLOUD_RESTORE_SETTINGS
activity  com.baidu.sapi2.activity.social.XiaomiSSOLoginActivity
```

**读法**：百度与小米的集成点 = **小米推送 + 小米登录 SSO + 小米云备份**，全部是账号/推送层。
**没有一条**属于超级岛/焦点通知。这与 §2 的零命中互相印证。

---

## 2. Q1：地铁导航通知 extras 里有没有 `miui.focus.param`？

### 2.1 结论：**没有。零命中。**【实证】

### 2.2 实证命令与输出

```powershell
cd D:\自动上岛\tools
java DexScan.java strings "..\apk\baidumap.apk" "miui\.focus" > "..\work\baidu_scan_focus.txt" 2>$null
Get-Content "..\work\baidu_scan_focus.txt"
```

实际输出（stdout 完全为空，只有 stderr 的进度行）：

```
=== stdout ===
=== stderr ===
java : [*] baidumap.apk -> 18 dex
=== lines: 0 ===
```

补充：用同一把尺子扫 `param_island|param_v2|param_v3|islandProperty`（岛上岛参数键族）：

```powershell
java DexScan.java strings "..\apk\baidumap.apk" "param_island|param_v2|param_v3|islandProperty" > "..\work\baidu_param.txt" 2>$null
Get-Content "..\work\baidu_param.txt"
```

```
=== param hits ===
=== count: 0 ===
```

**两个关键键族全零命中。** 这不是"没扫到"，因为同一套工具在同一文件上对 `miui`（宽松）能扫出 20+ 条：

```powershell
java DexScan.java strings "..\apk\baidumap.apk" "miui" 2>$null | Select-Object -First 25
```

```
classes.dex	ro.miui.ui.version.name
classes11.dex	com.miui.deviceid
classes11.dex	miui.intent.action.LOCATION_CHANGED
classes15.dex	&miui=
classes16.dex	com.miui.securitycenter
classes16.dex	miui.intent.action.APP_PERM_EDITOR
classes17.dex	miui.os.MiuiInit
classes18.dex	ro.miui.notch
classes2.dex	com.miui.zeus.mimo.sdk.BuildConfig
...
```

**读法**：百度确实做了 MIUI 适配（读取 `ro.miui.ui.version.name`、跳转 `miui.intent.action.APP_PERM_EDITOR`、判断 `ro.miui.notch` 刘海屏、判断 `miui.os.MiuiInit` 是否小米设备），
但**适配层次停留在"权限页跳转 / 刘海避让 / 设备识别"，完全没有触及焦点通知**。
这是「有适配、但没适配超级岛」的强证据——比单纯"没扫到"更有说服力。

### 2.3 旁证：官方焦点通知包白名单里也没有百度

lead 用 aapt2 从 `MIUISystemUIPlugin.apk` 的 `resources.arsc` 读出：

```powershell
$f="$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0\aapt2.exe"
& $f dump resources "apk\MIUISystemUIPlugin.apk" | Select-String -Pattern 'config_canShowFocusPackages|config_canShowCustomFocusPackages' -Context 0,12
```

```
resource 0x7f030012 array/config_canShowFocusPackages
    () (array) size=31
      ["com.autonavi.minimap", "com.sankuai.meituan", "com.sankuai.meituan.takeoutnew", "me.ele",
       "com.eg.android.AlipayGphone", "com.xiaomi.smarthome", "com.android.calendar", "com.xiaomi.calendar",
       "com.android.soundrecorder", "com.android.deskclock", "com.android.mms", "com.android.settings",
       "com.android.incallui", "com.android.server.telecom", "com.miui.personalassistant", "com.xiaomi.xmsf",
       "com.xiaomi.mipushdemo", "com.miui.securitycenter", "com.dianping.v1", "com.jingyao.easybike",
       "com.xiaoai.aireco", "com.sdu.didi.psnger", "com.cainiao.wireless", "com.mi.health",
       "com.miui.weather2", "com.mipay.wallet", "com.android.keyguard", "com.miui.guardprovider",
       "com.miui.mishare.connectivity", "miui.systemui.plugin", "com.miui.voiceassist"]

resource 0x7f030011 array/config_canShowCustomFocusPackages
    () (array) size=13
      ["com.android.incallui", "com.miui.personalassistant", "com.android.keyguard", "com.xiaoai.aireco",
       "com.miui.mishare.connectivity", "com.android.updater", "com.xiaomi.aicr", "com.xiaomi.incallui",
       "com.miui.securitycenter", "com.miui.tsmclient", "com.xiaomi.mihomemanager", "com.xiaomi.voiceassistant",
       "com.miui.voiceassist"]
```

**对比结论**：

| 名单 | 包数 | 有高德 | 有百度 | 性质 |
|---|---|---|---|---|
| `config_canShowFocusPackages` | 31 | ✅ `com.autonavi.minimap`（第一位） | ❌ | 由 `NotificationSettingsManager.canShowFocus(Context,String)` 读取，**但插件内零调用** → 不是真闸门 |
| `config_canShowCustomFocusPackages` | 13 | ❌ | ❌ | 自绘 rv 路径的真闸门（`canCustomFocus`） |

同属出行/生活服务的 美团 / 饿了么 / 滴滴(`com.sdu.didi.psnger`) / 哈啰(`com.jingyao.easybike`) 都在 31 包名单里，
**唯独漏了百度地图** → 说明这份名单是「已谈妥适配的 App 清单」，百度没有谈。

### 2.4 但这不影响我们：纯 JSON 路径默认放行

关键区分（务必不要误判）：

- `miui.focus.rv`（自绘 RemoteViews）→ 走 `canCustomFocus` → 必须在 13 包名单 → **百度不在，会被拦**
- `miui.focus.param`（纯 JSON）→ 准入闸门是 `FocusNotifUtils.canShowFocus` → 读 prefs `<pkg>_focus`，**未设置返回 `-1`，`-1 != 0` → 默认放行**

⇒ **百度照样能上岛，只是它自己没实现。** 这正是我们这个模块的存在价值。

### 2.5 官方 `scene` 只认 15 个 key（写别的直接丢弃）

lead 实证自 `capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\template\FocusTemplateKt.java`：

```java
public static final FocusTemplate covert(JSONObject focusParam, boolean z2) {
    String strOptString = focusParam.optString(Const.Param.SCENE);
    initTemplateMap();
    c cVar = templateMaps.get(strOptString);       // ★ 按 scene 查表
    if (cVar == null || ...) return null;          // ★ 查不到 → null → 不上岛
    return (FocusTemplate) constructor.newInstance(focusParam);
}
```

合法 15 个 key：
```
templateBaseScene / smartHomeAlert / sos / missedCalls / templateBaseProgressScene / carHailing /
events / templateBaseRevertScene / verifyCode / recorder / alarm / timer /
templateBaseRevertProgressScene / foodDelivery / templateBaseRevertOversizeScene
```

注意：`anniversary` **不在** map 里（虽然 `Const.Scene` 有它）。
**地铁推荐用 `carHailing`**（映射 `TemplateBaseProgress`，有 `progress` / `progressCount` / `showSmallIcon`，且 `FocusTemplate:141` 会给 carHailing 自动 `updatable=true`）。

`TemplateBaseProgress.java:33-35` 实证可用字段：
```java
this.progress      = param.optInt("progress", -1);
this.progressCount = param.optInt(Const.Param.PROGRESS_COUNT, 1);   // "progressCount"
this.showSmallIcon = param.optBoolean(Const.Param.SHOW_SMALL_ICON, true);
```
加父类 `title / content / desc1 / desc2`。

---

## 3. Q2：是否集成小米超级岛 SDK

### 3.1 结论：**没有。所有 SDK 特征全部零命中。**【实证】

### 3.2 实证命令与输出

```powershell
cd D:\自动上岛\tools

# ① 特征字符串
java DexScan.java strings "..\apk\baidumap.apk" "statusbar\.notification|xiaomi\.island|canShowFocus|showRawParamV2|hasFocusPermission|buildParamV2|showParam" > "..\work\baidu_sdk.txt" 2>$null
Get-Content "..\work\baidu_sdk.txt"
```

```
classes11.dex	,showParamObj:
classes14.dex	showParam_
classes14.dex	showParams_
classes6.dex	content://statusbar.notification
classes9.dex	orderJsonObject.optString("showParam")
classes9.dex	showParam
```

```powershell
# ② 扩展岛特征
java DexScan.java strings "..\apk\baidumap.apk" "xiaomi\.island|focus\.param|focus\.rv|isFocusNotification|FocusNotification|hyperisland|HyperIsland" 2>$null
```

```
（无输出）
```

```powershell
# ③ uv0 前缀类（R8 混淆 SDK 常见前缀）
java DexScan.java classes "..\apk\baidumap.apk" "^Luv0/" 2>$null | Select-Object -First 10
```

```
classes9.dex	Luv0/a;
classes9.dex	Luv0/b;
```

```powershell
# ④ island 类名（宽松）
java DexScan.java classes "..\apk\baidumap.apk" "island|Island" 2>$null
```

```
（无输出，count = 0）
```

### 3.3 逐条判读

| 特征 | 命中 | 判读 |
|---|---|---|
| `miui.focus` / `focus.param` / `focus.rv` / `isFocus` | **0** | 决定性否定 |
| `com.xiaomi.island.sdk` / `hyperisland` | **0** | 无岛 SDK |
| `showRawParamV2` / `hasFocusPermission` / `buildParamV2` | **0** | 无岛 SDK API |
| `canShowFocus` / `isFocusNotification` / `FocusNotification*` | **0** | 无焦点通知类 |
| `island|Island` 作为类名 | **0** | 无岛相关类 |
| `Luv0/a;` `Luv0/b;` | 2 个 | ⚠️ **不是岛 SDK**：`uv0` 只是 R8 在 classes9 里顺手起的短包名，全包仅 2 个类，且无岛相关字符串/方法引用 |
| `showParam` / `showParamObj` / `showParams_` | 5 条 | ⚠️ **不是岛 SDK**：`showParam` 来自 `orderJsonObject.optString("showParam")`——**订单/打车业务**的 JSON 字段（classes9 = 打车/订单域），与岛无关 |
| `content://statusbar.notification` | 1 条（**classes6.dex**） | ⚠️ **需澄清**：这是小米推送 SDK / 通知栏读写的 Uri，`DexScan classof` 在该 dex 上未能定位到引用类。它**不等于**集成焦点通知——若真集成，同 dex 内必然出现 `miui.focus.param` 等键，而 §2 已证其零命中 |

### 3.4 结论

**百度地图没有集成小米超级岛 SDK，一行都没有。**【实证】
`statusbar.notification` 那条孤立 Uri 属于推送/通知栏通用能力（小米推送 SDK 的常规访问面），
**不是岛协议**：因为岛协议必须携带 `miui.focus.param` / `miui.focus.rv` / `miui.focus.isFocus` 等键，而这些键在 18 个 dex 里**一条都不存在**。

> 补证命令（未取得，留作下一步）：
> ```powershell
> java DexScan.java classof "..\work\baidu_dex\classes6.dex" "statusbar.notification" 2>$null
> # 本次跑出空输出；DexScan 未实现 classof 分支（源码 L185-197 只有 strings/types/classes/methods）
> # 改用：
> cd D:\自动上岛\capture; py -3 dexrefs2.py "D:\自动上岛\apk\baidumap.apk" classes6.dex "statusbar" "content://statusbar.notification"
> ```

---

## 4. Q3：★ 地铁数据源（类名 + 方法名 + 字段名）

### 4.1 最重要的发现：`OEMGuideData` —— 百度给 OEM 预留的地铁导航 DTO

**这是本次分析的最高价值产出。**

```powershell
cd D:\自动上岛
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.OEMGuideData "apk\baidumap.apk" -d work\bd_oemd
```

`work\bd_oemd\sources\com\baidu\baidumaps\route\busnavi\OEMGuideData.java` 全文（字段部分）：

```java
package com.baidu.baidumaps.route.busnavi;

public class OEMGuideData {
    public static final int END             = 0;
    public static final int START           = 1;
    public static final int NAVI_TRAN       = 2;   // 换乘
    public static final int NAVI_WILL       = 3;   // 即将
    public static final int NAVI_WALK       = 4;   // 步行
    public static final int NAVI_END_STATION= 5;   // 终点站
    public static final int NAVI_NEXT_STATION=6;   // 下一站
    public static final int NAVI_WAIT_STATION=7;   // 候车站
    public static final int NAVI_YAW_STATION =8;

    public BusStationBean busStationBean;   // 当前绑定的站点 bean（见 §4.3）
    public String directionDesc;            // 方向描述
    public boolean isSubWay;                // ★ 是否地铁
    public boolean isTransfer;              // ★ 是否换乘
    public boolean isVibrate;
    public String lastLastLineName;         // 上上条线路名
    public String lastLastStationLineColor;
    public int    lastLastStationType;
    public String lastLineName;             // 上一条线路名
    public String lastStationLineColor;
    public int    lastStationType;
    public String lineName;                 // ★ 当前线路名
    public String lineNameColor;            // ★ 线路配色（可做岛徽标色）
    public String lineNameDesc;             // ★ 线路描述
    public String mExitPort;                // ★ 出站口
    public String naviStartDesc;
    public String remainStopCount;          // ★★ 还剩几站（String！不是 int）
    public String stationName;              // ★ 下一站名
    public int    status;                   // ★ 状态机，取上面 END/START/NAVI_* 常量
    public String transferNameDesc;         // ★ 换乘描述
    public String waiteTime;                // 等待时间
    public String walkToEndDesc;
    public String willDesc;                 // ★ "即将到站"类文案
    public String willStationNameDesc;      // ★ 即将到达的站名
}
```

`toString()` 实证存在（classes13.dex 字符串常量）：

```
classes13.dex	OEMGuideData{status=
classes13.dex	, remainStopCount='
```

**为什么这是最佳数据源：**

1. **字段完全对齐上岛需求** —— `lineName`(标题) / `stationName`(下一站) / `remainStopCount`(还剩几站) / `isTransfer`+`transferNameDesc`(换乘) / `status`(到站/即将/换乘状态机) / `lineNameColor`(徽标色)
2. **百度是主动设计成给外部系统消费的** —— 类名 `OEM`、接口名 `IBusOEMGuideListener`、常量 `END`/`START`/`NAVI_TRAN` 全是给车机/系统对接用的语义，**不是内部 UI 模型**
3. **它是"已加工"的成品文案** —— `willDesc` / `willStationNameDesc` / `transferNameDesc` / `naviStartDesc` 都是**已经拼好的中文串**，我们不用自己算"还有几站换乘"，直接读
4. **String 类型的 `remainStopCount`** 虽然不便于算进度百分比，但可直接显示

### 4.2 `IBusOEMGuideListener` —— 唯一的 OEM 回调接口（★ 最干净的 hook 点）

```powershell
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.IBusOEMGuideListener "apk\baidumap.apk" -d work\bd_oeml
```

`work\bd_oeml\sources\com\baidu\baidumaps\route\busnavi\IBusOEMGuideListener.java` 全文：

```java
package com.baidu.baidumaps.route.busnavi;

public interface IBusOEMGuideListener extends a {
    void onBusNavMgs(OEMGuideData oEMGuideData);   // ★★ 地铁/公交导航数据回调
    void onNavEnd(boolean z14);                    // ★ 导航结束
    /* synthetic */ void recycle();
    /* synthetic */ void start();
    /* synthetic */ void start(Object obj);
}
```

精确签名（`DexMethod` 实测）：

```
Lcom.baidu.baidumaps.route.busnavi.IBusOEMGuideListener;  ::  onBusNavMgs(Lcom/baidu/baidumaps/route/busnavi/OEMGuideData;)V
```

**这是整个分析里最优的 hook 点**：接口只有一个方法，参数就是 §4.1 的完整 DTO。
hook `onBusNavMgs` 即可拿到 100% 结构化的地铁数据，**不需要 parse 任何 UI 文案，不需要反射挖字段**。

### 4.3 `BusStationBean` —— 站点 bean（含"还剩几站"的另一条路）

```powershell
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.bean.BusStationBean "apk\baidumap.apk" -d work\bd_bsb
```

`com.baidu.baidumaps.route.bus.bean.BusStationBean`（classes12.dex）实义字段全表：

| 字段 | 类型 | 含义 |
|---|---|---|
| `mName` | String | ★ 站点名 |
| `mNextStationName` | String | ★ 下一站名 |
| `mPreStationName` | String | 上一站名 |
| `mNextStationPUid` / `mNextStationUid` | String | 下一站 poi uid |
| `mPUid` / `mUid` | String | 本站 poi uid |
| `mStationIndexInRoute` | int | ★ 在整条路线中的站序 |
| `mStationIndexInStep` | int | 在本 step（本段）中的站序 |
| `mStepIndex` | int | ★ 所属 step 索引（区分步行/公交/地铁段） |
| `mRemainDisInStep` | int | ★ 本段剩余距离 |
| `mDistance2End` / `mDistance2Start` | int | 距终点/起点距离 |
| `mDisFromProject2Station` | int | 投影点到本站距离 |
| `mDistance2CurLocationProjectPoint` | int | 投影点距离 |
| `mIsSubway` | boolean | ★ 是否地铁站 |
| `mIsSubwayTransferStation` | boolean | ★★ 是否地铁换乘站 |
| `mIsNextSubwayStationTransfer` | boolean | ★ 下一站是否换乘 |
| `mIsNextSubwayStationUnderground` | boolean | 下一站是否地下 |
| `mIsUnderground` | boolean | 是否地下站 |
| `mIsSwitchStation` | boolean | 是否换乘站（通用） |
| `mIsInStationRange` | boolean | 是否在站内范围 |
| `mHasPassedForEta` | boolean | ETA 是否已过 |
| `mEntrancePort` / `mExitPort` | String | ★ 进站口 / 出站口 |
| `mBindStatus4DuHelper` | `BindStationStatus` | ★★ 绑站状态（见下） |
| `mRemindType` / `mStationType` / `mStationType4Remind` | int | 提醒类型 / 站点类型 |
| `mTransDistance` | int | 换乘距离 |
| `mDurationFromGetOnStation` | int | 上车后时长 |
| `mProjectPointIndex` / `mProjectX/Y` / `mX/Y` | int/double | 坐标 |

`BindStationStatus` 枚举（本站状态的权威来源）：

```java
public static final BindStationStatus UNKNOWN;
public static final BindStationStatus NEAR_STATION;              // 即将到站（推算）
public static final BindStationStatus NEXT_STATION;              // 下一站
public static final BindStationStatus ARRIVE_STATION;            // ★ 已到站
public static final BindStationStatus NEAR_STATION_BY_POSITION;  // 即将到站（定位）
public static final BindStationStatus NEXT_STATION_BY_POSITION;  // 下一站（定位）
public static final BindStationStatus ARRIVE_STATION_BY_POSITION;// ★ 已到站（定位）
public static BindStationStatus getStr(int) / valueOf(String) / values()
```

精确签名（`DexMethod` 实测，classes12.dex）：
```
Lcom.baidu.baidumaps.route.bus.bean.BusStationBean;  ::  getName()Ljava/lang/String;
Lcom.baidu.baidumaps.route.bus.bean.BusStationBean;  ::  getNextStationName()Ljava/lang/String;
Lcom.baidu.baidumaps.route.bus.bean.BusStationBean;  ::  getStationIndexInRoute()I
Lcom.baidu.baidumaps.route.bus.bean.BusStationBean;  ::  isSubwayTransferStation()Z
Lcom.baidu.baidumaps.route.bus.bean.BusStationBean;  ::  getBindStatus4DuHelper()Lcom/baidu/baidumaps/route/bus/bean/BusStationBean$BindStationStatus;
```

### 4.4 `BusSolutionBindData` —— "还剩几站"的数值权威

```powershell
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData "apk\baidumap.apk" -d work\bd_bsbd
```

`com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData`（classes13.dex）核心字段：

```java
public int    mRemainStopCountInStep;   // ★★ 本段还剩几站（int，可算进度条）
public int    mTotalStopCountInStep;    // ★★ 本段总站数（可算 progress=总-剩）
public int    mRemainDisInStep;         // 本段剩余距离
public int    mStepIndex;               // ★ 当前 step 索引
public int    mStepType;                // ★ step 类型（3=公交/地铁车行段，5/其他见下）
public int    mVehicleType;             // 交通工具类型
public BusStationBean mStationBean;             // ★ 当前站
public BusStationBean mWaitingStationBean;      // 候车站
public boolean mIsSubway;               // ★ 是否地铁
public boolean mIsWaitingStatus;        // ★ 是否候车中
public boolean mIsDeviation;            // 是否偏航
public boolean mIsEndpoint;             // 是否终点
public boolean mIsFinalStep;            // 是否最后一段
public int    mBindGeoIndex;
public Point  mProjectPoint;
```

精确签名（`DexMethod` 实测）：
```
Lcom.baidu.baidumaps.route.bus.position.data.BusSolutionBindData;  ::  getRemainStopCountInStep()I
Lcom.baidu.baidumaps.route.bus.position.data.BusSolutionBindData;  ::  getTotalStopCountInStep()I
```

`compare()` 里的自证日志（classes13.dex 字符串，实证该字段确实是核心状态量）：

```
preRemainStopCountInStep=... nextRemainStopCountInStep=...
preStepIdx=... nextStepIdx=...  preStepType=... nextStepType=...
preWaitingStatus=... nextWaitingStatus=...
```

**这是计算 `progress` / `progressCount` 的最佳来源**：
`progress = mTotalStopCountInStep - mRemainStopCountInStep`，`progressCount = mTotalStopCountInStep`。

### 4.5 `RouteCache` —— 路线数据容器

```
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getSubwayLine()Lcom/baidu/entity/pb/Tmr$TransportModeRecognitionResponse$RecognitionResult$SubwayRecognitionResult$SubwayLine;
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getTmrLineName()Ljava/lang/String;
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getTmrLineUid()Ljava/lang/String;
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  isRingSubway()Z
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getRoute()Lcom/baidu/entity/pb/Bus$Routes;
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getBusStationBeanList()Ljava/util/List;
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getBusStationListSize()I
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getBoardingStationList()Ljava/util/List;
Lcom.baidu.baidumaps.route.bus.position.data.RouteCache;  ::  getRouteLineGeoList()Ljava/util/List;
```

- `getTmrLineName()` → **直接给线路名**（TMR = Transport Mode Recognition，交通方式识别）
- `isRingSubway()` → 环线判断（环线时"剩几站"算法不同，见 `SubwayRemindDataUtil.getNextStationBean4RingSubway`）
- `getBusStationBeanList()` → 整条路线的站列表 → 可算总站数

### 4.6 换乘判断工具 `TmrUtil`（含换乘线路列表）

```
Lcom.baidu.baidumaps.route.bus.duhelper.subwayremind.TmrUtil;  ::  isTransferStation(ZLcom/baidu/entity/pb/Tmr$TransportModeRecognitionResponse$RecognitionResult$SubwayRecognitionResult$SubwayLine;I)Z
Lcom.baidu.baidumaps.route.bus.duhelper.subwayremind.TmrUtil;  ::  isTransferStation(Lcom/baidu/entity/pb/Tmr;I)Z
Lcom.baidu.baidumaps.route.bus.duhelper.subwayremind.TmrUtil;  ::  isRingSubway(Lcom/baidu/entity/pb/Tmr;)Z
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/TmrUtil;  ::  getTransferLineList(ZLcom/baidu/entity/pb/Tmr$TransportModeRecognitionResponse$RecognitionResult$SubwayRecognitionResult$SubwayLine;I)Ljava/util/List;
Lcom/baidu.baidumaps.route.bus.duhelper.subwayremind.TmrUtil;  ::  findStationIndexByPuid(...)
```

`getTransferLineList(...)` 返回 `List<TransferLine>`，每项有 `getName()` → **可直接拼"可换乘 4 号线、10 号线"**。

### 4.7 `TransferSubwayInfo`（换乘站的线路详情，含线路配色）

`DuHelperSubwayRemindAssistant.TransferSubwayInfo`（classes13.dex）：

```java
public static class TransferSubwayInfo {
    public List<Integer> mGeoList;      // 线路几何
    public String mLineColor;           // ★ 线路颜色
    public String mLineName;            // ★ 线路名
    public List<Station> mStationList;  // ★ 该线全部站点
    public static class Station {
        public int mLatitude;
        public int mLongitude;
        public String mStationName;     // ★ 站名
    }
}
```

### 4.8 地铁提醒主控类 `DuHelperSubwayRemindAssistant`（地铁场景总入口）

```powershell
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.duhelper.DuHelperSubwayRemindAssistant "apk\baidumap.apk" -d work\bd_dsra
# → 57181 字节，反编译成功
```

`com.baidu.baidumaps.route.busnavi.duhelper.DuHelperSubwayRemindAssistant implements BMEventBus.OnEvent`（classes13.dex）关键字段：

```java
public static final String TAG = "DuHelperSubwayRemindAssistant";
public BusNaviLaunchType mBusNaviLaunchType;
public BusPositionCache   mBusPositionCache;
public String  mFirstBindStationName;
public String  mLastBindStationName;         // ★ 上次绑定站名（去重用）
public BusStationBean.BindStationStatus mLastBindStationStatus;  // ★ 上次绑站状态
public SubwayRemindAssistantListener mListener;
public volatile int    mRouteIndex;
public String  mSessionId;
public String  mSubwayLineColor;             // ★ 线路配色
public String  mSubwayLineName;              // ★★ 当前地铁线路名
public Tmr     mTmr;                          // ★ TMR 识别结果（含 SubwayLine）
public volatile boolean mIsGoDirectionConfirmed;  // 方向是否已确认
public boolean mIsRingLine;                  // ★ 是否环线
public boolean mIsFirstBindData;
public boolean mIsMock;
public ConcurrentHashMap<String, List<TransferSubwayInfo>> mTransferSubwayHashMap;
public CopyOnWriteArraySet<String> mOnBsdSearchStationSet;
```

`mSubwayLineName` 的赋值点（实证，line 839）：

```java
this.mSubwayLineName = this.mTmr.getResponse()
        .getRecognitionResult()
        .getSubwayRecognitionResult()
        .getLine()
        .getName();
this.mIsRingLine = TmrUtil.isRingSubway(tmr);
```

**`SubwayRemindAssistantListener` 接口（地铁场景的完整事件集，★★ 极佳 hook 目标）：**

```java
public interface SubwayRemindAssistantListener {
    boolean onArriveTransferStation(boolean z14, BusStationBean busStationBean, GoDirection goDirection);  // ★ 到达换乘站
    boolean onBindDataChanged(boolean z14, BusNaviConst.BindDataStatus bindDataStatus,
                              BusSolutionBindData busSolutionBindData, GoDirection goDirection);          // ★★ 绑定数据变化（每次位置更新）
    boolean onDataParseOk(String str, String str2, BusPositionCache busPositionCache, GoDirection goDirection); // ★ TMR 解析成功
    boolean onDeviation(GoDirection goDirection);                                                          // 偏航
    void    onGetSubwayListOfTransStation(String str, String str2, List<TransferSubwayInfo> list);          // ★ 拿到换乘站线路列表
    boolean onLeaveTransferStation(boolean z14, boolean z15, String str, String str2,
                                   String str3, String str4, GoDirection goDirection);                      // ★ 离开换乘站
}
```

`GoDirection` 枚举：`GoBackward` / `GoForward` / `UnKnown`（`mValue` int，`getStr(int)`）。

**`onBindDataChanged` 是 subwayremind 链路上最高频、信息最全的回调**：
`busSolutionBindData` 直接给 `mRemainStopCountInStep` / `mStationBean` / `mIsSubway`，`bindDataStatus` 给状态机。
**它比 `IBusOEMGuideListener.onBusNavMgs` 更底层、更实时，但需要自己拼文案。**

### 4.9 `subwayremind` 包（提醒 UI 层，classes12.dex）

```powershell
java DexScan.java classes "..\apk\baidumap.apk" "subway|Subway|metro|Metro" 2>$null
# 共 221 条，分布在 classes12/13/14/15/17.dex
```

`com.baidu.baidumaps.route.bus.duhelper.subwayremind.*`（classes12.dex，UI/选择页）：

```
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/BusStationChoosePage;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/BusStationChoosePage$1..$4;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/BusStationChoosePage$MyBinaryAsyncHttpHandler;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/BusStationChoosePage$StationListener;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayLeftAdapter;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayLeftAdapter$ItemClickListener;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayRightAdapter;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayRightAdapter$ItemClickListener;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayRemindCardHelper;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayRemindCardHelper$SubwayRemindCardListener;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayRemindCardView;
Lcom/baidu/baidumaps/route/bus/duhelper/subwayremind/SubwayRemindCardView2;
```

> ⚠️ 纠正：`subwayremind` 的**业务核心**（`DuHelperSubwayRemindAssistant`、`SubwayRemindStrategy`、`SubwayRemindDataUtil`、`TmrUtil`）在 **classes13.dex**，
> classes12.dex 里只有**选站 UI 和卡片视图**。上游 `lead` 给的分组把 UI 层当成了主模块，实际核心在 c13 —— 本报告以实测为准。

其余 subway 类分组（classes13.dex，核心域）：

```
# 定位/绑站策略
Lcom/baidu/baidumaps/route/bus/position/strategy/SubwayPositionStrategy;
Lcom/baidu/baidumaps/route/bus/position/strategy/SubwayPositionStrategy$GoDirection;
Lcom/baidu/baidumaps/route/bus/position/strategy/SubwayPositionStrategy$LeaveTransferStationEvent;
Lcom/baidu/baidumaps/route/bus/position/strategy/SubwayPositionStrategy$DeviationArgs;
# 位置缓存
Lcom/baidu/baidumaps/route/bus/position/data/SubwayRemindPositionCache;
Lcom/baidu/baidumaps/route/bus/position/data/SubwayRemindDataUtil;
Lcom/baidu/baidumaps/route/bus/position/data/RouteCacheCreator4SubwayRemind;
# 姿态识别（判断用户是否在地铁上）
Lcom/baidu/baidumaps/route/bus/position/subwayposture/ActivityRecognitionStrategy2;
Lcom/baidu/baidumaps/route/bus/position/subwayposture/UgcInfo2LocSdk;
Lcom/baidu/baidumaps/route/bus/position/subwayposture/ActivityStatus;
# 提醒策略
Lcom/baidu/baidumaps/route/bus/reminder/strategy/SubwayRemindStrategy;
# 统计
Lcom/baidu/baidumaps/route/bus/subwayremind/SubwayRemindStatistics;
# Mock 面板（★ 调试神器）
Lcom/baidu/baidumaps/route/bus/subwayremind/mock/SubwayRemindMockPanel;
Lcom/baidu/baidumaps/route/bus/subwayremind/mock/SubwayRemindMockPanelUtil;
Lcom/baidu/baidumaps/route/bus/subwayremind/mock/SubwayRemindMockStartView;
# 其他
Lcom/baidu/baidumaps/route/bus/subway/SubwayComHelper;
Lcom/baidu/baidumaps/route/subways/SubwayModel;
Lcom/baidu/baidumaps/route/subways/SubwayViewController;
Lcom/baidu/baidumaps/route/subways/SubwayViewController$StationModel;
Lcom/baidu/baidumaps/route/subways/SubwayViewController$ExchangeModel;
```

**`SubwayRemindMockPanel` / `SubwayRemindMockPanelUtil`** 是百度自带的**模拟测试面板** —— 可以在没有真实地铁行程时灌假数据，
**对无真机环境下的开发调试极有价值**（这是本次分析里对"未真机验证"最有用的补偿手段）。

### 4.10 其它 subway 相关类

**路径模型（classes12.dex）**
```
Lcom/baidu/baidumaps/route/bus/bean/BusSolutionDetailListItemBean;
Lcom/baidu/baidumaps/route/bus/bean/BusSolutionDetailListItemBean$SubwayPort;
Lcom/baidu/baidumaps/route/bus/bean/ResultRtbusBean;
Lcom/baidu/baidumaps/route/bus/bean/ResultRtbusBean$RtSubwayOperationTime;
```

**首页地铁卡片（classes12.dex）**
```
Lcom/baidu/baidumaps/route/bus/card/SubwayHomeCard;
Lcom/baidu/baidumaps/route/bus/card/SubwayHomeCard$Companion;
Lcom/baidu/baidumaps/route/bus/card/SubwayHomeCard$handler$1;
```

**站点详情（classes12.dex，纯 UI）**
```
Lcom/baidu/baidumaps/poi/page/subwaystation/SubwayStationDetailNewFragment;
Lcom/baidu/baidumaps/poi/page/subwaystation/SubwayStationDetailNewFragmentController;
Lcom/baidu/baidumaps/poi/page/subwaystation/SubwayStationDetailListAdapter;
Lcom/baidu/baidumaps/poi/page/subwaystation/widget/SubwayStationLineWidget;
Lcom/baidu/baidumaps/poi/page/subwaystation/widget/SubwayEntranceFlowView;
Lcom/baidu/baidumaps/poi/page/subwaystation/widget/SubwayStationIndoorFacilitiesFlowView;
```

**protobuf 实体（classes14/15/17.dex）**
```
Lcom/baidu/entity/pb/Subways$L$P;                       # 地铁线路/站点
Lcom/baidu/entity/pb/Subways$SwXmlattr;
Lcom/baidu/entity/pb/Bus$Routes$Legs$Steps$Step$Vehicle$SubwayPort;         # 进/出站口
Lcom/baidu/entity/pb/Bus$Routes$Legs$Steps$Step$Vehicle$SubwayCrowdedness;  # 拥挤度
Lcom/baidu/entity/pb/Tmr$TransportModeRecognitionResponse$RecognitionResult$SubwayRecognitionResult$SubwayLine;      # ★ TMR 识别出的线路
Lcom/baidu/entity/pb/Tmr$TransportModeRecognitionResponse$RecognitionResult$SubwayRecognitionResult$SubwayStation;   # ★ TMR 识别出的站点
Lcom/baidu/entity/pb/Tmr$TransportModeRecognitionResponse$RecognitionResult$SubwayRecognitionResult$SubwayStation$TransferLine;  # ★ 换乘线路
Lcom/baidu/platform/comapi/map/provider/EngineConst$SubwayVehicleKindType;
Lcom/baidu/mapframework/common/subwaycircle/SubwayCircleModel;
```

### 4.11 中文常量扫描（百度是国内 App，中文常量直存 dex）

```powershell
cd D:\自动上岛\tools
java DexScan.java strings "..\work\baidu_dex\classes13.dex" "换乘|下一站|还有" > "..\work\baidu_c13.txt" 2>$null
# 输出是 GBK，PowerShell 默认按 UTF-8 读会乱码，用下面方式解码：
$gbk=[System.Text.Encoding]::GetEncoding(936)
[System.IO.File]::ReadAllText("D:\自动上岛\work\baidu_c13.txt",$gbk)
```

**classes13.dex 实际命中（已解码）：**

```
推算站的下一站的 stepIndex=
推算站的下一站索引=
更新下一站站名为：
绑站状态:即将到站，下一站与推算站不在同一个Step，忽略
绑站状态：下一站
绑站状态：下一站，推算站的下一站与推算站不在同一个Step，忽略
,下一站:
,换乘
下一站
下一站:
下车换乘
可换乘
同站换乘
同站换乘， 换乘间隔
地铁站站播报换乘时，不播报提示音
少换乘
异站换乘
换乘
换乘,换乘间隔
换乘公交
换乘地铁
换乘大巴
换乘方案
换乘站
换乘轮渡
换乘铁路
无需换乘
是换乘站
站内换乘
，换乘间隔
```

**classes9.dex（打车/订单域）也有一批地铁相关的——说明打车场景会调地铁：**

```
onDeviation 未找到绑定站下车
下一站
开始进站识别
开始进站识别2
进站播报，进站提醒
进站需要先识别
```

**读法**：这些中文常量**全部是日志/播报文案，不是通知标题**。
百度地铁提醒的通知文案是**运行时用 `StringBuilder` 拼出来的**（见 §5.3 实证），
所以 `grep 中文常量` 只能证明"存在地铁播报逻辑"，**拿不到成品文案** —— 要拿文案必须 hook（§7）。

### 4.12 数据链全景图

```
【数据采集层】
  BMEventBus 位置事件
        │
        ▼
  BusPositionManager（位置→路线投影）
        │  BusPositionEvent
        ▼
  DuHelperSubwayRemindAssistant.handleBusPositionEvent(BusPositionEvent)   [classes13]
        │  ├─ mSubwayLineName = mTmr.getResponse().getRecognitionResult()
        │  │                     .getSubwayRecognitionResult().getLine().getName()   ← 线路名
        │  ├─ mIsRingLine = TmrUtil.isRingSubway(tmr)                                ← 环线
        │  └─ mBusPositionCache / SubwayRemindPositionCache
        ▼
  BusNaviUtil.getBindData(mRouteIndex) → BusSolutionBindData                [classes13]
        │  mStationBean (BusStationBean)
        │  mRemainStopCountInStep / mTotalStopCountInStep   ← 还剩几站/总站数
        │  mStepIndex / mStepType / mIsSubway / mIsWaitingStatus
        ▼
  BusRemindManager（单例，mRemindStrategy = SubwayRemindStrategy）          [classes13]
        │  isActive() / getRouteIndex() / getSessionId()
        ▼
【提醒决策层】
  BusRemindStrategyBase.doRemind(String, BusSolutionBindData, RouteCache, boolean, Bundle)
        │
        └── SubwayRemindStrategy.doRemind(...)                              [classes13]
              ├─ SubwayRemindDataUtil.doubleCheckStationIndexByUid(routeCache, bean)
              ├─ SubwayRemindDataUtil.getNextStationBean(routeCache, idx, isRing)
              ├─ TmrUtil.isTransferStation(...) / getTransferLineList(...)
              └─ 拼中文文案（见 §5.3）
                    ▼
              SubwayRemindStrategy.doArriveStationRemind(String, String[], String[], Z, Z)
                    ▼
【通知动作层】
  BusRemindNewAction.notify4SubwayRemind(String, String[], Bundle, String[], Z, Z, Z)  [classes13]
        │  bundle.putString("remind_content_one", strArr[0])
        │  bundle.putString("remind_content_two", strArr[1])
        │  bundle.putInt("remind_type", 200)
        │  bundle.putString("remind_state", "Remind_ongoing")
        ├─ BusRemindTtsUtil.playTTsContent(...)    ← TTS 播报
        ├─ BusRemindVibratorUtil.playVibrator(...)
        └─ BusNotificationUtil.showNotification4BusRemind(bundle, "")        [classes13]
                ▼
【通知构建层】
  BusNotificationUtil.createNotification4BusRemind(Bundle, String, String, String, String, String, Z)
        │  → BMNotificationBuilder (extends NotificationCompat.Builder)      [classes12]
        │  → notificationManager.notify(BusRemindConst.BUS_REMIND_NOTIFY_ID = 2131558722, n)
        ▼
【系统层】
  NotificationManagerService
        │
        ▼  ★ 我们的注入点（在此 Notification 的 extras 里塞 miui.focus.param）
  MiuiBaseNotifUtil.generateInnerNotifBean(StatusBarNotification)
        ▼
  FocusUtils.isFocusNotification(Notification)  ← 只看 miui.focus.isFocus / miui.focus.rv
        ▼
  小米超级岛
```

**并行的 OEM 通道（另一条更干净的路）：**

```
BusRemindManager.setOEMListener(IBusOEMGuideListener)      [classes13, line 1053]
        │  → busRemindStrategyBase.setOEMListener(listener)
        ▼
（百度内部根据导航状态组装）OEMGuideData                [classes13]
        │  lineName / stationName / remainStopCount / isSubWay / isTransfer / status / ...
        ▼
BusNaviUtil$UniqMessageWrap.onBusNavMgs(OEMGuideData)   ← 去重包装（equals 比较）
        │  MLog.d("testwatch", "OEMGuideData()：" + oEMGuideData.toString())
        │  FileLog.writeLog("OEM", "testwatch", ...)
        ▼
IBusOEMGuideListener.onBusNavMgs(OEMGuideData)          ← ★★ 最终回调（我们的最佳 hook 点）
        │
        └─ 实现类实例：u1.a（classes9.dex）→ this.f156574z.j(oEMGuideData)
```

---

## 5. Q4：通知构建入口与可 hook 点

### 5.1 通知 ID 与渠道（实证）

`com.baidu.baidumaps.route.bus.reminder.BusRemindConst`（classes13.dex）：

```java
public static final int BUS_REMIND_NOTIFY_ID      = 2131558722;   // ★ 常驻提醒通知 ID
public static final int BUS_REMIND_NOTIFY_TEMP_ID = 2131558732;   // 强提醒（3s 自动消失）

public static final String BUS_REMIND_KEY_CONTENT_ONE = "remind_content_one";   // ★ 标题
public static final String BUS_REMIND_KEY_CONTENT_TWO = "remind_content_two";   // ★ 内容
public static final String BUS_REMIND_KEY_STATE       = "remind_state";
public static final String BUS_REMIND_KEY_TYPE        = "remind_type";
public static final String BUS_REMIND_KEY_INDEX       = "bus_index";

public static final String BUS_REMIND_VALUE_STATE_ONGOING = "Remind_ongoing";   // ★ 进行中
public static final String BUS_REMIND_VALUE_STATE_START   = "Remind_start";
public static final String BUS_REMIND_VALUE_STATE_CLOSE   = "Remind_close";     // ★ 结束（用于 cancel）

public static final int REMIND_TYPE_DU_HELPER_SUBWAY_REMIND_NOTIFY = 200;       // ★ 地铁提醒类型
```

`BusNotificationUtil`（classes13.dex）：

```java
public static final String DEFAULT_CHANNEL_ID = "com.baidu.baidumap.Bus";   // ★ 通知渠道
public static final String BUS_NOTIFICATION_SOURCE_TAG = "bus";
```

**这两个 ID 都是 `2131558xxx` 区间 → 来自 `R.id` 资源，打包后固定**，可直接用于 `NotificationListenerService` 侧过滤。

### 5.2 前台服务（导航必备，实证自 manifest）

```
service   com.baidu.baidumaps.route.bus.reminder.BusNaviForegroundService   {'exported': False}   ← ★ 公交/地铁提醒前台服务
service   com.baidu.baidunavis.ForegroundService                            {}                      ← 驾车导航前台服务
service   com.baidu.baiduwalknavi.util.WbForegroundService                  {}                      ← 步行导航前台服务
service   com.baidu.baidumaps.cluster.service.OpenControlAIDLService        {'permission': 'com.baidu.map.permission.OPEN_CONTROL', 'exported': True}
```

`BusNaviForegroundService`（classes13.dex）关键常量与代码：

```java
public static final String BUS_REMIND_START_BSL_TITLE = "实时公交下车提醒";
public static final String BUS_REMIND_START_BSL_TTS   = "已开启下车提醒, 将提前1站和下车时提醒您";
public static final String BUS_REMIND_START_TTS       = "百度地图伴您出行, 将提前1站和下车时提醒您";
public static final String SUBWAY_REMIND_START_TTS    = "百度地图伴您出行, 将在每次地铁到站时提醒您";  // ★ 地铁文案
public static final String LAUNCH_TYPE_KEY            = "busNaviLaunchType";
public static final String TAG;   // = BusNaviForegroundService.class.getSimpleName()

private void tryStartForeground(String str, String str2) {
    Notification n = BusNotificationUtil.createNotification4BusRemind(
            bundle, str2, str, "", BusRemindConst.BUS_REMIND_VALUE_STATE_ONGOING,
            BusSolutionCache.getInstance().getBus() != null
                ? BusPbUtil.getBusNaviButtonTextArray(BusSolutionCache.getInstance().getBus())[0]
                : "到站提醒");
    if (n != null) {
        startForeground(BusRemindConst.BUS_REMIND_NOTIFY_ID, n);   // ★ 复用同一 ID
    }
}
```

**读法**：`BUS_REMIND_NOTIFY_ID` 既是 `startForeground` 的通知 ID，也是 `notify()` 的 ID ——
**这意味着地铁提醒通知天然是"前台服务常驻通知"，正好符合超级岛对 ongoing 的偏好**（`promotedOngoing` 路径）。

### 5.3 通知文案的真实生成处（比如"还有几站"到底怎么写的）

`SubwayRemindStrategy.doRemind(...)` 第 151-204 行（classes13.dex，**实证源码**）：

```java
if (i14 >= 0 && !TextUtils.isEmpty(name)
        && !TextUtils.equals(name, this.mLastRemindBindStationName)
        && bindStatus4DuHelper == BusStationBean.BindStationStatus.ARRIVE_STATION) {

    StringBuilder sb3 = ...;  // remind_content_one
    StringBuilder sb4 = ...;  // remind_content_two
    StringBuilder sb5 = ...;  // TTS[0]
    StringBuilder sb6 = ...;  // TTS[1]
    StringBuilder sb7 = ...;  // TTS[2]
    StringBuilder sb9 = ...;

    // ① 主标题："当前到站XX站"
    sb8.append("当前到站");
    sb8.append(name);
    if (!name.endsWith("站")) { sb8.append("站"); }
    sb3.append(sb8);
    sb5.append(sb8);

    if (z16) {   // isSequenceConfirmed
        // ② 下一站
        if (!TextUtils.isEmpty(str2)) {          // str2 = nextStationBean.getName()
            sb9.append("下一站");
            sb9.append(str2);
            if (!str2.endsWith("站")) { sb9.append("站"); }
        }
        sb6.append(sb9);   // TTS[1] = "下一站XX站"

        if (routeCache != null && routeCache.getSubwayLine() != null) {
            if (TmrUtil.isTransferStation(z15, routeCache.getSubwayLine(), i14)) {
                // ③ 换乘站：查可换乘线路
                List<TransferLine> transferLineList =
                        TmrUtil.getTransferLineList(z15, routeCache.getSubwayLine(), i14);
                if (transferLineList != null && transferLineList.size() > 0) {
                    sb7.append(name);
                    sb7.append("是换乘站");                        // TTS[2] = "XX是换乘站"
                    StringBuilder sb10 = new StringBuilder();
                    for (int i15 = 0; i15 < transferLineList.size(); i15++) {
                        if (i15 != 0) { sb10.append("，"); }
                        sb10.append(transferLineList.get(i15).getName());
                    }
                    if (!TextUtils.isEmpty(sb10.toString())) {
                        sb4.append("可换乘");
                        sb4.append(sb10);                          // ★ content_two = "可换乘4号线，10号线"
                        sb7.append(sb4);
                    }
                }
            } else {
                sb4.append(sb9);                                   // content_two = "下一站XX站"
            }
        }
    } else {
        sb4.append("百度地图伴您出行");
    }

    doArriveStationRemind(str,
            new String[]{sb3.toString(), sb4.toString()},        // ★ remind_content_one / two
            new String[]{sb5.toString(), sb6.toString(), sb7.toString()},  // TTS
            z16, bindStationBean.isUnderground());
    this.mLastRemindBindStationName = name;
}
```

**关键结论（★★ 对上岛方案影响极大）：**

1. **百度地铁提醒的通知文案里没有"还有几站"！**
   它只写「当前到站 XX 站」+「下一站 YY 站」/「可换乘 4 号线」。
   `还有 N 站` 这种量词百度**放在了 TTS 语音里**（`REMIND_TTS_WHEN_LAST_2_STATION = "请准备在2站后下车"`），**不在通知里**。

2. **通知只在 `ARRIVE_STATION`（到站瞬间）触发**，不是持续更新的。
   所以百度地铁提醒的现有通知形态是「**一次性到站播报**」，不是「**常驻进度条**」。

3. **⇒ 这意味着我们不能简单地"给百度现有通知加个 param"了事。**
   现有通知的出现时机（到站那一刻）和超级岛期望的形态（全程常驻、实时更新）**根本对不上**。
   **必须由我们自己的模块主动、周期性地从数据源取值并持续 push 通知**（见 §7）。

### 5.4 其它提醒类型与顽疾

`BusRemindConst` 里的提醒类型（证明百度有完整的状态机，但都服务于 TTS/弹窗，不是常驻通知）：

```java
REMIND_TYPE_NO_REMIND                  = 0;
REMIND_TYPE_WEAK_TRANS_BEFORE_TWO      = 100;   // 弱提醒：换乘前2站
REMIND_TYPE_WEAK_TRANS_FINAL           = 101;   // 弱提醒：换乘当前
REMIND_TYPE_WEAK_END_BEFORE_TWO        = 102;   // 弱提醒：终点前2站
REMIND_TYPE_WEAK_END_FINAL             = 103;
REMIND_TYPE_STRONG_TRANS               = 104;   // ★ 强提醒：换乘（全屏 Intent）
REMIND_TYPE_STRONG_END                 = 105;   // ★ 强提醒：终点
REMIND_TYPE_FIRST_STEP_WALK            = 106;
REMIND_TYPE_FIRST_STEP_BIKE            = 107;
REMIND_TYPE_SECOND_STEP                = 108;
REMIND_TYPE_FINISH_BY_NEAR_END         = 109;
REMIND_TYPE_FINISH_BY_EXCEPTION        = 110;
REMIND_TYPE_ETA_NOTIFY                 = 111;
REMIND_TYPE_WAITING_NOTIFY             = 112;
REMIND_TYPE_DEVIATION_NOTIFY           = 113;
REMIND_TYPE_NOTIFY_SETTING_DISABLE     = 114;
REMIND_TYPE_DU_HELPER_SUBWAY_REMIND_NOTIFY = 200;   // ★★ 地铁站站播报到站提醒
WEAK_FINAL_REMIND_TRIGGER_VALUE = 90;              // 触发阈值（百分比）
```

地铁站类型（`BUS_REMIND_STATION_TYPE_*`，用于判断"是哪一站"）：

```java
BUS_REMIND_STATION_TYPE_START            = 0;
BUS_REMIND_STATION_TYPE_END              = 1;
BUS_REMIND_STATION_TYPE_SWITCH           = 2;   // ★ 换乘站
BUS_REMIND_STATION_TYPE_MIDDLE           = 3;
BUS_REMIND_STATION_TYPE_BEFORE_TWO_STATION = 4; // @Deprecated
BUS_REMIND_STATION_TYPE_TRANS_BEFORE_ONE = 10;  // ★ 换乘前1站
BUS_REMIND_STATION_TYPE_TRANS_BEFORE_TWO = 11;  // ★ 换乘前2站
BUS_REMIND_STATION_TYPE_END_BEFORE_ONE   = 12;  // ★ 终点前1站
BUS_REMIND_STATION_TYPE_END_BEFORE_TWO   = 13;  // ★ 终点前2站
```

TTS 文案常量（证明"还有几站"在语音里）：

```java
REMIND_TTS_WHEN_LAST_2_STATION      = "请准备在2站后下车";     // ★ 唯一的"还剩几站"表达
REMIND_TTS_WHEN_DEVIATION          = "您已偏离当前路线方案";
REMIND_TTS_WHEN_FINISH_BY_NEAR_END = "您已到达目的地附近，行程结束";
REMIND_TTS_WHEN_FINISH_BY_EXCEPTION= "已为您关闭导航";
REMIND_TTS_WHEN_GPS_WEAK           = "当前卫星信号弱，位置更新可能延迟";
REMIND_TTS_WHEN_MOVE_BACKGROUND    = "百度地图将继续为您服务，为保证%s，请不要关闭卫星定位";
```

### 5.5 百度现有的公交/地铁提醒完整类清单

`com.baidu.baidumaps.route.busnavi.util.BusNaviNotificationHelper`（classes13.dex，全文 53 行）：

```java
public class BusNaviNotificationHelper {
    public String mLastContentOne;
    public String mLastContentTwo;

    public void showBusNaviNotification(String str, String str2, int i14) {
        if (TextUtils.isEmpty(str)) { return; }
        // ★ 去重：内容没变就不重复发
        if (TextUtils.equals(this.mLastContentOne, str) && TextUtils.equals(this.mLastContentTwo, str2)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(BusRemindConst.BUS_REMIND_KEY_STATE, BusRemindConst.BUS_REMIND_VALUE_STATE_ONGOING);
        bundle.putInt("remind_type", i14);
        bundle.putString(BusRemindConst.BUS_REMIND_KEY_CONTENT_ONE, str);
        bundle.putString(BusRemindConst.BUS_REMIND_KEY_CONTENT_TWO, str2);
        BusNotificationUtil.showNotification4BusRemind(bundle, "");
        this.mLastContentOne = str;
        this.mLastContentTwo = str2;
    }
}
```

精确签名：
```
Lcom.baidu.baidumaps.route.busnavi.util.BusNaviNotificationHelper;  ::  showBusNaviNotification(Ljava/lang/String;Ljava/lang/String;I)V
```

**这是公交/地铁通知的"通用入口"**，带内容去重 —— 比 `SubwayRemindStrategy` 那条路更简单，但**由公交导航调用，地铁提醒走的是 `BusNotificationUtil.showNotification4BusRemind` 直接路径**。

---

## 6. Q5：ContentProvider / 广播 / 其它数据通道

### 6.1 ContentProvider（51 个，其中 5 个 exported）

```powershell
cd D:\自动上岛
py -3 capture\axml.py apk\baidumap.apk > work\baidu_manifest.txt
Select-String -Path work\baidu_manifest.txt -Pattern '^provider|authorities|foregroundServiceType' | Select-Object -First 60
```

**5 个 exported Provider（★ 唯一可能被外部读取的数据通道）：**

```
provider  com.baidumaps.oemdata.OemContentProvider      {'readPermission': 'baidu.huaweidata.permission.READ_NAVI_STATUS',
                                                          'exported': True, 'authorities': 'com.baidumaps.oemdata.OemContentProvider'}
provider  com.baidumaps.oemdata.HonorContentProvider    {'exported': True, 'authorities': 'com.baidumaps.oemdata.HonorContentProvider'}
provider  com.baidumaps.oemdata.MagicContentProvider    {'readPermission': 'com.baidu.permission.READ_MAP_STATUS',
                                                          'exported': True, 'authorities': 'com.baidumaps.oemdata.MagicContentProvider'}
provider  com.baidu.carlife.oemdata.CarLifeContentProvider {'exported': True, 'authorities': 'com.baidu.carlife.oemdata.CarLifeContentProvider'}
provider  com.huawei.hms.support.api.push.PushProvider  {'readPermission': 'com.baidu.BaiduMap.permission.PUSH_PROVIDER', ...}
```

### 6.2 `OemContentProvider` 完整源码（实证，仅 171 行）

```powershell
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidumaps.oemdata.OemContentProvider "apk\baidumap.apk" -d work\baidu_jadx
```

```java
package com.baidumaps.oemdata;

public class OemContentProvider extends ContentProvider {
    public static final Uri C;      // content://com.baidumaps.oemdata.OemContentProvider
    public static final UriMatcher D;   // addURI(..., "oemdata", 1)
    public Context A;
    public MatrixCursor B;
    public int f70545z;             // ★ 导航状态

    @Override
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (a(uri) == null) { throw new IllegalArgumentException("Unsupported URI:" + uri); }

        if (GlobalConfig.getInstance().isAppFirstLaunch()) {
            this.f70545z = 0;
        } else {
            boolean zU2 = c.a().m() != null ? c.a().m().u2() : false;
            if (BaiduNaviManager.getInstance().isInLightNavi()) {
                this.f70545z = 1;          // 轻导航中
            } else if (zU2) {
                this.f70545z = 2;          // 公交/地铁提醒中（c.a().m().u2()）
            } else {
                this.f70545z = 0;          // 未导航
            }
        }

        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "name", "value"});
        this.B = matrixCursor;
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add(0);
        rowBuilderNewRow.add(LocationConst.NaviInfoConst.KEY_NAVI_STATUS);
        rowBuilderNewRow.add(Integer.valueOf(this.f70545z));
        return this.B;
    }
    // delete / insert / update 均直接 return 0 或 null（只读）
}
```

**`HonorContentProvider`（同结构，多一个密钥数组）：**

```java
public class HonorContentProvider extends ContentProvider {
    public static final Uri C;   // content://com.baidumaps.oemdata.HonorContentProvider
    public static final String[] D = {
        "f9a0d310ed6b05a88d9c58682c253f75008405aa",
        "466b4405659f5cd56e8b0c4ee5f89b093ec349eb",
        "3806cd7f73a1db44f0101adf6cc891da2732f48c"
    };  // 荣耀侧的校验密钥（用于 OEM 身份校验）
    // query(...) → {"_id","name","value"} → ("0", KEY_NAVI_STATUS, this.f70543z)
}
```

**`MagicContentProvider`（不一样，多源判断）：**

```java
public class MagicContentProvider extends ContentProvider {
    public static final Uri B;   // content://com.baidumaps.oemdata.MagicContentProvider
    // addURI(..., "magicdata", 1)
    // query 里：
    int i14 = (GlobalConfig.getInstance().isAppFirstLaunch()
            || BaiduNaviManager.getInstance().isNaviBegin()      // ★ 驾车导航开始
            || BusRemindManager.getInstance().isActive()         // ★★ 公交/地铁提醒激活
            || c.a().isNaviOn())                                 // ★ 导航开启
            ? 1 : 0;
    rowBuilderNewRow.add("show_magic_status");                   // ★ 键名不同
    rowBuilderNewRow.add(Integer.valueOf(i14));
}
```

### 6.3 Provider 判读

| Provider | 权限 | 返回 | 对地铁上岛的价值 |
|---|---|---|---|
| `OemContentProvider`（华为） | `baidu.huaweidata.permission.READ_NAVI_STATUS` | `navi_status` ∈ {0=未导航, 1=轻导航, 2=公交/地铁提醒中} | **只能判"是否在地铁提醒中"，拿不到线路/站名/还剩几站** → 价值低 |
| `HonorContentProvider`（荣耀） | 无（exported=True） | 同上 | 同上 |
| `MagicContentProvider`（荣耀 Magic） | `com.baidu.permission.READ_MAP_STATUS` | `show_magic_status` ∈ {0,1} | **纯 boolean**，价值最低 |
| `CarLifeContentProvider` | 无 | 车机互联数据 | 未反编译，**未取得** |

**结论（诚实结论）**：【实证】（Provider 源码）+【推断】（数据价值判断）
**百度的 ContentProvider 全部只吐"导航状态枚举/布尔值"，没有任何一个能提供线路名/站名/剩余站数。**
这些 Provider 是为「华为 HiCar / 荣耀 Magic 车机」做的**状态同步**，不是数据接口。
⇒ **Q5 的数据通道价值 = 0（对地铁上岛而言）。必须走 in-process hook。**

### 6.4 广播（50 个 receiver，与地铁相关的只有 1 个）

```
receiver  com.baidu.baidumaps.route.bus.reminder.BusArrivalRemindReceiver   {'exported': False}
    action   com.baidu.android.route.action.ARRIVAL_REMIND_ALARM
```

`BusArrivalRemindReceiver`（classes13.dex，实证）：

```java
public class BusArrivalRemindReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || TextUtils.isEmpty(intent.getAction())) {
            MLog.d("busRemind", "BusArrivalRemindReceiver->onReceive(), empty all, nothing to do !!!");
            return;
        }
        if (BusRemindConst.ARRIVAL_REMIND_ALARM.equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            ...
        }
    }
}
```

`BusRemindConst.ARRIVAL_REMIND_ALARM = "com.baidu.android.route.action.ARRIVAL_REMIND_ALARM"`

**关键点：`exported: False`** → 第三方 App **无权发送**这个广播。
即使是 exported，它也只是**触发一次闹钟提醒**，`extras` 里不带线路/站名数据。

其它相关广播 action（非地铁）：

```
android.intent.baidunavi.slight.lock          # 驾车轻导航锁屏
RtkNaviService.START / RtkNaviService.STOP    # RTK 高精定位
```

### 6.5 其它可能通道（未取得，留作下一步）

```
provider  com.baidu.baidumaps.notification.provider.NotificationProvider  {'exported': False, 'process': ':bdservice_v1',
                                                                          'authorities': 'com.baidu.BaiduMap.provider.notification'}
provider  com.baidu.baidumaps.desktopwidget.contentprovider.WidgetContentProvider  {'exported': False,
                                                                          'authorities': 'com.baidu.baidumaps.desktopwidget.contentprovider'}
activity  com.baidu.baidumaps.cluster.ClusterNaviActivity  {'permission': 'com.baidu.BaiduMap.permission.OPEN_CLUSTER', 'exported': True}
service   com.baidu.baidumaps.cluster.service.OpenControlAIDLService  {'permission': 'com.baidu.map.permission.OPEN_CONTROL', 'exported': True}
```

- `NotificationProvider`（`:bdservice_v1` 进程）—— 百度自己的通知中心，可能有通知历史，**未反编译**
- `WidgetContentProvider` —— 桌面小组件数据（小组件常需导航状态），**未反编译，值得下一步看**
- `OpenControlAIDLService`（`com.baidu.map.permission.OPEN_CONTROL`）—— **车机开放控制 AIDL**，
  这是百度对车厂开放的接口，**如果里面有"订阅导航信息"的方法，那是最干净的官方通道**，**未反编译，优先下一步**

---

## 7. 推荐实现路径（精确 hook 签名）

### 7.1 方案对比

| 方案 | 数据源 | 优点 | 缺点 | 推荐度 |
|---|---|---|---|---|
| **A. hook `IBusOEMGuideListener.onBusNavMgs`** | `OEMGuideData`（成品字段） | 单方法、字段全、文案已拼好、语义是给外部系统用的 | 需要先确认百度是否真的调用了它（`setOEMListener` 是否有调用方）；`remainStopCount` 是 String | ★★★★★ |
| **B. hook `SubwayRemindAssistantListener.onBindDataChanged`** | `BusSolutionBindData`（原始数值） | 最实时、`mRemainStopCountInStep` 是 int 可算进度条 | 需自己拼文案；要拿到 `mListener` 实例 | ★★★★ |
| **C. hook `BusNotificationUtil.showNotification4BusRemind`** 出口注入 | 现有通知 + 自己补数据 | 改动最小（只碰 notification） | 百度通知只在到站瞬间触发，**时机不对** | ★★ |
| **D. 纯 ContentProvider 轮询** | `OemContentProvider` | 无 hook、零侵入 | **只有状态枚举，无数据** | ✗ 不可行 |
| **E. 自建周期采样 + 主动 push** | A 或 B 取数 → 自己发通知 | 完全掌控岛内容与刷新频率 | 需要自己维护通知生命周期 | ★★★★★（与 A/B 组合） |

**推荐：A（取数）+ E（自己发通知）。**
理由：百度现有通知的触发时机（到站瞬间）和超级岛需要的形态（全程常驻 + 实时进度）根本不匹配（§5.3 实证），
所以**不能复用百度的通知，必须自己发**。而数据从 A 拿最省事。

### 7.2 精确 hook 签名（可直接写进 Xposed/LSPosed 模块）

#### Hook 点 1（★ 首选）：`IBusOEMGuideListener.onBusNavMgs`

```java
// 目标接口
// Lcom/baidu/baidumaps/route/busnavi/IBusOEMGuideListener;
// 方法: onBusNavMgs(Lcom/baidu/baidumaps/route/busnavi/OEMGuideData;)V

XposedHelpers.findAndHookMethod(
    "com.baidu.baidumaps.route.busnavi.IBusOEMGuideListener",
    lpparam.classLoader,
    "onBusNavMgs",
    "com.baidu.baidumaps.route.busnavi.OEMGuideData",
    new XC_MethodHook() {
        @Override protected void afterHookedMethod(MethodHookParam param) {
            Object data = param.args[0];
            if (data == null) return;

            boolean isSubWay = XposedHelpers.getBooleanField(data, "isSubWay");
            if (!isSubWay) return;   // 只处理地铁

            String  lineName    = (String)  XposedHelpers.getObjectField(data, "lineName");
            String  stationName = (String)  XposedHelpers.getObjectField(data, "stationName");
            String  remain      = (String)  XposedHelpers.getObjectField(data, "remainStopCount");
            String  lineColor   = (String)  XposedHelpers.getObjectField(data, "lineNameColor");
            String  transfer    = (String)  XposedHelpers.getObjectField(data, "transferNameDesc");
            String  willDesc    = (String)  XposedHelpers.getObjectField(data, "willDesc");
            String  willStName  = (String)  XposedHelpers.getObjectField(data, "willStationNameDesc");
            String  exitPort    = (String)  XposedHelpers.getObjectField(data, "mExitPort");
            int     status      = XposedHelpers.getIntField(data, "status");
            boolean isTransfer  = XposedHelpers.getBooleanField(data, "isTransfer");

            // status: END=0 START=1 NAVI_TRAN=2 NAVI_WILL=3 NAVI_WALK=4
            //         NAVI_END_STATION=5 NAVI_NEXT_STATION=6 NAVI_WAIT_STATION=7 NAVI_YAW_STATION=8

            IslandBridge.pushMetro(lineName, stationName, remain, transfer,
                                   willDesc, willStName, exitPort, lineColor, status, isTransfer);
        }
    });

// ⚠️ 接口方法无法直接 hook 接口定义，需 hook 实现类：
//     已知实现：com.baidu.baidumaps.route.busnavi.util.BusNaviUtil$UniqMessageWrap
//               u1.a（classes9.dex，混淆名，可能随版本变化）
// 稳妥做法：枚举所有实现 IBusOEMGuideListener 的类并逐个 hook
```

**更稳妥的写法（hook 基类/去重包装层）：**

```java
XposedHelpers.findAndHookMethod(
    "com.baidu.baidumaps.route.busnavi.util.BusNaviUtil$UniqMessageWrap",
    lpparam.classLoader,
    "onBusNavMgs",
    "com.baidu.baidumaps.route.busnavi.OEMGuideData",
    new XC_MethodHook() { /* 同上 */ });
```

> 证据：`work\bd_bnu2\...\BusNaviUtil.java:593-627`
> ```java
> public static class UniqMessageWrap implements IBusOEMGuideListener {
>     public OEMGuideData oemGuideData;
>     @Override public void onBusNavMgs(OEMGuideData oEMGuideData) {
>         if (this.iBusOEMGuideListener == null) return;
>         OEMGuideData oEMGuideData2 = this.oemGuideData;
>         if (oEMGuideData2 == null || !oEMGuideData2.equals(oEMGuideData)) {
>             this.oemGuideData = oEMGuideData;
>             this.iBusOEMGuideListener.onBusNavMgs(oEMGuideData);
>             MLog.d("testwatch", "OEMGuideData()：" + oEMGuideData.toString());
>         }
>     }
> }
> ```

#### Hook 点 2：`SubwayRemindStrategy.doRemind`

```java
// Lcom/baidu/baidumaps/route/bus/reminder/strategy/SubwayRemindStrategy;
// doRemind(Ljava/lang/String;Lcom/baidu/baidumaps/route/bus/position/data/BusSolutionBindData;
//          Lcom/baidu/baidumaps/route/bus/position/data/RouteCache;ZLandroid/os/Bundle;)V

XposedHelpers.findAndHookMethod(
    "com.baidu.baidumaps.route.bus.reminder.strategy.SubwayRemindStrategy",
    lpparam.classLoader,
    "doRemind",
    String.class,                                   // sessionId
    "com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData",
    "com.baidu.baidumaps.route.bus.position.data.RouteCache",
    boolean.class,                                  // isBindRouteAlongTmrSequence
    android.os.Bundle.class,                        // 含 "isSequenced"/"isRingSubway"/"isSequenceConfirmed"
    new XC_MethodHook() {
        @Override protected void afterHookedMethod(MethodHookParam param) {
            Object bindData = param.args[1];
            Object routeCache = param.args[2];
            Bundle b = (Bundle) param.args[4];
            if (bindData == null || b == null) return;

            boolean isSequenced   = b.getBoolean("isSequenced", true);
            boolean isRing        = b.getBoolean("isRingSubway", false);
            boolean isConfirmed   = b.getBoolean("isSequenceConfirmed", false);

            int remain = XposedHelpers.callMethod(bindData, "getRemainStopCountInStep");
            int total  = XposedHelpers.callMethod(bindData, "getTotalStopCountInStep");
            boolean isSubway = XposedHelpers.getBooleanField(bindData, "mIsSubway");

            Object stationBean = XposedHelpers.callMethod(bindData, "getBindStationBean");
            String curName  = stationBean == null ? null
                    : (String) XposedHelpers.callMethod(stationBean, "getName");
            Object status = stationBean == null ? null
                    : XposedHelpers.callMethod(stationBean, "getBindStatus4DuHelper");
            boolean isTransferStation = stationBean != null
                    && (Boolean) XposedHelpers.callMethod(stationBean, "isSubwayTransferStation");

            String lineName = null;
            if (routeCache != null) {
                lineName = (String) XposedHelpers.callMethod(routeCache, "getTmrLineName");
            }

            // ★ 进度条：已过站数 / 总站数
            int progress = total - remain;

            IslandBridge.pushMetroProgress(lineName, curName, isTransferStation,
                                           progress, total, isSubway, isRing, isConfirmed);
        }
    });
```

#### Hook 点 3（出口注入，方案 C 备用）：`BusNotificationUtil.showNotification4BusRemind`

```java
// Lcom/baidu/baidumaps/route/bus/reminder/utils/BusNotificationUtil;
// ① showNotification4BusRemind(Landroid/os/Bundle;Ljava/lang/String;)V
// ② showNotification4BusRemind(Landroid/os/Bundle;Ljava/lang/String;Z)V
// ③ createNotification4BusRemind(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;
//                                Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Landroid/app/Notification;

XposedBridge.hookAllMethods(
    XposedHelpers.findClass("com.baidu.baidumaps.route.bus.reminder.utils.BusNotificationUtil",
                            lpparam.classLoader),
    "showNotification4BusRemind",
    new XC_MethodHook() {
        @Override protected void beforeHookedMethod(MethodHookParam param) {
            Bundle b = (Bundle) param.args[0];
            if (b == null) return;
            if (!b.containsKey("remind_content_one")) return;

            String one = b.getString("remind_content_one");   // "当前到站XX站"
            String two = b.getString("remind_content_two");   // "下一站YY站" / "可换乘4号线"
            int type   = b.getInt("remind_type", 0);
            String state = b.getString("remind_state");

            if (type == 200) {   // REMIND_TYPE_DU_HELPER_SUBWAY_REMIND_NOTIFY
                // 此时通知即将被 notify(BUS_REMIND_NOTIFY_ID=2131558722)
                IslandBridge.onBaiduMetroNotify(one, two, state);
            }
        }
    });
```

#### 注入 `miui.focus.param` 的精确时机

基线事实 7：注入点在
`com.miui.systemui.notification.MiuiBaseNotifUtil.generateInnerNotifBean(StatusBarNotification)` **之前**。

在百度进程侧无法直接碰 SystemUI 的 Bundle，所以两条路：

**路径 ①（推荐）：自己发通知，不碰百度的**
```java
// 我们自己的模块（或百度进程内 hook 后通过 IPC/本地 Binder 送到我们的 SystemUI 侧）
Bundle extras = new Bundle();
extras.putBoolean("miui.focus.isFocus", true);
extras.putString("miui.focus.param", buildMetroJson(lineName, stationName, remain, progress, total));

NotificationCompat.Builder nb = new NotificationCompat.Builder(ctx, CHANNEL_ID)
        .setSmallIcon(ICON)
        .setContentTitle(lineName)          // "地铁 2 号线"
        .setContentText(contentText)        // "还有 3 站到换乘站 · 换乘 4 号线"
        .setOngoing(true)
        .setOnlyAlertOnce(true)
        .setCategory(NotificationCompat.CATEGORY_NAVIGATION)
        .setExtras(extras);
// ★ 复用百度的 notification id 会冲突，用自己的
NotificationManager nm = ctx.getSystemService(NotificationManager.class);
nm.notify(MY_METRO_NOTIFY_ID, nb.build());
```

**路径 ②：hook SystemUI 侧 `generateInnerNotifBean` 前改写 extras**（若必须复用百度原通知）
```java
XposedHelpers.findAndHookMethod(
    "com.miui.systemui.notification.MiuiBaseNotifUtil",
    suiClassLoader,
    "generateInnerNotifBean",
    android.service.notification.StatusBarNotification.class,
    new XC_MethodHook() {
        @Override protected void beforeHookedMethod(MethodHookParam param) {
            StatusBarNotification sbn = (StatusBarNotification) param.args[0];
            if (!"com.baidu.BaiduMap".equals(sbn.getPackageName())) return;
            Bundle e = sbn.getNotification().extras;
            String one = e.getString("remind_content_one");
            if (one == null) return;
            e.putBoolean("miui.focus.isFocus", true);
            e.putString("miui.focus.param", buildMetroJson(...));
        }
    });
```

### 7.3 地铁 `miui.focus.param` JSON 推荐结构（推断，未真机验证）

依据 §2.5：`scene` 必须是 15 个合法 key 之一，**地铁推荐 `carHailing`**（映射 `TemplateBaseProgress`）。

```json
{
  "scene": "carHailing",
  "title": "地铁 2 号线",
  "content": "还有 3 站到换乘站 · 换乘 4 号线",
  "desc1": "下一站：人民广场",
  "desc2": "张江高科方向 · 出站口 A",
  "progress": 7,
  "progressCount": 10,
  "showSmallIcon": true
}
```

字段依据：
- `scene` → `FocusTemplateKt.covert()` 查表键，**必须是 15 个之一**
- `title` / `content` / `desc1` / `desc2` → `FocusTemplate` 父类字段
- `progress` / `progressCount` / `showSmallIcon` → `TemplateBaseProgress.java:33-35` 实证
  ```java
  this.progress      = param.optInt("progress", -1);
  this.progressCount = param.optInt(Const.Param.PROGRESS_COUNT, 1);   // "progressCount"
  this.showSmallIcon = param.optBoolean(Const.Param.SHOW_SMALL_ICON, true);
  ```
- `carHailing` 会被 `FocusTemplate:141` 自动置 `updatable=true`（支持原地更新，适合地铁全程持续刷新）

**注意：`progressCount` 语义为"总站数"，`progress` 为"已过站数"。**
若百度只给"还剩 N 站"（`OEMGuideData.remainStopCount` 是 String），
则需先取 `mTotalStopCountInStep`（Hook 点 2 可得）才能算 progress；**拿不到总数时建议用 `TemplateBaseScene`（无进度条）而非硬编 progress**。

### 7.4 高德 vs 百度 字段对照表

| 语义 | 高德（AMap） | 百度（BaiduMap） | 备注 |
|---|---|---|---|
| **还剩几站** | `Trip.station_left`（int） | `BusSolutionBindData.mRemainStopCountInStep`（int）<br>`OEMGuideData.remainStopCount`（**String**） | 百度 int 版可算进度；String 版只能显示 |
| **本段总站数** | `BusPathSection.mStationNum` | `BusSolutionBindData.mTotalStopCountInStep`（int） | 算 progress 必需 |
| **当前线路名** | `Trip.lindName`（**原样错拼 lindName**） | `OEMGuideData.lineName`（String）<br>`RouteCache.getTmrLineName()`<br>`DuHelperSubwayRemindAssistant.mSubwayLineName` | 百度三处都有，最稳是 `OEMGuideData.lineName` |
| **下一站名** | `Trip.stationName` | `OEMGuideData.stationName`<br>`BusStationBean.mNextStationName` / `getNextStationName()` | — |
| **当前/已到站名** | （无直接对应，用 `Trip.stationName`） | `BusStationBean.mName` / `getName()` | — |
| **到站状态** | `Trip.arrival`（bool）+ `isArriving()` | `OEMGuideData.status`（8 态状态机）<br>`BusStationBean.BindStationStatus`（7 态枚举） | 百度状态机更丰富（含 NAVI_TRAN/NAVI_WAIT_STATION） |
| **是否换乘站** | `BusPathSection.mTransferType` | `OEMGuideData.isTransfer`（bool）<br>`BusStationBean.mIsSubwayTransferStation` | — |
| **换乘提示文案** | `BusPathSection.mTransferTip` | `OEMGuideData.transferNameDesc`（**已拼好**） | 百度直接可显示，高德需自己拼 |
| **换乘线路列表** | `BusPath.mTransferTip` / 各段 `busname` | `TmrUtil.getTransferLineList(...)` → `List<TransferLine>.getName()` | — |
| **线路配色** | （无） | `OEMGuideData.lineNameColor` / `mSubwayLineColor` | **百度独有**，可做岛徽标背景色 |
| **进/出站口** | `subway_inport` / `subway_outport` | `OEMGuideData.mExitPort`<br>`BusStationBean.mEntrancePort` / `mExitPort` | 字段名语义一致 |
| **线路各站列表** | `BusPathSection.mStations` | `RouteCache.getBusStationBeanList()`<br>`TransferSubwayInfo.mStationList` | — |
| **分段名称** | `BusPathSection.mSectionName` | `OEMGuideData.lineNameDesc` | — |
| **分段起终点** | `BusPathSection.mStartName` / `mEndName` | `OEMGuideData.lastLineName` / 各 `BusStationBean` | — |
| **是否环线** | （无） | `RouteCache.isRingSubway()` / `DuHelperSubwayRemindAssistant.mIsRingLine` | **百度独有**，环线时"剩几站"算法不同 |
| **焦点/关注路径** | `RouteBusResultData.getFocusBusPath()`<br>`getFocusStationIndex()`<br>`getFocusBusPathIndex()` | `BusRemindManager.getRouteIndex()`<br>`BusSolutionBindData.mStepIndex` / `BusStationBean.mStationIndexInRoute` | — |
| **OEM 专用接口** | （无） | **`IBusOEMGuideListener.onBusNavMgs(OEMGuideData)`** | **百度独有优势：单接口拿到成品 DTO** |

**结论**：百度在"OEM 对接"这一块**比高德做得更彻底**（有专门的 `OEMGuideData` + `IBusOEMGuideListener`），
讽刺的是小米超级岛却没适配百度。对我们反而是好事 —— **数据接口是现成的。**

### 7.5 实施步骤（含验证点）

| 步骤 | 动作 | 验证点 |
|---|---|---|
| 1 | 用 `SubwayRemindMockPanelUtil` 在百度内启动 mock 地铁行程 | logcat 出现 `DuHelperSubwayRemindAssistant` / `testwatch` 的 `OEMGuideData{...}` 日志 → **证明 §4 字段在运行时被填充** |
| 2 | hook `IBusOEMGuideListener` 所有实现类，dump `OEMGuideData` 全字段 | 日志里出现 `lineName` / `remainStopCount` 非空 → **证明 Hook 点 1 可用** |
| 3 | 若步骤 2 无输出（说明百度未启用 OEM 通道），改 hook `SubwayRemindStrategy.doRemind` | 每次进站/位置更新有回调，`getRemainStopCountInStep()` 递减 → **证明 Hook 点 2 可用** |
| 4 | 用自己的通知 ID 发通知 + `miui.focus.param`（§7.3） | 通知在通知栏出现，且岛上浮出 → **上岛成功** |
| 5 | 检查岛上 progress 是否随站数递减更新 | `carHailing` 的 `updatable=true` 生效 → 原地刷新不闪烁 |
| 6 | 结束行程时 cancel 自己的通知 | 岛收起，无残留 |

---

## 8. 未取得 / 未真机验证

### 8.1 未真机验证（环境限制：`adb devices` 长期为空）

以下全部为**静态分析结论**，**均未在真机上观察过运行时行为**：

| 项 | 状态 |
|---|---|
| `OEMGuideData` 各字段运行时是否被真实填充 | **未真机验证**。字段定义【实证】，但 `remainStopCount` / `lineName` 的实际取值依赖百度内部逻辑，未观察 |
| `IBusOEMGuideListener` 是否被百度实际注册（`setOEMListener` 调用方） | **未取得**。`BusRemindManager.setOEMListener` 存在【实证】（line 1053-1059），但**未定位到调用它的地方**；若百度只在识别到特定 OEM（华为/荣耀车机）时才注册，普通小米手机上可能根本不走这条路 |
| `SubwayRemindStrategy.doRemind` 触发频率 | **未真机验证**。从 `mLastRemindBindStationName` 去重逻辑看是**每站一次**（不是每秒），但未实测 |
| 超级岛上的实际渲染效果 | **未真机验证**（属 SystemUI 侧，超出本 agent 分工） |
| 通知渠道 `com.baidu.baidumap.Bus` 是否默认开启 | **未真机验证** |

### 8.2 未取得（本次没扫到 / 工具限制）

| 项 | 原因 | 下一步命令 |
|---|---|---|
| `content://statusbar.notification` 的引用类 | `DexScan.java` **未实现 `classof` 分支**（源码 L185-197 只有 strings/types/classes/methods），`java DexScan.java classof ...` 静默无输出 | `cd capture; py -3 dexrefs2.py "D:\自动上岛\apk\baidumap.apk" classes6.dex "statusbar" "content://statusbar.notification"` |
| `setOEMListener` 的调用方 | 未逐个 disassemble `classes13.dex` 的 `invoke-*` 指令 | `py -3 capture\dexrefs2.py apk\baidumap.apk classes13.dex "BusRemindManager" "setOEMListener"`，或 jadx 全量反编译 c13 后 grep `setOEMListener(` |
| `BusSolutionDetailListItemBean` 字段表 | 未反编译（时间） | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.bean.BusSolutionDetailListItemBean "apk\baidumap.apk" -d work\bd_bsdl` |
| `SubwayHomeCard` 数据获取逻辑 | 未反编译（时间） | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.card.SubwayHomeCard "apk\baidumap.apk" -d work\bd_shc` |
| `OpenControlAIDLService`（`com.baidu.map.permission.OPEN_CONTROL`） | 未反编译（时间）★★ **优先级最高**：这是百度对车厂开放的 AIDL，若含"订阅导航信息"就是**官方干净通道** | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.cluster.service.OpenControlAIDLService "apk\baidumap.apk" -d work\bd_ocas` |
| `NotificationProvider`（`:bdservice_v1`） | 未反编译 | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.notification.provider.NotificationProvider "apk\baidumap.apk" -d work\bd_np` |
| `WidgetContentProvider`（桌面小组件） | 未反编译。小组件通常需要导航状态，**可能有现成数据接口** | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.desktopwidget.contentprovider.WidgetContentProvider "apk\baidumap.apk" -d work\bd_wcp` |
| `CarLifeContentProvider` | 未反编译 | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.carlife.oemdata.CarLifeContentProvider "apk\baidumap.apk" -d work\bd_clcp` |
| `SubwayRemindMockPanelUtil` 的可调用性（调试面板入口） | 未分析。百度自带 mock 面板，**无真机环境下可用来灌假数据验证 hook** | `tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.subwayremind.mock.SubwayRemindMockPanelUtil "apk\baidumap.apk" -d work\bd_mock` |
| `BaiduNaviManager.isInLightNavi()` / `c.a().m().u2()` 的实现 | 未深挖。`c.a().m().u2()` 是 `OemContentProvider` 里判断"公交/地铁提醒中"的调用，**可能就是 `BusRemindManager.isActive()`** | 反编译 `lk0.c` 与 `c` 类 |

### 8.3 工具坑与已修正（供后续 agent 省时间）

| 坑 | 现象 | 解法 |
|---|---|---|
| **PowerShell 把 stderr 当异常** | `java DexScan.java ... 2>&1` 会因 stderr 有 `[*] baidumap.apk -> 18 dex` 进度行而让 PowerShell 报 `NativeCommandError` + `[exit code: 1]`，**看似失败实际成功** | 用 `2>$null` 丢弃 stderr；或看 stdout 为准，忽略 exit code |
| **中文输出乱码** | `DexScan strings` 对中文常量输出 GBK 字节，PowerShell 按 UTF-8 读成 `����վ` | `$gbk=[System.Text.Encoding]::GetEncoding(936); [System.IO.File]::ReadAllText($path,$gbk)`；`chcp 65001` 和 `-Dfile.encoding=UTF-8` **均无效** |
| **`DexScan classof` 未实现** | 静默无输出 | 改用 `capture\dexrefs2.py` |
| **jadx `--single-class` 打海量 ERROR** | `Failed to process zip file: .../._17362159451894048.zip`（macOS 资源分叉文件） | 无害，忽略；只要看到 `INFO - Saving class ... INFO - done` 即成功 |
| **jadx 单类反编译约 60s** | 18 dex × 206MB 每次都要全量加载 | 能合批就合批；`--single-class` 一次一个很贵 |
| **APK 未下载完就扫** | zip 不完整，`DexScan` 报 `18 dex` 但读到的 dex 是截断的 | 必须先轮询 `Get-Item Length` 到稳定且 > 200MB |

---

## 附录 A：本次分析实际执行的完整命令序列（可复现）

```powershell
# 0. 等 APK 下载完（轮询到稳定且 > 200MB）
$prev=0; for($i=0;$i -lt 40;$i++){ $f=Get-Item "D:\自动上岛\apk\baidumap.apk"; $l=$f.Length
  if($l -gt 200MB -and $l -eq $prev){ "STABLE_DONE"; break }; $prev=$l; Start-Sleep 10 }

# 1. 拆 dex 到磁盘（避免每次读 206MB）
cd "D:\自动上岛"
py -3 -c "
import zipfile,os
os.makedirs(r'D:\自动上岛\work\baidu_dex',exist_ok=True)
z=zipfile.ZipFile(r'D:\自动上岛\apk\baidumap.apk')
n=0
for name in z.namelist():
    if name.endswith('.dex'):
        open(os.path.join(r'D:\自动上岛\work\baidu_dex', name),'wb').write(z.read(name)); n+=1
print('dex extracted:',n)"
# → dex extracted: 18

# 2. 解析 manifest
py -3 capture\axml.py apk\baidumap.apk > work\baidu_manifest.txt   # 285466 字节

# 3. Q1：miui.focus 零命中（★ 核心否定证据）
cd tools
java DexScan.java strings "..\apk\baidumap.apk" "miui\.focus" > "..\work\baidu_scan_focus.txt" 2>$null
Get-Content "..\work\baidu_scan_focus.txt"       # → 0 行

java DexScan.java strings "..\apk\baidumap.apk" "param_island|param_v2|param_v3|islandProperty" > "..\work\baidu_param.txt" 2>$null
Get-Content "..\work\baidu_param.txt"            # → 0 行

# 4. 对照组（证明工具没坏）：宽松 miui 能扫出 20+ 条
java DexScan.java strings "..\apk\baidumap.apk" "miui" 2>$null | Select-Object -First 25

# 5. Q2：岛 SDK 特征
java DexScan.java strings "..\apk\baidumap.apk" "statusbar\.notification|xiaomi\.island|canShowFocus|showRawParamV2|hasFocusPermission|buildParamV2|showParam" > "..\work\baidu_sdk.txt" 2>$null
java DexScan.java strings "..\apk\baidumap.apk" "xiaomi\.island|focus\.param|focus\.rv|isFocusNotification|FocusNotification|hyperisland|HyperIsland" 2>$null   # → 空
java DexScan.java classes "..\apk\baidumap.apk" "^Luv0/" 2>$null | Select-Object -First 10   # → Luv0/a; Luv0/b;
java DexScan.java classes "..\apk\baidumap.apk" "island|Island" 2>$null                      # → 空（count=0）

# 6. Q3：地铁类全扫（221 条）
java DexScan.java classes "..\apk\baidumap.apk" "subway|Subway|metro|Metro" > "..\work\baidu_subway_classes.txt" 2>$null

# 7. Q3：中文常量（GBK 解码）
java DexScan.java strings "..\work\baidu_dex\classes13.dex" "换乘|下一站|还有" > "..\work\baidu_c13.txt" 2>$null
$gbk=[System.Text.Encoding]::GetEncoding(936); [System.IO.File]::ReadAllText("D:\自动上岛\work\baidu_c13.txt",$gbk)

# 8. Q4：通知类全扫（68 条 com.baidu 侧）
java DexScan.java classes "..\apk\baidumap.apk" "[Nn]otification" > "..\work\baidu_allnotif.txt" 2>$null

# 9. 关键类反编译（每个约 60s）
cd "D:\自动上岛"
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidumaps.oemdata.OemContentProvider "apk\baidumap.apk" -d work\baidu_jadx
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidumaps.oemdata.MagicContentProvider "apk\baidumap.apk" -d work\baidu_jadx_magic
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidumaps.oemdata.HonorContentProvider "apk\baidumap.apk" -d work\baidu_jadx_honor
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.duhelper.DuHelperSubwayRemindAssistant "apk\baidumap.apk" -d work\bd_dsra
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.OEMGuideData "apk\baidumap.apk" -d work\bd_oemd
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.IBusOEMGuideListener "apk\baidumap.apk" -d work\bd_oeml
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.util.OEMUtil "apk\baidumap.apk" -d work\bd_oemu
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.util.BusNaviUtil "apk\baidumap.apk" -d work\bd_bnu2
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.bean.BusStationBean "apk\baidumap.apk" -d work\bd_bsb
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData "apk\baidumap.apk" -d work\bd_bsbd
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.position.data.SubwayRemindDataUtil "apk\baidumap.apk" -d work\bd_sdu
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.BusRemindManager "apk\baidumap.apk" -d work\bd_brm
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.BusRemindConst "apk\baidumap.apk" -d work\bd_brc
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.BusNaviForegroundService "apk\baidumap.apk" -d work\bd_fgs
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.BusArrivalRemindReceiver "apk\baidumap.apk" -d work\bd_arr
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.action.BusRemindNewAction "apk\baidumap.apk" -d work\bd_bra
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.strategy.SubwayRemindStrategy "apk\baidumap.apk" -d work\bd_srs
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.strategy.BusRemindStrategyBase "apk\baidumap.apk" -d work\bd_sb
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.bus.reminder.utils.BusNotificationUtil "apk\baidumap.apk" -d work\bd_bnu
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.route.busnavi.util.BusNaviNotificationHelper "apk\baidumap.apk" -d work\bd_nh
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.baidu.baidumaps.base.util.BMNotificationBuilder "apk\baidumap.apk" -d work\bd_nb
tools\jadx-lead\bin\jadx.bat --no-res --single-class u1.a "apk\baidumap.apk" -d work\bd_u1a

# 10. 精确签名反查（★ 最有用的一步）
cd tools
java DexMethod.java "..\work\baidu_dex\classes13.dex" "notify4SubwayRemind|showNotification4BusRemind|doRemind|doArriveStationRemind|onBusNavMgs|getRemainStopCountInStep" 2>$null
java DexMethod.java "..\work\baidu_dex\classes12.dex" "getBindStatus4DuHelper|isSubwayTransferStation|getStationIndexInRoute|getName|getNextStationName" 2>$null
java DexMethod.java "..\work\baidu_dex\classes13.dex" "getSubwayLine|isTransferStation|getTransferLineList|findStationIndexByPuid|isRingSubway|getStationList" 2>$null
java DexMethod.java "..\work\baidu_dex\classes13.dex" "getInstance|getLineNameDesc|isSubWayType|stopBusNaviOrRemind" "OEMUtil" 2>$null
```

## 附录 B：本次反编译产物路径（供后续直接读，不要重跑）

| 路径 | 内容 |
|---|---|
| `work\baidu_dex\classes*.dex` | 18 个 dex 拆出到磁盘 |
| `work\baidu_manifest.txt` | 完整 manifest 解析（285466 字节） |
| `work\baidu_scan_focus.txt` | Q1 核心证据（0 行） |
| `work\baidu_param.txt` | 岛参数键扫描（0 行） |
| `work\baidu_sdk.txt` | 岛 SDK 特征扫描（6 条，已逐条否定） |
| `work\baidu_subway_classes.txt` | 221 条 subway/metro 类 |
| `work\baidu_allnotif.txt` / `work\baidu_bdnotif.txt` | 通知类（214 / 68 条） |
| `work\baidu_c13.txt` / `work\baidu_metro_str.txt` / `work\bd_c13b.txt` | 中文常量（GBK） |
| `work\baidu_jadx\sources\com\baidumaps\oemdata\OemContentProvider.java` | 华为 OEM Provider 全文 |
| `work\baidu_jadx_magic\...\MagicContentProvider.java` | 荣耀 Magic Provider 全文 |
| `work\baidu_jadx_honor\...\HonorContentProvider.java` | 荣耀 Provider 全文 |
| `work\bd_oemd\sources\...\OEMGuideData.java` | ★★ 地铁导航 DTO 全文 |
| `work\bd_oeml\sources\...\IBusOEMGuideListener.java` | ★★ OEM 回调接口全文 |
| `work\bd_oemu\sources\...\OEMUtil.java` | ★ 27720 字节，文案组装工具 |
| `work\bd_bnu2\sources\...\BusNaviUtil.java` | ★ 含 `UniqMessageWrap` 去重层 |
| `work\bd_dsra\sources\...\DuHelperSubwayRemindAssistant.java` | ★★ 57181 字节，地铁提醒主控 |
| `work\bd_srs\sources\...\SubwayRemindStrategy.java` | ★★ 12455 字节，地铁提醒策略（含文案拼装源码） |
| `work\bd_bsb\sources\...\BusStationBean.java` | ★ 站点 bean 全字段 + `BindStationStatus` |
| `work\bd_bsbd\sources\...\BusSolutionBindData.java` | ★★ 30350 字节，`mRemainStopCountInStep` 所在 |
| `work\bd_brc\sources\...\BusRemindConst.java` | ★ 通知 ID / 键名 / 提醒类型全常量 |
| `work\bd_bra\sources\...\BusRemindNewAction.java` | ★ `notify4SubwayRemind` 全文 |
| `work\bd_bnu\sources\...\BusNotificationUtil.java` | ★★ 14443 字节，通知构建全文 |
| `work\bd_fgs\sources\...\BusNaviForegroundService.java` | ★ 前台服务 + 地铁 TTS 文案 |
| `work\bd_nh\sources\...\BusNaviNotificationHelper.java` | 通用通知入口（带去重） |
| `work\bd_nb\sources\...\BMNotificationBuilder.java` | 10772 字节，`NotificationCompat.Builder` 子类 |
| `work\bd_sdu\sources\...\SubwayRemindDataUtil.java` | 换乘站/下一站工具 |
| `work\bd_brm\sources\...\BusRemindManager.java` | ★ 单例总控，含 `setOEMListener` |
| `work\bd_u1a\sources\u1\a.java` | OEM 监听实现类（混淆名 `u1.a`） |
| `work\bd_arr\sources\...\BusArrivalRemindReceiver.java` | 广播接收器 |
