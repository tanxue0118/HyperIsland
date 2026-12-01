# 0.7.0 修复报告：地铁岛打通（真因 = XMS 授权，不是准入）

> 本文件记录 2026-11-30 夜这一轮的**实证结论与改动**。
> 结论优先级高于 `SUMMARY.md` / `fixes-0.2.x` / `fixes-0.5.0` 里的任何「已修复 / 最终根因」说法。

---

## 0. 一句话结论

**之前所有「准入放开 = 能上岛」的假设都是错的。**
岛被系统撤掉的真正原因是 **小米 XMS 授权失败**（`FocusPlugin: onAuthFailed` → `removeFocusNotificationByKey` + `removeIslandDataByKey`），
而这个授权检查在 `canShowFocus` / `checkSignatures` / `canCustomFocus` 三个准入 hook **之后**，是另一条独立路径。
本轮加了一条**精准的 XMS 授权旁路**，真机第一次看到完整链路：

```
onNotificationPosted → onAuthSuccess → onInflateSuccess → addDynamicIslandView → notifyIslandInfoAdd → onInflateFinish
```

---

## 1. 真机证据链（本轮原始日志，可复现）

### 1.1 修复前：被 onAuthFailed 撤掉

自测通知（合成载荷，`miui.focus.param` 是我们自己写的）发出后：

```
D FocusPlugin: onNotificationPosted 0|com.auto.superisland|20012|null|10343
D FocusPlugin: inflateFinishCallback 0|com.auto.superisland|20012|null|10343 {} {}
E FocusPlugin: onInflateSuccess 0|com.auto.superisland|20012|null|10343
E FocusPlugin: onAuthFailed     0|com.auto.superisland|20012|null|10343 com.auto.superisland      ← ★ 真因
D FocusPlugin: inflateFinishCallback ... {0|com.auto.superisland|20012|null|10343=false} {..=true}
I FocusPlugin: removeByKey 0|com.auto.superisland|20012|null|10343
I FocusPlugin: removeFocusNotificationByKey 0|com.auto.superisland|20012|null|10343
I FocusPlugin: removeIslandDataByKey 0|com.auto.superisland|20012|null|10343
```

同时 `dumpsys notification --noredact` 里这条通知**已经是** `focusType=PARAMS`：

```
Notification(channel=superisland_selftest ... category=navigation vis=PUBLIC focusType=PARAMS)
```

⇒ **我们的 `miui.focus.param` 解析是成功的，卡点在授权，不在载荷。**
这一步纠正了 0.5.0 时代「载荷写法不对所以不上岛」的判断。

### 1.2 修复后：完整成功链路

```
I LSPosedFramework: GATE allow pkg=com.auto.superisland byGate=true byMetro=false (canShowFocus)
I LSPosedFramework: GATE allow pkg=com.auto.superisland byGate=true byMetro=false (checkSignatures)
D FocusPlugin: onNotificationPosted 0|com.auto.superisland|20012|null|10343
E FocusPlugin: onAuthSuccess 0|com.auto.superisland|20012|null|10343 com.auto.superisland        ← ★ 通了
D FocusPlugin: createStandardTemplate
E FocusPlugin: onInflateSuccess 0|com.auto.superisland|20012|null|10343
D FocusPlugin: addDynamicIslandView  android.widget.FrameLayout{... app:id/focus_container}, (true && false) || false
D DynamicIslandController: onIslandViewChanged: pkg = com.auto.superisland, uid = 0,
                           key = 0|com.auto.superisland|20012|null|10343, propValue = 1, radius = 91.6875
D DynamicIslandController: getOrCreateAnimController create a new DynamicIslandWindowAnimController, key = com.auto.superisland-0
D DynamicIslandController: notifyIslandInfoAdd, now mAnimControllerMap count = 1
D DynamicIslandController: onUpdateAnimView: viewBigIsland   ... 337,19-863,123  #7f0a00bc app:id/big_island_view
                                           viewSmallIsland ... 548,19-652,123  #7f0a04ac app:id/small_island_view
E FocusPlugin: onInflateFinish 0|com.auto.superisland|20012|null|10343
```

