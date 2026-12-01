> [共用] 高德地图地铁导航上岛分析（本机 APK 静态实证）：miui.focus 命中真相、岛 SDK 判定、地铁数据链全套字段。

# 高德地图（com.autonavi.minimap）地铁导航上岛分析

> 分析对象：`D:\自动上岛\apk\autonavi.apk`（XAPK）解包 → `apk\autonavi_base.apk`（164456253 B）
> 分析方式：8 个 dex 全量字符串/类/方法扫描 + jadx 全量反编译（classes4/5/6/8）+ 插件侧 MIUISystemUIPlugin.apk 对照
> 真机：**本机 `adb devices` 长期为空，全部结论均为静态分析，无一条经真机验证**
> 标注约定：【实证】= 从我本次实际执行的命令输出或反编译源码直接读出；【推断】= 基于实证代码逻辑推导；【未取得】= 没查到

---

## 0. 结论速览

| # | 问题 | 结论 | 实证 / 推断 | 证据位置 |
|---|---|---|---|---|
| 1 | 地铁导航通知 extras 里有没有 `miui.focus.param` | **有，但不在导航通知上**。全 APK 只有 2 处写 `miui.focus.param`，都在穿戴互联 SDK（`com.amap.bundle.wearable.connect`）的 `IDevice` 实现里，用来给**手表/车机焦点卡**发通知，与导航无关 | 【实证】 | `work\amap_jadx4\sources\defpackage\y28.java:132`、`i28.java:86`；8 dex 扫 `miui\.focus` 仅 classes4.dex 命中 6 个字符串 |
| 2 | 那段 param 能上超级岛吗 | **不能**。载荷里没有 `param_island`（16 个字段里一个都没有），`FocusNotifUtils.hasIslandData()` 直接 `return false`，`FocusNotificationController.inflateFinishCallback` 走 `removeByKey` → 永远进不到 `addDynamicIslandView` | 【实证】插件源码 + 【推断】执行路径 | `FocusNotifUtils.java:282-308`、`FocusNotificationController.java:604-620` |
| 3 | 有没有集成 `com.xiaomi.island.sdk` | **没有**。`uv0` 只有空壳类 `Luv0;`（`DexMethod` 按 owner=`^uv0` 反查 **0 个方法**）；`showRawParamV2` / `hasFocusPermission` / `buildParamV2` / `RawParam` / `com.xiaomi.island` / `xiaomi/island` 全 8 dex **零命中** | 【实证】 | 见 §3 命令与输出 |
| 4 | `param_v2` / `param_v3` / `param_island` / `islandProperty` / `canShowFocus` / `miui.systemui.notification` | **全 8 dex 零命中** | 【实证】 | 见 §3 |
| 5 | 官方白名单里有高德吗 | **有，`config_canShowFocusPackages`（31 包）第一位**；但高德**不在** `config_canShowCustomFocusPackages`（13 包）→ 不能走 `miui.focus.rv` 自绘路径，只能走纯 JSON | 【实证】lead 的 aapt2 输出 | 见 §6.0 |
| 6 | 地铁数据源在哪（最重要） | **完整数据链已定位**：`RouteBusResultData.getFocusBusPath()` → `BusPath.mPathSections[]` → `BusPathSection`（线路名/起终点/站数组/换乘提示/地铁出入口）→ `Trip.station_left`（**还剩几站**）+ `Trip.lindName`（当前线路）、`Trip.stationName`（下一站） | 【实证】字段与赋值全读出 | 见 §4 |
| 7 | 通知构建入口在哪 | 高德所有导航/骑行/步行的常驻通知都收敛到 `NotifyServiceImpl.h(ts4,int,String,String,String,List)`，最终 `NotificationManager.notify(int, Notification)` 或 `Service.startForeground`；**AJX 层还有一条通用入口** `ModuleAmapNotification.startForegroundNotification*`。**可以在这两处 before 改 extras** | 【实证】 | 见 §5 |
| 8 | 有 ContentProvider / 广播能读导航状态吗 | **没有**。19 个 provider 全是文件/推送/桌面卡片类，无一暴露导航或公交状态；广播里只有桌面小部件 `dataUpdate` 和红绿灯，**没有地铁/公交进度** | 【实证】 | 见 §6 |
| 9 | 高德是否"应该"已支持（官方给了通道） | 官方给了**准入**（31 包第一位）但**没给自绘权**（不在 13 包内），而高德自己**没实现纯 JSON 的导航岛载荷** → 现状就是**不上岛，需要外部注入** | 【推断】 | §0 第 1/2/5 条综合 |

**一句话**：高德把 `miui.focus.param` 写进了**手表/车机焦点卡**通道，而且写的还是**缺 `param_island` 的残废载荷**；导航/地铁链路上完全没碰岛协议。地铁上岛必须**我们自己注入**，数据从 `Trip` / `BusPathSection` 取。

---

## 1. APK 基本信息

| 项 | 值 | 来源 |
|---|---|---|
| 下载 URL | `https://d.apkpure.net/b/APK/com.autonavi.minimap?version=latest` | 任务给定 |
| 容器格式 | **XAPK（zip 分包），不是普通 APK** | 【实证】`Get-Item` 到 249121429 B，`zipfile.namelist()` 只有 6 条 |
| 容器大小 | 249,121,429 B | 【实证】 |
| package_name | `com.autonavi.minimap` | 【实证】`work\amap_xapk\manifest.json` |
| version_code | `170105` | 【实证】同上 |
| version_name | `17.02.2.2014` | 【实证】同上 |
| min_sdk_version | `23` | 【实证】同上 |
| target_sdk_version | `35` | 【实证】同上 |
| split_configs | `config.arm64_v8a`, `config.en`, `config.mdpi` | 【实证】同上 |
| 签名 DN | `CN=minimap, OU=mobile department, O=autonavi, L=beijing, ST=beijing, C=cn` | 【实证】`apksigner verify --print-certs` |
| 签名 SHA-256 | `b36c0b80cb2417e7fe4c3df01a2d163a7d8443604dd276a2bc1ab0d325102e3e` | 【实证】同上 |
| 签名 SHA-1 | `edd04a696a0dcd4129820a1c03ab16943ec6c53f` | 【实证】同上 |
| SourceStamp | `CN=Android, O=Google Inc.`（Google Play 来源戳） | 【实证】同上 |

### 1.1 XAPK 内容（实证）

```
com.autonavi.minimap.apk  164456253   ← base APK，8 个 dex 全在这里
config.arm64_v8a.apk       83378338   ← native lib，无 dex
config.en.apk                721305   ← 语言资源，无 dex
config.mdpi.apk              492597   ← 密度资源，无 dex
icon.png                      66232
manifest.json                  5944
```

命令（实证）：
```powershell
py -3 -c "import zipfile;[print(n, zipfile.ZipFile(r'apk\autonavi.apk').getinfo(n).file_size) for n in zipfile.ZipFile(r'apk\autonavi.apk').namelist()]"
```

### 1.2 dex 结构（实证）

base APK 内 8 个 dex，抽出到 `work\amap_dex\`：

| dex | 字节 |
|---|---|
| classes.dex | 8,626,116 |
| classes2.dex | 8,993,212 |
| classes3.dex | 9,728,480 |
| classes4.dex | 8,564,124 |
| classes5.dex | 8,558,480 |
| classes6.dex | 7,345,948 |
| classes7.dex | 7,366,608 |
| classes8.dex | 7,799,928 |
| **合计** | **66,982,896** |

抽取命令（实证）：
```powershell
py -3 -c "
import zipfile,os
os.makedirs(r'D:\自动上岛\work\amap_dex',exist_ok=True)
z=zipfile.ZipFile(r'D:\自动上岛\apk\autonavi_base.apk')
for n in z.namelist():
    if n.endswith('.dex'):
        p=os.path.join(r'D:\自动上岛\work\amap_dex', n.replace('/','_'))
        open(p,'wb').write(z.read(n)); print(n, os.path.getsize(p))
"
```

### 1.3 已产出的反编译目录（本次新建，供后续复查）

| 目录 | 内容 | dex |
|---|---|---|
| `work\amap_jadx4\sources\` | 2559 个 .java（9 个类反编译失败） | classes4.dex |
| `work\amap_jadx5\sources\` | 全量（9 个类失败） | classes5.dex |
| `work\amap_jadx6\sources\` | 全量（2 个类失败） | classes6.dex |
| `work\amap_jadx8\sources\` | 5413 个 .java（16 个类失败） | classes8.dex |
| `work\amap_j28\sources\defpackage\j28.java` | 用 `--show-bad-code` 单独补出的 `j28` 全文 | classes4.dex |

对应命令：
```powershell
cd D:\自动上岛
tools\jadx-lead\bin\jadx.bat --no-res -j 8 "work\amap_dex\classes4.dex" -d work\amap_jadx4
tools\jadx-lead\bin\jadx.bat --no-res --show-bad-code --single-class "defpackage.j28" "apk\autonavi_base.apk" -d work\amap_j28
```

---

## 2. Q1：地铁导航通知 extras 里有没有 `miui.focus.param`

### 2.1 全量字符串扫描（实证）

```powershell
cd D:\自动上岛\tools
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) {
  java DexScan.java strings $d.FullName "miui\.focus" 2>&1 | Where-Object { $_ -notmatch '^\[' }
}
```
输出（**只有 classes4.dex，只有 6 条**）：
```
classes4.dex	miui.focus.param
classes4.dex	miui.focus.pic_forward
classes4.dex	miui.focus.pic_forward_v2
classes4.dex	miui.focus.pic_large
classes4.dex	miui.focus.pics
classes4.dex	miui.focus.tickerPicDark
```

把正则收紧再确认一次（实证）：
```powershell
java DexScan.java strings ..\work\amap_dex\classes4.dex "miui\.focus\.(isFocus|rv|ticker|actions|meta|pics|param)"
```
输出：
```
classes4.dex	miui.focus.param
classes4.dex	miui.focus.pics
classes4.dex	miui.focus.tickerPicDark
```

→ **`miui.focus.isFocus`、`miui.focus.rv`、`miui.focus.actions`、`miui.focus.meta` 全部零命中。**
→ 说明高德**从未写** `miui.focus.isFocus=true`（那正是 shell 侧 `FocusUtils.isFocusNotification` 的第一判据），也**从未自绘** `miui.focus.rv`。

全 `miui.` 前缀扫一遍，确认没有漏（实证）：
```powershell
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) { java DexScan.java strings $d.FullName "^miui\." 2>&1 | Where-Object { $_ -notmatch '^\[' } }
```
关键结果摘要：
```
classes.dex    miui.os.Build
classes2.dex   miui.intent.action.APP_PERM_EDITOR / miui.util.FeatureParser
classes4.dex   miui.focus.param / .pics / .pic_forward / .pic_forward_v2 / .pic_large / .tickerPicDark
classes4.dex   miui.intent.action.APP_PERM_EDITOR / miui.os.MiuiInit
classes5.dex   miui.app.MiuiFreeFormManager / miui.appwidget.action.APPWIDGET_UPDATE
classes7.dex   miui.os.Build
classes8.dex   miui.enableFloat / miui.enableKeyguard / miui.customHeight / miui.isGrayscaleIcon / miui.messageCount / miui.util.NotificationHelper
```
其中 classes8.dex 的 `miui.enableFloat` / `miui.enableKeyguard` / `miui.customHeight` 全部来自**小米推送 SDK**（`com.xiaomi.push.service.ag` / `dx` / `dy` / `dv`），与超级岛焦点协议无关（它们是通知栏样式开关，不是 `miui.focus.*`）。【实证】`work\amap_jadx8\sources\com\xiaomi\push\service\ag.java:111,212`

### 2.2 命中点定位（实证）

用自写脚本按 `const-string` 反查引用方法（脚本：`docs\metro\_scratch\amap_scan.py`，只用 `string_ids` + `code_item`，不碰 `class_data` 顺序）：

```powershell
py -3 docs\metro\_scratch\amap_scan.py refs "D:\自动上岛\work\amap_dex\classes4.dex" "miui\.focus"
```
（该脚本对单 dex 能跑，但对 8 个 dex 串行太慢，被 kill；改用 jadx 全量反编译后 grep，等价结论：）

```powershell
Select-String -Path work\amap_jadx4\sources\defpackage\*.java -Pattern 'miui\.focus'
```
输出（实证，**只有 2 个文件、共 9 行**）：
```
defpackage\i28.java:86:   bundle.putString("miui.focus.param", jSONObject2.toString());
defpackage\i28.java:105:  bundle2.putParcelable("miui.focus.pic_large", Icon.createWithBitmap(this.g));
defpackage\i28.java:106:  bundle.putParcelable("miui.focus.pics", bundle2);
defpackage\y28.java:117:  jSONObject2.put("aodPic", "miui.focus.pic_forward");
defpackage\y28.java:119:  jSONObject2.put("tickerPic", "miui.focus.pic_forward");
defpackage\y28.java:132:  bundle.putString("miui.focus.param", string);
defpackage\y28.java:136:  bundle2.putParcelable("miui.focus.pic_large", iconCreateWithResource);
defpackage\y28.java:137:  bundle2.putParcelable("miui.focus.pic_forward", iconCreateWithResource);
defpackage\y28.java:138:  bundle.putBundle("miui.focus.pics", bundle2);
```

（另有一个 `j28` 用 `miui.focus.pic_forward_v2` / `miui.focus.tickerPicDark`，见 §2.3。）

### 2.3 三处命中全文（实证，逐行读出）

#### 处 1 — `defpackage/i28`（`extends im0<y02> implements IDevice`）

文件：`work\amap_jadx4\sources\defpackage\i28.java`（classes4.dex）

```java
public final class i28 extends im0<y02> {
    public NotificationManager c;
    public NotificationCompat.Builder d;
    public AtomicBoolean e;
    public String f;        // 上次的图片路径
    public Bitmap g;
    public Context h;

