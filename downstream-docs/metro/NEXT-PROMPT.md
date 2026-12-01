> [共用] 超级岛 Pro 新对话交接：停止视频/横屏排查，继续地铁导航上岛。此文覆盖旧报告中与当前状态冲突的结论。

# 新对话交接：只继续地铁上岛

---

## 0. 【0.7.0 覆盖声明 —— 2026-11-30 夜，读下面所有内容前先读这段】

**本轮已打通「载荷 → SystemUI → 岛」这一段，并定论了之前一直误判的真因。**
完整报告：`docs/metro/fixes-0.7.0.md`（必读）。本节结论**覆盖**本文后面 §5 / §7 里所有相反的说法。

| 事项 | 0.7.0 状态（真机验证） |
|---|---|
| 真因 | **不是准入、不是载荷写法**，是小米 XMS 授权：`FocusNotificationController.fetchAuthResult` → `AuthManager.auth` → `onAuthFailed` → `removeFocusNotificationByKey` + `removeIslandDataByKey` |
| 修复 | 新增 `A2 段`：hook `miui.systemui.notification.auth.AuthManager#auth(Context,String,String,InflateAndAuthCallBack)`，对地图包 + 模块自身直接回调 `onAuthSuccess(key,pkg)` |
| 证据 | `onAuthSuccess` → `onInflateSuccess` → `addDynamicIslandView` → `notifyIslandInfoAdd` → `onInflateFinish`；`dumpsys notification` 里该通知 `focusType=PARAMS`、`section=1:1003:Focus`；`big_island_view 337,19-863,123` / `small_island_view 548,19-652,123` 有实际布局。用户目视确认「确实有岛了」 |
| 横屏/视频实验 | **已整体删除**（`LandscapeHook.kt` 552 行 + 相关常量/UI/开关），备份在 `_work/landscape-removed/`。用户要求：这轮不再碰 |
| 载荷 | 改为逐键照抄参考实现「地铁岛」的 protocol 3 骨架（`param_v2` + `param_island` + `coverInfo` + `multiProgressInfo`），protocol 1 兜底；注入前清 11 个旧键；6000 字节闸门 |
| 驱动 | 新增 `LiveIslandPublisher`：**自己发常驻通知**（不等地图），2000ms 心跳、签名变化才重建、9000ms 无更新原样重发、终端帧后 cancel、2h 上限 |
| 自测入口 | `docs/metro/fixes-0.7.0.md` §1.3：`adb shell am broadcast -n com.auto.superisland/.SelfTestReceiver -a com.auto.superisland.action.SELFTEST`（不依赖高德、不依赖真实行程） |
| 版本 | 0.7.0 / versionCode 13，已装机 |

**`Trip.station_left` 已定论 = 车辆语义，不是乘客剩余站数**（UI 还 +1 显示）。
同一批死字段：`Station.isNearestStation`（永远 false）、`BusPath.mNearTrip`、`RouteBusResultData.mFocusStationIndex`。
详见 `docs/metro/amap-callback-semantics.md`。

**明天（下一轮）唯一目标**：让**真实高德地铁导航**的数据跑通——即真机走一趟，看 `AMAP snap secIdx=.. pos=.. remain=..(src)` 里 `pos` 是否非空、`remainSrc` 是 `stationIndex` 还是 `tripStationLeft(suspect)`。若仍是 suspect，按 `amap-callback-semantics.md` §7 换成「定位 + 站点几何」算法，并接入 `BusServiceManager#parseRealTime` / `#requestBusRealTime` 两个锚点。

**排查顺序**（下次失败按这个走）：`A段[dynloader] canShowFocus=true` → `A2段[dynloader] XMS 授权旁路已装` → `GATE allow pkg=...` → `onAuthSuccess` / `onAuthFailed` → `addDynamicIslandView` → `dumpsys notification | grep focusType=PARAMS`。

---

## 1. 用户最新决定（最高优先级）

用户原话：

> 岛还是消失，还是消失了，不做这个了，继续做回地铁上岛，你现在帮我记录好文档，我开新对话。

- **停止视频播放导致音乐岛消失的排查**，横屏、竖屏均不再做。
- 下一轮只推进**高德 + 百度地铁导航上岛**，优先打通真机已装的高德。
- 本次交接只写文档；没有回滚源码、卸载模块、改开关或再次操作手机。
- 用户确认“缩小岛显示取件码”是自己判断有误，**不是缺陷，不要修它**。
- 用户偏好多 agent 并行；按文件所有权分工，由主 agent 统一构建、装机。不要让多个 agent 同时改入口或清空同一构建镜像。

