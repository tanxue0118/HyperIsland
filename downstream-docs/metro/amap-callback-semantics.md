# 高德地铁/实时公交 数据语义与回调锚点 实证报告

> 调查对象：`com.autonavi.minimap`（高德地图）
> 本地反编译基准：**17.02.2.2014 / versionCode 170105**（`D:\自动上岛\work\amap_xapk\manifest.json`）
> 设备实测基准：**17.03.0.2008 / versionCode 170300**（`adb -s 952af712 shell dumpsys package com.autonavi.minimap`）
> 调查方式：**只读**。jadx 静态反编译 + dex 二进制解析 + 设备只读查询。未修改 App、未改手机设置、未构建工程。
> 结论标记：**【实证】** = 有代码/二进制原文支撑；**【推断】** = 有间接证据但未直接观测；**【未验证】** = 需要真机运行数据才能定论。

---

## 0. TL;DR（先看这 8 条）

1. **`Trip` 不是"乘客进度"，是"一辆在途公交/地铁车辆的实时状态"。** 它的字段名和网络响应 `BusRealTimeResponse.RealTimeBusInfo` 一一对应（`arrival / dis / station_left / track / x / y`）。【实证】
2. **`Trip.station_left` = 该车辆距离"本次实时查询指定的那个站"还隔着几站（不含目标站）**，界面显示时统一 **+1**。它是**车辆到站预报**，不是乘客剩余站数。**不能当"还有几站下车"用。**【实证】
3. `Trip.station_left` 在 **Java 层没有任何写入点**（`new Trip(`、`setStation_left`、`station_left =` 全库零命中）。`tripList` 也只在 `BusPathSection` 内部出现。→ **赋值来自 native（JNI 直接写字段）**。【实证 + 推断】
4. `BusPathSection.getNearRealTimeBusTrip()` = "该线路上**离目标站最近的那一辆车**"（按 `mExactSectionName` 过滤线路 → 优先 `track != null` → 按 `dis` 升序取第一个）。**语义是车，不是人。**【实证】
5. `BusPath` / `BusPathSection` / `Station` 里**根本没有"乘客当前在第几段/第几站"的状态字段**；`isNearestStation`、`mNearTrip`、`mRealTimeStatus`、`mFailTimes` 全是**从不赋值的死字段**。【实证】
6. `mBusType` **没有常量枚举定义**（全 8 个 dex 二进制 + 全部 jadx 源码里 `BUS_TYPE` 零命中），只有取值判定函数 `isSubway(i) = i∈{2,3,10}`、`isBus(i) = i∈{1,4,5,6,7,8,9,16,17,18}`。**2/3/10 各代表"地铁/轻轨/有轨电车"中的哪一个，代码里无法区分。**【实证】
7. **高德没有"地铁导航页"**：`NaviPageType` 里无公交/地铁；`INaviStateManager.startNavi(i)` 在 dex 内的调用点只有 `1=步行`、`2=骑行`；`com.autonavi.bundle.busnavi` 在 dex 内**只有 4 个 API 接口**，实现类全在**加密的 Wing/ajx bundle**（`assets/ajx.bundle/bundles.oajx`，71.5MB，高熵加密，`dex\n` 魔数零命中）。→ **地铁不会走 turn-by-turn 导航回调链。**【实证】
8. **能用的持续驱动源只有"实时公交刷新窄腰"**，共 4 个（见 §4），全部频率需真机 logcat 计时确认。**不存在可静态证明的周期性回调。**【实证 + 未验证】

---

## 1. 设备版 dex 实测存在性（本地 17.02.2 结论对设备 17.03.0.2008 是否仍成立）

### 1.1 版本比对

| 项 | 本地反编译基准 | 设备实测 | 结论 |
|---|---|---|---|
| versionName | `17.02.2.2014` | `17.03.0.2008` | **不一致** |
| versionCode | `170105` | `170300` | **不一致** |
| 安装包 | `apk\autonavi_base.apk` = 164,456,253 B<br>md5 `BB7B4D11EBFB4CCF78AB3CFF7BDB256D` | `/data/app/~~HYOO7R6B43QOC8HSeAD_yA==/com.autonavi.minimap-tBqvVXW_Fo4XRHxU2fKPsg==/base.apk` = 179,829,767 B<br>md5 `2395f9fd9c1d88bf56ee617fc3a590bd` | **不是同一个包** |
| dex 数量 | 8（classes … classes8） | **9**（classes … classes9） | 代码量增加 |

设备查询命令（只读）：

```powershell
adb -s 952af712 shell "dumpsys package com.autonavi.minimap" |
  Select-String 'versionName|versionCode|codePath'
adb -s 952af712 shell "md5sum /data/app/~~HYOO7R6B43QOC8HSeAD_yA==/com.autonavi.minimap-tBqvVXW_Fo4XRHxU2fKPsg==/*.apk"
```

实测输出：

```
    codePath=/data/app/~~HYOO7R6B43QOC8HSeAD_yA==/com.autonavi.minimap-tBqvVXW_Fo4XRHxU2fKPsg==
    versionCode=170300 minSdk=21 targetSdk=35
    versionName=17.03.0.2008
2395f9fd9c1d88bf56ee617fc3a590bd  /data/app/.../base.apk
```

> ⚠️ **风险定性**：本报告的所有行号来自 17.02.2.2014 的反编译源码，**对设备 17.03.0.2008 不是行号级事实**。但下面 1.2 的类/字段存在性已在设备 dex 上逐项实测通过，因此**类名、字段名、方法名层面的结论对设备成立**；**方法体逻辑（尤其 `getNearRealTimeBusTrip()` 内部）属于"极可能不变但未逐行比对"**。

### 1.2 设备 dex 实测（把设备包拉到临时目录后做类型表/字符串表解析）

```powershell
# 只读拉取（落到 %TEMP%，不污染工作区）
adb -s 952af712 pull "/data/app/~~HYOO7R6B43QOC8HSeAD_yA==/com.autonavi.minimap-tBqvVXW_Fo4XRHxU2fKPsg==/base.apk" $env:TEMP\amap_dev_base.apk
```

dex 类型表解析结果（`dex` 头部 `string_ids/type_ids` 表逐个读 type descriptor）：

| 目标类 | 本地 17.02.2 所在 dex | 设备 17.03.0.2008 所在 dex | 是否仍存在 |
|---|---|---|---|
| `Lcom/autonavi/bundle/routecommon/entity/Trip;` | classes5.dex | **classes5.dex** | ✅ |
| `Lcom/autonavi/bundle/routecommon/entity/BusPathSection;` | classes5.dex | **classes5.dex + classes7.dex** | ✅ |
| `Lcom/autonavi/bundle/routecommon/entity/BusPath;` | classes5.dex | classes5/6/7 | ✅ |
| `Lcom/autonavi/bundle/routecommon/entity/Station;` | classes5.dex | classes5/6/7 | ✅ |
| `Lcom/autonavi/minimap/route/bus/localbus/RouteBusResultData;` | **classes6.dex** | **classes7.dex**（索引后移一位） | ✅ 但 **dex 位置变了** |

`Trip` 字段名字符串在设备 `classes5.dex` 内逐项命中：

```
arrival True / arrival_old True / dis True / lat True / lindID True / lindName True
lon True / speed True / speed_avg True / startSection True / stationID True
stationName True / station_left True / track True / x True / y True
STATION_LEFT_SHRESHOLD True / isArriving True
```

设备 `classes5.dex` 的成员签名（与 lead 的 `amap_scan.py members` 结论一致）：

```
Lcom/autonavi/bundle/routecommon/entity/Trip; . station_left : I
Lcom/autonavi/jni/eyrie/amap/tbt/bus/response/BusRealTimeResponse$RealTimeBusInfo; . station_left : Ljava/lang/String;
```

> 🔴 **对小岛模块的直接结论**：**任何按 "classes6.dex 里的 RouteBusResultData" 做 dex 级 patch / 偏移假设的方案，在设备 17.03 上必然失效**。LSPosed 按**类名+方法签名** hook 则不受影响。

### 1.3 设备上"公交导航实现类"依然不在 dex 里

在设备 9 个 dex 全量类型表中搜 `route/bus/navi`、`BusNaviPage`、`SubwayNavi`、`MetroNavi`、`BusNavi` 的结果：

```
##### BusRideRemind
   classes6.dex ['Lcom/autonavi/minimap/agroup/overlay/config/BusRideRemindAGroupConfig;']
##### route/bus/navi      → 零命中
##### SubwayNavi          → 零命中
##### BusNaviPage         → 零命中
##### BusNavi
   classes6.dex ['.../bundle/busnavi/api/IBusNaviService;', '.../IBusRequest;', '.../IBusSaveUtil;']
   classes5.dex ['.../bundle/busnavi/api/IBusErrorReport;', '.../IBusNaviService;', '.../IBusRequest;', '.../IBusSaveUtil;', '.../route/bus/impl/BusNaviService;']
   classes7.dex ['.../bundle/busnavi/api/*', '.../route/bus/impl/BusNaviService;', '.../route/ugc/net/ressponser/BusNaviReviewResponser;']
```

而本地 manifest 里明确声明了这个服务（`D:\自动上岛\work\amap_manifest.txt`）：

```
service   com.autonavi.minimap.route.bus.navi.BusRideRemindService                 {}
```

→ **声明在 manifest、类体在加密 bundle**。这条对 §4 的结论很关键：**公交/地铁的"乘车提醒/导航"逻辑全部落在静态不可见的加密 bundle 内**。

---

## 2. Q1 —— `Trip.station_left` 到底是谁写的、语义是什么？

### 2.1 定论

> **`Trip.station_left` = 「该实时车辆距离"本次实时查询指定的那个站"还隔着几站（不含目标站）」。它是"车还有几站到站"的到站预报数，不是"乘客还有几站下车"。界面显示时会 +1。**
> **赋值者 = native（JNI/`BusServiceManager` 通道），Java 层无任何写入点。**