    @Override // IDevice
    public final void connect() throws JSONException {
        this.e.set(true);
        this.b.onConnect(this, 1, xz.a("connect_success", this.a.b, "xiaomi_focus"));
        this.c = (NotificationManager) this.h.getSystemService(NotificationManager.class);
        this.d = new NotificationCompat.Builder(this.h, ts4.M.c);   // ts4.M = share_taxi（ORDER 组）
        kw7.a("XIAOMIConnectManager", "connect");
    }

    @Override // IDevice
    public final void disconnect() {
        vj.A("sharetrip.taxi", "wearable_notification", "焦点卡 focus - disconnect");
        this.e.set(false);
        this.c.cancel(1234);              // ★ 通知 id 硬编码 1234
        ... this.g.recycle() ...
    }

    @Override // IDevice
    public final void isSupport(uq0 uq0Var, IDevice.Callback callback) {
        boolean z = Settings.System.getInt(this.h.getContentResolver(),
                                           "notification_focus_protocol", 0) > 0;
        kw7.a("XIAOMIConnectManager", "isSupport = " + z);
        callback.onCallback(z);
    }

    @Override // IDevice
    public final void send(String str, IDeviceSendCallback cb) throws JSONException {
        try {
            if (this.c == null || this.d == null || TextUtils.isEmpty(str)) return;
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("param")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("param");   // ★ 输入是外部 JSON
                if (jSONObject2.has("title") && jSONObject2.has("content")) {
                    this.d.setSmallIcon(2131233159);
                    this.d.setContentTitle(jSONObject2.getString("title"));
                    this.d.setContentText(jSONObject2.getString("content"));
                }
                Bundle bundle = new Bundle();
                bundle.putString("miui.focus.param", jSONObject2.toString());  // ★ 原样透传，不加工
                if (jSONObject.has("schemeUrl")) { ... setContentIntent ... }
                if (jSONObject.has("pics") && jSONObject.getString("pics").contains("file://")) {
                    ... bundle2.putParcelable("miui.focus.pic_large", Icon.createWithBitmap(this.g));
                    bundle.putParcelable("miui.focus.pics", bundle2);
                }
                this.d.addExtras(bundle);
                this.c.notify(1234, this.d.build());     // ★ 发通知
            }
        } catch (Exception e) { kw7.a("XIAOMIConnectManager", "isSupport = " + e.getMessage()); }
    }
}
```

#### 处 2 — `defpackage/y28`（`deviceType = "xiaomi_ua_notification"`）

文件：`work\amap_jadx4\sources\defpackage\y28.java`

```java
public final class y28 extends im0<y02> {
    public NotificationManager c;
    public NotificationCompat.Builder d;
    public final AtomicBoolean e;
    public final Context f;

    @Override
    public final void connect() throws JSONException {
        this.e.set(true);
        this.b.onConnect(this, 1, xz.a("connect_success", this.a.b, "xiaomi_ua_notification"));
        this.c = (NotificationManager) this.f.getSystemService(NotificationManager.class);
        this.d = new NotificationCompat.Builder(this.f, ts4.z.c);   // ts4.z = ride（ROUTE 组）
        kw7.a("XiaomiUAConnectedDevice", "connect");
    }

    @Override public final String getDeviceType() { return "xiaomi_ua_notification"; }
    @Override public final String getDisplayName() { return "XiaomiUAConnectedDevice"; }

    @Override
    public final void isSupport(uq0 uq0Var, IDevice.Callback callback) {
        boolean z = Settings.System.getInt(this.f.getContentResolver(),
                                           "notification_focus_protocol", 0) > 0;
        kw7.a("XiaomiUAConnectedDevice", "isSupport = " + z);
        callback.onCallback(z);
    }

    @Override
    public final void send(String str, IDeviceSendCallback cb) throws JSONException {
        Context context = this.f;
        try {
            if (this.c == null || this.d == null) return;
            if (TextUtils.isEmpty(str)) { kw7.a("XiaomiUAConnectedDevice", "msg is empty"); return; }
            JSONObject jSONObject  = new JSONObject(str);
            String strOptString    = jSONObject.optString("mainTitle", "");
            String strOptString2   = jSONObject.optString("subTitle", "");
            String strOptString3   = jSONObject.optString("scheme", "amapuri://amap");
            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) return;

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, ts4.z.c);
            this.d = builder;
            builder.setSmallIcon(2131233159);
            this.d.setContentTitle(strOptString);
            this.d.setContentText(strOptString2);
            if (!TextUtils.isEmpty(strOptString3)) {
                this.d.setContentIntent(ds7.f(context, 0,
                    new Intent("android.intent.action.VIEW", Uri.parse(strOptString3)), 134217728));
                this.d.setAutoCancel(false);
            }

            // ★★★ 这就是高德自己会写的合法载荷，共 16 个字段
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("protocol",       1);
            jSONObject2.put("scene",          "templateRevertProgressScene");
            jSONObject2.put("aodTitle",       strOptString + strOptString2);
            jSONObject2.put("aodPic",         "miui.focus.pic_forward");
            jSONObject2.put("ticker",         strOptString);
            jSONObject2.put("tickerPic",      "miui.focus.pic_forward");
            jSONObject2.put("reopen",         "reopen");
            jSONObject2.put("title",          strOptString);
            jSONObject2.put("content",        strOptString2);
            jSONObject2.put("colorTitle",     "#FFFFFF");
            jSONObject2.put("colorContent",   "#FFFFFF");
            jSONObject2.put("colorBg",        "#000000");
            jSONObject2.put("showSmallIcon",  false);
            jSONObject2.put("enableFloat",    true);
            jSONObject2.put("padding",        true);
            jSONObject2.put("updatable",      true);
            String string = jSONObject2.toString();

            Bundle bundle = new Bundle();
            bundle.putString("miui.focus.param", string);          // ★ 写入 extras
            Icon iconCreateWithResource = Icon.createWithResource(context, 2131233159);
            if (iconCreateWithResource != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("miui.focus.pic_large",   iconCreateWithResource);
                bundle2.putParcelable("miui.focus.pic_forward", iconCreateWithResource);
                bundle.putBundle("miui.focus.pics", bundle2);
            }
            this.d.setExtras(bundle);
            this.c.notify(1237, this.d.build());                   // ★ 通知 id 硬编码 1237
            kw7.a("XiaomiUAConnectedDevice", "send title=" + strOptString + " content=" + strOptString2);
        } catch (Exception e) { kw7.b("XiaomiUAConnectedDevice", "send error = " + e.getMessage()); }
    }
}
```

#### 处 3 — `defpackage/j28`（`getDisplayName() = "NavigationCard"`，云端开关 `xiaomi_foot_ride`）

文件：`work\amap_j28\sources\defpackage\j28.java`（用 `--show-bad-code` 补出的全文）

```java
@Override // IDevice
public final void isSupport(uq0 uq0Var, IDevice.Callback callback) {
    boolean z3 = Settings.System.getInt(this.f.getContentResolver(),
                                        "notification_focus_protocol", 0) > 0;      // hasFocusFeature
    boolean zEquals = TextUtils.equals(d11.d(1, "foot_ride_config", "xiaomi_foot_ride"), "1"); // isCloudOpen
    String strB = st6.a().b("ro.mi.os.version.code");                               // isVersionCodeSupported
    ...
    if (zEquals && z && z3) z2 = true;
    callback.onCallback(z2);
}

@Override // IDevice
public final void send(String str, IDeviceSendCallback cb) throws JSONException {
    JSONObject jSONObject  = new JSONObject(str);
    JSONObject jSONObject2 = jSONObject.getJSONObject("message");     // ★ 输入 = 导航播报消息体
    String firstDesc  = jSONObject2.optString("first_desc");
    String secondDesc = jSONObject2.optString("second_desc");
    int    status     = jSONObject2.optInt("status");                 // 0=到达 3=导航中
    ...
    JSONObject jSONObject3 = new JSONObject();
    jSONObject3.put("protocol",  1);
    jSONObject3.put("scene",     "templateRevertProgressScene");
    jSONObject3.put("aodPic",    "miui.focus.pic_forward_v2");
    jSONObject3.put("tickerPic", "miui.focus.pic_forward_v2");
    jSONObject3.put("tickerPicDark", "miui.focus.tickerPicDark");
    jSONObject3.put("enableFloat", status == 3);
    jSONObject3.put("showSmallIcon", false);
    jSONObject3.put("updatable",  true);
    ...
    bundle.putString("miui.focus.param", jSONObject3.toString());
    bundle.putParcelable("miui.focus.pics", bundle2);
    this.d.addExtras(bundle);
    this.c.notify(1236, this.d.build());        // ★ 通知 id 硬编码 1236
}
```

**关键判断（【实证】）**：`j28` 吃的是**骑行/步行导航播报消息**（`first_desc` / `second_desc` / `navi_event_type` / `next_route_name` / `remain_length`），
它的名字叫 `NavigationCard`，走的是 `third_sdk_xiaomi_foot_ride_notify` 这个 **bizType 通道**，
**只服务 wearOS / 车机卡片，不发布到手机通知栏**。

### 2.4 这三处为什么上不了超级岛（实证 + 推断）

两条路都不通：

**路 A：JSON 有，但缺 `param_island` → `hasIslandData()` 判死**

`capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\FocusNotifUtils.java:282-308`（实证）：
```java
public final boolean hasIslandData(StatusBarNotification statusBarNotification) {
    if (statusBarNotification == null) return false;
    try {
        Notification notification = statusBarNotification.getNotification();
        JSONObject jSONObject = (notification == null || (bundle = notification.extras) == null
                || (string = bundle.getString("miui.focus.param")) == null) ? null : new JSONObject(string);
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("param_v2") : null;
        if (jSONObjectOptJSONObject == null && hasCustomFocusView(statusBarNotification)) {
            String string2 = statusBarNotification.getNotification().extras.getString("miui.focus.param.custom");
            jSONObject = string2 != null ? new JSONObject(string2) : null;
        }
        if (jSONObjectOptJSONObject == null) jSONObjectOptJSONObject = jSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null
                ? jSONObjectOptJSONObject.optJSONObject("param_island") : null;
        if (jSONObjectOptJSONObject2 == null) {
            return false;                    // ★ 没有 param_island → false
        }
        String string3 = jSONObjectOptJSONObject2.toString();
        return string3.length() > 0;
    } catch (Exception e2) { e2.printStackTrace(); return false; }
}
```

唯一调用点 `FocusNotificationController.java:604-620`（实证）：
```java
if ((focusNotificationContent2 != null ? focusNotificationContent2.getFocusNotification() : null) == null) {
    if ((focusNotificationContent2 != null ? focusNotificationContent2.getIslandExpandedView() : null) == null
            && !this.focusNotifUtils.hasIslandData(this.sbnMap.get(str))) {
        removeByKey(str);        // ★ 没有 rv、没有 param_island → 直接移除，永不 addDynamicIslandView
        return;
    }
}
...
addDynamicIslandView(focusNotificationContent2, statusBarNotification3);   // ← 上岛在这里
```

高德 `y28` 的载荷字段清单（§2.3 处 2 逐行读出，**实证**）：
```
protocol, scene, aodTitle, aodPic, ticker, tickerPic, reopen, title, content,
colorTitle, colorContent, colorBg, showSmallIcon, enableFloat, padding, updatable
```
→ **16 个字段，零个 `param_island`，也没有 `param_v2` 包裹。**
→ `hasIslandData()` 必返回 `false` → `removeByKey` → **手机上这个载荷连岛都上不去**。

**路 B：就算补了 `param_island`，`scene` 也不对**

`FocusTemplateKt.covert()` 按 `scene` 查表，查不到直接 `return null`（实证，§7 有表）。
高德写的是 `"templateRevertProgressScene"` → 映射 `TemplateRevertProgress`（倒计时/进度回退型），
语义是「外卖/打车倒计时」，不是「地铁还有 N 站」。

**路 C：`showSmallIcon=false`**

高德三处全写 `showSmallIcon = false`，`TemplateBaseProgress` 会 `focus_small_icon.setVisibility(8)`
（`TemplateBaseProgress.java:normalViewsBuild` 实证），这正是用户常抱怨的「状态栏没有小图标」。

**结论**：这三处代码是**给小米手表 / 车机焦点卡用的**（`com.amap.bundle.wearable.connect.sdk`），
和「手机上地铁导航上岛」是完全两件事。**现状：高德地铁导航不上岛。**【实证 + 推断】

### 2.5 穿戴通道是如何被启用的（为什么这段代码平时根本不跑）

`work\amap_jadx4\sources\defpackage\vq0.java`（实证）：bizType → `IBizDeviceConfigFactory` 的静态表
```java
lq2Var = new lq2();  sparseArray.append(101,  lq2Var);   // 101 = 步行（ONFOOT）
rv5Var = new rv5();  sparseArray.append(102,  rv5Var);   // 102 = 骑行 / 导航（RIDE / NAVIGATION）
sparseArray.append(103,  new wt0());
sparseArray.append(112,  new w47());                     // 红绿灯
sparseArray.append(113,  new jf3());
sparseArray.append(111,  new s62());                     // oppo drive live view
sparseArray.append(10000, new cu3());
sparseArray.append(10100, new xt3());
sparseArray.append(20001, new a97());                    // ★ 只有这个挂 third_sdk_xiaomi_ua_notify
sparseArray.append(10200, new zt3());
sparseArray.append(AMapPlayerInitCode.BIND_SERVICE_FAILED, cy6Var);  // ★ third_sdk_xiaomi_notify（打车）
```

`rv5.getConfig()`（实证，`work\amap_jadx4\sources\defpackage\rv5.java`）里注册的设备 id：
```java
this.a.add(new uq0("amap_sdk_xiaomi_heath"));
this.a.add(new uq0("amap_sdk_xiaomi_wearable"));
this.a.add(new uq0("third_sdk_xiaomi_foot_ride_notify"));
...
if (arrayListG.contains("XIAOMI")) { bn6.l("XIAOMI"); }   // ★ 小米设备上直接跳过不注册
```

→ 全部是「穿戴/车机设备」设备树，且 **`Build.BRAND == XIAOMI` 时直接不注册**（`u61.g().contains("XIAOMI")` 分支）。
→ 在小米手机上，这几条通道**默认就被跳过**，连代码都不执行。**这进一步证实它不是手机通知栏方案。**【实证】

---

## 3. Q2：是否集成 `com.xiaomi.island.sdk`

### 3.1 三项特征逐个查（全零命中）

```powershell
cd D:\自动上岛\tools