## 2. 项目边界与环境

| 项 | 值 |
|---|---|
| 工程 | `D:\自动上岛` |
| 唯一目标模块 | `app-superisland` |
| 包名 / 桌面名 | `com.auto.superisland` / 超级岛 Pro |
| prefs / 日志标识 | `super_island` / `SuperIsland` |
| 当前源码版本 | **0.5.0 / versionCode 11**（本次读取构建文件确认） |
| 最近已装版本 | **0.5.0**（上一轮 root 安装返回 Success；本次未重新查询设备） |
| 最近产物 | `build/apk/superisland-0.5.0.apk` |
| 手机 | 小米15，24129PN74C / dada；历史 adb 序列号 `952af712` |
| 系统 | HyperOS 4.0.4.0.XOCCNXM / Android17，SDK37 |
| SystemUI | 17.03.260226.r / 202602260 |
| 插件 | 18.3.2.67.0 / 183026700 |
| root | KernelSU；shell 已获 su 权限 |
| 地图安装状态 | 历史实测有高德，无百度；下一轮重新只读确认 |

**禁止修改** `app-root`（自动上岛 Pro，com.auto.island.pro，取餐码直达），以及 `app`、`app-ledger`、`shared`。不得为构建而改它们。不得写设备 settings / setprop。

系统插件曾从真机拉取并核对，SHA256 与本地 `apk/MIUISystemUIPlugin.apk` 完全一致：

```text
6BB1CB09C5AB1DC7F71DFEF107E5497D9DAEF9E7FD3E2BB4B9D3D91863D5971E
```

## 3. 必读入口

先读原始设计约束：

1. `docs/island-app/README.md`
2. `docs/island-app/hooks.md`（插件 ClassLoader 尤其重要）
3. `docs/island-app/architecture.md`
4. `docs/island-app/build.md`
5. `docs/shared/superisland/07-callchain-evidence.md`
6. `docs/shared/superisland/03-hook-anchors-table.md`
7. `docs/shared/superisland/04-const-dictionary.md`
8. `docs/shared/superisland/05-official-protocol.md`

再读地图调查：

- `docs/metro/amap.md`
- `docs/metro/baidu.md`
- `docs/metro/scene.md`
- `docs/metro/impl.md`
- `docs/metro/known-issues.md`

**上述都是历史调查，包含未经验证的语义推断。以实际源码与真实运行证据复核，不能把标题里的“最终根因”“修好”当作事实。**

## 4. 当前源码结构（本次已读取核对）

```text
app-superisland/src/main/java/com/auto/superisland/
  Config.kt                     App 本地 prefs
  ConfigProvider.kt             exported Provider，配置 snapshot 通道
  ui/                           miuix Compose，按 HyperCeiler 视觉设计改过
  xposed/
    SuperIslandModule.kt        包名分流；调用 MetroHook 与 LandscapeHook
    HookCore.kt                 RemoteFlags / IslandLoader / HookLog / SafeHook
    MetroHook.kt                准入 + 高德/百度探针 + 通知注入
    IslandPayload.kt            载荷构造
    LandscapeHook.kt            累积的视频/横屏试验 hook，尚未移除
```

`scope.list` 当前包含：

```text
com.android.systemui
com.autonavi.minimap
com.baidu.BaiduMap
```

最初“scope 只写 systemui”的设计用于纯 SystemUI 注入。后来为了读取地图 App 内部对象扩展到地图进程。**当前是跨三个宿主包的实现，不要把它描述成纯 SystemUI 方案。**

LSPosed 曾已实际勾选高德，主进程和 locationservice 都出现了模块加载日志。高德不上岛不能继续一概归因于“未勾作用域”。

## 5. 地铁已验证到哪一步

### 5.1 已证实的运行日志：仅表示 hook 安装成功

SystemUI 插件 loader 经 dynloader 发现后：

```text
A段[dynloader] canShowFocus=true checkSignatures=true canCustomFocus=true
```

高德主进程和 locationservice 曾出现：

```text
PROBE ok com.autonavi.minimap.route.bus.localbus.RouteBusResultData
PROBE ok com.autonavi.bundle.routecommon.entity.BusPath
PROBE ok com.autonavi.bundle.routecommon.entity.BusPathSection
PROBE ok com.autonavi.bundle.routecommon.entity.Trip
PROBE ok com.autonavi.bundle.routecommon.entity.Station
B段 高德：5/5 个类命中
HOOK ok RouteBusResultData#getFocusBusPath
HOOK ok BusPathSection#getNearRealTimeBusTrip
HOOK ok RouteBusResultData#parse(JSONObject,int)
HOOK ok NotificationManager#notify/2
HOOK ok NotificationManager#notify/3
HOOK ok Service#startForeground/2
HOOK ok Service#startForeground/3
注入器[amap] 装上 4 个 hook（需 metro_enabled 开）
```

