# 地铁导航移植方案（搬进 HyperIsland 下游）

> 目标：把旧工程 `D:\自动上岛\app-superisland` 里已经跑通的地铁能力，搬进本仓库，
> 并**复用上游现成的岛投递管线**，不再自己维护一套发通知的代码。
>
> 原则：只加新文件，尽量不改上游文件（便于 `git merge upstream/main`）。

---

## 1. 先说结论：三条路，选第三条

地铁数据只存在于**高德进程内存**里（`BusPath` / `BusPathSection` / `Trip`），
而岛只能由 **SystemUI 进程**渲染。所以必然跨进程。

| 方案 | 做法 | 问题 |
|---|---|---|
| A. 地图进程直接发通知 | 在地图进程 build 通知 + 注入 `miui.focus.param` | 通知的包名是**高德**，小米授权与「实况」归属都落在高德头上；且绕过了上游的岛管线，等于把旧工程原样搬进来 |
| B. 地图进程走上游广播投递 | `IslandDispatcher.sendBroadcast()` | **被信任校验挡住**（见 §2），SDK≥34 上会直接被拒 |
| C. **地图进程取数 → 私有广播 → SystemUI 内投递**（推荐） | 地图进程只负责「算状态 + 发一条私有广播」；SystemUI 里我们自己的 receiver 收到后调 `IslandDispatcher.post()` | 需要新增一个 receiver + 注册点（见 §3），但零改动上游投递逻辑 |

选 C 的理由：

1. 真正复用上游：`IslandRequest` / `HyperIslandNotification` / 场景规则 / 渠道静音 / 图标兜底全都现成。
2. 通知由 SystemUI 发，包名是 `io.github.hyperisland`，**授权天然通过**（上游的 `UnlockFocusAuthHook` 也是给自己放行）。
3. 地图进程只做纯计算，不需要 Context 之外的权限，也不需要自己发通知。
4. 以后想接百度/腾讯，只加一个「取数 + 广播」，SystemUI 侧完全不动。

---

## 2. 被挡在哪（实证）

`islanddispatch/receiver/IslandDispatcherReceiver.kt:56-69`：

```kotlin
private fun isTrustedSender(context: Context, uid: Int): Boolean {
    if (uid < 0) return false
    if (context.checkPermission(IslandDispatchContract.PERM, -1, uid) == PERMISSION_GRANTED) return true
    return context.packageManager.getPackagesForUid(uid)
        ?.any { it == "io.github.hyperisland" || it == "com.miui.securitycenter" || it == "com.lbe.security.miui" } == true
}
```

设备是 SDK 37，所以**一律走这个校验**。从 `com.autonavi.minimap` 进程发的广播，UID 是高德的，
不在白名单里 → `rejected sender uid=`，直接被丢弃。

> 顺带说明：如果哪天想让第三方 App 调我们的投递能力，得给它们 `io.github.hyperisland.SEND_ISLAND` 权限，
> 或者把包名加进白名单。那是另一个话题（对外 API），本轮不做。

---

## 3. 注册点：不能二次 hook `Application.onCreate`

上游 `IslandDispatcherHook.kt:34-61` 已经 hook 了 `android.app.Application#onCreate`：

```kotlin
val method = param.defaultClassLoader.loadClass("android.app.Application").getDeclaredMethod("onCreate")
module.profiledHook("IslandDispatcherHook", method).intercept { ... IslandDispatcher.register(app, module) ... }
```

libxposed 对同一 `Executable` 的再次 hook 是**覆盖**而不是叠加（本项目 0.5.0 时代踩过：
两个 `IslandLoader` 各 hook 一次构造器，后者把前者顶掉）。所以**我们不能再 hook `onCreate`**，
否则会把上游的岛投递注册顶掉——那等于把整条管线弄死。

改用 **`android.app.Application#attach(Context)`**：同样在 SystemUI 进程启动早期、只调一次，
且与上游不冲突。

```
Application.attach(Context)
  └─ 我们：MetroBridge.register(application, module)
```

装不上/方法不存在就放弃（等价没装），不影响上游任何行为。

---

## 4. 文件布局（全部新增，不动上游）

```text
android/app/src/main/kotlin/io/github/hyperisland/xposed/metro/
  MetroContract.kt        广播 action / extras key（地图进程与 SystemUI 共用的线协议）
  MetroState.kt           乘客视角的行程状态（与旧工程同名同字段，可直接搬）
  MetroIslandMapper.kt    MetroState → IslandRequest（唯一与上游 API 耦合的地方）
  AmapMetroHook.kt        地图进程：hook 高德对象 → 心跳广播（BaseHook 子类）
  MetroBridge.kt          SystemUI：注册私有 receiver → IslandDispatcher.post()
  MetroSelfTest.kt        自测入口（可后续做，先用广播触发）
```

需要改的上游文件**只有一处**：`HyperIslandModule.kt` 加 3 行注册（已登记到 `DOWNSTREAM.md` §7）。

另需把两个包加进 `META-INF/xposed/scope.list`：

```text
com.autonavi.minimap
com.baidu.BaiduMap
```

---

## 5. 数据流

```
高德进程 (com.autonavi.minimap)
  BusPath / BusPathSection / BusPathSection.mStations / Trip
        │  AmapMetroHook（hook after → 缓存对象）
        ▼
  MetroState（乘客视角：line / next / remain / total / index / transfer / terminal）
        │  2s 心跳；签名变化 或 距上次 >9s 才发
        ▼
  sendBroadcast(Intent(action=METRO_STATE).setPackage("com.android.systemui"))

SystemUI 进程 (com.android.systemui)
  MetroBridge.receiver
        ▼
  MetroIslandMapper → IslandRequest(title=线路, content=还有N站, ...)
        ▼
  IslandDispatcher.post()  →  IslandDispatcherNotifier  →  miui.focus.param  →  岛
```