# ① 岛 SDK 类名前缀 uv0
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) { java DexScan.java classes $d.FullName "^Luv0;" 2>&1 }

# ② 岛 SDK 方法名
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) { java DexMethod.java $d.FullName ".*" "^uv0" 2>&1 }

# ③ 岛 SDK 字符串
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) {
  java DexScan.java strings $d.FullName "showRawParamV2|hasFocusPermission|buildParamV2|RawParam|rawParam|com\.xiaomi\.island|xiaomi/island|island\.sdk" 2>&1 |
    Where-Object { $_ -notmatch '^\[' }
}
```

输出（实证）：

① 类名：
```
== classes5.dex ==
classes5.dex	Luv0;
```
→ 全 APK 只有一个名叫 `uv0` 的类，**是个单字母混淆空壳**。

② 方法反查（owner 精确匹配 `^uv0`）：
```
（空输出，0 match）
```
→ `Luv0;` **没有任何方法**，不是 SDK 内嵌入口。

③ 字符串：
```
（空输出）
```

### 3.2 `param_v2` / `param_island` / 岛私有 key 全零命中

```powershell
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) {
  java DexScan.java strings $d.FullName "param_v2|param_v3|param_island|islandProperty|canShowFocus|miui\.systemui\.notification" 2>&1 |
    Where-Object { $_ -notmatch '^\[' }
}
```
输出（实证）：
```
（空输出）
```

### 3.3 `content://statusbar.notification` 命中了，但是小米推送 SDK

```powershell
foreach ($d in Get-ChildItem ..\work\amap_dex\*.dex) {
  java DexScan.java strings $d.FullName "statusbar\.notification" 2>&1 | Where-Object { $_ -notmatch '^\[' }
}
```
输出：
```
classes8.dex	content://statusbar.notification
```
定位（实证）：
```powershell
Select-String -Path work\amap_jadx8\sources -Pattern "statusbar\.notification" -Recurse
```
```
work\amap_jadx8\sources\com\xiaomi\push\service\ag.java:374:
    return context.getContentResolver().call(Uri.parse("content://statusbar.notification"), str, (String) null, bundleA);
```
→ 这是**小米推送 SDK（`com.xiaomi.push.service`）**自己在调 SystemUI 的 provider（拿通知开关/免打扰等），
**不是高德业务代码，更不是超级岛 SDK**。

### 3.4 Q2 结论

**高德未集成 `com.xiaomi.island.sdk`。**
它跟小米的全部交集只有：`miui.os.Build` 品牌判断、`miui.util.NotificationHelper`（推送样式）、
`notification_focus_protocol`（Settings.System 读一个开关）+ 自己拼 `miui.focus.param`（手表/车机焦点卡）。

---

## 4. Q3：★ 地铁数据源（本节是全文核心）

### 4.0 先明确一条边界

**高德没有「地铁导航专用模型」**。地铁/公交是同一套「公交路线 + 实时车辆」模型，
地铁只是 `BusPathSection.mBusType` 的一个取值：

`work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPath.java:165`（实证）：
```java
public static boolean isBus(int i) {
    return i == 1 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8 || i == 9 || i == 16 || i == 17 || i == 18;
}
public static boolean isSubway(int i) {
    return i == 2 || i == 3 || i == 10;      // ★ 地铁 = busType ∈ {2, 3, 10}
}
```
→ **地铁段的判定式：`BusPath.isSubway(section.mBusType) == true`。** 【实证】

### 4.1 完整数据链（树状图，全部实证）

```
【入口 1：结果容器】
com.autonavi.minimap.route.bus.localbus.RouteBusResultData        (classes6.dex)
  implements IBusRouteResult
  │  private int mFocusBusPathIndex = 0;      ← 当前选中路线索引
  │  private int mFocusStationIndex = 0;      ← 当前所在站索引
  │  private BusPaths mBusPathsResult;
  ├─ getFocusBusPath()      : BusPath         ★ 当前选中的整条路线
  ├─ getFocusBusPathIndex() : int
  ├─ getFocusStationIndex() : int             ★ 当前第几站
  ├─ setFocusStationIndex(int)
  ├─ getBusPathWithIndex(int) : BusPath
  └─ getBusPathsResult()    : BusPaths
              │
              ▼
【路线】
com.autonavi.bundle.routecommon.entity.BusPath                    (classes5.dex)  implements IBusPathInterface
  │  public Trip              mNearTrip;          ★ 当前最近 Trip（实时进度快照）
  │  public BusPathSection[]  mPathSections;      ★ 全部分段（步行/地铁/公交交替）
  │  public int               mSectionNum;
  │  public BusDisplayObj     mStartObj, mEndObj;
  │  public int               mTotalLength, mAllFootLength;
  │  public int               mRealTimeStatus, etastatus;
  │  public static boolean isSubway(int) / isBus(int)
              │
              ├─────────────────────────┐
              ▼                         ▼
【分段】                                                       【实时进度】
com.autonavi.bundle.routecommon.entity.BusPathSection          com.autonavi.bundle.routecommon.entity.Trip
  public int     mBusType;        ★ 段类型(2/3/10=地铁)          public int    station_left;   ★★★ 还剩几站
  public String  mSectionName;    ★ 线路名("地铁2号线")           public int    arrival;        ★★★ 到站状态
  public String  mExactSectionName;★ 精确线路名                    public int    arrival_old;    ★ 上一帧状态
  public String  mStartName;      ★ 本段起点站                    public String stationName;    ★★★ 下一站名
  public String  mEndName;        ★ 本段终点(换乘站/终点站)        public String stationID;
  public int     mStationNum;     ★★★ 本段总站数                  public String lindName;       ★★★ 当前线路名(错拼)
  public Station[] mStations;     ★★★ 途经全部站                  public String lindID;
  public String  mTransferTip;    ★★★ 换乘提示文本                public int    dis;            ★ 距离(米)
  public int     mTransferType;   ★★★ 换乘类型                    public int    speed, speed_avg;
  public String  mRouteColor;     ★ 线路颜色                      public boolean startSection;
  public String  mCityCode;                                      public double lat, lon;
  public SubwayPort subway_inport;  ★ 地铁进站口                  public int    x, y;
  public SubwayPort subway_outport; ★ 地铁出站口                  public ArrayList<GeoPoint> track;
  public Vector<Trip> tripList;   ★★★ 实时车辆/进度列表           public static final int STATION_LEFT_SHRESHOLD = 1;
  public BusEta mEta;                                            public boolean isArriving();  ★★★ 正在到站
  public boolean isRealTime, isRidePath, isLoopLine;
  public BusPathSection[] alter_list;
  ├─ getNearRealTimeBusTrip() : Trip   ★ 取当前段最合适的 Trip
  └─ getTripList() : Vector<Trip>
              │
              ▼
【站点】
com.autonavi.bundle.routecommon.entity.Station
  public String  id;
  public String  mName;              ★ 站名
  public boolean isNearestStation;   ★ 是否最近站
  public int     mStationdirection;  ★ 站序/方向
  public int     mX, mY;             ★ 坐标
              │
              ▼
【分段内地铁口】
com.autonavi.bundle.routecommon.entity.BusPathSection.SubwayPort
  public String  name;          ★ 出口/入口名（"B口"）
  public String  subwayName;
  public String  description;
  public GeoPoint coord;
```

（另有一套 `com.autonavi.jni.eyrie.amap.tbt.bus.response.BusPath`（classes5.dex）是**网络响应原始模型**，
字段是 String 型，含 `segmentlist : ArrayList<BusSegment>`，`BusSegment` 里有
`busname / bustype / color / startname / endname / transfertip / transfertype / inport / outport`。
它经 `RouteBusResultData` 解析后**转成**上面 `routecommon.entity.BusPathSection`。
两条链都存在，**hook 建议用 `routecommon.entity` 那一套**，因为它是 Java 侧常驻对象。）

### 4.2 五个核心类字段全文（实证，逐行）

#### `Trip`（`work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Trip.java`）

```java
public class Trip implements Serializable, Cloneable {
    public static final int STATION_LEFT_SHRESHOLD = 1;   // ★ 到站判定阈值 = 1 站
    private static final long serialVersionUID = 5390170459345675997L;

    public int    arrival;        // 到站状态（int，不是 boolean）
    public int    arrival_old;    // 上一帧到站状态
    public int    dis;            // 距离（米）
    public double lat, lon;
    public String lindID;         // ★ 注意拼写是 lindID（高德把 line 拼成 lind）
    public String lindName;       // ★★★ 线路名
    public int    speed, speed_avg;
    public boolean startSection;  // 是否本段起点
    public String stationID;
    public String stationName;    // ★★★ 下一站名
    public int    station_left;   // ★★★★★ 还剩几站
    public ArrayList<GeoPoint> track;
    public int    x, y;

    public static class a implements Comparator<Trip> { public int compare(Trip, Trip); }

    public boolean isArriving() {                     // ★★★ 是否正在到站
        return this.arrival <= 60 || this.station_left <= 1;
    }
    public Trip m4clone() { ... }
}
```

#### `Station`（同目录 `Station.java`）