**没有已保存的证据证明真实地铁导航触发取数、提取到可信的剩余站数、注入到正确通知并最终渲染成功。用户实测高德地铁仍未上岛。**

### 5.2 开关与配置通道

- 从 0.2.3 起，地铁 `beforeSend` **只检查 `metro_enabled`**，不再要求 `inject_enabled` 同开。
- 准入 hook 另由 `gate_enabled` 控制。
- 历史 Provider 快照中 gate / metro / landscape 均 true，inject false。
- App 本地 prefs 的值曾未被模块 remote prefs 正确反映，因此加了 `content://com.auto.superisland.config` 的 `snapshot` 调用。
- `getRemotePreferences(...).edit()` 真机抛 `UnsupportedOperationException: Read only implementation`，模块侧不能靠它写诊断。
- **只读实现本身不证明读取失效的原因**；App 本地 prefs 与 LSPosed remote 配置之间的发布/同步机制仍值得检查，不应笼统说成 libxposed 永远读不到配置。

### 5.3 当前高德取数实现的实际局限（本次源码复核）

`MetroHook.kt`：

1. after `getFocusBusPath()`，缓存 `path` 与 `result`；after `getNearRealTimeBusTrip()` 缓存 `section/trip`。
2. `snapshot()` 先用缓存 `path`，再猜测 `result.mBusPathsResult.mBusPaths/mBusPathList` 字段兜底。**这些兜底字段需要实际核对。**
3. 永远选择 `mPathSections` 中**第一个地铁段**（`mBusType` 为2/3/10），并未证明这是当前乘坐段。
4. 下一段直接取 `idx+1`，可能是步行段，未跳到下一个有效轨道线路段。
5. `Trip.station_left/lindName/stationName` 存在，但结合 `getNearRealTimeBusTrip`、`tripList`、实时公交对象的上下文，**仍需证明它描述的是乘客当前地铁行程，而不是实时公交车辆到目标站的距离/站数**。
6. `mStationNum` 是路线段站数，不能自动等价为实时剩余站数。
7. `Station.isNearestStation` / `mStationdirection` 与乘客当前站序的对应关系未经运行证实。
8. 取不到 `remain` 时当前代码会 `coerceAtLeast(0)`，有把“未知”误显示成“0站”的问题。
9. 缓存没有明确行程结束清理、时间戳与有效期；可能沿用上一条路线对象。
10. 只有“源 App 下一次发通知”才进入注入；缓存更新本身不会触发通知刷新。若地铁过程中没有持续通知更新，即使取数正确也不会实时上岛。
11. 当前未实现持久地铁会话的主动发通知/更新/取消闭环。

**下一轮优先验证数据语义和真实回调，不要继续把存在 `station_left` 字段直接等同于已拿到地铁实时进度。**

### 5.4 注入出口与静默退出

`MetroHook.beforeSend()` 当前顺序：

```text
notification 为 null → return
metro_enabled=false → return
extras 缺失 → return
looksLikeNavigation=false → return
AmapProbe.snapshot 为 null 且 parseFromText 也失败 → return
否则 IslandPayload.build(info) → miui.focus.param + miui.focus.isFocus=true
```

`looksLikeNavigation()` 认：

- `extras["com.autonavi.minimap.navigating"] == true`
- 或 `category == "navigation"`
- 或 android.text 同时含“站”和“还有/换乘/到站”

`parseFromText()` 只接受“还有N站/剩余N站”，实际地铁通知未必带这种文案。当前大部分退出没有明确的 always 诊断原因。

**下一轮先补节流的分阶段证据日志**：来源进程、开关来源、channel/category、导航判定、对象回调是否触发、snapshot 空原因、载荷协议分支、注入通知 key。避免无差别输出用户完整通知文本。

### 5.5 Payload 的实际版本

`IslandPayload.build()` 当前返回**顶层 protocol=1 / scene=carHailing / title / content / param_island**，**没有 `param_v2` 外壳**。

- 所以它走 v1 `FocusTemplateKt.covert`，不能照旧任务里“build 返回 param_v2”的注释理解。
- `scene.md` 的 v1/v2分支事实可复用：v1有查表，param_v2走 TemplateFactoryV3。
- `carHailing` v1 是一个可用候选，但并非地铁语义得到系统保证。
- `PIC_FORWARD` 被引用；实际注入 `beforeSend()` 没有同步填充 `miui.focus.pics` Icon Bundle。缺图回落是否可用尚未真机核实。
- `param_island` 大岛右侧目前仅写“还有N站”；换乘与下一站主要在顶层 content/desc 字段。**未证明折叠态能同时满足用户三项显示需求。**