### 2.2 证据 A：`Trip` 全部字段 = 实时车辆信息模型

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Trip.java:9-27`

```java
public class Trip implements Serializable, Cloneable {
    public static final int STATION_LEFT_SHRESHOLD = 1;      // :10
    private static final long serialVersionUID = 5390170459345675997L;
    public int arrival;          // :12  还有多少秒到站
    public int arrival_old;      // :13
    public int dis;              // :14  距目标站距离(米) → 排序键
    public double lat;           // :15
    public String lindID;        // :16
    public String lindName;      // :17  线路名(官方源码就是这么错拼的)
    public double lon;           // :18
    public int speed;            // :19
    public int speed_avg;        // :20
    public boolean startSection; // :21
    public String stationID;     // :22
    public String stationName;   // :23
    public int station_left;     // :24  ★ 争议字段
    public ArrayList<GeoPoint> track;  // :25  车辆历史轨迹
    public int x;                // :26
    public int y;                // :27
```

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Trip.java:36-38`

```java
public boolean isArriving() {
    return this.arrival <= 60 || this.station_left <= 1;   // 60 秒内到达 或 中间只隔 ≤1 站 = 即将到站
}
```

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Trip.java:29-34`（排序键是 `dis`，即"距离"）

```java
public static class a implements Comparator<Trip> {
    @Override
    public final int compare(Trip trip, Trip trip2) {
        return trip.dis - trip2.dis;
    }
}
```

### 2.3 证据 B：网络响应里的同名原始字段，语义由 UI 代码锁死

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\jni\eyrie\amap\tbt\bus\response\BusRealTimeResponse.java:6-36`

```java
public class BusRealTimeResponse {
    public ArrayList<RealTimeBusLineInfo> buses;   // :7
    public String code;                            // :8
    public boolean result;                         // :9

    public static class RealTimeBusInfo {          // :11  ★ 这就是 Trip 的 proto
        public String arrival;                     // :12
        public int direction;                      // :13
        public String dis;                         // :14
        public String station_left;                // :15  ★ String 型
        public RealTimeBusTrack track;              // :16
        public String x;                            // :17
        public String y;                            // :18
    }

    public static class RealTimeBusLineInfo {      // :21
        public String line;        // :22  线路
        public String miss_time;   // :23
        public String schedule;    // :24
        public String station;     // :25  ★ 本次查询的目标站
        public int status;         // :26
        public String sub_status;  // :27
        public String sub_text;    // :28
        public ArrayList<RealTimeBusInfo> trip;  // :29  ★ 在途车辆列表
    }

    public static class RealTimeBusTrack {  // :32
        public String xs; public String ys;
    }
}
```

`Trip` 的 `arrival / dis / station_left / track / x / y` 与 `RealTimeBusInfo` **逐字段同名同义**，另外多出 `lindID/lindName/stationID/stationName/speed/speed_avg` —— 这些是 native 侧按"属于哪条线、当前接近哪个站"补齐的。**【实证】**

### 2.4 证据 C（最关键）：UI 代码把 `station_left` 当"车辆还有几站到站"，并且显示时 +1

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommute\bus\overlay\view\StationDescOverlayView.java:124-169`

```java
public void initRealTimeInfo(BusRealTimeResponse.RealTimeBusLineInfo realTimeBusLineInfo) throws NumberFormatException {
    ...
                ArrayList<BusRealTimeResponse.RealTimeBusInfo> arrayList = realTimeBusLineInfo.trip;   // :133
                if (arrayList != null && arrayList.size() != 0 && (realTimeBusInfo = realTimeBusLineInfo.trip.get(0)) != null) {
                    int i2 = -1;
                    try {
                        i = Integer.parseInt(realTimeBusInfo.station_left);   // :137  ★
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                        i = -1;                                              // :140  ★ 解析失败 = -1(未知)，不是 0
                    }
                    try {
                        i2 = Integer.parseInt(realTimeBusInfo.arrival);      // :143
                    } catch (NumberFormatException e2) { e2.printStackTrace(); }
                    if (i == 0 && i2 == 0) {
                        string = tv3.a.getString(2131624780);                // :148  「已过站/暂无车」
                    } else if (i2 < 60 && i2 > 0 && i >= 0 && i <= 1) {
                        string = tv3.a.getString(2131624763);                // :150  「即将到站」
                    } else if (i2 >= 60 && i2 < 1800 && i >= 0) {
                        int i3 = i + 1;                                      // :152  ★★ 显示值 = station_left + 1
                        int i4 = i2 / 60;
                        ...
                        string = i5 > 0 ? String.format(tv3.a.getString(2131624820), i5, i4, i3)
                                        : String.format(tv3.a.getString(2131624735), i4, i3);   // :161 「X分钟 还有i3站」
                    } else if (i2 >= 1800) {
                        string = tv3.a.getString(2131626354);                // :163  「超过30分钟」
                    }
                }
    ...
}
```

同一个 `station_left` 语义在第二个独立调用点复现（vivo 桌面小组件）：

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\amaphome\desktopwidget\vivo\mvp\realtimebus\data\VivoRTBItemData.java:155-166` + `:214-258`

```java
            @JSONField(name = "station_left")
            public String stationLeft;          // :156
...
            java.lang.String r3 = r1.arrival;                     // :219
            int r3 = java.lang.Integer.parseInt(r3);              // :220
            java.lang.String r1 = r1.stationLeft;                 // :221  ★
            int r2 = java.lang.Integer.parseInt(r1);              // :222
...
            if (r3 != 0) goto L59; if (r2 != 0) goto L59;         // :239-240  两侧都为 0 → 「暂无」
            ...
            if (r2 < 0) goto L6e; if (r2 > r4) goto L6e;          // :250-251  r4==1，即 0<=station_left<=1
```

**两处 UI 分支完全同构**（`(0,0)` → 无车；`arrival<60 && station_left<=1` → 即将到站）→ **`station_left` 与 `arrival` 是同一个"到站预报"三元组里的两个量，语义只能属于"车辆→站"。**【实证】

### 2.5 证据 D：`getNearRealTimeBusTrip()` 取的是"最近一辆车"，进一步排除乘客语义

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPathSection.java:213-255`

```java
@Nullable
public Trip getNearRealTimeBusTrip() {
    Vector<Trip> vector = this.tripList;
    if (vector == null || vector.isEmpty()) { return null; }          // :214-216  无缓存、无时间戳
    Vector vector2 = new Vector();
    if (!TextUtils.isEmpty(this.mExactSectionName)) {                  // :219  ★ 用"线路 key 名"过滤
        Iterator<Trip> it = this.tripList.iterator();
        while (it.hasNext()) {
            Trip next = it.next();
            if (!TextUtils.isEmpty(next.lindName) && next.lindName.contains(this.mExactSectionName)) {
                vector2.add(next);                                     // :223-225
            }
        }
    }
    if (vector2.isEmpty()) { return null; }                            // :228-230  ★ 过滤不到就 null
    Vector vector3 = new Vector();
    ... 只保留 trip.track != null 的 ...                                // :232-238
    if (vector3.isEmpty()) {
        synchronized (this.mLock) { Collections.sort(vector2, new Trip.a()); }   // :241  按 dis 升序
        if (!vector2.isEmpty()) { return (Trip) vector2.get(0); }               // :244  ★ 取最小 dis
    } else {
        synchronized (this.mLock) { Collections.sort(vector3, new Trip.a()); }   // :248
        if (!vector3.isEmpty()) { return (Trip) vector3.get(0); }               // :251
    }
    return null;
}
```

**行为解读**：`tripList` 是"该段线路上**所有在跑的车辆**"；本方法做的是"挑出**离目标站最近**的那一辆"。`dis` 是距离（米），`track` 是车辆轨迹。**没有任何一处引用"乘客位置/乘客进度"。**

### 2.6 证据 E：谁给 `station_left` / `tripList` 赋值 —— Java 层零写入

在 jadx4/5/6/8 全部源码（约 3MB 以下单文件、全量索引）中搜索：

| 搜索串 | Java 层命中 |
|---|---|
| `new Trip(` | **0 处** |
| `setStation_left` | **0 处** |
| `station_left =`（赋值） | **0 处**（仅 `Trip.java:24` 声明、`Trip.java:37` 读取、`StationDescOverlayView.java:137` 读 `RealTimeBusInfo.station_left`） |
| `tripList` | **仅 `BusPathSection.java`**（`:66` 声明、`:214/:220/:224` 读、`:361-363` 懒初始化空 Vector） |
| `getNearRealTimeBusTrip` | **仅 `BusPathSection.java:213` 声明处**，全 dex 无调用点 |

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPathSection.java:360-365`（`getTripList()` 只做空初始化，不清空、不填数据）

```java
public Vector<Trip> getTripList() {
    if (this.tripList == null) {
        this.tripList = new Vector<>();
    }
    return this.tripList;
}
```

**`tripList` 元素唯一可能的来源 = native**。证据链：

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\jni\eyrie\amap\tbt\bus\BusServiceManager.java`

```java
    private static native void nativeCancel(int i);                                   // :30
    private static native void nativeCancelAll();                                     // :32
    private static native void nativeRegisterBusService(BusServiceObserver o);         // :34
    private static native void nativeRequest(int i, int i2, String str);               // :36
    private static native void nativeSendCommand(int i, String str);                   // :38
    private static native void nativeUnregisterBusService(BusServiceObserver o);       // :40

    public BusRealTimeResponse parseRealTime(String str) {                             // :75
        if (TextUtils.isEmpty(str)) { return null; }
        return (BusRealTimeResponse) this.mJsonParser.parseObject(str, BusRealTimeResponse.class);
    }
    public void requestBusRealTime(int i, BusRealTimeRequestParam p) {                 // :97
        request(i, BusRequestType.BusRequestTypeRealTime, this.mJsonParser.toJSONString(p));
    }
    public void setJsonParser(IJSONParser iJSONParser) { this.mJsonParser = iJSONParser; }  // :117
```

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\jni\eyrie\amap\tbt\bus\BusServiceObserver.java:4-10`

```java
public abstract class BusServiceObserver {
    private long mShadow;
    public abstract void onError(int i, int i2, int i3);
    public abstract void onResult(int i, int i2, String str);   // ★ native → Java 的原始数据回落点
}
```

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\jni\eyrie\amap\tbt\bus\param\BusRealTimeRequestParam.java:4-12`

```java
public class BusRealTimeRequestParam {
    public String adcode;
    public String count;
    public String from_page;
    public String lines;            // ★ 要查哪几条线
    public String need_bus_status;
    public String need_bus_track;
    public String stations;         // ★ 要查哪些站 —— 决定了 station_left 的"目标站"
}
```

→ **`requestBusRealTime` 的入参是"线路 + 站点"**，`station_left` 的参考系就是 `stations` 里的目标站。**语义彻底闭合。**

> 另外：`BusServiceManager` 这个类本身是 dex 内可 hook 的普通 Java 类（native 方法只是成员），所以 **`requestBusRealTime` / `parseRealTime` 可以被 LSPosed 正常 hook**，见 §4。

### 2.7 结论表（Q1）

| 问题 | 答案 | 依据 |
|---|---|---|
| `station_left` 是"车辆到 stationName 还有几站"？ | **是（本质：车辆到"本次查询目标站"还隔几站）** | §2.3/2.4/2.5/2.6 |
| 还是"乘客到本段终点还有几站"？ | **否** | `BusPath` 无乘客状态字段（§3.2）；`getNearRealTimeBusTrip` 按 `dis` 选最近车 |
| 谁赋值？ | **native(JNI) 直接写 `Trip` 字段**；`tripList` 由 native 填充 | §2.6 |
| 能否当"还有几站下车"？ | **绝对不能** | 参考系是"车→查询站"，且目标站是**上车站**或**关注的某个站**，跟"乘客终点"无关 |
| `station_left` 显示值 | `station_left + 1` | `StationDescOverlayView.java:152` |

---

## 3. Q2 —— 「当前乘坐的地铁段」怎么判定？

### 3.1 定论

> **`BusPath` / `BusPathSection` / `Trip` / `Station` 里没有任何"乘客当前在第几段/第几站"的状态字段。**
> `RouteBusResultData.mFocusBusPathIndex` 是**整条方案（BusPath）的下标**；`mFocusStationIndex` 在本 dex 内无业务写入（只有 save util 写 `-1`），**不能当"当前站"用**。
> → **"当前段"必须由我们自己在模块内维护/推算**（定位 + 段几何，见 §5）。

### 3.2 证据：候选状态字段全部是"死字段"或"方案级"

| 字段 | 声明 | 写入点（全库搜索） | 读取点 | 判定 |
|---|---|---|---|---|
| `RouteBusResultData.mFocusBusPathIndex` | `RouteBusResultData.java:43` | `setFocusBusPathIndex()` `:1132`、`setFocusExtBusPath()` `:1136`、`yb3.java:1056`（=0） | `getFocusBusPath():776`、`getFocusBusPathIndex():779`、`getFocusExBusPathIndex():787` | **方案下标**，不是段下标 |
| `RouteBusResultData.mFocusStationIndex` | `:44` | `setFocusStationIndex()` `:1147`、`reset()` `:1108`(=0)、`yb3.java:1057`(=`-1`) | `getFocusStationIndex():806` | **dex 内无业务写入 → 不可用** |
| `BusPath.mNearTrip` | `BusPath.java:31` | **0 处** | **0 处** | **死字段（永远 null）** |
| `BusPath.mRealTimeStatus` | `BusPath.java:33` | **0 处** | **0 处** | 死字段 |
| `BusPath.mFailTimes` | `BusPath.java:29` | **0 处** | **0 处** | 死字段 |
| `BusPathSection.mRealTimeStatus` | `BusPathSection.java:46` | **0 处** | **0 处** | 死字段 |
| `BusPathSection.mFailTimes` | `:43` | **0 处** | **0 处** | 死字段 |
| `BusPathSection.mHadData` | `:44` | **0 处** | **0 处** | 死字段 |
| `BusPathSection.isNeedRequest` | `:31` | `RouteBusResultData.java:130`(=true, alter 段)、`:220`(=false)、`yb3.java:302/336` | 无业务读取 | 解析期标记 |
| `BusPath.busindex` | `BusPath.java:16` | `RouteBusResultData(parseJson2BusPath):448` ← JSON `busindex` | 无读取 | 服务端给的线路序号 |
| `Station.isNearestStation` | `Station.java:9` | **0 处**（`isNearestStation =` 全 dex 零命中） | **0 处** | **死字段（永远 false）** |
| `Station.mStationdirection` | `Station.java:11` | `RouteBusResultData.java:569/586/605` ← JSON `startdirection`/`depotdirection`/`enddirection` | **0 处** | 只写不读 |
| `Trip.startSection` | `Trip.java:21` | 0 处（Java） | 0 处 | 仅 native 可能写 |

代码原文（关键几处）：

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Station.java:6-14`

```java
public class Station implements Serializable {
    private static final long serialVersionUID = 183199811252361637L;
    public String id;                  // :8
    public boolean isNearestStation;   // :9   ★ 全 dex 零写入、零读取
    public String mName;               // :10
    public int mStationdirection;      // :11  ★ 只写不读
    public int mX;                     // :12  ★ 有坐标 → 可用来算"离我最近的站"
    public int mY;                     // :13
}
```

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:775-808`

```java
    public BusPath getFocusBusPath() {
        return getBusPathWithIndex(this.mFocusBusPathIndex);      // :776  ★ 只是"取第 N 条方案"
    }
    public int getFocusBusPathIndex() {
        int i = this.mFocusBusPathIndex;
        if (i >= 0) { return i; }
        return 0;                                                  // :784
    }
    ...
    public int getFocusStationIndex() {
        return this.mFocusStationIndex;                            // :807
    }
```

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:647-657`（`getFocusBusPath` 的落地是索引 `mBusPaths[]`，印证"方案下标"）

```java
    public BusPath getBusPathWithIndex(int i) {
        ...
            BusPath[] busPathArr2 = this.mBusPathsResult.mBusPaths;
            if (i <= busPathArr2.length - 1) {
                return busPathArr2[i];                             // :653  ★ 方案数组下标
            }
        ...
    }
```

唯一另一处写 `mFocusStationIndex` 的地方是**离线快照保存/恢复工具** `yb3`（实现 `IBusSaveUtil`），它把值清零：

`D:\自动上岛\work\amap_jadx6\sources\defpackage\yb3.java:1056-1057`

```java
        routeBusResultData.setFocusBusPathIndex(0);
        routeBusResultData.setFocusStationIndex(-1);
```

### 3.3 那"当前段"用什么信号判定？—— 用段自身的"地铁强信号" + 定位几何

既然没有进度状态，正确的判定依据是**段本身的属性**（哪些段是地铁）+ **定位落在哪一段的几何范围内**：

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPathSection.java:17-70`（节选，全字段见 §6）

```java
public class BusPathSection implements Serializable {
    ...
    public String mEndName;          // :40
    public BusEta mEta;              // :41
    public String mExactSectionName; // :42  ★ JSON "bus_key_name" = 线路 key 名（getNearRealTimeBusTrip 用它过滤 lindName）
    public String mSectionName;      // :48  ★ JSON "busname" = 展示用线路名
    public String mStartName;        // :49
    public int mStationNum;          // :50  ★ 本段总站数 = passdepotcount + 2
    public Station[] mStations;      // :51  ★ 本段全部站点（含坐标！）
    public String mTransferTip;      // :52  ★ JSON "transfertip" 换乘提示
    public int mTransferType;        // :53
    public SubwayPort subway_inport; // :62  ★★ 地铁入口（只有地铁段有）
    public SubwayPort subway_outport;// :63  ★★ 地铁出口
    public Vector<Trip> tripList;    // :66  ★ 在途车辆
    public BusPath.WalkPath walk_path;// :67  ★ 步行段：地铁段为 null，步行段非 null
    public int mBusType = 0;         // :68  ★ 段类型
    public int mFootLength = 0;      // :69
```

**「当前地铁段」的可判定信号优先级（推荐顺序）：**

1. **`BusPath.isSubway(sec.mBusType)`** —— 唯一官方判定（§4.1）。
2. **`sec.subway_inport != null || sec.subway_outport != null`** —— 地铁专用出入口，非空 ⇒ 服务器认为这是轨道交通段（见 §3.4）。
3. **`sec.walk_path == null && sec.mDriverLength > 0`** —— 步行段一定带 `walk_path`（`getBusPathSection()` 里 `walk_path = getWalkPath("walk"/"startride")`），**所以 `walk_path == null` 的段是有线路的乘坐段**。
4. **`sec.tripList` 里能匹配到 `lindName`** —— 该段有实时车（`getNearRealTimeBusTrip() != null`）。

**并且必须**：`mPathSections` 是**顺序数组**（`parseJson2BusPath` 按 `segmentlist` 顺序建），所以"跳过步行段找下一段轨道线" = 从 `idx+1` 往后找第一个满足 1 或 2 的段。

### 3.4 `subway_inport` / `subway_outport` 在什么条件下非空

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:153-154`（解析）

```java
        busPathSection.subway_inport = getSubWayPort(us6.h("inport", jSONObject));
        busPathSection.subway_outport = getSubWayPort(us6.h("outport", jSONObject));
```

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:263-286`（构造器：JSON 解析失败就 `null`）

```java
    private BusPathSection.SubwayPort getSubWayPort(String str) throws NumberFormatException {
        try {
            JSONObject jSONObject = new JSONObject(str);          // ★ 入参是空/非 JSON → 抛 JSONException
            BusPathSection.SubwayPort subwayPort = new BusPathSection.SubwayPort();
            subwayPort.subwayName = us6.h("buskeyname", jSONObject);   // :267  ★ 地铁线 key 名
            String strH = us6.h(GirfFavoritePoint.JSON_FIELD_POI_NAME, jSONObject);
            if (strH != null && strH.indexOf(" ") > 0) { strH = strH.split(" ")[0]; }
            subwayPort.name = strH;                                // :272  ★ 出入口名（如 "A口"）
            String strH2 = us6.h("coord", jSONObject);
            if (strH2 != null && strH2.length() > 0) {
                String[] strArrSplit = strH2.split(",");
                if (strArrSplit.length > 0) {
                    Point pointH = u32.h(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
                    subwayPort.coord = new GeoPoint(pointH.x, pointH.y);   // :278  ★ 出入口坐标
                }
            }
            subwayPort.description = us6.h("description", jSONObject);  // :281
            return subwayPort;
        } catch (JSONException unused) {
            return null;                                          // :284  ★ 无 inport/outport 字段 → null
        }
    }
```

**结论**：`subway_inport/outport != null` ⟺ 服务器在该段 JSON 里给了 `inport` / `outport` 对象。高德只对"需要进出站口引导"的轨道交通段下发它 → **是"地铁段"的高置信度运行时信号**（且 `subwayName` = 该段地铁线 key 名，可以直接当"当前线路"的稳定标识）。消费点见 `BusPathSection.java:169 / :181 / :343`（`getGetOffStationDesc` / `getGetOnStationDesc` / `getSubwayPortDesc`）。

---

## 4. Q3 —— `mBusType` 的取值枚举定义在哪？地铁是 2/3/10 里的哪些？

### 4.1 定论

> **代码里根本没有 `mBusType` 的常量枚举定义。** 只有两个取值的判定函数，地铁 = `2 | 3 | 10`。
> **2/3/10 具体各代表"地铁/轻轨/有轨电车/磁浮"中的哪一个，静态代码无法区分**（服务器下发的裸 int，本地无映射表）。

### 4.2 证据

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPath.java:165-171`

```java
    public static boolean isBus(int i) {
        return i == 1 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8 || i == 9 || i == 16 || i == 17 || i == 18;
    }

    public static boolean isSubway(int i) {
        return i == 2 || i == 3 || i == 10;
    }
```

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPathSection.java:68`（唯一初始化）

```java
    public int mBusType = 0;
```

唯一来源是服务器 JSON `bustype`（两处解析路径 + 一处离线恢复路径）：

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:76`
```java
        busPathSection2.mBusType = us6.f("bustype", jSONObject);       // alter_list 里的备选段
```
`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:152`
```java
        busPathSection.mBusType = us6.f("bustype", jSONObject);        // 主段
```
`D:\自动上岛\work\amap_jadx6\sources\defpackage\yb3.java:58 / :93 / :269 / :313`（`IBusSaveUtil` 离线快照序列化）
```java
        sd.t(busPathSection.mBusType, "bustype", jSONObject);          // :58  保存
        sd.t(busPathSection.mBusType, "busType",  jSONObject);         // :93
        busPathSection2.mBusType = sd.n("bustype", jSONObject);        // :269 恢复
        busPathSection.mBusType  = sd.n("busType",  jSONObject);       // :313
```

**"没有枚举定义"的完整搜索证据**：

* 全 jadx 源码（dex4/5/6/8）搜 `BUS_TYPE|BUS_TYPE_SUBWAY` → **0 命中**；搜 `bustype\s*=` → 只有上面 4 处 JSON 赋值。
* 全 8 个 dex **二进制**搜 `BUS_TYPE` / `BUS_TYPE_SUBWAY` → **0 命中**；`BusType`（字符串常量）只在 classes5/6 命中，即 `"busKeyName"/"busType"` 这类 JSON key 与 `getBusType` 之类的方法名，**不是常量类**：

```
classes.dex  []
classes2.dex ['isBus']
classes3.dex ['isBus']
classes4.dex ['isBus']
classes5.dex ['BusType', 'bustype', 'isSubway', 'isBus']
classes6.dex ['BusType', 'bustype', 'isBus']
classes7.dex  []
classes8.dex ['isBus']
```

### 4.3 可安全依赖 vs 不可依赖

| 用途 | 能不能用 | 说明 |
|---|---|---|
| 判断"这段是不是轨道交通" | ✅ **用 `BusPath.isSubway(mBusType)`** | 官方判定式，稳定 |
| 判断"这段是公交" | ✅ `BusPath.isBus(mBusType)` | 同上 |
| 区分"地铁 vs 轻轨 vs 有轨电车" | ❌ **做不到** | 无本地映射；只能显示 `mSectionName`（如"地铁1号线"）让用户看 |
| 判断"这段是步行" | ✅ `walk_path != null` 更可靠 | `mBusType` 里没有明确的"步行"取值被使用（默认 0） |

---

## 5. Q4 —— 地铁过程中有没有"周期性被调用"的方法作为持续驱动源？

### 5.1 定论（先说坏消息）

> **① 高德没有"地铁导航"这个页面，所以不存在导航类的周期性回调链。**
> **② 能证明"周期性"的 Java 方法：一个都没有**（轮询调度器全部在加密 Wing bundle 里，静态不可见）。
> **③ 但存在 4 个"每次刷新必经的窄腰"，可作为 hook 锚点；其触发频率必须在真机上用 logcat 计时验证。**

### 5.2 为什么说"没有地铁导航页"——三条独立证据

**(a) 导航页类型枚举里没有公交/地铁**

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\jni\eyrie\amap\tbt\NaviPageType.java:4-32`

```java
public enum NaviPageType {
    Unknow(0), Plan(1), Preview(2), Guide(3), Finished(4), Error(5), Incident(6),
    Restrit(7), Explore(8), Cruise(9), ETD(10), ScenicPlan(11), Commute(12),
    CommuteFinished(13), DriveAchievement(14), SmartMap(15), CommuteList(16),
    POIHCI(17), BasemapMain(18), SharePage(19), FinishRecommend(20),
    HiCarGuidePage(21), AGroup(22), AGroupDetail(23), WIADetail(26),
    CommonPage(1000), Other(65534), Max(65535);
}
```
→ 全部是驾车/巡航/通勤/POI/车机页面，**没有 Bus/Metro/Subway/Transit 页**。

**(b) 导航状态机只登记了"步行=1、骑行=2"**

`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\util\NaviStateManager.java:10-41`

```java
    public static final HashSet e;                 // :10  允许的 navi 类型集合
    static {
        HashSet hashSet = new HashSet();
        e = hashSet;
        hashSet.add(1); hashSet.add(2); hashSet.add(3);
        hashSet.add(4); hashSet.add(5); hashSet.add(6);   // :16-21
    }
    public final synchronized void startNavi(int i) {  // :30
        if (e.contains(Integer.valueOf(i))) { this.d.add(Integer.valueOf(i)); }
    }
```

而 dex 内 `startNavi(...)` 的**实际调用点**只有：

```
AjxFootNaviPage.java:393   RouteCommonApi.getService(INaviStateManager.class).startNavi(1);   // 步行
AjxRideNaviPageNew.java:238 RouteCommonApi.getService(INaviStateManager.class).startNavi(2);  // 骑行
AjxFootNaviPage.java:157   ...stopNavi(1);
AjxRideNaviPageNew.java:117 ...stopNavi(2);
```
→ **公交/地铁从不进入 navi 状态机**（3~6 的调用点在 dex 内零命中，属于其他 bundle）。

**(c) 导航页实现类只有驾车/步行/骑行，没有公交页**

dex 类型表中 `*NaviPage*` 的全集：`AjxRouteCarNaviPage`(驾车)、`AjxFootNaviPage`(步行)、`AjxRideNaviPageNew`(骑行)、`IFootNaviPage`、`IRideNaviPage`、`INaviPageEventListener`。**零个 `BusNaviPage` / `SubwayNaviPage` / `MetroNaviPage`**（本地 8 dex 与设备 9 dex 皆然，见 §1.3）。

**(d) `com.autonavi.bundle.busnavi` 在 dex 里只有 4 个接口，没有任何实现**

```
Lcom/autonavi/bundle/busnavi/api/IBusErrorReport;
Lcom/autonavi/bundle/busnavi/api/IBusNaviService;     // 仅 getBusRequest/getBusRouteResult/getBusSaveUtil/getBusSettingTime/getBusUserMethod
Lcom/autonavi/bundle/busnavi/api/IBusRequest;
Lcom/autonavi/bundle/busnavi/api/IBusSaveUtil;
Lcom/autonavi/minimap/route/bus/impl/BusNaviService;  // 纯服务定位器，无 UI 无导航
```
（`IBusNaviService` 全文见 `amap_jadx5\...\bundle\busnavi\api\IBusNaviService.java`；`BusNaviService` 全文见 `amap_jadx6\...\route\bus\impl\BusNaviService.java`，只有 5 个转发方法）

**(e) 整个公交/地铁业务实现在加密 bundle 里**

`assets/ajx.bundle/bundles.oajx` = **71,578,176 B**，高熵（明文可打印串全是随机字节），`dex\n` 魔数 **0 命中**，`com/autonavi/bundle/busnavi` / `station_left` / `getNearRealTimeBusTrip` 明文串 **0 命中**。manifest 声明的 `com.autonavi.minimap.route.bus.navi.BusRideRemindService` 在所有 dex 类型表里 **0 命中**（§1.3）→ **类体就在这个加密容器里**。

### 5.3 那高德到底靠什么刷新？

**结论：靠"路线结果页 + 实时公交轮询"，不是导航回调。**【实证 + 推断】

| 触发场景 | 刷新载体 | 频率 | 证据强度 |
|---|---|---|---|
| 打开/刷新公交方案列表 | `RouteBusResultData.parse(JSONObject,int)` | 请求驱动（每次查询一次） | 【实证】调用链完整 |
| 实时公交到站刷新 | `nativeRequest(BusRequestTypeRealTime)` → `onResult` → `parseRealTime(String)` → 写 `tripList` | **未知（需真机计时）** | 通道【实证】，间隔【未验证】 |
| 地图上画实时车辆 | `RouteCommuteBusOverlay.drawRealTimeBus(ArrayList<RealTimeBusLineInfo>)` | 跟随上一次刷新 | 【实证】`RouteCommuteBusOverlay.java:41-73` |
| 到站提醒（该下车了） | `BusRideRemindService`（manifest 声明） | 未知 | 类体在加密 bundle【未验证】 |

`D:\自动上岛\work\amap_jadx6\sources\defpackage\l80.java:105-147`（方案解析的落地，`parse(JSONObject,int)` 的**唯一** dex 内调用点）

```java
    public final void parser(byte[] bArr) throws JSONException, UnsupportedEncodingException {
        IBusRouteResult iBusRouteResult = this.a;
        parseHeader(bArr);                                    // :107
        ...
            iBusRouteResult.setBaseData(bArr);                // :138
            iBusRouteResult.parse(((AbstractAOSParser) this).mDataObject, -1);   // :139  ★
            RouteCommonApi.getService(IVoiceRouteUtils.class).responseVoiceState(10000);
```

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultCallBack.java:64-73`（谁造出这个 parser）

```java
        l80 l80Var = new l80(routeBusResultData);              // :64
        try {
            l80Var.parser(aosResponse.getResponseBodyData());  // :66
        } catch (UnsupportedEncodingException | JSONException e) {
            gb0.d(e, new StringBuilder("onSuccess, responser.parser err: "), "route.busnavi", "RouteBusResultCallback");
        }
        Callback callback = ((RouteRequestCallBack) this).mCallBack;
        if (callback != null) { callback.callback(l80Var); }   // :72
```

### 5.4 推荐的 1~3 个持续更新 hook 锚点（按可信度排序）

> 全部是 **dex 内可 hook 的普通 Java 类**（不是 native 方法、不是加密 bundle 里的类），LSPosed 按类名+签名即可拦截。

#### 锚点 ①（首选）实时公交结果回落点 —— 频率 = 每次实时刷新一次

```
com.autonavi.jni.eyrie.amap.tbt.bus.BusServiceManager#parseRealTime(java.lang.String)
  签名：parseRealTime(Ljava/lang/String;)Lcom/autonavi/jni/eyrie/amap/tbt/bus/response/BusRealTimeResponse;
  返回：BusRealTimeResponse{buses:[{line, station, sub_status, sub_text, trip:[{arrival, dis, station_left, direction, x, y, track}]}]}
```
* **凭什么**：这是 native 实时数据进入 Java 世界的**唯一入口**（`BusServiceManager.java:75-80`），且是**纯函数式、无缓存、无条件分支**，只要 App 拿到一次实时结果就必然经过它。hook 后**直接拿到结构化数据**（不用反射 `tripList`）。
* **附带收获**：`buses[].line` = 当前正在追踪的线路 → **"当前线路"**；`buses[].station` = 目标站；`trip[0].station_left+1` = **"这辆车还有几站到该站"**（注意是车）。

#### 锚点 ②（首选）实时公交请求窄腰 —— 用于"驱动心跳"

```
com.autonavi.jni.eyrie.amap.tbt.bus.BusServiceManager#requestBusRealTime(int, com.autonavi.jni.eyrie.amap.tbt.bus.param.BusRealTimeRequestParam)
  签名：requestBusRealTime(ILcom/autonavi/jni/eyrie/amap/tbt/bus/param/BusRealTimeRequestParam;)V
```
* **凭什么**：`BusServiceManager.java:97-99`，**每一次**实时刷新都必须先走它。入参 `lines` / `stations` / `adcode` / `count` 直接告诉我们"高德现在关心哪条线、哪个站" → **这正是"当前线路"的最可靠来源**。
* **用法**：在 hook 里记时间戳即可量出真实轮询间隔（无需改手机、无需抓包），并可作为小岛"该刷新了"的心跳信号。

#### 锚点 ③（兜底）UI 取数点 —— 只要界面在显示就必然被调

```
com.autonavi.bundle.routecommon.entity.BusPathSection#getNearRealTimeBusTrip()
  签名：getNearRealTimeBusTrip()Lcom/autonavi/bundle/routecommon/entity/Trip;
com.autonavi.minimap.route.bus.localbus.RouteBusResultData#parse(org.json.JSONObject, int)
  签名：parse(Lorg/json/JSONObject;I)Z
com.autonavi.minimap.route.bus.localbus.RouteBusResultData#getFocusBusPath()
  签名：getFocusBusPath()Lcom/autonavi/bundle/routecommon/entity/BusPath;
```
* **凭什么**：`getNearRealTimeBusTrip()` 在 dex 内**没有调用点**（§2.6），说明调用方是加密 bundle 的 UI 层 —— 即"**UI 每次渲染实时信息就会调**"。它返回的 `Trip` 是"最近一辆车"，可用来判断**该段此刻是否有实时数据**（`!= null`）。`parse()` 是方案整体变化点，`getFocusBusPath()` 是"用户切方案"变化点。

#### 不推荐作为驱动源的（已排除）

| 候选 | 排除理由 |
|---|---|
| `Trip.isArriving()` | 仅在 `Trip.java` 内定义，dex 内**零调用**；且语义是"车到站"，不是"人到站" |
| `BusPathSection#getTripList()` | 纯懒初始化（`:360-365`），不产生新数据 |
| `BusServiceObserver#onResult(int,int,String)` | **抽象方法**，实现类在加密 bundle → hook 基类**不会**拦截到子类 override |
| `IRouteNaviInfoController#notifyNaviInfo(py5)` | 只用 `ridenavi`/`footnavi` 两种 bizType（`ah2.java:36`），**没有 busnavi 分支** |
| `BusPath.mNearTrip` / `Station.isNearestStation` | 死字段，永远 null/false |

> `ah2.java` 的排除证据（`D:\自动上岛\work\amap_jadx5\sources\defpackage\ah2.java:30-36`）：
> ```java
>         String str = py5Var.a;
>         ...
>         int i2 = !str.equals("ridenavi") ? !str.equals("footnavi") ? -1 : 7 : 8;   // :36  ★ 只有骑行/步行
> ```

### 5.5 真机验证频率的方法（不改手机、只读 logcat）

```powershell
# 1) 先确认高德在实时公交页面会打这些 tag
adb -s 952af712 logcat -c
adb -s 952af712 logcat -v time | Select-String 'route.busnavi|RouteBusResultData|BusServiceManager|realtimebus'

# 2) 若 App 日志被 release 关闭，用 LSPosed 自己在 ① ② 两个锚点打 Log + SystemClock 计时
#    判据：连续采 60s，若 ② 命中 >= 4 次 → 轮询间隔约 15s 级；若只命中 1~2 次 → 非周期，按事件驱动处理
```

---

## 6. 全字段/全方法清单（A 部分交付，供改代码时逐字段核对）

### 6.1 `com.autonavi.bundle.routecommon.entity.Trip`
文件：`D:\自动上岛\work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Trip.java`（共 48 行，来自 `classes5.dex`，设备 17.03 同一 dex）

| 字段 | 类型 | 行 | Java 内读写点 | 语义 |
|---|---|---|---|---|
| `STATION_LEFT_SHRESHOLD` | `static final int = 1` | :10 | 声明即全部 | 到站阈值，`station_left <= 1` 视为即将到站 |
| `arrival` | `int` | :12 | 读 `isArriving():37`；写 0 | **还有多少秒到目标站** |
| `arrival_old` | `int` | :13 | 无 | 上一轮 arrival（可用于边沿检测/去抖） |
| `dis` | `int` | :14 | 读 `Trip.a.compare():32`；写 0 | **到目标站距离（米）**，`getNearRealTimeBusTrip` 的排序键 |
| `lat` / `lon` | `double` | :15/:18 | 无 | 车辆坐标（也有 `x/y`，int 地图坐标） |
| `speed` / `speed_avg` | `int` | :19/:20 | 无 | 车速 |
| `startSection` | `boolean` | :21 | 无 | 是否起始段（仅 native 可能写） |
| `stationID` | `String` | :22 | 无 | 目标站 id |
| `stationName` | `String` | :23 | 无 | **目标站名**（不是"下一站"！是这辆车要去的那个站） |
| `station_left` | `int` | :24 | 读 `isArriving():37`；写 0 | **车辆距离目标站还隔着几站（不含目标站）** |
| `track` | `ArrayList<GeoPoint>` | :25 | 读 `getNearRealTimeBusTrip():235`；写 0 | 车辆历史轨迹点 |
| `lindID` | `String` | :16 | 无 | 车辆所属线路 id（`lind` 是官方错拼，不是 `line`） |
| `lindName` | `String` | :17 | 读 `getNearRealTimeBusTrip():223`；写 0 | **车辆所属线路名**，用它和 `mExactSectionName` 匹配 |
| `x` / `y` | `int` | :26/:27 | 无 | 车辆地图坐标 |

方法：`isArriving():36-38`、`m4clone():41-47`（`super.clone()` 包装）、内部类 `a implements Comparator<Trip>`（`:29-34`，按 `dis` 升序）。

> ⚠️ 修正 lead 笔记里的一处：`Trip` 里字段名是 **`lindID` / `lindName`**（官方错拼），**不是** `lineID`/`lineName`。反射/JSON 反序列化时名字必须写错拼版。

### 6.2 `com.autonavi.bundle.routecommon.entity.BusPathSection`
文件：`amap_jadx5\...\routecommon\entity\BusPathSection.java`（共 373 行）

**全字段**（`:19-70`）：

| 字段 | 类型 | 行 | 来源 JSON key | 备注 |
|---|---|---|---|---|
| `alter_list` | `BusPathSection[]` | :19 | `alterlist` | 备选线路段 |
| `busTimeTag` | `int` | :20 | `bus_time_tag` | |
| `bus_des` | `String` | :21 | `bus_des` | |
| `bus_id` | `String` | :22 | `busid` | |
| `driver_time` | `int` | :23 | `drivertime` | 车内时间(秒) |
| `endPOIID` | `String` | :24 | `estation_poiid` | |
| `end_id` | `String` | :25 | `endid` | 下车站 id |
| `end_time` | `String` | :26 | `endtime` | |
| `foot_time` | `int` | :27 | `foottime`/`startridetime` | |
| `intervalDesc` | `String` | :28 | `interval_desc` | 发车间隔描述 |
| `irregulartime` | `IrregularTime` | :29 | `irregulartime` | 运营时间 |
| `isLoopLine` | `boolean` | :30 | `loop==1` | 环线 |
| `isNeedRequest` | `boolean` | :31 | — | 解析期标记（alter=true/主=false） |
| `isRealTime` | `boolean` | :32 | `realtime==1` | ★ **该段有实时公交/地铁数据**；为 true 会置 `RouteBusResultData.mHasRealTimeBus=true` |
| `isRidePath` | `boolean` | :33 | `startride`/`endride` 非空 | 骑行接驳 |
| `is_night` | `boolean` | :34 | `night!=0` | 夜班线 |
| `mBusData` | `byte[]` | :35 | — | 无 Java 写 |
| `mCityCode` | `String` | :36 | `cityCode` | |
| `mDataLength` | `int` | :37 | — | 无 Java 写 |
| `mDriverLength` | `int` | :38 | `driverlength` | 车内里程(米) |
| `mEmergency` | `Emergency` | :39 | `emergency` | 线路异常 |
| `mEndName` | `String` | :40 | `endname` | ★ **下车站名** |
| `mEta` | `BusEta` | :41 | `eta` | 到站预测 |
| `mExactSectionName` | `String` | :42 | `bus_key_name` | ★ **线路 key 名**，`getNearRealTimeBusTrip` 用它匹配 `Trip.lindName`；也是最优"线路唯一标识" |
| `mFailTimes` | `int` | :43 | — | **死字段** |
| `mHadData` | `boolean` | :44 | — | **死字段** |
| `mPointNum` | `int` | :45 | 由 `drivercoord` 长度算 | 折线点数 |
| `mRealTimeStatus` | `int` | :46 | — | **死字段** |
| `mRouteColor` | `String` | :47 | `color`（自动补 `#`，空则 `#42a5ff`） | ★ 地铁线色，可直接给岛上色 |
| `mSectionName` | `String` | :48 | `busname` | ★ **展示用线路名**（"地铁1号线"） |
| `mStartName` | `String` | :49 | `startname` | ★ **上车站名** |
| `mStationNum` | `int` | :50 | `passdepotcount + 2` | ★ **本段总站数（含首尾）** |
| `mStations` | `Station[]` | :51 | `passdepotname`/`passdepotcoord`/`passdepotdirection` | ★ **本段全部站点（带坐标）** |
| `mTransferTip` | `String` | :52 | `transfertip` | ★ **换乘提示文案**（可能直接有"换乘X号线"） |
| `mTransferType` | `int` | :53 | `transfertype` | 换乘类型 |
| `mXs` / `mYs` | `int[]` | :54/:55 | `drivercoord`（"x,y,x,y,..." 或 "lon,lat,..." 对） | ★ **本段折线**，可判"我在不在这一段" |
| `startPOIID` | `String` | :56 | `sstation_poiid` | |
| `start_id` | `String` | :57 | `startid` | 上车站 id |
| `start_time` | `String` | :58 | `starttime` | |
| `stationEndTime` / `stationStartTime` | `String` | :59/:61 | `stationEndTime`/`stationStartTime` | |
| `stationId` | `String` | :60 | — | 无 Java 写 |
| `subway_inport` | `SubwayPort` | :62 | `inport` | ★★ **地铁入口**（非空 ⇒ 轨道段） |
| `subway_outport` | `SubwayPort` | :63 | `outport` | ★★ **地铁出口** |
| `tmLimit` | `String` | :64 | `tm_limit` | |
| `tmcT2early` | `int` | :65 | `tmct_2early` | |
| `tripList` | `Vector<Trip>` | :66 | — | ★★ **在途车辆列表（native 写）** |
| `walk_path` | `BusPath.WalkPath` | :67 | `walk`/`startride` | ★ **步行段非 null ⇒ 这段是走路** |
| `mBusType` | `int` | :68 | `bustype` | ★ 段类型（2/3/10=轨道） |
| `mFootLength` | `int` | :69 | `footlength`/`startridelength` | 步行里程 |

**全方法**：`dealSubWayPortName(String,boolean):96`、`dealSubWayPortName(SubwayPort,boolean):367`、`getBusId():122`、`getColor():126`、`getDriverTime():143`、`getGetOffStationDesc():167`、`getGetOnStationDesc():178`、`getIntervalDesc():199`、**`getNearRealTimeBusTrip():213`**、`getSectionDirection(boolean):262`（jadx 未还原，抛 `UnsupportedOperationException`）、`getSectionFastSimpleName():336`、`getSubwayPortDesc():340`、`getTripList():360`。

内部类：`Emergency{esdescription,esstatus,eventTagDesc,ldescription,lineType,ssdescription,ssstatus}`（`:72-80`）、`IrregularTime{holiday,normalday,workday}`（`:82-86`）、`SubwayPort{GeoPoint coord, String description, String name, String subwayName}`（`:88-94`）。

### 6.3 `com.autonavi.bundle.routecommon.entity.BusPath`
文件：`amap_jadx5\...\routecommon\entity\BusPath.java`（共 222 行，`implements Serializable, IBusPathInterface`）

| 字段 | 类型 | 行 | 来源 | 备注 |
|---|---|---|---|---|
| `busindex` | `int` | :16 | JSON `busindex`（:`parseJson2BusPath` 448） | 服务端线路序号，**无 Java 读取** |
| `endfoottime` | `int` | :17 | `endfoottime`/`endridetime` | |
| `endwalk` | `WalkPath` | :18 | `endwalk`/`endride` | 末尾步行 |
| `etastatus` | `int` | :19 | `etastatus` | |
| `expense` | `double` | :20 | `expense` | |
| `expenseTime` | `int` | :21 | `expensetime` | 总时长(秒) |
| `isExtBusStartCityPath` | `boolean` | :22 | 解析期 | |
| `isRidePath` | `boolean` | :23 | 派生 | 骑行接驳 |
| `mAllFootLength` | `int` | :24 | `allfootlength` | |
| `mBusTags` | `a[]` | :25 | `busTag` | ★ **注意：`BusPath.a` 是空类（`BusPath.java:84-85` 只有 `public static class a {}`）**，`desc`/`color` 解析后被丢弃（`parseJson2BusPath:484-488` 读了 `desc`/`color` 但不存）→ **`mBusTags` 拿不到任何信息** |
| `mDataLength` | `int` | :26 | — | |
| `mEndObj` / `mStartObj` | `BusDisplayObj` | :27/:35 | `epoi`/`spoi` | |
| `mEndWalkLength` | `int` | :28 | `endfootlength`/`endridelength` | |
| `mFailTimes` | `int` | :29 | — | **死字段** |
| `mHadData` | `boolean` | :30 | — | **死字段** |
| `mNearTrip` | `Trip` | :31 | — | **死字段（永远 null）★ 现实现的兜底路径无效** |
| `mPathSections` | `BusPathSection[]` | :32 | `segmentlist` | ★★ **分段数组（顺序）** |
| `mRealTimeStatus` | `int` | :33 | — | **死字段** |
| `mSectionNum` | `int` | :34 | `segmentlist.length` | ★★ **分段数** |
| `mStartWalkLength` | `int` | :36 | `mPathSections[0].mFootLength` | |
| `mTotalLength` | `int` | :37 | `mAllFootLength + totaldriverlength` | |
| `time_tag` / `time_tag_des` | `int`/`String` | :48/:49 | `time_tag`/`time_tag_des` | 时段标签 |
| `risk_time_des` | `String` | :44 | `risk_time_des` | |
| `min_tag` | `int` | :40 | `min_tag` | |
| `totaldriverlength` | `int` | :50 | 各段 `mDriverLength` 累加（:`517`） | |
| `mstartX/mstartY/mendX/mendY` | `int` | :41/:42/:38/:39 | 计算 | |
| `taxiBusPath` / `taxi_price` / `taxt_time` | — | :45/:46/:47 | | 打车混合方案 |

方法：`isBus(int):165`、`isSubway(int):169`、`getCostDesc():174`、`getCostDistance():179`、`getCostFee():184`、`getCostTime():189`、`getDestDesc():194`、`getPathDesc():203`、`getPathIcon():208`、`getStartDesc():213`、`getStartEndName():219`，私有 `dealName/getExpenseTimeStr/getMainDes/getSectionAlertListName`。

> ❗ **`BusPath` 里没有 `getCurrentSectionIndex` 之类的方法，也没有任何"当前进度"字段。** lead 笔记里问的 `getCurrentSectionIndex`：全 dex 零命中。

`BusPaths`（`amap_jadx5\...\entity\BusPaths.java:6-24`）：`mBsid, mBusPaths:BusPath[], mDataLength, mEndDes, mPathNum, mShowInput_*, mStartDes, mTaxiTime, mTicketShow, mendX/mendY/mstartX/mstartY, mtaxiPrice`。

### 6.4 `RouteBusResultData`（`com.autonavi.minimap.route.bus.localbus`）
文件：`amap_jadx6\...\localbus\RouteBusResultData.java`（1173 行，设备在 classes7.dex）

关键私有字段（`:32-47`）：`basedata, mBusPathsResult:BusPaths, mExtBusPathList, mIsRidePath, mKey, mMethod_, mFromPoi, mToPoi, share_from_poi, share_to_poi, mReqTimeInMillis, mFocusBusPathIndex=0, mFocusStationIndex=0, mIsExtBusResult, mHasRealTimeBus, mAlternative`。

**完整方法表**（按行号）：

| 方法 | 行 | 说明 |
|---|---|---|
| `getBusDisplayObj(String)` | :49 | 解析 `spoi`/`epoi` |
| `getBusPathAlterSection(JSONObject,BusPathSection)` | :69 | 备选段 |
| **`getBusPathSection(JSONObject)`** | :143 | ★ 主段解析（含 `inport`/`outport`/`walk`/`alterlist`） |
| `getEmergency(String)` | :233 | |
| `getIrregularTime(String)` | :250 | |
| **`getSubWayPort(String)`** | :263 | ★ 地铁出入口；解析失败返回 null |
| `getWalkPath(String)` | :288 | |
| `parseBusEta(BusPathSection,JSONObject)` | :356 | |
| **`parseDrivercoord(BusPathSection,JSONObject)`** | :367 | ★ 填 `mXs/mYs/mPointNum` |
| `parseEtaLink(BusEta,JSONObject)` | :388 | |
| `parseEtacoord(BusEta,JSONObject)` | :410 | |
| **`parseJson2BusPath(JSONObject,BusPaths)`** | :440 | ★ 方案解析；**`mNearTrip` 从不赋值** |
| `parseJson2ExTrainPath(JSONObject)` | :454 | 火车方案 |
| `parseJson2ExtBusPath(JSONObject,ArrayList,ArrayList)` | :462 | 多方式混合 |
| `parseJson2TaxiBusPath(JSONArray,BusPaths)` | :514 | 打车方案 |
| **`parsePassDepot(BusPathSection,JSONObject)`** | :522 | ★★ 填 `mStationNum` / `mStations[]` |
| `setIsRidePathFlag(boolean)` | :610 | |
| `getAlternative()` | :616 | |
| `getBaseData()` | :620 | |
| `getBaseDataForFavorite(int)` | :624 | |
| `getBsid()` | :642 | |
| **`getBusPathWithIndex(int)`** | :647 | ★ 方案数组取值 |
| `getBusPathsResult()` | :659 | |
| `getBusResultFootErrorData()` | :663 | 步行错误上报 |
| `getBusUserMethod()` | :746 | |
| `getClassType()` | :750 | |
| `getExtBusPath(int)` / `getExtBusPathList()` | :754/:768 | |
| **`getFocusBusPath()`** | :775 | ★★ 当前选中方案 |
| `getFocusBusPathIndex()` | :779 | 方案下标 |
| `getFocusExBusPathIndex()` / `getFocusExtBusPath()` | :787/:791 | |
| `getFocusStationIndex()` | :806 | 基本死字段 |
| `getFromAdCode()` / `getFromPOI()` / `getKey()` / `getMethod()` / `getMidPOIs()` / `getReqTime()` | :810-834 | |
| `getShareFromPOI()` / `getShareMidPOIs()` / `getShareToPOI()` | :838-854 | |
| `getToAdCode()` / `getToPOI()` | :856/:864 | |
| `hasData()` | :868 | |
| **`hasRealTimeBusLine()`** | :878 | ★ 是否有实时公交数据（`mHasRealTimeBus`，由 `isRealTime` 段置位） |
| `isExistOutageBus()` | :890 | `time_tag==2` |
| `isExtBusResult()` / `isRidePath()` / `needSaveHistory()` | :918/:922/:926 | |
| **`parse(JSONObject,int)`** | :930 | ★★ 方案整体解析入口 |
| `reset()` / `restoreData()` / `saveData()` / `setBaseData(byte[])` / `setBusPathsData(...)` | :1103-1126 | |
| `setExtBusResultFlag` / `setFocusBusPathIndex` / `setFocusExtBusPath` / `setFocusStationIndex` | :1128-1149 | |
| `setFromPOI/setKey/setMethod/setMidPOIs/setReqTime/setToPOI` | :1151-1172 | |

### 6.5 `parsePassDepot`：`mStationNum` / `mStations[]` 的真实构造（关键）

`D:\自动上岛\work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java:535-608`（节选）

```java
        int iF = us6.f("passdepotcount", jSONObject);        // :535  途经站数
        int i3 = iF + 2;                                     // :536
        busPathSection.mStationNum = i3;                     // :537  ★ 总站数 = 途经站 + 首 + 尾
        busPathSection.mStations = new Station[i3];          // :538
        if (i3 > 2) {
            if (jSONObject.has("passdepotname")) {
                strArrSplit3 = us6.h("passdepotname", jSONObject).split(" ");   // :541
            } else if (... "passdepotnamelist" ...) { ... }                     // :542-549
            strArrSplit  = us6.h("passdepotid", jSONObject).split(" ");         // :551
            strArrSplit  = jSONObject.has("passdepotcoord") ? us6.h("passdepotcoord", jSONObject).split(",") : null;  // :552
            strArrSplit2 = us6.h("depotdirection", jSONObject).split(" ");      // :553
        }
        Station station = new Station();                     // :562  ★ 第 0 站 = 上车站
        station.mName = busPathSection.mStartName;           // :563
        station.id = busPathSection.start_id;                // :564
        ... station.mX = iArr3[0]; station.mY = iArr2[0]; station.mStationdirection = us6.f("startdirection", jSONObject);  // :567-569
        busPathSection.mStations[0] = station;               // :571
        int i5 = 1;
        while (true) {
            i = iF + 1;
            if (i5 >= i) { break; }
            busPathSection.mStations[i5] = new Station();    // :578  ★ 1..passdepotcount = 途经站
            ... mName = strArrSplit[i5-1]（passdepotname）; id = strArrSplit[i5-1]（passdepotid）; 
                mStationdirection = k68.g(strArrSplit2[...])（depotdirection）;
                mX/mY = passdepotcoord 的第 (i5-1) 对 ...        // :580-593
            i5++;
        }
        Station station3 = new Station();                    // :598  ★ 最后一站 = 下车站
        station3.mName = busPathSection.mEndName;            // :599
        station3.id = busPathSection.end_id;                 // :600
        ... mX = iArr4[last]; mY = iArr[last]; mStationdirection = us6.f("enddirection", jSONObject);  // :603-605
        busPathSection.mStations[i] = station3;              // :607
```

**推论（重要，直接影响算法可行性）**：

1. `mStationNum = passdepotcount + 2`。**当 `passdepotcount == 0` 时 `mStationNum == 2`，`mStations[]` 只有首尾两站**，中间站名/坐标**全部缺失**。
2. 所以**"还有几站"要用 `mStations[]` 必须现实测：地铁段的 `passdepotcount` 是否真的 > 0**。这是本报告 **最关键的未验证项**（§9-U1）。
3. 若地铁段 `passdepotcount` 常为 0，则本方案要改用"该线路全站列表"来源 —— 候选是 `com.autonavi.minimap.route.bus.model.Bus`（线路详情，`station_num` + `stations[]` + `stationX/Y[]`，见 §7.3 备选路径）。

### 6.6 `Station.isNearestStation` 的写入点 —— 明确回答"在哪个 dex/类"

**没有写入点，任何一个 dex 都没有。**

搜索命令（可复现）：

```powershell
$roots=@('D:\自动上岛\work\amap_jadx4\sources','D:\自动上岛\work\amap_jadx5\sources',
         'D:\自动上岛\work\amap_jadx6\sources','D:\自动上岛\work\amap_jadx8\sources')
Get-ChildItem $roots -Recurse -Filter *.java | Where-Object {$_.Length -lt 3MB} |
  Select-String -Pattern 'isNearestStation'
```

唯一输出：

```
amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Station.java:9: public boolean isNearestStation;
```

即：**只有声明本身，`isNearestStation = true`、`.isNearestStation`（读取）在全 4 个 jadx 目录 0 命中** → 默认值 `false`，永远 false。**现实现里"兜底 `Station.isNearestStation`"这条分支是死代码。**
同理 `BusPath.mNearTrip` 也只有 `BusPath.java:31` 一处声明，**永远 null**。

---

## 7. Q「还有几站」的正确算法（C 部分）

### 7.1 先明确可用的三种"站数"，以及它们各自的含义

| 量 | 来源 | 含义 | 能否用于"还有几站到换乘/下车" |
|---|---|---|---|
| `Trip.station_left + 1` | 锚点①② | **车还有几站到"目标站"** | ❌ 车不是人 |
| `BusPathSection.mStationNum` | `passdepotcount + 2` | **本段总站数（含首尾）** | 只能当分母 |
| `BusPathSection.mStations[i]` + `mX/mY` | `passdepotname/passdepotcoord` | **本段站点序列 + 坐标** | ✅ **这是唯一正确基础**（前提：途经站非空，见 U1） |

### 7.2 正确算法（定位驱动，自己算乘客进度）

**原理**：既然高德不提供乘客进度，就用「本段折线/站点几何 + 手机定位」自己算：
- 用 `mXs/mYs`（本段折线）判断"我落在第几段"；
- 用 `mStations[]` 的坐标算"下一个站是第几个"；
- 下一段"真正的轨道线路段"= 从当前段往后跳，跳过 `walk_path != null` 的段；
- 到换乘/下车的站数 = 目标站索引 − 当前索引。

```
输入：
  data      : RouteBusResultData（已 hook getFocusBusPath()/parse 缓存）
  loc       : (lat, lon) 当前定位
输出：
  curLineName, nextStationName, stopsToTransfer, transferLineName,
  stopsToAlight, alightStationName, confidence

# ---- 1. 规划层：选出"当前方案的轨道段序列" ----
busPath = data.getFocusBusPath()
if busPath == null: return UNKNOWN("无选中方案")
secs = busPath.mPathSections          # 顺序数组，来自 segmentlist
rideIdxs = []                          # 所有"轨道乘坐段"下标
for i in 0 until busPath.mSectionNum:
    s = secs[i]; if s == null: continue
    isRail = false
    if BusPath.isSubway(s.mBusType): isRail = true                     # 官方判定
    if s.subway_inport != null || s.subway_outport != null: isRail = true   # 地铁出入口强信号
    if s.walk_path != null: isRail = false                             # 步行段一定带 walk_path
    if isRail: rideIdxs.add(i)

# ---- 2. "到换乘还有几站" / "换哪条线"：靠段序列，不靠定位 ----
#  换乘站 = 当前轨道段的 mEndName；换乘线 = 下一个轨道段的 mSectionName
#  但"当前是哪一段"需要第 3 步
# ---- 3. 用定位确定当前段 + 当前站索引 ----
best = null
for i in rideIdxs:
    s = secs[i]
    d = distanceToPolyline(loc, s.mXs, s.mYs)      # 到本段折线的最短距离(米)
    if best == null or d < best.d: best = (i, d)
if best == null or best.d > MAX_SNAP_M:            # 例如 3000m：定位不在任何轨道段上
    return UNKNOWN("不在任何轨道段附近")

curIdx  = best.i
curSec  = secs[curIdx]

# 站索引：优先用站点坐标最近点（需要 mStations 有效）
curStop = -1
if curSec.mStations != null and curSec.mStationNum > 2:
    # 注意 mStations[0]=上车站, mStations[mStationNum-1]=下车站
    # 用"已走过的里程"而不是最近点，避免跳站/回退抖动
    curStop = nearestStationIndexOnPolyline(loc, curSec)   # 见 7.4
if curStop < 0:
    # mStations 不可用 → 只能给"当前线路/下一站名"这些段级信息，站数标 UNKNOWN
    stopsToTransfer = -1; stopsToAlight = -1
else:
    stopsToTransfer = (curSec.mStationNum - 1) - curStop     # 到本段下车站(换乘站/终点)
    stopsToAlight   = stopsToTransfer
    for j in rideIdxs where j > curIdx:
        stopsToAlight += secs[j].mStationNum - 1              # 后续轨道段的总站数累加

# ---- 4. 下一站名 ----
nextStationName =
    if curSec.mStations != null and curStop >= 0 and curStop + 1 <= curSec.mStationNum - 1:
        curSec.mStations[curStop + 1].mName
    else: UNKNOWN

# ---- 5. 换乘信息 ----
nextRide = rideIdxs.firstOrNull { it > curIdx }
transferStationName = curSec.mEndName                        # 本段终点 = 换乘站
transferLineName    = nextRide?.let { secs[it].mSectionName } # ★ 跳过步行段后的下一条轨道线
transferLineKey     = nextRide?.let { secs[it].mExactSectionName ?: secs[it].subway_inport?.subwayName }

curLineName = curSec.mSectionName ?: curSec.subway_inport?.subwayName ?: curSec.mExactSectionName
curLineColor = curSec.mRouteColor                            # 已带 '#'，可直接上色

# ---- 6. 明确"下车" = 最后一个轨道段 ----
lastRide = rideIdxs.last()
alightStationName = secs[lastRide].mEndName
isOnLastRide = (curIdx == lastRide)
```

### 7.3 关键实现细节（避免再次踩坑）

1. **跳步行段**：不要用 `secs[idx+1]`，改成"从 `rideIdxs` 里取 `> curIdx` 的第一个"。`rideIdxs` 已经过滤了 `walk_path != null` 的段和 `mBusType` 非轨道的段。
2. **`mStations[0]` 是上车站、`mStations[mStationNum-1]` 是下车站**（`parsePassDepot:562-607` 实证），所以"到本段终点还有几站 = `mStationNum - 1 - curStop` **而不是** `mStationNum - curStop`"。这点很容易差 1。
3. **`mStations[i]` 的坐标单位是地图 GL 坐标（int），不是经纬度**：`u32.h(lon, lat)` → `Point{x,y}`。要和手机定位比，必须用同一套投影（用高德的 `u32.e(x,y)` 反向，或直接用 `AMapAppGlobal` 的地图投影工具；小岛在 App 进程内 hook，可直接调用 `com.autonavi.jni.eyrie.amap.gmap...`/`u32` 的公开方法）。⚠️ 这条是**未验证项 U3**（反向函数名未确认）。
4. **备选站表来源**（若 U1 证实地铁段 `passdepotcount == 0`）：
   `com.autonavi.minimap.route.bus.model.Bus`（`amap_jadx6\...\route\bus\model\Bus.java:20-66`）有完整线路站表：
   ```java
   public int station_num;            // :53
   public String[] stations;          // :57  站名
   public int[] stationX;             // :51
   public int[] stationY;             // :52
   public String[] stationIds;        // :49
   public int[] stationdirection;     // :54
   public int[] stationstatus;        // :58  每站状态
   public String type;                // :62  实际是 int（:83 bus.type = jSONObject.optInt("type")）
   public BusSubwayInfo subwayInfo;   // :66  该线路各站可换乘的地铁
   ```
   站点坐标在 `Bus.parse` 里由 `stations[i].xy_coords` 解析（`Bus.java:221-226`）。**这是"该线全部站点"的最完整来源**，但需要额外 hook 线路详情请求。
5. **`mExactSectionName` vs `mSectionName` 的取舍**：
   - `mExactSectionName`（JSON `bus_key_name`）= **线路 key**，是 `getNearRealTimeBusTrip` 匹配用它，稳定、适合做 key；
   - `mSectionName`（JSON `busname`）= **展示名**（"地铁1号线"），适合上岛显示。
   两者都拿，key 用于去重/变色，name 用于显示。

### 7.4 「当前在第几站」的稳健算法（防抖动）

```
nearestStationIndexOnPolyline(loc, sec):
    poly = sec.mXs/mYs
    # 1) 找折线上离 loc 最近的顶点下标 k 及其累计里程 dist[k]
    k = argmin_k distance(loc, poly[k])
    # 2) 用"累计里程"映射到站：需要每个站的里程站序位置。
    #    高德不直接给站里程 → 用"每站坐标投影到折线上取最近顶点"得到 stationVertex[j]
    # 3) 用单调性约束 + 迟滞(hysteresis)防抖：
    if lastIdx >= 0:
        if k < stationVertex[lastIdx]:      # 倒退：可能是定位漂移或列车反向
             if 连续 N 次(N=3) 都倒退: lastIdx = k    # 接受倒退（坐反方向）
             else: 保持 lastIdx
        else:
            lastIdx = max(lastIdx, 到 k 之前已经越过的最大站号)
    # 4) 到站判定：distance(loc, poly[stationVertex[j]]) < 100m → 视为在该站
```

**更省事的替代**：只算"离我最近的站"（欧氏距离最小），然后要求**索引单调不减**（除非连续 3 次倒退）。地铁站间距 800~2000m，欧氏最近站在绝大多数情况下就等于正确站，且实现量极小。**建议先上这个版本，再看 U1 数据决定要不要上折线里程版。**

### 7.5 未知值怎么表示（Q7 的第二问）

**结论：`remainStops` 不要用 `Int` + `coerceAtLeast(0)`。改成 `Int?`（Kotlin nullable），或引入显式三态。**

理由：现行 `coerceAtLeast(0)` 会把"字段缺失/解析失败/该站无数据/native 未下发"全部压成 `0`，而 `0` 在 UI 语义里是"已经到站/马上到站"，会产生**假到站**。代码侧已有反例证明"未知要单独表达"：高德自己的 `StationDescOverlayView.java:137-141` 解析失败就给 **`-1`**，不是 `0`。

推荐数据结构（Kotlin 草案，仅示意，不在本次改动范围）：

```kotlin
data class MetroInfo(
    // —— 段级（只要看到方案就能给，一定可靠）——
    val lineName: String,              // mSectionName / subwayName
    val lineKey: String?,              // mExactSectionName
    val lineColor: String?,            // mRouteColor，已带 '#'
    val boardStation: String,          // mStartName
    val alightStation: String,         // 本段 mEndName
    val isLastRide: Boolean,           // 是否最后一段轨道

    // —— 换乘级（段序列推导，可靠）——
    val transferStation: String?,      // 下一轨道段存在时 = 本段 mEndName
    val transferLine: String?,         // 下一轨道段的 mSectionName（已跳步行段）
    val transferTip: String?,          // mTransferTip 原文

    // —— 站级（需要定位 + mStations 有效，可能未知）——
    val currentStopIndex: Int? = null,     // null = 未知
    val stopsToTransfer: Int? = null,      // null = 未知（★ 不要用 0 兜底）
    val stopsToAlight: Int? = null,        // null = 未知
    val nextStationName: String? = null,

    // —— 数据新鲜度（供 UI 决定要不要显示"更新中"）——
    val dataAtElapsedMs: Long,             // 锚点①/② 最后一次命中的 elapsedRealtime
    val confidence: Confidence,            // HIGH(定位命中轨道段且站表有效) / MEDIUM(只到段级) / UNKNOWN
) {
    enum class Confidence { HIGH, MEDIUM, UNKNOWN }
}

// UI 侧渲染规则（避免"0 站"误导）
// stopsToTransfer == null  → 显示「— 站」或不显示该胶囊
// stopsToTransfer == 0     → 显示「即将到站/换乘」
// stopsToTransfer == 1     → 显示「还有 1 站」
```

**如果一定要保留 `Int`**：约定 `-1 = 未知`、`0 = 已到站`、`>0 = 剩余站数`，并在**每一个写入点**都显式跳过未知（`if (raw < 0) return -1`），**禁止** `coerceAtLeast(0)`。

---

## 8. 风险与未验证项

### 8.1 已验证（可直接依赖）

| # | 结论 | 证据 |
|---|---|---|
| V1 | `Trip` = 车辆实时状态，字段与 `RealTimeBusInfo` 同构 | §2.3 |
| V2 | `station_left` = 车辆到"查询目标站"隔几站，显示 +1 | §2.4（两处独立 UI 同构） |
| V3 | `station_left`/`tripList` Java 层零写入，来自 native | §2.6 |
| V4 | `getNearRealTimeBusTrip()` = 按线路过滤 + `dis` 最小 = 最近一辆车 | §2.5 |
| V5 | `isNearestStation`、`mNearTrip`、`mRealTimeStatus`、`mFailTimes`、`mHadData` 是死字段 | §3.2、§6.6 |
| V6 | `mFocusBusPathIndex` = 方案下标；`mFocusStationIndex` 无业务写入 | §3.2 |
| V7 | `mBusType` 无枚举常量；`isSubway={2,3,10}`、`isBus={1,4,5,6,7,8,9,16,17,18}` | §4.2 |
| V8 | `mStationNum = passdepotcount + 2`；`mStations[0]`=上车站、`[n-1]`=下车站 | §6.5 |
| V9 | 无地铁导航页；busnavi 仅接口，实现在加密 bundle | §5.2 |
| V10 | 设备 17.03 类/字段存在，但 dex 索引变了（RouteBusResultData: classes6→classes7） | §1.2 |

### 8.2 未验证项（必须真机确认后才可定稿）

| # | 未验证项 | 为什么重要 | 怎么验（只读） |
|---|---|---|---|
| **U1** | **地铁段的 `passdepotcount` 是否 > 0**（即 `mStations[]` 有没有中间站和坐标） | 决定 §7 算法能否直接用 `mStations[]`；若恒为 0 则必须走 §7.3-④ 的线路详情备选 | LSPosed 在锚点③ `getFocusBusPath()` 后 dump `mStationNum` 与 `mStations[i].mName/mX/mY`，跑一次真实地铁方案 |
| **U2** | 锚点①②的真实触发频率（是否周期、周期多少） | 决定小岛是"被动跟随"还是"自己定时兜底刷新" | §5.5 的 logcat 计时法；连续 60s 计数 |
| **U3** | GL 地图坐标(int) ↔ 经纬度 的反向换算函数（`u32.h(lon,lat)` 的逆） | §7 需要用 `mStations[].mX/mY` 和手机定位比 | 在 App 进程内 hook `u32` 类，或直接用高德 `IMapView` 的投影接口；确认后写进报告 |
| **U4** | 地铁段是否也走 `getNearRealTimeBusTrip()`（即地铁的 `isRealTime` 是否为 true、`tripList` 是否有数据） | 决定 `isRealTime` 能否当"该段有实时数据"的开关 | dump `BusPathSection.isRealTime` + `tripList.size()` |
| **U5** | `mTransferTip` 的实际文案（是否已经含"换乘X号线"可直接上岛，省掉自己拼） | 若能直接用，§7 的 transferLine 逻辑可以简化 | 同 U1 的 dump |
| **U6** | `BusRideRemindService`（加密 bundle 内）有没有暴露任何 Java 可见的 Binder/回调 | 若有，可能是比①②更好的"官方到站提醒"信号 | `adb shell dumpsys activity services com.autonavi.minimap`（只读），或在 LSPosed 里枚举 `BusServiceManager` 的注册 observer |

### 8.3 结构性风险

| 风险 | 影响 | 缓解 |
|---|---|---|
| **版本漂移**：本地 17.02.2 / 设备 17.03.0（且设备多 1 个 dex、类所在 dex 变了） | 行号/偏移类结论全部失效 | 一律按**类名+方法签名** hook，不按 dex 索引；升级后重跑 §1.2 的存在性扫描 |
| **加密 bundle**：地铁/公交 UI 与 `BusRideRemindService` 在 `bundles.oajx`（高熵） | 无法静态确认轮询调度、无法 hook UI 层 | 只 hook dex 内窄腰（§5.4）；用真机计时补 |
| **高德随时可改 JSON key**（`bus_key_name`/`passdepotcoord`/`inport` 等） | 解析层变化，字段变 null | 代码里对每个字段做 null/长度校验，未知一律走 `null`（§7.5） |
| **`getFocusStationIndex()` 是死字段**，若后续真机上出现非 -1 值，可能是 bundle 写入的 | 曾被误当"当前站" | 不要用；真要观察，先 dump 一段时间确认稳定语义 |
| **`coerceAtLeast(0)` 造成"假到站"** | 岛上显示"0 站"误导用户 | 改 nullable / -1 三态（§7.5） |

---

## 9. 附：本次调查用到的关键命令（全部只读，可复现）

```powershell
# 设备版本 / 包信息
adb -s 952af712 shell "dumpsys package com.autonavi.minimap" | Select-String 'versionName|versionCode|codePath'
adb -s 952af712 shell "md5sum /data/app/~~HYOO7R6B43QOC8HSeAD_yA==/com.autonavi.minimap-tBqvVXW_Fo4XRHxU2fKPsg==/*.apk"

# 拉到临时目录（不落工作区）
adb -s 952af712 pull "/data/app/.../base.apk" $env:TEMP\amap_dev_base.apk

# 设备 dex 类型表解析（string_ids/type_ids 直读；脚本正文见 §9.1，存到 %TEMP%\dex_toollib.py）
py -3 $env:TEMP\dex_toollib.py $env:TEMP\amap_dev_base.apk Trip BusPathSection RouteBusResultData
py -3 $env:TEMP\dex_toollib.py $env:TEMP\amap_dev_base.apk BusRideRemind route/bus/navi BusNaviPage

# 本地 dex 二进制常量扫描（同一脚本，第一个参数也可以直接给目录）
py -3 $env:TEMP\dex_toollib.py "D:\自动上岛\work\amap_dex" subway   # 全 8 dex 类型表里筛 'subway'
py -3 $env:TEMP\dex_toollib.py "D:\自动上岛\work\amap_dex" busnavi
py -3 $env:TEMP\dex_toollib.py "D:\自动上岛\work\amap_dex" NaviInfo

# 源码级检索（jadx 输出）
$roots=@('D:\自动上岛\work\amap_jadx4\sources','D:\自动上岛\work\amap_jadx5\sources',
         'D:\自动上岛\work\amap_jadx6\sources','D:\自动上岛\work\amap_jadx8\sources')
Get-ChildItem $roots -Recurse -Filter *.java | Where-Object {$_.Length -lt 3MB} |
  Select-String -Pattern 'station_left|isNearestStation|mNearTrip|mBusType|getNearRealTimeBusTrip|BUS_TYPE'

# 强制反编译被 jadx 跳过的长方法（输出到 %TEMP%，不改工作区）
$env:JAVA_HOME='D:\Android\jbr'
& "C:\Users\Tanxue0118\Tools\jadx\bin\jadx.bat" --show-bad-code --no-res -d $env:TEMP\amap_c6 `
  --single-class "com.autonavi.minimap.route.bus.localbus.RouteBusResultData" `
  "D:\自动上岛\work\amap_dex\classes6.dex"
```

> `--show-bad-code` 这一步很关键：默认 jadx 把 `parseJson2BusPath` / `parseJson2TaxiBusPath` / `parseJson2ExTrainPath` 三个方法 dump 成 `UnsupportedOperationException`（"Method dump skipped, instructions count: 640/580/893"），**`mNearTrip` 是否被赋值这个判断就是靠这一步才做实的**（重编译后 `mNearTrip` 在全文 0 命中）。

### 9.1 `dex_toollib.py`（本报告全部 dex 类型表结论的复现脚本，存到 `%TEMP%\dex_toollib.py`）

```python
import struct, sys, os, zipfile

def dex_types(data):
    # dex header: string_ids_size@0x38, string_ids_off@0x3C, type_ids_size@0x40, type_ids_off@0x44
    sis, sio, tis, tio = struct.unpack_from('<IIII', data, 56)
    out = []
    for i in range(tis):
        sidx = struct.unpack_from('<I', data, tio + 4 * i)[0]
        so = struct.unpack_from('<I', data, sio + 4 * sidx)[0]
        n = 0; sh = 0
        while True:
            b = data[so]; so += 1
            n |= (b & 0x7f) << sh; sh += 7
            if b < 0x80: break
        out.append(data[so:so + n].decode('utf-8', errors='replace'))
    return out

def iter_dex(src):
    if os.path.isdir(src):
        for f in sorted(os.listdir(src)):
            if f.endswith('.dex'):
                yield f, open(os.path.join(src, f), 'rb').read()
    else:
        z = zipfile.ZipFile(src)
        for f in sorted(z.namelist()):
            if f.endswith('.dex'):
                yield f, z.read(f)

def main():
    src = sys.argv[1]
    kws = sys.argv[2:] or ['busnavi']
    for name, data in iter_dex(src):
        ts = None
        for kw in kws:
            if ts is None:
                ts = dex_types(data)
            hits = [t for t in ts if kw.lower() in t.lower()]
            if hits:
                print('#####', kw, '->', name, len(hits))
                for h in hits[:40]:
                    print('   ', h)

main()
```

自测输出（本地 17.02.2 的 `work\amap_dex`，`busnavi`）：

```
##### busnavi -> classes.dex 2
    Lcom/autonavi/bundle/busnavi/api/IBusNaviService;
    Lcom/autonavi/bundle/busnavi/api/IBusSaveUtil;
##### busnavi -> classes5.dex 5
    Lcom/autonavi/bundle/busnavi/api/IBusErrorReport;
    Lcom/autonavi/bundle/busnavi/api/IBusNaviService;
    Lcom/autonavi/bundle/busnavi/api/IBusRequest;
    Lcom/autonavi/bundle/busnavi/api/IBusSaveUtil;
    Lcom/autonavi/minimap/route/bus/impl/BusNaviService;
##### busnavi -> classes6.dex 4
    Lcom/autonavi/bundle/busnavi/api/IBusNaviService;
    Lcom/autonavi/bundle/busnavi/api/IBusRequest;
    Lcom/autonavi/bundle/busnavi/api/IBusSaveUtil;
```

> 说明：调查过程中我曾在 `work\` 下放过 3 个临时脚本（`_dexscan.py` / `_dexscan2.py` / `_dexls.py`），**已全部删除**，其功能已合并进上面的 `dex_toollib.py`（落在 `%TEMP%`，不占工作区）。报告以外的 `D:\自动上岛` 文件均未改动。

---

## 10. 改动建议（只给结论，本次不动 `app-superisland` 源码）

1. **删掉** `AmapProbe` 里所有基于 `Trip.station_left` 的"剩余站数"取值，以及 `Station.isNearestStation`、`BusPath.mNearTrip` 两条兜底（**死字段，永远拿不到**）。
2. **改选段逻辑**：从"第一个 `mBusType ∈ {2,3,10}` 的段"改成 §7.2 的 `rideIdxs` 序列（过滤 `walk_path != null`、`inport/outport` 补强），并根据定位判定 `curIdx`；**"当前线路"用 `mSectionName`，稳定 key 用 `mExactSectionName` / `subway_inport.subwayName`。**
3. **换乘线**取 `rideIdxs` 里 `> curIdx` 的第一个段（自动跳过步行段），**不要用 `sections[idx+1]`**。
4. **"还有几站"改为定位驱动**（§7.2/§7.4）：先上"离我最近的站 + 索引单调不减"的简版，等 U1 证实 `mStations[]` 有中间站再上折线里程版。
5. **驱动源换成** §5.4 的锚点 ①②（`parseRealTime` / `requestBusRealTime`），并**保留一个 30~60s 的自兜底定时器**（因为轮询频率未知，U2）。
6. **未知值改 nullable**（§7.5），**移除 `coerceAtLeast(0)`**。