```java
public class Station implements Serializable {
    private static final long serialVersionUID = 183199811252361637L;
    public String  id;
    public boolean isNearestStation;   // ★ 最近站标记
    public String  mName;              // ★ 站名
    public int     mStationdirection;  // ★ 站序/方向
    public int     mX, mY;             // ★ 坐标
}
```

#### `BusPathSection`（同目录 `BusPathSection.java`，公共字段全列）

```java
public class BusPathSection implements Serializable {
    public BusPathSection[] alter_list;
    public int     busTimeTag;
    public String  bus_des;
    public String  bus_id;
    public int     driver_time;
    public String  endPOIID;
    public String  end_id;
    public String  end_time;
    public int     foot_time;
    public String  intervalDesc;
    public IrregularTime irregulartime;
    public boolean isLoopLine, isNeedRequest, isRealTime, isRidePath, is_night;
    public byte[]  mBusData;
    public String  mCityCode;
    public int     mDataLength, mDriverLength;
    public Emergency mEmergency;
    public String  mEndName;            // ★ 本段终点站（换乘站 / 终点站）
    public BusEta  mEta;
    public String  mExactSectionName;   // ★ bus_key_name（精确线路名）
    public int     mFailTimes;  public boolean mHadData;
    public int     mPointNum, mRealTimeStatus;
    public String  mRouteColor;         // ★ 线路颜色
    public String  mSectionName;        // ★★★ 本段线路名
    public String  mStartName;          // ★ 本段起点站
    public int     mStationNum;         // ★★★ 本段总站数
    public Station[] mStations;         // ★★★ 途经全部站
    public String  mTransferTip;        // ★★★ 换乘提示文本
    public int     mTransferType;       // ★★★ 换乘类型
    public int[]   mXs, mYs;
    public String  startPOIID, start_id, start_time, stationEndTime, stationId, stationStartTime;
    public SubwayPort subway_inport;    // ★ 地铁进站口
    public SubwayPort subway_outport;   // ★ 地铁出站口
    public String  tmLimit;  public int tmcT2early;
    public Vector<Trip> tripList;       // ★★★ 实时进度列表
    public BusPath.WalkPath walk_path;
    public int     mBusType = 0;        // ★ 段类型（2/3/10 = 地铁）
    public int     mFootLength = 0;

    public static class SubwayPort implements Serializable {
        public GeoPoint coord;
        public String   description;
        public String   name;         // ★ "B口" 之类
        public String   subwayName;
    }
    // 方法
    public Trip getNearRealTimeBusTrip();   // ★ 取本段最合适的 Trip（见 4.5）
    public Vector<Trip> getTripList();
    public String getGetOnStationDesc();    // "XX站 · C口"
    public String getGetOffStationDesc();   // "XX站 · B口"
    public String getSubwayPortDesc();
}
```

#### `RouteBusResultData`（`work\amap_jadx6\sources\com\autonavi\minimap\route\bus\localbus\RouteBusResultData.java`）

```java
public class RouteBusResultData implements IBusRouteResult {
    private int     mFocusBusPathIndex = 0;
    private int     mFocusStationIndex = 0;
    private BusPaths mBusPathsResult;
    private boolean mHasRealTimeBus;

    public BusPath getFocusBusPath() { return getBusPathWithIndex(this.mFocusBusPathIndex); }   // :775
    public int     getFocusBusPathIndex() { ... return 0; }                                     // :779
    public int     getFocusStationIndex() { ... }                                               // :806
    public void    setFocusStationIndex(int i) { ... }                                          // :1147
    public BusPath getBusPathWithIndex(int i) { ... }                                           // :647
    public BusPaths getBusPathsResult() { return this.mBusPathsResult; }                        // :659
}
```

#### `BusPath`（`work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\BusPath.java`）

```java
public class BusPath implements Serializable, IBusPathInterface {
    public int    busindex, endfoottime, etastatus, expenseTime, mAllFootLength, mDataLength;
    public double expense;
    public boolean isExtBusStartCityPath, isRidePath, mHadData;
    public a[]    mBusTags;
    public BusDisplayObj mEndObj;          // ★ 终点展示对象
    public int    mEndWalkLength, mFailTimes;
    public Trip   mNearTrip;               // ★★★ 当前最近 Trip
    public BusPathSection[] mPathSections; // ★★★ 全部分段
    public int    mRealTimeStatus, mSectionNum;
    public BusDisplayObj mStartObj;
    public int    mStartWalkLength, mTotalLength;
    public int    mendX, mendY, mstartX, mstartY, min_tag;
    public long   reqStartTime;
    public String risk_time_des, time_tag_des;
    public TaxiBusPath taxiBusPath;
    public int    taxi_price, taxt_time, time_tag, totaldriverlength;
    public WalkPath endwalk;
    public static boolean isBus(int i);     // 1,4,5,6,7,8,9,16,17,18
    public static boolean isSubway(int i);  // 2,3,10
}
```

### 4.3 「还有几站」到底是哪个字段（关键：区分三种「站数」）

| 字段 | 含义 | 是不是用户要的「还有几站」 |
|---|---|---|
| `BusPathSection.mStationNum` | **本段总站数**（全程），不是剩余 | ✗ 是分母 |
| `RouteBusResultData.mFocusStationIndex` | 用户**手动点选**的站点索引（选上车站用），不是实时进度 | ✗ |
| **`Trip.station_left`** | **实时剩余站数**（到本段终点/下一站） | ✓✓✓ **就是这个** |
| `Station.isNearestStation` | 当前最近站标记 | 辅助，用于反推索引 |

证据链（实证）：

1. `Trip.station_left` 定义 → `Trip.java:24`
2. `Trip.isArriving()` 用它做阈值 → `Trip.java:36-38`：`return this.arrival <= 60 || this.station_left <= 1;`
   （说明高德自己也把 `station_left <= 1` 当「即将到站」）
3. 同名字段在网络响应里是 `String` 型 → `BusRealTimeResponse.RealTimeBusInfo.station_left`
   （`work\amap_jadx5\sources\com\autonavi\jni\eyrie\amap\tbt\bus\response\BusRealTimeResponse.java:15`）
4. 高德 UI 真的在用它算「还有 X 站」→ `StationDescOverlayView.initRealTimeInfo`：
```java
i = Integer.parseInt(realTimeBusInfo.station_left);      // :137
...
} else if (i2 >= 60 && i2 < 1800 && i >= 0) {
    int i3 = i + 1;                                     // ★ 站数 +1 后显示
    ...
    string = i5 > 0 ? String.format(getString(2131624820), i5, i4, i3)
                    : String.format(getString(2131624735), i4, i3);   // "X 分钟后到，还有 N 站"
}
```
（`work\amap_jadx5\sources\com\autonavi\bundle\routecommute\bus\overlay\view\StationDescOverlayView.java:130-160`）

→ **`Trip.station_left` 就是「还有几站」，高德自己也是这么用的。**【实证】

### 4.4 用户需求 → 字段对照表

| 用户要显示 | 首选字段 | 备用字段 | 归属类 |
|---|---|---|---|
| **当前线路名**（"地铁2号线"） | `Trip.lindName` | `BusPathSection.mSectionName`；精确名 `mExactSectionName` | Trip / BusPathSection |
| **下一站站名** | `Trip.stationName` | `Station[].mName` + `isNearestStation` 推下一个 | Trip / Station |
| **还有几站到下一站/本段终点** | `Trip.station_left` | `mStationNum - mFocusStationIndex` | Trip / BusPathSection |
| **到换乘站还有几站** | 当前段最后一个 `Trip.station_left` | 最后一段（地铁段）的 `mStationNum - 已过站数` | Trip / BusPathSection |
| **要换乘哪条线** | 下一段的 `BusPathSection.mSectionName` | `mTransferTip`（文本，如"步行 200 米换乘"） | BusPathSection |
| **到终点站（下车）还有几站** | 最后一段地铁的 `Trip.station_left` | 最后一段 `mEndName` + `mStationNum` | Trip / BusPathSection |
| **终点站名** | `BusPathSection[last].mEndName` | `BusPath.mEndObj.mDisName` | BusPathSection / BusPath |
| **地铁进/出站口** | `BusPathSection.subway_inport.name` / `subway_outport.name` | `getGetOnStationDesc()` / `getGetOffStationDesc()` | BusPathSection |
| **是否地铁段** | `BusPath.isSubway(section.mBusType)` | `mBusType ∈ {2,3,10}` | BusPath |
| **到站提醒（该下车了）** | `Trip.isArriving()`（`arrival<=60 \|\| station_left<=1`） | `Trip.arrival` + `arrival_old` 做边沿检测 | Trip |
| **距离** | `Trip.dis` | `mEta` | Trip / BusPathSection |
| **线路颜色（做图标）** | `BusPathSection.mRouteColor` | — | BusPathSection |
| **当前第几段（第几条线）** | `BusPath.mPathSections` 遍历 + `isSubway` + `station_left` | `mSectionNum` | BusPath |

**拼写陷阱（实证，写代码必须照抄）**：`lindName` / `lindID`（不是 lineName / lineID）。
`work\amap_jadx5\sources\com\autonavi\bundle\routecommon\entity\Trip.java:16-17`。

### 4.5 三种取法

#### 方案 A（最直接）：从 `BusPath.mNearTrip` 掉一个 Trip 出来

```java
BusPath path = resultData.getFocusBusPath();     // RouteBusResultData
Trip near = path.mNearTrip;
int     leftToNext = near.station_left;          // 还剩几站
String  lineName   = near.lindName;              // 当前线路
String  nextStop   = near.stationName;           // 下一站
boolean arriving   = near.isArriving();          // 该下车了
int     distMeters = near.dis;
```
优点：一次拿到全部实时值。
**风险**：`mNearTrip` 的写入点本次**未取得**（8 dex 里没有任何代码显式写 `BusPath.mNearTrip`，
说明它由 native / JNI（`com.autonavi.jni.eyrie.amap.tbt.*`）回填，Java 侧只读）。
→ 如果 `mNearTrip` 在实时公交场景下恒为 `null`，必须走方案 B。

#### 方案 B（最稳）：从当前段的 `tripList` 取

```java
BusPathSection[] secs = path.mPathSections;
for (BusPathSection sec : secs) {
    if (!BusPath.isSubway(sec.mBusType)) continue;      // 只要地铁段
    Trip t = sec.getNearRealTimeBusTrip();               // ★ 本段最合适的 Trip
    if (t == null) continue;
    // t.station_left / t.lindName / t.stationName / t.isArriving()
}
```
`getNearRealTimeBusTrip()` 逻辑（实证，`BusPathSection.java:213-256`）：
1. `tripList` 空 → `null`
2. 用 `Trips` 里 `lindName.contains(mExactSectionName)` 过滤出本线路的车
3. 优先取 `track != null` 的，按 `Trip.a`（`dis` 升序）排序取第一个；都没 track 就按 `dis` 排序取第一个

→ **这就是「最近的一辆车」，也就是当前进度。**【实证】

#### 方案 C（保底）：自己用 `mStations` + 定位算

```java
BusPathSection cur = /* 当前段 */;
Station[] st = cur.mStations;                    // 全长 mStationNum
// mStations[0] = mStartName, mStations[n-1] = mEndName（实证，RouteBusResultData:571 / :583）
for (int i = 0; i < st.length; i++) {
    if (st[i].isNearestStation) { /* 当前第 i 站 */ }
}
int remainStations = cur.mStationNum - 1 - currentIndex;
```
配合 `resultData.getFocusStationIndex()`。
**只在 A/B 都拿不到时用**，因为要自己算定位，误差大。

### 4.6 `mStations` 的生成规则（实证，`RouteBusResultData.java:525-600`）

```java
int iF = us6.f("passdepotcount", jSONObject);   // 途经站数
int i3 = iF + 2;
busPathSection.mStationNum = i3;                        // :537  ★ 总站数 = 途经站数 + 2
busPathSection.mStations   = new Station[i3];
...
Station station = new Station();
station.mName = busPathSection.mStartName;              // :571  [0] = 起点站
station.mStationdirection = us6.f("startdirection", jSONObject);
busPathSection.mStations[0] = station;
for (int i5 = 1; i5 < iF + 1; i5++) {                   // [1..iF] = 途经站
    busPathSection.mStations[i5] = new Station();
    busPathSection.mStations[i5].mName = passdepotname[i5-1];
    ...
}
Station station3 = new Station();
station3.mName = busPathSection.mEndName;               // :583  [iF+1] = 终点站
```
→ **`mStationNum = passdepotcount + 2`；`mStations[0]`=上车站，`mStations[mStationNum-1]`=下车站。** 【实证】