## 6. 百度与参考项目

百度静态线索：

```text
com.baidu.baidumaps.route.busnavi.OEMGuideData
  remainStopCount : String
  lineName / stationName / transferNameDesc
  isSubWay / isTransfer / status

IBusOEMGuideListener.onBusNavMgs(OEMGuideData)V
IBusOEMGuideListener.onNavEnd(Z)V

com.baidu.baidumaps.route.bus.position.data.BusSolutionBindData
  getRemainStopCountInStep()I
  getTotalStopCountInStep()I
```

这些存在于下载样本的 classes13.dex。接口实现与注册是否在小米手机运行未取得；接口抽象方法本身也不能当作已经 hook 到所有实现。地铁现有提醒通知主要在到站时触发，未验证它适合持续岛更新。

参考：

- https://github.com/Ralsei1337/dsha-island
  - 曾确认仓库存在。
  - 已下载主文件到 `work/dsha_module.java`。
  - 看到 `generateInnerNotifBean(StatusBarNotification)` 的 hook 线索，**没有完成逐段研究或在本模块接入验证**。
- https://github.com/1812z/HyperIsland
  - 本地 `_hi/HyperIsland-main`，可直接用。
  - 关注通知拦截、富化、SystemUI 注入、现有参数保留，不再研究其视频/横屏功能。
- LSPosed / Xposed 维护者：致谢。

## 7. 视频问题的最终状态（仅存档，下轮停止）

**最终用户反馈：0.5.0 仍消失。问题未解决，根因未证实。**

真实现象：音乐岛存在时，只要播放视频就消失，暂停后恢复；横屏和竖屏都会。不是“只允许两个岛/第二个胶囊隐藏”这么简单。

历次试验涉及：

| 版本 | 主要尝试 | 实际结论 |
|---|---|---|
| 0.2.x | WindowView.showImmerseIsland 判定 / applyTempHidden | 用户仍复现 |
| 0.3.x | statusBarAppearance 自定义/跳过/回退，额外诊断 | 用户仍复现；“当时没岛”后来用户澄清为没有播放内容，不是故障证据 |
| 0.4.0 | WindowState.showImmerseIsland() 返回空 Runnable | 用户仍复现 |
| 0.4.1 | statusBarAppearance 参数强制 false | 用户仍复现，且确认竖屏同样 |
| 0.5.0 | 活跃岛存在时跳过 hideAllElementSurface | **用户最终确认仍复现** |

当前 `LandscapeHook.kt` 仍调用：

```text
installApplyTempHiddenHook
installStatusBarAppearanceHook
installDeepDiagnostics
installImmerseStateHook
installHideAllSurfaceGuard
```

这是一组**累积实验**，不是经过验证的成品。用户本轮要求只记录，**没有移除这些调用或改 landscape 开关**。下一轮专注地铁时应先隔离这些试验（先读代码、明确报告范围，再决定停用入口）；不要继续叠加它们。

证据解读必须纠正：

- 空 `DynamicIslandState.Empty` / `key=null` 隐藏项不是音乐岛被挤入隐藏列表的证据。
- `com.sixbugs.bujuan` 是用户使用的媒体应用，应核对身份；此前把它称为“布丁视频”没有依据。
- `hasIsland(pkg)` 确实搜索大岛、小岛、隐藏列表、App/小窗等状态，并非漏搜小岛。
- 单条 `hideAllElementSurface` 日志不证明 pkg 不匹配，也不证明它导致了本次音乐岛消失。
- `h=0`、INVISIBLE 在没有岛内容时可能完全正常，不能单凭它断定模块破坏系统。
- 没抓到日志不等于方法从未调用或模块从未加载（日志窗口会丢失）。
- “libxposed 后装 hook 必定覆盖先装 hook”“Kotlin $default 让 hook 命中不稳定”没有独立实验证据；不要作为已证实框架语义继承。
- combine 有 `immerseIslandShow` 输入不等于 true 必定导致 tempHidden=true；内部布尔表达式部分反编译失败，不能补造。
- “只有一个活跃媒体会话/通知”猜测已被当时多个媒体通知共存记录排除，不能继续当根因。

## 8. 性能与代码债（只记录）