`dumpsys notification` 里该通知的 section 从「被移除」变成常驻焦点区：

```
[7] 0|com.auto.superisland|20012|null|10343 section=1:1003:Focus
```

**大岛（`big_island_view`）与小岛（`small_island_view`）都有实际布局尺寸**（337,19-863,123 / 548,19-652,123），
不再是 0 高度或隐藏。用户当场目视确认「确实有岛了」。

### 1.3 自测入口（把两个未知量分开验证）

```powershell
# 默认：地铁2号线 · 下一站人民广场 · 还有 3 站 · 换乘 1号线，protocol=3
adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver -a com.auto.superisland.action.SELFTEST

# 自定义
adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver `
    -e line "地铁1号线" -e next "徐家汇" -e remain 4 -e total 9 -e transfer "9号线" -e proto 1

# 撤掉
adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver -e action cancel
```

这条命令**不依赖高德、不依赖真实地铁行程**，专门验证「载荷能不能渲染」。
NEXT-PROMPT §9 要求的「合成通知协议测试与真实地铁数据验收分开」到此落地。

---

## 2. 授权判据（反编译实证，解释为什么准入 hook 不够）

`capture\jadx_plugin_pkg\sources\miui\systemui\notification\focus\FocusNotificationController.java`
`fetchAuthResult(...)`（`:508-546`）真实顺序：

```java
if (DynamicFeatureConfig.ISLAND_XMS_SWITCHER
    || notificationSettingsManager.canPassXMSPermission(pkg)) { onAuthSuccess; return; }

if (NotificationUtil.IS_INTERNATIONAL_BUILD) { onAuthSuccess; return; }

if (!focusNotifUtils.hasCustomFocusView(sbn)) {          // 我们没有 miui.focus.rv → 走这支
    if (!signatureChecker.checkSignatures(pkg)) {
        AuthManager.INSTANCE.auth(context, sbn.getKey(), pkg, cb);   // ★ 之前卡在这里
        return;
    }
    onAuthSuccess; return;
}

if (notificationSettingsManager.canCustomFocus(pkg)
    || PromotedNotificationParamUtils.isNotificationPromotedOngoing(sbn)) { onAuthSuccess; }