---

## 6. 载荷能力对照（搬过来之后能用的）

| 旧工程（手写 JSON） | 上游（`HyperIslandNotification`） |
|---|---|
| 大岛左 `imageTextInfoLeft`（徽章+两行） | `setBigIslandInfo(left=ImageTextInfoLeft(type=1, picInfo, textInfo))` |
| 大岛右「还有 N 站」 | `ImageTextInfoRight(type=2, textInfo=TextInfo(title=...))` 或带图 `type=3` |
| 小岛徽章 + 短字 | `setSmallIsland(picKey)` / `setSmallIslandCircularProgress(...)` ← **新能力：小岛环形进度** |
| `progress` 0–100 | `setMultiProgress(title, progress, color, count)` / `setStepProgress` / `setProgressBar(8参数)` |
| 无 | `setBigIslandCountdown/CountUp`（倒计时/正计时）、`setBigIslandFixedWidthDigit`（等宽数字） |
| 无 | `setTextButtons` / `addAction`（岛内按钮，例如「结束行程」） |
| `coverInfo` | `setCoverInfo(...)` |
| `miui.focus.pics` 自己塞 Icon | `addPicture(HyperPicture(key, icon))` 自动处理 |
| 自己发通知 + 心跳 | 上游 `IslandDispatcherNotifier` + `KeepIslandHook` |

**v1 先做保守映射**（`IslandRequest` 只有 title/content 两个文字位）：

- `title` = 线路名（「地铁2号线」）
- `content` = 「还有 3 站」（换乘时「还有 3 站换乘 1号线」）
- 通知正文 = 「下一站 人民广场 · 开往 徐家汇」
- 小岛 = 线路徽章图

**v2 再升级**：`MetroIslandMapper` 改为直接构造 `HyperIslandNotification`（在 SystemUI 里），
拿到大岛左右分区 + 小岛环形进度 + 岛内「结束行程」按钮。
这一步不需要改 `IslandRequest`，我们自己调 `HyperIslandNotification.Builder(...).buildJsonParam()` 塞进通知即可。

---

## 7. 取数规则（沿用旧工程已定论的结论，别重新猜）

| 字段 | 来源 | 说明 |
|---|---|---|
| 地铁段 | `BusPath.isSubway(mBusType)` ∈ {2,3,10}，或 `subway_inport/outport != null` | `mBusType` **没有枚举常量**，2/3/10 无法区分地铁/轻轨/有轨 |
| 跳过步行段 | 从 `curIdx+1` 往后找第一个地铁段 | **不要用 `sections[idx+1]`** |
| 当前段 | 站点定位投影（v2）／v1 用 `getFocusBusPath()` + 段内 `isNearestStation` | `mFocusBusPathIndex` 是**方案**下标不是段下标 |
| 剩余站数 | `mStations[]` 站序算（乘客视角） | **`Trip.station_left` 是车辆语义**（「车还有几站到某站」，UI 显示还 +1），不能当"还有几站下车" |
| 死字段 | `Station.isNearestStation`（永远 false）、`BusPath.mNearTrip`、`mFocusStationIndex`、`mRealTimeStatus` | 别用 |

未知值一律 `null`，渲染层省略，**不要填 0**（0 在岛上是「到站」语义，会造假到站）。

---

## 8. 实施顺序

| 步骤 | 内容 | 验收 | 状态 |
|---|---|---|---|
| 1 | `MetroContract` + `MetroState` + `MetroIslandMapper` | 编译通过 | ✅ 已完成 |
| 2 | `MetroBridge`（SystemUI 侧 receiver + `attach` 注册）+ 模块注册 | 日志出现 `MetroBridge registered` | ✅ 代码完成，**未真机验证** |
| 3 | 自测：`adb shell am broadcast -a io.github.hyperisland.action.METRO_SELF_TEST -p com.android.systemui` | 岛上出现假数据 —— **先证明管线通** | ⏸ 等设备 |
| 4 | `AmapMetroHook`（地图进程取数 + 心跳广播） | 日志出现 `STATE line=...`，且自测广播被真实数据替换 | ✅ 代码完成，**未真机验证** |
| 5 | 真机走一趟地铁 | 岛随站数变化 | ⏸ 等设备 |
| 6 | v2：`HyperIslandNotification` 直构，上大岛分区 + 小岛环形进度 + 结束按钮 | 视觉验收 | 📋 未开始（**没设备也能做**） |

**第 3 步是关键**：把「管线通不通」和「高德取不取到数」彻底分开，避免又出现
0.5.0 那种「混在一起测、失败不知道哪断」的情况。

进度与后续任务详见 [HANDOVER.md](HANDOVER.md)。

---

## 9. 与旧工程的关系

旧工程已完成、可直接搬的部分：

- `MetroState.kt` —— 原样搬（乘客视角模型 + 签名去重 + 文案）
- `IslandIcons.kt` —— 徽章绘制逻辑搬（位图生成不依赖任何框架）
- `AmapProbe` / `BaiduProbe` 的反射读取逻辑 —— 搬进 `AmapMetroHook`
- `LiveIslandPublisher` 的心跳/去重/重发节奏 —— 搬进 `AmapMetroHook` 的广播节流

**不搬**：
- `IslandPayload`（手写 JSON）→ 由上游 `HyperIslandNotification` 取代
- `LiveIslandPublisher` 的发通知部分 → 由上游 `IslandDispatcher` 取代
- `XmsUnlockHook` / A2 授权旁路 → 上游 `UnlockFocusAuthHook` 已有，且更彻底
- `LandscapeHook`（已在 0.6.0 删除）