### 4.7 换乘信息与地铁出入口的解析（实证）

`RouteBusResultData.java:153-154, 175`：
```java
busPathSection.subway_inport  = getSubWayPort(us6.h("inport",  jSONObject));
busPathSection.subway_outport = getSubWayPort(us6.h("outport", jSONObject));
...
busPathSection.mTransferTip = us6.h("transfertip", jSONObject);
busPathSection.mTransferType = us6.f("transfertype", jSONObject);
busPathSection.mExactSectionName = us6.h("bus_key_name", jSONObject);
```
→ 换乘提示来源是网络字段 `transfertip`，地铁口来源是 `inport` / `outport`。**全部已落到 Java 对象上，直接读即可。**【实证】

---

## 5. Q4：通知构建入口与可 hook 点

### 5.1 高德的通知构建是「统一收口」的（实证）

全 APK `NotificationCompat.Builder` / `new Notification.Builder` 共 26 处（classes4）+ 6 处（classes5），
但**导航类常驻通知**（骑行/步行/公交/打车/cruise）全部走同一套：

```
业务层（AJX / Java）
   ↓
com.autonavi.bundle.routecommon.api.INotificationServiceAdapter.notify(IRouteNotification)   ← classes6 接口
   ↓ 实现
com.autonavi.minimap.route.common.notification.NotificationServiceAdapter.notify(IRouteNotification)   ← classes6
   ↓
com.autonavi.minimap.bundle.maphome.service.INotifyService.updateBackStageInfo(ts4,int,String,String[,String[,List]])   ← classes6 接口
   ↓ 实现
com.autonavi.bundle.amaphome.compat.service.NotifyService.updateBackStageInfo(...)   ← classes5
   ↓
com.autonavi.bundle.amaphome.compat.service.NotifyServiceImpl.h(ts4,int,String,String,String,List)   ← classes5  ★ 真正 new Builder 的地方
   ↓
NotificationManager.notify(j, notification)   或   Service.startForeground(...)   或   NotifyServiceImpl.g(Notification, List)
```

#### 关键方法 1：`NotifyServiceImpl.h(...)`（**实证全文**）

文件：`work\amap_jadx5\sources\com\autonavi\bundle\amaphome\compat\service\NotifyServiceImpl.java:218-300`

```java
public final boolean h(ts4 ts4Var, int i, String str, String str2, String str3, List<Integer> list) {
    if (i <= 0) i = 2131234442;
    if (ts4Var == null || !ts4Var.equals(this.h)) a();
    this.h = ts4Var;

    Intent intent = new Intent();
    if (!TextUtils.isEmpty(str3) && (uri = Uri.parse(str3)) != null && uri.isHierarchical())
        intent = new Intent("android.intent.action.VIEW", uri);
    intent.setComponent(new ComponentName(this, "com.autonavi.map.activity.SplashActivity"));
    intent.addFlags(603979776);
    PendingIntent pendingIntentF = ds7.f(this, 0, intent, 0);

    Bundle bundle = new Bundle();
    bundle.putBoolean("com.autonavi.minimap.navigating", true);      // ★★ 导航类通知的标记 key！

    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), i);
    ...
    NotificationCompat.Builder ongoing = new NotificationCompat.Builder(this)
        .setLargeIcon(bitmapDecodeResource)
        .setSmallIcon(2131233159)
        .setTicker(str)
        .setWhen(System.currentTimeMillis())
        .setContentTitle(str)
        .setContentText(str2)
        .setContentIntent(pendingIntentF)
        .setExtras(bundle)                                           // ★ extras 在这里被 set
        .setAutoCancel(false)
        .setOngoing(true);

    if (Build.VERSION.SDK_INT >= 31) ongoing.setCategory("navigation");   // ★ category = navigation
    ps4.c(ongoing, ts4Var);

    // 通知 id 分派
    if (ts4.v.d.equals(ts4Var.d))      j = 99910001;    // ROUTE_car
    else if (ts4.y.d.equals(ts4Var.d)) j = 99910002;    // ROUTE_walk
    else if (ts4.z.d.equals(ts4Var.d)) j = 99910003;    // ROUTE_ride
    else                               j = 10000;

    if (Build.VERSION.SDK_INT < 30) return g(ongoing.build(), list);
    Notification notificationBuild = ongoing.build();
    if (GlobalLifeCycleManager.getActivityLifeCycleImpl().isForeground())
        return g(notificationBuild, list);
    if (this.i != null) {
        xz.i("basemap.notification", "showNotificationFor30", "NOTIFICATION_ID=" + j);
        this.i.notify(j, notificationBuild);                 // ★★ 最终出口之一
    }
    return this.f.contains(Integer.valueOf(j));
}
```

`g(Notification, List)`（实证，同文件）：`startForeground(j, notification)` + `this.i.notify(j, notification)`，
再 `getLocationService().notifyForegroundServiceByNavi(true)`。

**可 hook 点**：
- `NotifyServiceImpl.h(...)` **before**：拿不到 Notification（还没 new），只能改「文本」；用处有限。
- `NotifyServiceImpl.g(Landroid/app/Notification;Ljava/util/List;)Z` **before**：**Notification 已经在手上**，
  可以 `notification.extras.putString("miui.focus.param", json)` —— 但**只覆盖「前台」或 SDK<30 的分支**。
- `android.app.NotificationManager.notify(int, Notification)` **before**：**覆盖 100%**（SDK>=30 的非前台也走这里）。
- `android.app.Service.startForeground(int, Notification)` **before**：覆盖前台服务分支。

#### 关键方法 2：AJX 层通用通知入口 `ModuleAmapNotification`

文件：`work\amap_jadx6\sources\com\autonavi\minimap\ajx3\modules\os\ModuleAmapNotification.java`（实证）

```java
public class ModuleAmapNotification extends AbstractModuleNotification {
    public static final String MODULE_NAME = "ajx.notification";

    public void startForegroundNotification(String str, String str2, String str3, String str4)
    public void startForegroundNotificationCallback(String id, String title, String content, String actionUri, JsFunctionCallback cb)
    public void startForegroundNotificationWithType(String id, String title, String content, String actionUri,
                                                    String[] foregroundServiceType, JsFunctionCallback cb)
    public void startNotification(...) / send(...) / cancelForegroundNotification(String id)
}
```
→ AJX3 页面（`path://amap_bundle_busnavi/...`）通过 `ajx.notification` 模块发通知；
`id` 是 `ts4` 通道名字符串，经 `ts4.a(String)` 转成通道对象。
**`ts4.a(String)` 的匹配依据是 `ts4.d = group + "_" + name`**（实证 `ts4.java` 构造器：
`this.d = bl0.c(new StringBuilder(), ss4Var.a, "_", str)`）→ 通道 id 形如 `ROUTE_bus_navi`、`ROUTE_ride`。

#### 关键方法 3：路线通知对象 `IRouteNotification` → 通道映射

`work\amap_jadx6\sources\defpackage\ry5.java`（实证）：
```java
public final ts4 getChannelId() {
    ts4 ts4Var = ts4.p;          // default
    switch (this.a) {            // this.a = IRouteNotification.getType()
        case 1: return ts4.A;    // TYPE_BUS_NAVI              → ROUTE_bus_arrival
        case 2: return ts4.y;    // TYPE_FOOT_NAVI             → ROUTE_walk
        case 3: return ts4.z;    // TYPE_RIDE_NAVI             → ROUTE_ride
        case 4: return ts4.E;    // TYPE_FREE_RUN              → ROUTE_noti_run
        case 5: return ts4.F;    // TYPE_FREE_RIDE             → ROUTE_noti_ride
        case 6: return ts4.L;    // TYPE_SHARE_BIKE            → ORDER_danche
        case 7: return ts4.G;    // TYPE_FOOT_NAVI_EXTRA_SCREEN → ROUTE_footnavi_extra_screen
        case 8: return ts4.H;    // TYPE_RIDE_NAVI_EXTRA_SCREEN → ROUTE_ridenavi_extra_screen
        default: return ts4Var;
    }
}
```
`IRouteNotification` 常量（实证，`work\amap_jadx5\sources\com\autonavi\bundle\routecommon\api\IRouteNotification.java`）：
```java
public static final int TYPE_UNKNOWN = 0;
public static final int TYPE_BUS_NAVI = 1;          // ★ 公交/地铁导航
public static final int TYPE_FOOT_NAVI = 2;
public static final int TYPE_RIDE_NAVI = 3;
public static final int TYPE_FREE_RUN = 4;
public static final int TYPE_FREE_RIDE = 5;
public static final int TYPE_SHARE_BIKE = 6;
public static final int TYPE_FOOT_NAVI_EXTRA_SCREEN = 7;
public static final int TYPE_RIDE_NAVI_EXTRA_SCREEN = 8;
```

**`TS4` 通道全表（实证，`work\amap_jadx4\sources\defpackage\ts4.java` static 块）**，与导航/公交相关的：

| 字段 | name | group | priority | 用途 |
|---|---|---|---|---|
| `ts4.v` | `car` | ROUTE | 20 | 驾车导航 |
| `ts4.x` | `bg_cruise` | ROUTE | 20 | 后台巡航 |
| `ts4.y` | `walk` | ROUTE | 20 | 步行导航 |
| `ts4.z` | `ride` | ROUTE | 20 | 骑行导航 |
| **`ts4.A`** | **`bus_arrival`** | ROUTE | 20 | **公交到站（TYPE_BUS_NAVI 用这个）** |
| `ts4.B` | `bus_continue` | ROUTE | 30 | 公交继续 |
| `ts4.C` | `bus_navi` | ROUTE | 20 | 公交导航 |
| `ts4.D` | `route_carlink` | ROUTE | 10 | 车机互联 |
| `ts4.E` | `noti_run` | ROUTE | 20 | 跑步 |
| `ts4.F` | `noti_ride` | ROUTE | 20 | 骑行（另一路） |
| `ts4.G` | `footnavi_extra_screen` | ROUTE | 20 | 副屏 |
| `ts4.H` | `ridenavi_extra_screen` | ROUTE | 20 | 副屏 |
| `ts4.M` | `share_taxi` | ORDER | 10 | 顺风车（`i28` 用它） |
| `ts4.J` | `school_bus` | ROUTE | 20 | 校车 |

→ **地铁/公交导航的常驻通知，通道必是 `ts4.A`（`ROUTE_bus_arrival`）**。这是 hook 时最可靠的过滤条件。 【实证 + 推断】

### 5.2 高德「有没有」在导航时发常驻通知（现状）

- `AjxFootNaviPage` / `AjxRideNaviPageNew` 明确调 `INotificationServiceAdapter.notify(createRouteNotification(2/3)...)`
  （实证：`AjxFootNaviPage.java:394,480`、`AjxRideNaviPageNew.java:239,324`）。
- **公交/地铁导航（TYPE_BUS_NAVI=1）的 `notify(...)` 调用点，本次未取得。**
  证据：全 classes5/6 反编译产物里 grep `createRouteNotification(1)` = 0 命中；
  `com.autonavi.minimap.route.bus.navidetail.view.BusNaviDetailPage` 只出现在
  `NativePageStartWhiteList`（→ AJX 页面 `path://amap_bundle_busnavi/src/components/detail_page/BusPathDetailPage.page.js`），
  说明**公交导航页是 AJX3 页面，通知由 JS 侧经 `ajx.notification` 模块发起**，
  Java 侧看不到 `ts4.A` 的直接使用（全 8 dex grep `ts4.A` 只在 `ps4.java` 的通道注册里出现）。
- `assets/ajx.bundle/bundles.oajx`（71,578,176 B）里搜 `bus_navi` / `bus_arrival` / `BusPathDetailPage` / `station_left`
  全部 0 命中（实证）→ **AJX 包是编译态，明文搜不到**，暂无法静态确认。

**结论**：
- 【实证】高德**有**「导航中」的前台服务通知（`NotifyServiceImpl.h` 用 `bundle.putBoolean("com.autonavi.minimap.navigating", true)` + `setCategory("navigation")`），
  且 `AndroidManifest` 里注册了 `com.autonavi.minimap.route.bus.navi.BusRideRemindService`（`{}`，无 exported 标记）。
- 【未取得】`BusRideRemindService` 的**类体不在 dex 里**（8 dex `types` 扫 `BusRideRemindService` = 0 命中），
  manifest 里注册但类不存在 → 要么是 **热修复/动态加载**（`com.amap.bundle.pluginframework`），要么是**历史残留声明**。