else { focusNotifUtils.resetAllParam(bundle); onAuthFailed; }         // ★ 或卡在这里
```

`AuthManager`（`capture\jadx_plugin_pkg\sources\miui\systemui\notification\auth\AuthManager.java`）：

- `auth()`（`:213+`）→ `checkStatusAvailable()` → 连 `com.xiaomi.xmsf` 的 `com.xiaomi.xms.auth.BIND_AUTH_SERVICE`
- 结果由 `getAuthStatus(bundle)`（`:257`）判定：`bundle.getInt("result_code") == 0` 才算成功
- 失败/服务不可用 → `postAuthResult(..., FALSE, ...)`（`:277`）→ `inflateCallBack.onAuthFailed(key, pkg)`

⇒ **这是小米侧对「这个包是否有权使用超级岛」的授权**，与 Xposed 无关，准入 hook 改不到。
`com.auto.superisland` 不在小米授权名单里，所以必然 `onAuthFailed`。

---

## 3. 本轮改动清单

### 3.1 隔离横屏/视频实验（用户要求：删掉）

| 动作 | 文件 |
|---|---|
| **整文件删除** | `xposed/LandscapeHook.kt`（552 行，含 `showImmerseIsland` / `applyTempHidden` / `statusBarAppearance` / `WindowState.immerse` / `hideAllElementSurface` 五组实验 + `installDeepDiagnostics`） |
| 去掉调用 | `SuperIslandModule.kt`：删 `LandscapeHook.install(this, cl)`，留注释说明为何移除 |
| 清理常量 | `HookCore.kt`：删 `KEY_LANDSCAPE_DUAL_ISLAND`、`KEY_DIAG_LANDSCAPE_HOOK`、`CLS_WINDOW_VIEW_CONTROLLER`、`CLS_WINDOW_STATE`、`CLS_EVENT_COORDINATOR`、`M_SHOW_IMMERSE_ISLAND*`、`M_APPLY_TEMP_HIDDEN`、`M_STATUS_BAR_APPEARANCE`、`M_HIDE_ALL_ELEMENT_SURFACE` |
| 清理 UI | `ui/home/HomeScreen.kt` 去掉「横屏双岛修复」开关；`ui/diag/DiagScreen.kt` 去掉对应行与报告字段；`Config.kt` / `ConfigProvider.kt` 去掉 `landscape_dual_island` 读写；`Diag.write()` 去掉 landscape 参数 |
| 备份 | `_work/landscape-removed/LandscapeHook.kt.bak`（SHA256 `EAD716274E42C15F1D090E1630813726E6A2ADB951FD0B8B019E3E2A8C9C8000`） |

编译通过（0.6.0 / versionCode 12）。

### 3.2 新增文件

| 文件 | 作用 |
|---|---|
| `xposed/MetroState.kt` | 乘客视角的行程状态对象。`remainStops/totalStops/stationIndex/transferLine` **全部可空**，未知就是 `null`，渲染层省略，不再 `coerceAtLeast(0)` 把未知变「0 站」 |
| `xposed/IslandIcons.kt` | `miui.focus.pics` 图标包。**每个载荷里出现的 `pic` 名都必须在这里塞同名 `Icon`**（`getIcon` 查不到不回落到 App 图标，只会空白）。生成线路徽章（按线路号取色 + 数字圆牌）、地铁剪影、App 图标、1×1 透明兜底 |
| `xposed/IslandPayload.kt`（重写） | 岛参数构造 + 注入。**逐键照抄参考实现「地铁岛」的 protocol 3 骨架**，另带 protocol 1 兜底；注入前清 11 个旧键；6000 字节闸门 |
| `xposed/LiveIslandPublisher.kt` | **自建常驻通知发布器**：2000ms 心跳、状态签名变化才重建载荷、9000ms 无更新原样重发（防系统撤岛）、终端帧后 cancel、2 小时硬上限、`ThreadLocal` 自 hook 守卫 |
| `SelfTestReceiver.kt` | 合成载荷自测入口（见 §1.3），`superisland.origin=selftest` |
| `AndroidManifest.xml` | 加 `SelfTestReceiver`（exported，action `com.auto.superisland.action.SELFTEST`） |

### 3.3 `xposed/MetroHook.kt` 重写要点

1. **A2 段：XMS 授权旁路**（本轮关键）
   ```kotlin
   // hook 目标
   miui.systemui.notification.auth.AuthManager#auth(Context, String, String, InflateAndAuthCallBack)
   // 命中条件（只对地铁相关包，不做无差别放行）
   metro_enabled && pkg in {com.autonavi.minimap, com.baidu.BaiduMap, com.tencent.map, com.auto.superisland}
   // 放行方式：直接回调 onAuthSuccess(key, pkg)，与原代码成功分支一致
   ```
   装成功后打 `A2段[dynloader] XMS 授权旁路已装（仅地图包/模块自身）`。

2. **准入判据改成两把独立钥匙**（0.5.0 只有一把「总开关 + 白名单」）
   ```kotlin
   byGate  = gate_enabled && (whitelist 为空 || pkg in whitelist)
   byMetro = metro_enabled && pkg in MAP_PKGS
   ```
   命中即打 `GATE allow pkg=... byGate=... byMetro=...`（首次），便于下次一眼确认 hook 活着。

3. **取数降级为乘客视角 + 证据日志**
   `Trip.station_left` 已定论为**车辆语义**（见 §4），因此：
   - 首选 `BusPathSection.mStations[]` 的站序算「段内还有几站」
   - `Trip` 只用来拿下一站名 / 到站倒计时
   - `station_left` 只在 `[0, mStationNum]` 区间内且无站点证据时兜底，日志标 `tripStationLeft(suspect)`
   - 每帧打一行 `AMAP snap secIdx=.. type=.. pick=.. stations=.. pos=.. posSrc=.. remain=..(...) line=.. next=.. transfer=.. arrival=..`

4. **注入器加自 hook 守卫**：`if (LiveIslandPublisher.isSelfPosting()) return`，避免「自己发 → 又被自己注入 → 递归」。

5. **地图自己的通知仍然注入**（`superisland.origin=map`），但不再是唯一路径；主路径是发布器自建通知（`origin=live`）。

---

## 4. 高德取数语义（本轮定论，改动数据层必须遵守）

详见 `docs/metro/amap-callback-semantics.md`（1363 行，含设备 dex 实测）。

### 4.1 `Trip.station_left` = **车辆语义，不是乘客**

- 含义：「一辆在途车辆距离**本次实时查询指定的那个站**还隔着几站（不含目标站）」
- 界面显示统一 **+1**：`StationDescOverlayView.java:137` 解析 → `:152 int i3 = i + 1` → 「X分钟 还有 i3 站」
- 同构复现：`VivoRTBItemData.java:221-251`
- 参考系由查询入参定死：`BusRealTimeRequestParam{lines, stations}`（`:4-12`）
- **赋值方是 native**：`new Trip(` / `setStation_left` / `station_left =` 在全部 Java 代码里**零命中**
- ⇒ **绝对不能当「还有几站下车」**

### 4.2 没有现成的「当前段 / 当前站」状态字段

| 字段 | 真相 |
|---|---|
| `RouteBusResultData#getFocusBusPathIndex()` | 是**方案（BusPath）下标**，不是段下标（`BusPathResultData.java:776` → `getBusPathWithIndex()`） |
| `mFocusStationIndex` | **无业务写入**（只有 `setFocusStationIndex`/`reset`/离线快照工具写 `-1`）→ 不能用 |
| `Station.isNearestStation` | **死字段**：4 个 jadx 目录里只有声明、写入 0 处、读取 0 处 → 永远 false |
| `BusPath.mNearTrip` / `mRealTimeStatus` / `mFailTimes`，`BusPathSection.mRealTimeStatus` / `mFailTimes` / `mHadData` | 同批死字段 |

⇒ 必须自己算：**地铁段序列 + 定位投影**。

### 4.3 地铁段判定（无枚举常量）

`BusPath.java:165-171`：`isSubway(i) = i ∈ {2, 3, 10}`；`isBus(i) = i ∈ {1,4,5,6,7,8,9,16,17,18}`。
`mBusType` **没有常量定义**（全 dex 搜 `BUS_TYPE` 零命中），2/3/10 各自代表地铁/轻轨/有轨电车**无法区分** —— 展示请用 `mSectionName`。

推荐判据优先级：① `isSubway(mBusType)` → ② `subway_inport != null || subway_outport != null`（补强）→ ③ 剔除 `walk_path != null` 的步行段。
「跳过步行段」= 从 `idx+1` 往后找第一个满足 ①② 的段（**不要用 `sections[idx+1]`**）。

### 4.4 推荐持续驱动锚点（都是 dex 内普通 Java 类）

1. `com.autonavi.jni.eyrie.amap.tbt.bus.BusServiceManager#parseRealTime(Ljava/lang/String;)Lcom/autonavi/jni/eyrie/amap/tbt/bus/response/BusRealTimeResponse;`
   —— native 实时数据进 Java 的唯一入口，直接拿 `buses[].line`、`station`、`trip[].station_left/arrival/dis`
2. `BusServiceManager#requestBusRealTime(ILcom/autonavi/jni/eyrie/amap/tbt/bus/param/BusRealTimeRequestParam;)V`
   —— 每次刷新必走，hook 里打时间戳就能量出真实轮询间隔
3. 兜底：`BusPathSection#getNearRealTimeBusTrip()`（dex 内零调用 ⇒ 调用方在 UI 层，每次渲染都会调）+ `RouteBusResultData#parse(JSONObject,I)Z` + `#getFocusBusPath()`

**不要用**：`Trip.isArriving()`（dex 内零调用）、`BusServiceObserver#onResult`（抽象方法拦不到子类）、`IRouteNaviInfoController#notifyNaviInfo`（只处理驾车/步行）。

### 4.5 版本风险

| | 本地反编译 | 设备实测 |
|---|---|---|
| 版本 | 17.02.2.2014 / 170105 | 17.03.0.2008 / 170300 |
| base.apk | 164,456,253 B | 179,829,767 B |
| dex 数 | 8 | 9 |
| `RouteBusResultData` | classes6.dex | **classes7.dex** |

⇒ 任何按 dex 索引/偏移的结论在设备上失效；**按类名 + 签名 hook 不受影响**。
类/字段存在性已在设备 dex 逐项实测通过（`Trip` / `BusPathSection` / `BusPath` / `Station` 全在，`station_left` 仍是 `I`）。

---

## 5. 岛载荷协议（照抄参考实现，已真机渲染成功）

来源：参考 App「地铁岛」`com.subwayisland` 0.10.1 反编译（`_work/subwayisland_src/sources/p016g1/AbstractC0127a.java`），
完整报告见 `docs/metro/ref-subwayisland-0.10.1.md`，SystemUI 侧解析链见 `docs/metro/island-injection-protocol.md`。

### 5.1 两套骨架

| | protocol 3（默认） | protocol 1（兜底） |
|---|---|---|
| 生成 | `AbstractC0127a.c()` `:179-463` | `AbstractC0127a.d()` `:466-512` |
| 外壳 | `{"param_v2":{…}}` | **无外壳**，顶层直出 |
| 场景键 | `business:"subway_navi"` | `scene:"template_v2"` |
| 重开 | 无 | `reopen:"reopen"` |
| 大小岛 | `bigIslandArea`(left + textInfo) + `smallIslandArea`(imageTextInfoRight, type 6) | 只有 `bigIslandArea`(left type1 / right type2) |
| 封面/进度 | `coverInfo` + `multiProgressInfo` | 无 |
| 超时 | `timeout` + `islandTimeout`，3600 / 8 | 只有 `islandTimeout`，7200 / 8 |

选哪套读系统设置 `Settings.System notification_focus_protocol`（非法或读不到 → 3），与参考实现同判据。

### 5.2 注入时必须做的三件事

1. **先清旧键**（11 个）：`miui.focus.param`、`.param.custom`、`.param.channeltype`、`miui.appIcon`、`.pics`、`.actions`、`.rv`、`.rvNight`、`.rv.fullAod`、`.rv.island.expand`、`.ticker`
2. **6000 字节闸门**：超了直接不注入
3. **`miui.focus.pics` 与载荷里的 `pic` 名一一对应**，值是 `Icon`（`Icon.createWithBitmap`），不是 `Bitmap`；`pic_icon_main/light/dark/app/ticker/...` 直接放通知的 `smallIcon`

### 5.3 三个协议限制（不是实现问题，是能力上限）

- **小岛最多 1 张图 + 可选 1 段短字**：`SmallIslandArea` 模型只有 `combinePicInfo` / `picInfo`，唯一的文字路径是 `bigIslandArea.imageTextInfoRight.type == 6`
- **大岛能放 2–3 段字**：左区 `textInfo{title, content}` 两行 + 右区 1 个模块（`imageTextInfoRight` / `bigIslandArea.textInfo` / `progressTextInfo`）
- **`progress` 是 0–100 百分比**（`FocusTemplate.java:888-891` `setMax(100)`），站数必须写进文字

---

## 6. 已完成 / 未完成

### 已真机验证
- [x] 横屏/视频实验代码整体移除，编译通过，装机无异常
- [x] 模块在 SystemUI 正常加载：准入三件套 + XMS 授权旁路
- [x] **合成地铁载荷能被 SystemUI 渲染成岛**（大岛 + 小岛都有实际布局），用户目视确认
- [x] 授权成功链路日志完整（`onAuthSuccess` → `addDynamicIslandView` → `onInflateFinish`）
- [x] 高德进程类/字段存在性（设备版 dex 实测）
- [x] `Trip.station_left` 语义定论（车辆语义，不可当剩余站数）

### 未验证（明天做）
- [ ] **真实地铁导航端到端**：真的坐一趟/走一趟，看 `AMAP snap ...` 日志里 `pos`/`remain` 是否非空，以及 `remainSrc` 到底是 `stationIndex` 还是 `tripStationLeft(suspect)`
- [ ] 高德地铁段 `mStations[]` 是否只有首尾两站（`passdepotcount` 是否为 0）—— 若是，站点级算法要换用线路站表
- [ ] 接 §4.4 的三个 `BusServiceManager` 锚点做持续驱动（目前依赖 `getFocusBusPath` / `getNearRealTimeBusTrip` + 2s 心跳）
- [ ] `LiveIslandPublisher` 在**高德进程**里发通知的实际表现（权限、渠道、是否被 HyperOS 清理）
- [ ] 百度路径（设备未装百度地图，只装了百度输入法，C 段不会被触发）
- [ ] 小岛文字能否显示（`type=6` 路径在真机上的实际效果）

---

## 7. 复现本轮的完整命令

```powershell
# 1) 同步到构建镜像（ASCII 路径，aapt2 不支持中文路径）
robocopy 'D:\自动上岛\app-superisland\src' 'C:\ai-build-si\app-superisland\src' /MIR /NFL /NDL /NJH /NJS /NP

# 2) 构建
$env:JAVA_HOME = 'D:\jdk21'
Push-Location 'C:\ai-build-si'
& 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleRelease --no-daemon --console=plain
Pop-Location

# 3) 装机（普通 adb install 会被 HyperOS 拦）
Copy-Item 'C:\ai-build-si\app-superisland\build\outputs\apk\release\app-superisland-release.apk' `
          'D:\自动上岛\build\apk\superisland-0.7.0.apk' -Force
adb push 'D:\自动上岛\build\apk\superisland-0.7.0.apk' /data/local/tmp/si.apk
adb shell "su -c 'pm install -r -g /data/local/tmp/si.apk'"

# 4) 重启 SystemUI 让模块重新注入（改了模块必须做，否则跑的仍是旧 hook）
adb shell "logcat -c"; adb shell "su -c 'killall com.android.systemui'"
Start-Sleep -Seconds 12

# 5) 确认 A 段 + A2 段都装上
adb shell "logcat -d | grep SuperIsland | grep -E 'A段|A2段'"

# 6) 合成载荷自测（不依赖高德）
adb shell "am broadcast -n com.auto.superisland/.SelfTestReceiver -a com.auto.superisland.action.SELFTEST"

# 7) 看链路是否成功
adb shell "logcat -d -s FocusPlugin:* | grep -i superisland | tail -15"
adb shell "logcat -d | grep -E 'GATE|AUTH bypass' | tail -10"
```

排查顺序（下次失败时按这个走）：
1. `A段[dynloader] canShowFocus=true ...` 有没有 → hook 装没装
2. `A2段[dynloader] XMS 授权旁路已装` 有没有 → 授权旁路有没有
3. `GATE allow pkg=...` 有没有 → 准入判据过没过
4. `onAuthSuccess` 还是 `onAuthFailed` → 授权过没过
5. `addDynamicIslandView` / `notifyIslandInfoAdd` 有没有 → 岛建没建
6. `dumpsys notification --noredact | grep -A2 superisland` 里 `focusType=PARAMS` 有没有 → 载荷解析成没成

---

## 8. 工程状态

| 项 | 值 |
|---|---|
| 版本 | **0.7.0 / versionCode 13** |
| 产物 | `build/apk/superisland-0.7.0.apk`（7,932,533 B 级别） |
| 已装机 | 0.7.0（`pm install -r -g` 返回 Success） |
| 构建镜像 | `C:\ai-build-si`（只同步 app-superisland，不动其它模块） |
| 踩过的坑 | 用 PowerShell `Get-Content -Raw` + `WriteAllText` 改带 GBK 注释的 `build.gradle.kts` 会把字节写坏（`val miuix` 声明被吃掉 → `Unresolved reference 'miuix'`）；已用 `write` 重写并修成正常 UTF-8 中文注释。**改这类文件用 edit 工具，不要手搓编码** |
| LSPosed 状态 | 本轮开始前处于**安全模式**（22:51 因 SystemUI 连续崩溃触发，所有模块被停用）；已重启恢复 |
| 不要做的事 | 不要动 `app-root` / `app` / `app-ledger` / `shared`；不要写 `settings put` / `setprop` |