- `RemoteFlags.bool()` TTL为800ms，过期会同步 `ContentResolver.call(snapshot)`；`whitelist()` 每次直接 IPC。
- `snapshot()` 内又 new RemoteFlags/HookLog，容易导致缓存失效与重复 IPC。
- 主线程 Binder 调用是**代码可见的性能风险**；用户确有初期卡顿，但缺乏 trace/ANR 等证据，**尚未证实卡顿唯一根因**。
- `appContext()` 最后还调 `ActivityThread.systemMain()`；这是带副作用的初始化接口，不能当普通查询，后续应移除此兜底。
- `ConfigProvider` 当前 exported，配置读取和后续诊断写入需严格区分、明确身份检查；不要给任意调用方开放写接口。
- 大量无条件 DIAG 日志，以及对已有 hook 方法再次装诊断，需要审查是否改变时序/链路。
- UI诊断目前仍可能依赖无法写回的remote prefs，不能把界面状态当唯一依据。

## 9. 下一轮地铁的最短验收路径

目标仍是：**还有几站到换乘 + 换哪条线；还有几站下车；当前线路/下一站**。

建议并行两路：

1. **高德真实取数**：读现有 AmapProbe，确定真实导航中哪些回调会触发；核验 Trip 是否乘客行程语义、当前段索引、结束清理。
2. **SystemUI注入/协议**：读本地 dsha_module 与 HyperIsland 通知富化路径，核验 v1/v2 载荷、图标Bundle、注入时机与准入；给出可复现的合成通知协议测试，与“真实地铁数据”验收分开。

主 agent 集成：

- 先建立“输入数据 → 有效快照 → 源通知/受控通知更新 → extras → SystemUI解析 → 岛渲染”的单次证据链。
- 如果地图地铁期间不持续发通知，必须解决更新机制，而不是继续等 notify 被调用。
- 数据未知应显示未知/省略，不能填0或猜换乘线路；不能把计划路线的总站数当作实时剩余站数。
- 只有真实导航成功显示并随状态更新后，才称地铁适配完成。hook安装成功不等于功能完成。

## 10. 工具与构建

PowerShell7，命令用 `;`，中文路径加引号。Python用 `py -3`。读取文件优先 read，搜内容用 grep，找路径用 glob。

构建前确认镜像是 **C:\ai-build-si**，只同步需要的文件；不要每轮删镜像及缓存。不要直接运行 `build/build.ps1`。

```powershell
$env:JAVA_HOME='D:\jdk21'
# 工程已镜像到 C:\ai-build-si 后，在该工作目录执行
& 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleRelease --no-daemon --console=plain
```

装机（普通 adb install 曾被 HyperOS 拦，root 可用）：

```powershell
adb push 'build\apk\[VERSION].apk' /data/local/tmp/si.apk
adb shell "su -c 'pm install -r -g /data/local/tmp/si.apk'"
```

日志主要在 `LSPosedFramework` tag，消息含 `com.auto.superisland,SuperIsland`。捕获测试窗口并保存原始日志，避免只看尾部截断然后猜结论。

历史二进制读取工具 `work/dump_lspd.py` 使用 adb exec-out；它读取的主数据库未必含最新 WAL，不能把主库查不到记录就当作作用域没勾。仅读状态，勿直接改 LSPosed数据库。

## 11. 新对话可直接粘贴

```text
在 D:\自动上岛 继续「超级岛 Pro」（app-superisland，com.auto.superisland）。
先完整读 docs\metro\NEXT-PROMPT.md，这是最新交接，优先于旧 SUMMARY/修复报告里的结论。

本轮只做地铁导航上岛（高德优先、百度并行研究），停止横屏/视频播放导致音乐岛消失的排查。
0.5.0 用户已实测依然消失；此前所有“最终根因/已修复”的说法均未成立。
代码里仍残留多项 LandscapeHook 实验，本轮交接没有回滚或改手机；继续前先隔离这些实验以便只验证地铁。

高德作用域已曾勾选，主进程和locationservice均有5/5类探针、取数hook、通知hook安装日志，
但实际地铁的取数→注入→渲染闭环尚未证实。metro开关现在已不依赖inject开关。
重点核验Trip.station_left是否只是实时公交车辆数据、当前地铁段索引、未知值处理、
以及地图不持续发通知时如何驱动岛更新。

请多agent并行：一条路找高德真实地铁回调与字段语义，另一条路研究dsha-island/HyperIsland的
SystemUI注入与协议，主agent统一集成构建。以实际文件和真机证据为准，别继续叠加猜测hook。

不要动 app-root / app / app-ledger / shared，不写settings put或setprop。
UI保留miuix、HyperCeiler视觉要求，这轮聚焦功能。
```