- 【推断】公交/地铁导航中若要显示常驻通知，走的是 AJX 页面 → `ajx.notification.startForegroundNotification("bus_arrival", title, content, uri)`。

### 5.3 能不能在 before 改 extras —— 结论

**能，而且必须在 `NotificationManager.notify` / `Service.startForeground` 这一层改。**
理由（实证）：
1. `NotifyServiceImpl.h` 里 `setExtras(bundle)` 是**一次性**的，之后 `ps4.c(ongoing, ts4Var)` 只是加通道，不再动 extras。
2. `Notification` 是**可变对象**，`notification.extras` 是 `Bundle`，在 `notify()` 之前 put 完全生效。
3. 高德的 `Notification.Builder` 已经 `build()` 好了才 `notify`，所以在 `h()` 里改拿不到 Notification；
   **在 `notify(int,Notification)` before 里改是最稳的。**

---

## 6. Q5：ContentProvider / 广播 / 其它数据通道

### 6.0 先记一条关键旁证（lead 实证，写在这里防止误判）

`MIUISystemUIPlugin.apk` 的 `resources.arsc` 里：
```
resource 0x7f030012 array/config_canShowFocusPackages          () size=31
  ["com.autonavi.minimap", "com.sankuai.meituan", ... ]        ← 高德在第一位
resource 0x7f030011 array/config_canShowCustomFocusPackages    () size=13
  ["com.android.incallui", "com.miui.personalassistant", ...]   ← 高德不在里面
```
读取点（实证，插件 `NotificationSettingsManager.java`）：
```java
private List<String> mAllowFocusPkgs       = getStringArray(R.array.config_canShowFocusPackages);        // 31 包
private List<String> mAllowCustomFocusPkgs = getStringArray(R.array.config_canShowCustomFocusPackages);  // 13 包
public boolean canCustomFocus(String str)            { return mAllowCustomFocusPkgs.contains(str) || DEBUG; }
public boolean canShowFocus(Context context, String str) { return mAllowFocusPkgs.contains(str) || DEBUG; }
```
→ 高德**有**准入、**没有**自绘权 → 只能走纯 JSON（`miui.focus.param`），**不能依赖 `miui.focus.rv`**。

**但我这次实测发现一个更重要的 nuance（实证）**：真正生效的 `canShowFocus` 不是上面那个 31 包名单，
而是 **`FocusNotifUtils.canShowFocus(Context,String,StatusBarNotification)` → `ContentResolver.call("content://statusbar.notification","canShowFocus",{package})`**：

```java
// FocusNotifUtils.java
public final boolean canShowFocus(Context context, String str, StatusBarNotification sbn) {
    if (NotificationUtil.PKG_CALLKIT.equals(sbn.getPackageName()) && ...) return canShowFocusCallKit(...);
    Bundle bundle = new Bundle();
    bundle.putString("package", str);
    Bundle bundleCall = call(getContextForUser(context, sbn.getUserId()), "canShowFocus", bundle);
    boolean z2 = false;
    if (bundleCall != null && bundleCall.getBoolean("canShowFocus", false)) z2 = true;
    return z2;
}
```

```java
// capture\jadx_sui_pkg\sources\com\android\systemui\statusbar\notification\NotificationProviderPublic.java:54
if ("canShowFocus".equals(str)) {
    Context context2 = getContext();
    notificationSettingsManager.getClass();
    bundle3.putBoolean("canShowFocus",
        NotificationSettingsManager.getFocusState(
            NotificationSettingsManager.Prefs.getNotif(context2),
            NotificationSettingsManager.Prefs.getFocusKey(string)) != 0);
}
```

```java
// capture\jadx_sui_pkg\sources\com\miui\systemui\notification\NotificationSettingsManager.java
public static String getFocusKey(String str) { return str + "_focus"; }
public static int getFocusState(SharedPreferences sp, String str) {
    if (!sp.contains(str)) return -1;          // ★★★ 键不存在 → 返回 -1
    try { return sp.getInt(str, 1); } ...
}
```

→ **`getFocusState` 对不存在的键返回 `-1`，`-1 != 0` → `canShowFocus = true`。**
→ 也就是说：**只要用户没在设置里显式关掉高德的焦点通知，`canShowFocus` 默认放行。**
（31 包白名单确实不是闸门 —— 与 lead 的判断一致，且这里给出了确切原因。）【实证 + 推断】

### 6.1 ContentProvider：19 个，**没有一个是导航/公交状态**（实证）

`py -3 capture\axml.py apk\autonavi_base.apk > work\amap_manifest.txt` 后统计：
```
provider  19
receiver  64
service  100
action   296
```

19 个 provider 全表（实证）：

| # | 类 | authorities | exported |
|---|---|---|---|
| 1 | （manifest 未解析出类名） | `IntelligentIntent` | — |
| 2 | （ditto） | `com.oplus.privacysandbox.provider` | — |
| 3 | （ditto） | `com.oplus.securepay.SampleProvider` | — |
| 4 | `android.support.v4.content.FileProvider` | `com.amap.takephoto.fileprovider` | false |
| 5 | `com.taobao.accs.AccsIPCProvider` | `com.autonavi.minimap:channel` | false |
| 6 | `com.autonavi.minimap.adiu.storage.AdiuContentProvider` | `com.autonavi.minimap.adiuprovider` | false |
| 7 | `com.amap.bundle.mapstorage.MPSharedPreferences` | `com.autonavi.minimap.mpsharedpreferences` | false |
| 8 | `androidx.core.content.FileProvider` | `com.autonavi.minimap.provider` | false |
| 9 | `com.alipay.mobile.nebulax.inside.InsideFileProvider` | `com.autonavi.minimap.inside.fileProvider` | false |
| 10 | `com.tencent.qqmusic...PlayerProcessInitProvider_HOST` | `com.autonavi.minimap.PlayerProcessInitProvider` | false |
| 11 | `com.tencent.qqmusic...MainProcessEdgeProvider_HOST` | `com.autonavi.minimap.MainProcessEdgeProvider` | false |
| 12 | `com.amap.bundle.desktopwidget.service.store.DwMultiProcessSp` | `com.autonavi.minimap.deaktopwidgetmpsp` | false |
| 13 | **`com.amap.bundle.desktopwidget.hiboard.HiBoardCardProvider`** | **`com.autonavi.minimap.hiboardcardprovider`** | **true** ★ |
| 14 | `com.amap.bundle.desktopwidget.hiboard.file.HiBoardFileProvider` | `com.autonavi.minimap.hibocardimageprovider` | false |
| 15 | `com.amap.bundle.systementry.quickapp.contentprovider.HonorContentProvider` | `com.amap.bundle.systementry.quickapp.contentprovider.HonorContentProvider` | true |
| 16 | `com.amap.bundle.systementry.quickapp.contentprovider.OppoContentProvider` | `com.autonavi.minimap.instantShared` | true |
| 17 | `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `com.autonavi.minimap.lifecycle-process` | false |
| 18 | `com.sina.weibo.sdk.content.FileProviderV2` | `com.autonavi.minimap.fileprovider` | false |
| 19 | `com.sina.weibo.sdk.content.WeiboSDKFileProvider` | `com.autonavi.minimap.wbsdk.fileprovider` | false |

**唯一有点意思的 #13 `HiBoardCardProvider`**（实证，`work\amap_jadx4\sources\com\amap\bundle\desktopwidget\hiboard\HiBoardCardProvider.java`）：
```java
public class HiBoardCardProvider extends AppCardWidgetProvider {
    public Bundle call(String str, String str2, Bundle bundle) {
        super.call(str, str2, bundle);
        ...
        String string = bundle.getString("widgetCode", null);      // ★ 卡片 code
        if (!TextUtils.isEmpty(string)) return t41.f(context, h63Var, str, str2, bundle, string);
        String string2 = "";
        if (bundle.containsKey("cardType")) { ... }
        ...
    }
}
```
→ 这是**荣耀/OPPO 的 HiBoard 卡片 provider**（`com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider`），
用于桌面卡片，**不暴露导航/公交/地铁状态**。它需要 `widgetCode` / `cardType` 才能触发，且被 `h63` 生命周期管理器管控。

**结论：没有任何 provider 可以读到「当前地铁还有几站」。**【实证】

### 6.2 广播：64 个 receiver / 296 个 action，**没有地铁进度**（实证）

按关键词过滤（`navi|bus|metro|subway|route|traffic`）得到的全部相关 action：
```
com.autonavi.minimap.action.TRIP_TOOL_SELECTED                                ← 出行工具切换（不是进度）
com.autonavi.bundle.routecommute.desktopwidget.RouteCommuteWidgetProvider.dataUpdate[/_click]
com.autonavi.bundle.realtimebus.desktopwidget.RealTimeBusWidgetProvider.dataUpdate[/_click]   ← ★ 实时公交桌面卡片刷新
com.autonavi.intent.action.MAGIC
com.autonavi.minimap.ACTION / .Intent.Action / intent.action.COMMAND
com.autonavi.minimap.controller.PushAidlService
com.autonavi.bundle.amaphome.desktopwidget.ToolboxWidgetProvider.dataUpdate[/.click]
com.autonavi.bundle.amaphome.desktopwidget.vivo.VivoWidgetProvider.dataUpdate[/.click]
com.autonavi.minimap.bundle.favorites.desktopwidget.BillboardWidgetProvider.dataUpdate[/.click]
com.autonavi.minimap.bundle.favorites.desktopwidget.SubscribeProvider.dataUpdate
com.autonavi.minimap.action.TRAFFIC_LIGHT / .TRAFFIC_LIGHT_NEW                ← 红绿灯
com.autonavi.minimap.action.voice
com.autonavi.minimap.watchfamily
com.autonavi.minimap.service.NAVIGATION_SERVICE
com.amap.minimap.immersenavi.AMapImmerseNaviService
com.autonavi.minimap.car.transfer.action
com.autonavi.minimap.magic.text.action
desktop_widget_dynamic_action_sport_run_route_dataUpdate[/_click]
desktop_widget_dynamic_action_sport_ride_route_dataUpdate[/_click]
com.autonavi.bundle.sharetrip.action.AUDIO_RECORD_TEST
```

**结论**：
- 广播里**没有任何**「站数 / 到站 / 换乘」类 action。
- `RealTimeBusWidgetProvider.dataUpdate` 是**桌面小部件自己刷新**用的（接收方在 `:widgetProvider` 进程），
  而且 `RealTimeBusWidgetProvider` 的 `exported=False`（实证）→ **外部发不进去、也读不出来**。
- 相关导航服务（`exported` 情况）：
  - `com.autonavi.minimap.route.bus.navi.BusRideRemindService  {}`（未声明 exported → 默认 false）
  - `com.autonavi.navigation.service.CarNaviService  {}`（默认 false）
  - `com.autonavi.minimap.immersenavi.AMapImmerseNaviService  {'exported': True}` ★ 唯一可外部 bind 的导航服务
  - `com.autonavi.bundle.routecommon.cruise.BackgroundCruiseService  {'exported': True}`
  - `com.autonavi.bundle.routecommon.trafficlight.TrafficLightNewService  {'exported': True}`
  - `com.autonavi.tasktransfer.service.AMapTaskTransferService  {'permission':'com.huawei.hicar.HICAR_PERMISSION','exported':True}`
  - `com.autonavi.carhandoff.service.AMapCarHandOffCarService  {'exported': True}`

→ **`AMapImmerseNaviService`（exported=true）值得后续单独看 AIDL 接口，
但本次未取得其接口方法表**，见 §8。

### 6.3 其它通道：`Settings.System` 一个开关

高德会读 `Settings.System.getInt(cr, "notification_focus_protocol", 0)`（`i28` / `y28` / `j28` 的 `isSupport`，实证）。
**这是只读判断，不是数据通道**，也不能靠它传数据。

---

## 7. 推荐实现路径（精确到 hook 签名）

### 7.1 总体架构

```
┌─────────────────────────── com.autonavi.minimap 进程 ───────────────────────────┐
│                                                                                 │
│  [数据采集层]                                                                     │
│    hook  RouteBusResultData.getFocusBusPath()          after → 缓存 BusPath       │
│    hook  BusPathSection.getNearRealTimeBusTrip()       after → 缓存 Trip          │
│    （或直接反射读 cached BusPath.mPathSections / .mNearTrip）                      │
│                              │                                                   │
│                              ▼                                                   │
│  [载荷生成层]  读 Trip/BusPathSection → 拼 param JSON（scene=carHailing）          │
│                              │                                                   │
│                              ▼                                                   │
│  [注入层]  hook NotificationManager.notify(int,Notification)   before             │
│            hook Service.startForeground(int,Notification)      before             │
│            → notification.extras.putString("miui.focus.param", json)             │
│            → notification.extras.putBoolean("miui.focus.isFocus", true)          │
│            → notification.extras.putBoolean("updatable", true)  （可选）           │
└─────────────────────────────────────────────────────────────────────────────────┘
```

### 7.2 精确 hook 签名

#### A. 注入层（必须）

```
# 覆盖 SDK>=30 非前台分支 + 所有直接 notify
hook android.app.NotificationManager.notify(int id, android.app.Notification n)   before
     → 若 n.extras.getBoolean("com.autonavi.minimap.navigating", false) == true
        或 categoryId 属于 ROUTE_* / ORDER_*
        → 走 7.3 拼 JSON，写入 n.extras

# 覆盖前台服务分支
hook android.app.Service.startForeground(int id, android.app.Notification n)      before
     → 同上

# 兜底：SDK<30 或走 g() 的路径（可选）
hook com.autonavi.bundle.amaphome.compat.service.NotifyServiceImpl.g(Landroid/app/Notification;Ljava/util/List;)Z   before
     → 参数第 1 个就是 Notification，直接改 extras
```

> 注：`NotifyServiceImpl.h(Lts4;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Z`
> **不要 hook 它改 extras** —— 它内部才 `new NotificationCompat.Builder`，before 时还没有 Notification 对象。
> 但可以在 before 里**改 `ts4Var` 里的 title/content**（`ts4Var.e` / `ts4Var.i`，`ts4` 是可变对象）。

#### B. 数据采集层（必须，二选一）

```
# 选 1：拿整条路线（能拿到 mPathSections 全部信息）
hook com.autonavi.minimap.route.bus.localbus.RouteBusResultData.getFocusBusPath()Lcom/autonavi/bundle/routecommon/entity/BusPath;
     after → 缓存到静态字段

# 选 2：直接拿实时进度（最省事，只要一个 Trip）
hook com.autonavi.bundle.routecommon.entity.BusPathSection.getNearRealTimeBusTrip()Lcom/autonavi/bundle/routecommon/entity/Trip;
     after → 缓存 Trip + this.mSectionName / mEndName / mTransferTip

# 选 3（不 hook，纯反射轮询）：反射读
#   RouteBusResultData.getFocusBusPath() → BusPath.mNearTrip / mPathSections
```

**推荐选 1 + 选 2 都挂**：选 1 给路线级信息（换乘线路名、终点站名），选 2 给实时站数。

#### C. 兜底（若 A/B 都拿不到数据）

```
hook com.autonavi.minimap.route.common.notification.NotificationServiceAdapter.notify(Lcom/autonavi/bundle/routecommon/api/IRouteNotification;)V   before
     → 参数是 IRouteNotification，可调 getTitle()/getContent()/getType()/getChannelId()
     → type==1（TYPE_BUS_NAVI）时说明正在发公交/地铁导航通知
     → 此时去反射取数据
```

### 7.3 载荷 JSON 样例（分字段标注可用性）

#### 3.1 v1 纯 JSON 骨架（**推荐**，因为 `scene` 只认 15 个 key）

依据（实证）：
- `FocusTemplateKt.covert()` 按 `scene` 查 `templateMaps`，**15 个合法 key**：
  `templateBaseScene` / `smartHomeAlert` / `sos` / `missedCalls` / `templateBaseProgressScene` /
  `carHailing` / `events` / `templateBaseRevertScene` / `verifyCode` / `recorder` / `alarm` /
  `timer` / `templateBaseRevertProgressScene` / `foodDelivery` / `templateBaseRevertOversizeScene`
- **`anniversary` 不在 map 里**（虽然 `Const.Scene.ANNIVERSARY` 常量存在）→ 写它会被丢弃。

`carHailing` → `TemplateBaseProgress`（实证 `Map.put(Const.Scene.CAR_HAILING, TemplateBaseProgress.class)`），
`TemplateBaseProgress` 字段（实证 `TemplateBaseProgress.java:33-35`）：
```java
this.progress      = param.optInt("progress", -1);
this.progressCount = param.optInt(Const.Param.PROGRESS_COUNT /* "progressCount" */, 1);
this.showSmallIcon = param.optBoolean(Const.Param.SHOW_SMALL_ICON /* "showSmallIcon" */, true);
```

**「还有 3 站，换乘 4 号线」的推荐载荷**：

```json
{
  "protocol": 1,
  "scene": "carHailing",

  "title": "地铁2号线",
  "content": "还有 3 站到换乘站",
  "desc1": "下一站：人民广场",
  "desc2": "换乘 4 号线",

  "progress": 7,
  "progressCount": 10,
  "showSmallIcon": true,

  "ticker": "地铁2号线 · 还有3站",
  "tickerPic": "miui.focus.pic_ticker",
  "aodTitle": "还有3站 · 2号线",
  "aodPic": "miui.focus.pic_forward",
  "reopen": "reopen",

  "colorTitle": "#FFFFFF",
  "colorContent": "#FFFFFF",
  "colorBg": "#0B1B3A",

  "enableFloat": false,
  "padding": true,
  "updatable": true
}
```

字段可用性标注：

| 字段 | 状态 | 依据 |
|---|---|---|
| `protocol` | 【实证】可选（高德自己也写） | `y28.java:114` |
| `scene = "carHailing"` | 【实证】必须，且必须在这 15 个 key 内 | `FocusTemplateKt.java:initTemplateMap` |
| `title` | 【实证】必须非空（`FocusTemplate` 构造器：`if (TextUtils.isEmpty(this.title) && !(this instanceof TemplateRevert)) throw new FocusParamsException("title is empty")`） | `FocusTemplate.java:148-150` |
| `content` 或 `desc` | 【实证】二必有一（`if (TextUtils.isEmpty(strG)) throw new FocusParamsException("Both content and desc are null")`） | `FocusTemplate.java:135-142` |
| `desc1` / `desc2` | 【推断】父类 `FocusTemplate` 有 desc 字段，`TemplateBaseProgress` 会渲染 | 需真机验证排版 |
| `progress` / `progressCount` | 【实证】`TemplateBaseProgress` 直接 `optInt` 读 | `TemplateBaseProgress.java:33-34` |
| `showSmallIcon: true` | 【实证】**务必显式写 true**（默认就是 true，但高德官方写 false 导致没图标） | `TemplateBaseProgress.java:35` + `normalViewsBuild` 里 `focus_small_icon` visibility |
| `ticker` / `tickerPic` | 【实证】状态栏行文本/图标（`FocusUtils.showOnStatusBar` 要求 `miui.focus.ticker` 非空或 `miui.focus.rvBar`） | `FocusUtils.java:showOnStatusBar` |
| `aodTitle` / `aodPic` | 【实证】`TemplateBaseProgress.handleAodAndStatusBar` 里 carHailing 会覆盖 AOD，但有 aodTitle 时走父类逻辑 | `TemplateBaseProgress.java:handleAodAndStatusBar` |
| `colorTitle` / `colorContent` / `colorBg` | 【实证】`y28` 用法一致；`TemplateBaseProgress` 在 `isSolidBackground()` 时应用 | `TemplateBaseProgress.normalViewsBuild` |
| `enableFloat` | 【实证】`FocusTemplate:142` `optBoolean(ENABLE_FLOAT,false)`；`addDynamicIslandView` 里 `EXTRA_ENABLE_FLOAT = "miui.enableFloat"` 是**另一个 key**（注意） | 见 `Const.Param` |
| `updatable` | 【实证】`FocusTemplate:141` 对 `carHailing` **强制 true**，但 extern 还 `&& hasPermission()`，而 `hasPermission()` **恒 return true**（`FocusTemplate.java:471`） | 同左 |
| `padding` | 【实证】`FocusTemplate:145` `optBoolean(PADDING,false)` | — |
| `reopen` | 【实证】`FocusTemplate:146` `optString("reopen", "close")` | — |

> ⚠️ **`progress` 语义要真机验证**：`FocusTemplate.setRemoteViewsProgress(...)` 里 `progress/progressCount` 很可能被当作
> 「进度条百分比」而不是「剩余站数」。建议先用 `progress = 已过站数, progressCount = 总站数`（即进度条走正向），
> 把「还剩 N 站」放在 `content` 文本里。**这一条必须真机看效果。**

#### 3.2 现代路径：`param_v2` + `param_island`（**更稳，但风险更高**）

只用 v1 会被 `hasIslandData()` 判死？——**不会**。看清楚执行顺序（实证）：

- `FocusNotificationController.onNotificationPosted` → `FocusNotifPreHandler.onNotificationPosted`
  → 有 `miui.focus.rv` 走 `buildNoParamsFocusNotification`（高德没有，不走这条）
  → 否则 `parseFocusParam(..., "miui.focus.param")` 非空 → `buildParamsFocusNotification` → `fillParamsFocusNotification`
    → 有 `param_v2`（或 `param_voip_v2`）走 `TemplateFactoryV3.createTemplate`（V3 新模板）
    → 没有则走 `FocusTemplateKt.covert`（v1 老模板，15 key）
- `FocusNotificationController.addDynamicIslandView`：（上岛入口）
  - 条件：`!(isFocus && suppressDeletedFocus) && canShowFocus(...)`
  - 然后 `parseIslandData(sbn, content)`：
    ```java
    if (hasCustomFocusView(sbn)) return parseCustomIslandData(sbn);      // 高德没有 rv
    JSONObject p = new JSONObject(extras.getString("miui.focus.param"));
    JSONObject v2 = p.optJSONObject("param_v2");
    return v2 != null ? parseOS2DefaultIslandData(v2, sbn) : parseOS1DefaultIslandData(p, sbn);
    ```
  - **`parseOS1DefaultIslandData` 在 `param_island` 不存在时会自己合成一个默认 island**（实证，见下）→
    所以 **v1 也能上岛，`hasIslandData` 只是 `inflateFinishCallback` 里的一个额外关卡**。

`parseOS1DefaultIslandData` 合成默认岛的代码（实证，`FocusNotifUtils.java`）：
```java
JSONObject jSONObject = new JSONObject();
jSONObject.put(Const.DynamicIsland.KEY_ISLAND_PROPERTY /* "islandProperty" */, 1);
jSONObject.put("islandPriority", 1);
JSONObject big = new JSONObject();
JSONObject left = new JSONObject();
JSONObject picInfo = new JSONObject();
picInfo.put("pic", sbn.getNotification().extras.getString(Const.Param.TICKER_PIC));
picInfo.put("type", 1);
left.put("picInfo", picInfo);
left.put("type", 1);
big.put("imageTextInfoLeft", left);
// 主文本（无 timer 时）
JSONObject right = new JSONObject();
JSONObject textInfo = new JSONObject();
String s = focusJsonParams.optString(Const.Param.PARAM_TICKER);
if (TextUtils.isEmpty(s)) s = focusJsonParams.optString("title");
textInfo.put("title", s);
right.put("textInfo", textInfo);
right.put("type", 2);
big.put("imageTextInfoRight", right);
jSONObject.put("bigIslandArea", big);
```

→ **只要 `miui.focus.param` 里有 `title`（或 `ticker`）和 `tickerPic`，默认岛就能起来。**【实证】

但 `inflateFinishCallback` 那道 `hasIslandData` 关卡还在（实证 `FocusNotificationController.java:604-609`）。
为了稳，**建议在 JSON 里显式塞一个最小 `param_island`**：

```json
"param_island": {
  "islandProperty": 1,
  "islandPriority": 1,
  "bigIslandArea": {
    "imageTextInfoLeft": {
      "type": 1,
      "picInfo": { "type": 1, "pic": "miui.focus.pic_ticker" }
    },
    "imageTextInfoRight": {
      "type": 2,
      "textInfo": { "title": "还有3站 · 2号线" }
    }
  }
}
```
（`islandProperty` / `islandPriority` / `bigIslandArea` / `imageTextInfoLeft` / `imageTextInfoRight` / `picInfo` / `textInfo` 全部照抄插件 `parseOS1DefaultIslandData` 的写法。【实证】）

### 7.4 完整伪代码

```java
// ---------- 数据采集（挂在 amap 进程） ----------
static volatile BusPath  sPath;
static volatile Trip     sTrip;
static volatile BusPathSection sSec;

// hook: RouteBusResultData.getFocusBusPath() after
void afterGetFocusBusPath(Object result) { sPath = (BusPath) result; }

// hook: BusPathSection.getNearRealTimeBusTrip() after
void afterGetNearTrip(Object thisSec, Object ret) {
    if (ret != null) { sSec = (BusPathSection) thisSec; sTrip = (Trip) ret; }
}

// ---------- 载荷生成 ----------
String buildParam() {
    if (sTrip == null) return null;
    String line  = sTrip.lindName;                       // 当前线路名
    String next  = sTrip.stationName;                    // 下一站
    int    left  = sTrip.station_left;                   // ★ 还有几站
    boolean arr  = sTrip.isArriving();

    String transferTip = sSec != null ? sSec.mTransferTip : null;
    String endName     = sSec != null ? sSec.mEndName     : null;
    int    total       = sSec != null ? sSec.mStationNum  : 0;

    String content = arr ? ("即将到达 " + next)
                         : ("还有 " + left + " 站到 " + endName);
    String desc2   = !TextUtils.isEmpty(transferTip) ? transferTip : ("终点：" + endName);

    JSONObject p = new JSONObject();
    p.put("protocol", 1);
    p.put("scene", "carHailing");
    p.put("title", line);
    p.put("content", content);
    p.put("desc1", "下一站：" + next);
    p.put("desc2", desc2);
    p.put("progress", Math.max(0, total - left));    // 已过站数
    p.put("progressCount", Math.max(1, total));      // 总站数
    p.put("showSmallIcon", true);
    p.put("ticker", line + " · 还有" + left + "站");
    p.put("tickerPic", "miui.focus.pic_ticker");
    p.put("reopen", "reopen");
    p.put("colorTitle", "#FFFFFF");
    p.put("colorContent", "#FFFFFF");
    p.put("colorBg", "#0B1B3A");
    p.put("enableFloat", false);
    p.put("padding", true);
    p.put("updatable", true);
    p.put("param_island", buildMinimalIsland(line + " · 还有" + left + "站"));
    return p.toString();
}

// ---------- 注入 ----------
// hook: NotificationManager.notify(int, Notification) before
void beforeNotify(int id, Notification n) {
    if (n == null || n.extras == null) return;
    if (!isBusNaviNotification(n)) return;             // 见下
    String json = buildParam();
    if (json == null) return;
    n.extras.putString("miui.focus.param", json);
    n.extras.putBoolean("miui.focus.isFocus", true);   // 让 shell 的 isFocusNotification 认
    n.extras.putBoolean("miui.focus.isPromoted", false);
}

boolean isBusNaviNotification(Notification n) {
    // 判据 1（实证）：高德自己在 extras 里打了标
    if (n.extras.getBoolean("com.autonavi.minimap.navigating", false)) {
        // 再加一层：当前 Trip 存在且线路是地铁 → 才算地铁场景
        return sSec != null && BusPath.isSubway(sSec.mBusType);
    }
    // 判据 2（实证）：category == "navigation"
    return "navigation".equals(n.category) && sSec != null && BusPath.isSubway(sSec.mBusType);
}
```

### 7.5 注意 `miui.focus.isFocus` 这个 key 的双重身份（实证，容易踩坑）

`Const.java:180`：
```java
public static final String IS_FOCUS_LAYOUT = "miui.focus.isFocus";     // ★ 名字叫 IS_FOCUS_LAYOUT
```
它同时被两处用：
1. **shell 侧** `FocusUtils.isFocusNotification(Notification)`：`extras.getBoolean("miui.focus.isFocus")` → true 即认定为焦点通知。
2. **插件侧** `TemplateBaseProgress.buildNormalViews` 末尾：`sbn.getNotification().extras.putBoolean(Const.Param.IS_FOCUS_LAYOUT, true)`（插件自己写）。

→ 我们**外注入 `miui.focus.isFocus=true` 是安全的**，插件会覆盖成同样的 true。**但不要设成 `true` 同时带 `miui.focus.rv`
（那会走 `buildNoParamsFocusNotification` 自绘路，而高德不在 13 包自绘白名单）。**【实证 + 推断】

### 7.6 备选：完全不碰 amap，只在 SystemUI/插件侧注入（**不推荐**，但记录可行性）

可以 hook `miui.systemui.notification.focus.FocusNotifUtils.hasIslandData(StatusBarNotification):boolean`
→ 直接 `return true`（当 `sbn.getPackageName().equals("com.autonavi.minimap")` 时）。
**但上游 `parseIslandData` 仍要求 `miui.focus.param` 非空，否则 `removeByKey`。**
→ 所以还必须同时 hook `FocusNotificationController.parseIslandData(...)` 造一个 `param_island` 出来。
→ 而且**数据还得从 amap 拿**（跨进程）。**收益低、风险高，不推荐。**

---

## 8. 未取得 / 未真机验证

### 8.1 【未取得】清单（附下一步命令）

| # | 未取得的内容 | 已知线索 | 下一步命令 |
|---|---|---|---|
| 1 | **公交/地铁导航（TYPE_BUS_NAVI=1）发通知的确切调用点** | 公交导航页是 AJX3 页面 `path://amap_bundle_busnavi/src/components/detail_page/BusPathDetailPage.page.js`；Java 侧全 8 dex 无 `createRouteNotification(1)`、无 `ts4.A` 业务用法 | ① 解 AJX 包看 JS：`py -3 -c "import zipfile;open('work/bundles.oajx','wb').write(zipfile.ZipFile(r'apk/autonavi_base.apk').read('assets/ajx.bundle/bundles.oajx'))"`，再找 `amap_bundle_busnavi` 段；② 真机 `dumpsys notification --noredact \| findstr autonavi` 看真实通知的 extras/channel |
| 2 | **`BusRideRemindService` 的类体** | manifest 注册了 `com.autonavi.minimap.route.bus.navi.BusRideRemindService {}`，但 8 dex `types` 扫该名 **0 命中** | 可能是热修复/动态模块。查 `com.amap.bundle.pluginframework` 与 `assets/cloudres_master` / `assets/dynamic_funcs_map.data` |
| 3 | **`BusPath.mNearTrip` 的写入者** | 8 dex 内无任何代码写该字段（只有声明）；`BusPathSection.getNearRealTimeBusTrip()` 是唯一读取相关方法 | 大概率是 native 回填。查 `libamaplocation.so` / `com.autonavi.jni.eyrie.amap.tbt.bus.*` 的 JNI 绑定；或真机 hook 读值 |
| 4 | **`Trip.station_left` 的赋值点** | 全 classes5/6 grep `station_left` 只有 `Trip.java:24` 声明、`Trip.java:37` 读取、`BusRealTimeResponse.java:15`（String 型）、`VivoRTBItemData.java:155`（`@JSONField`） | `Trip` 是纯 POJO，几乎肯定由 **native 或 JSON 反射**填充。命令：`py -3 docs\metro\_scratch\fieldrefs.py "D:\自动上岛\work\amap_dex" "^(station_left\|lindName\|arrival)$"`（本脚本已写好，8 dex 全扫约 10 分钟，本次超时被 kill；只扫单个 dex 可在 1 分钟内出结果） |
| 5 | **`AMapImmerseNaviService`（exported=true）的 AIDL 接口** | `com.autonavi.minimap.immersenavi.AMapImmerseNaviService`，manifest `exported=True` | `java DexScan.java classes ..\work\amap_dex\classes6.dex "immersive"` 找 `I*Protocol$Stub`；`--single-class` 反编译看 `onBind` 返回什么 |
| 6 | **`ts4` 通道 id 字符串（`ROUTE_bus_arrival` 之类）在 AJX 包里怎么写的** | `ts4` 构造器：`this.d = group + "_" + name`（实证），所以字符串是运行时拼的，dex 里没有字面量 | 真机 `dumpsys notification` 看 `mChannelId` |
| 7 | **`TemplateBaseProgress` 的 `progress/progressCount` 到底是进度条还是站数** | 只有 `optInt` 读取 + `setRemoteViewsProgress(...)` 调用 | **必须真机看**：`progress=3, progressCount=10` 与 `progress=7, progressCount=10` 各试一次 |
| 8 | **`desc1`/`desc2` 在 `TemplateBaseProgress` 里渲染成什么位置** | 父类 `FocusTemplate` 有 desc 字段，`TemplateBaseProgress.normalViewsBuild` 调 `setTextVisibleAndText(view)` | 真机截图 |
| 9 | **`11 个官方 scene` 之外新增 scene 是否 100% 丢弃** | `FocusTemplateKt.covert` 查表 `templateMaps.get(scene)`，`null → return null`（实证）；但 V3 路径 `TemplateFactoryV3` 可能有更多 key | 查 `TemplateFactoryV3.java` 的 scene 表；本次未做 |

### 8.2 【未真机验证】清单

**本机 `adb devices` 长期为空，以下全部未经真机确认：**

1. 注入后的 `miui.focus.param` 是否真的被插件 `parseFocusParam` 接受（JSON 格式、必填字段）。
2. `scene = "carHailing"` 是否能通过 `FocusTemplateKt.covert` 并成功 inflate（理论上可以，`templateMaps` 里有）。
3. `param_island` 最小载荷（§7.3 3.2）能否通过 `hasIslandData` 并让 `addDynamicIslandView` 真正 `addDynamicIslandView`。
4. 岛上的排版：`title` / `content` / `desc1` / `desc2` / `progress` 实际显示位置与截断。
5. `showSmallIcon=true` 是否真的恢复了状态栏小图标。
6. `miui.focus.ticker` 是否让状态栏出现行内文本（`FocusUtils.showOnStatusBar` 要求 ticker 非空）。
7. 高德在**小米手机**上是否真的不注册穿戴通道（`Build.BRAND=XIAOMI` 时 `u61.g().contains("XIAOMI")` 分支跳过）—— 静态代码如此，但未实测。
8. `com.autonavi.minimap.navigating` 这个 extras key 是否真的出现在**地铁导航**的通知里（目前只在 `NotifyServiceImpl.h` 的通用路径里看到，没有地铁专属证据）。
9. `Trip.station_left` 在地铁场景下是否真的被填（`mNearTrip` / `tripList` 是否为 null）。
10. 高德进程被 hook 后是否有完整性校验（`com.ali.money.shield`、`com.alibaba.security.rp`、`SecurityGuard` 都在包里，实证）。

### 8.3 本次分析的方法学说明（可复现）

| 工具 | 用途 | 备注 |
|---|---|---|
| `tools\DexScan.java` | `strings` / `classes` / `types` / `methods` | 支持精确模式，单 dex 0.8s；8 dex 串行约 10s/模式 |
| `tools\DexMethod.java` | 按方法名反查 owner+proto | `java DexMethod.java <dex> <methodRegex> [classRegex]` |
| `tools\jadx-lead\bin\jadx.bat` | 全量 / `--single-class` / `--show-bad-code` | `--show-bad-code` 能救回 `j28` 那种 `UnsupportedOperationException` 的类 |
| `docs\metro\_scratch\amap_scan.py` | 自写：`strings` / `classes` / `members` / `refs` / `callers` | **比 DexScan 多 `refs`（const-string→方法）能力**；但按 `code_item` 全扫，慢 |
| `docs\metro\_scratch\fieldrefs.py` | 自写：按**字段名**反查 `iget/iput/sget/sput` 读写点 | 8 dex 全扫 >10 分钟，本次超时；单 dex 可用 |
| `capture\axml.py` | 解析 AndroidManifest | 输出 `work\amap_manifest.txt`（129,694 B） |
| `apksigner.bat` | 取签名 | `$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0\apksigner.bat` |

**踩过的坑（记录以防重复）**：
1. `apk\autonavi.apk` 是 **XAPK**，直接喂 `DexScan` 会报 `0 dex`，必须用 `apk\autonavi_base.apk`。
2. `DexScan.java` **没有** `classof` 模式（源码只支持 `strings` / `types` / `classes` / `methods`）。
3. 中文正则扫 dex 字符串常量会因 UTF-8 mutf8 解码失败而大量乱码，**不可用于中文关键词搜索**；
   本次改用「按 `string_data_item` 的 NUL 结尾精确 read + `surrogatepass`」才拿到 3 条正确命中
   （结果见 `docs\metro\_scratch\zh_hits.txt`，全部与地铁无关）。
4. `assets/ajx.bundle/bundles.oajx`（71 MB）是编译态，明文搜 `bus_navi` / `station_left` 全 0 命中。
5. `DexScan classes` 用 `(Subway|Metro|metro)` 这类宽正则会**刷屏**（classes2.dex 里有一条几十 KB 的包名 mega-string 全命中）。
   应加锚点：`^Lcom/autonavi/bundle/subway/`。
