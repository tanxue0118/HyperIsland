# 交接：当前状态与下一步

> 最后更新：2026-11-30
> 仓库：`D:\hyperisland`（HyperIsland 的 Git 下游，MIT）
> 分支：`metro`（已推送到 `origin`）

---

## 1. 一句话现状

**地铁岛的整个骨架已经搬进上游工程并编译通过，但一次都还没在真机上跑过**
（小米15 掉线，当前插着的是 Redmi `xaga` / SDK 31，装不上 minSdk 33 的包）。

上一轮之前在旧工程 `com.auto.superisland` 里已经**真机验证过**的关键结论，全部沿用：

- 岛被系统撤掉的**真因是小米 XMS 授权**（不是准入、不是载荷）→ 上游自带的
  `UnlockFocusAuthHook` 已从 XMSF 侧全局解决，我们不用再自己写
- 岛参数协议照抄参考包「地铁岛」的 protocol 3 骨架，**实测能渲染出大岛 + 小岛**
- `Trip.station_left` 是**车辆语义**，不能当「还有几站下车」

---

## 2. 已完成（可编译、已提交）

提交记录：

```
3c13de4b docs: 迁移旧工作区文档到 downstream-docs，并归档旧模块源码
5d0c2997 feat(metro): 地铁导航移植骨架
f8ce05a5 docs: 增加下游仓库说明
2e55faaf (upstream/main) fix: 修复部分隐藏行为
```

### 2.1 仓库基础设施

| 项 | 状态 |
|---|---|
| Fork | `tanxue0118/HyperIsland`，`origin` 指它，`upstream` 指 `1812z/HyperIsland` |
| 分支 | `main` 跟上游快进；`metro` 干活 |
| 构建 | `.\gradlew.bat :app:assembleReleaseFast` **成功**（16 MB APK） |
| 环境 | Gradle 9.9.0（wrapper 自动下载）、JDK `D:\jdk21`、AGP 9.5.1、Kotlin 2.4.21、NDK 28.2、SDK 37/37.0 |
| 路径 | **必须在纯 ASCII 路径**（`D:\hyperisland`）。放在 `D:\自动上岛` 下会被 AGP 拒绝 |
| `android/local.properties` | 已建，写 `sdk.dir`，被 `.gitignore` 忽略 |

### 2.2 地铁功能代码（全部新增，`xposed/metro/`）

| 文件 | 职责 | 状态 |
|---|---|---|
| `MetroContract.kt` | 私有广播 action + `MetroState` 的 Bundle 序列化 | 完成 |
| `MetroState.kt` | 乘客视角行程状态；所有数字可空；签名去重；文案生成 | 完成（从旧工程原样搬） |
| `MetroIslandMapper.kt` | `MetroState` → 上游 `IslandRequest`；线路徽章位图生成 | 完成（v1 保守版） |
| `MetroBridge.kt` | SystemUI 侧 receiver，收到后调 `IslandDispatcher.post()` | 完成 |
| `AmapMetroHook.kt` | 高德进程取数 + 2s 心跳广播 | 完成（未验证） |

### 2.3 对上游文件的改动（只有 6 行，已登记 `DOWNSTREAM.md §8`）

| 文件 | 改动 |
|---|---|
| `HyperIslandModule.kt` | +2 行 import、+1 行 `MetroBridge.init`（SystemUI 分支）、+4 行 `com.autonavi.minimap` 分发 |
| `META-INF/xposed/scope.list` | +`com.autonavi.minimap`、+`com.baidu.BaiduMap` |

### 2.4 文档

```
downstream-docs/
  README.md                 索引 + 阅读顺序 + 哪些文档已过时
  HANDOVER.md               本文件
  NEXT-PROMPT.md            新对话可直接粘贴的提示词
  metro-port.md             移植方案（架构决策、文件布局、数据流、取数纪律）
  metro/                    20 篇历史与新调查
    amap-callback-semantics.md      ★ 取数语义定论（最容易踩坑）
    fixes-0.7.0.md                  ★ 岛为什么以前上不去（XMS 授权）
    island-injection-protocol.md    ★ 岛协议细节
    ref-subwayisland-0.10.1.md      参考包全量逆向
    hyperisland-integration.md      上游能力清单与移植优先级
    ...（其余为历史调查，注意顶部覆盖声明）
  superisland-design/       旧模块设计归档
_legacy/                    旧模块源码、地铁岛反编译、横屏实验备份
```

---

## 3. 未验证（等了设备才能做）

| 项 | 验证方式 | 卡点 |
|---|---|---|
| `MetroBridge` 能不能在 SystemUI 注册成功 | logcat 找 `HyperIsland[Metro]: MetroBridge registered` | 没设备 |
| 合成数据能不能上岛（**管线通不通**） | `adb shell am broadcast -a io.github.hyperisland.action.METRO_SELF_TEST -p com.android.systemui` | 没设备 |
| `AmapMetroHook` 能不能拿到高德对象 | logcat 找 `amap classes hit=5/5`、`snap secIdx=... remain=...` | 没设备 + 需要真的开地铁导航 |
| `Application#attachBaseContext` 在我们 SystemUI 版本上是否可用 | 同上第一条日志 | 没设备 |
| 上游 `IslandDispatcher.post()` 对地铁连续更新的表现（会不会被系统撤、会不会反复动画） | 真机看岛 | 没设备 |
| 地图进程发的广播能否通过 `isTrustedSender` 校验 | logcat 找 `rejected sender` 或正常 `post ok=true` | 没设备 |

---

## 4. 没设备时也能推进的事（下一轮可以直接做）

按价值排序：

### 4.1 v2 载荷升级（**最值得先做**）

现在走 `IslandRequest`，只有两个文字位（左 title / 右 content）。v2 改为在 SystemUI 侧
**直接构造 `HyperIslandNotification`**（`hyperisland_kit` 已在依赖里）：

```kotlin
// 位置：MetroBridge 里替换 MetroIslandMapper.toRequest() 那条路
val b = HyperIslandNotification.Builder(context, "metro_channel", title)
b.addPicture(HyperPicture("key_badge", badgeIcon))
b.setBigIslandInfo(
    left  = ImageTextInfoLeft(type = 1, picInfo = PicInfo(1, "key_badge"),
                              textInfo = TextInfo(title = lineName)),
    right = ImageTextInfoRight(type = 2, textInfo = TextInfo(title = "还有 3 站")),
)
b.setSmallIslandCircularProgress(picKey = "key_badge", progress = 62, color = "#3482FF")
b.setTextButtons(/* 「结束行程」HyperAction */)
b.setIslandConfig(timeout = 3600, dismissible = false, highlightColor = lineColorHex)
val json = b.buildJsonParam()   // → extras["miui.focus.param"]
```
可用能力清单见 `metro/hyperisland-integration.md` §2.1（倒计时、正计时、等宽数字、
大小岛环形进度、多段进度、多按钮、10 种自定义 RemoteViews）。

### 4.2 百度侧取数（`BaiduMetroHook.kt`）

设备没装百度地图，但代码可以照 `AmapMetroHook` 的结构先写好，等换机/安装后即可用。
关键类与字段见 `metro/ref-subwayisland-0.10.1.md` 与旧工程 `_legacy/app-superisland/.../MetroHook.kt` 的 `BaiduProbe`。

### 4.3 单元测试（**没有设备也能跑**）

`MetroState` 是纯 Kotlin，可测：

- `remainText()` / `notifyText()` / `shortText()` 在 `remainStops = null / 0 / 1 / 3` 下的输出
- `progressPercent()` 的边界（`total=1`、`idx` 缺失、`terminal`）
- `signature()` 的去重语义（字段变化必须不同）
- `MetroContract.stateBundle` / `stateFrom` 的往返一致性（含 `null` 哨兵）

跑法：`.\gradlew.bat :app:testReleaseFastUnitTest`（先确认上游有没有 test 源集）。

### 4.4 地铁配置项接入

按上游 `AGENTS.md` 的三处登记规则加 `pref_metro_*`：

1. `compose/data/FlutterPrefsRepository.kt` —— 默认值 + 读写
2. `compose/data/ConfigSectionRegistry.kt` —— 分类登记（预设快照依赖）
3. `xposed/ConfigManager.kt` —— 若属应用级/渠道级要进 `TOAST_FIELDS` / `NOTIFICATION_FIELDS` / `CHANNEL_FIELDS`

目前代码里用的是 `ConfigManager.getBoolean("pref_metro_island", **true**)`（默认开，便于验证）。
接 UI 后建议改成默认关。

### 4.5 地铁设置页（`compose/page/metro/`）

复用上游 `component/` 下的 Miuix 组件。内容建议：
开关、跳转到「地铁自测」按钮（发 SELF_TEST 广播）、当前状态展示（读最近一次状态）。

### 4.6 静态复核高德字段

`_legacy` 里没有 apk 了，但可以从设备重新拉：
```powershell
adb shell "pm path com.autonavi.minimap"
adb shell "su -c 'cp <base.apk> /data/local/tmp/amap.apk'"
adb pull /data/local/tmp/amap.apk
```
然后用 jadx 或 `downstream-docs/metro/_scratch/amap_scan.py` 复核类/字段是否仍在。

---

## 5. 设备回来后第一件要做的事（顺序不能乱）

```powershell
# 1) 装包（普通 adb install 会被 HyperOS 拦）
adb push 'D:\hyperisland\build\app\outputs\apk\releaseFast\app-releaseFast.apk' /data/local/tmp/hi.apk
adb shell "su -c 'pm install -r -g /data/local/tmp/hi.apk'"

# 2) 在 LSPosed 里停用旧的 com.auto.superisland（两个模块同时 hook SystemUI 会互相顶掉）
#    并用 adb 确认作用域里勾了 com.autonavi.minimap / com.android.systemui / com.xiaomi.xmsf

# 3) 清日志 + 重启 SystemUI
adb shell "logcat -c"; adb shell "su -c 'killall com.android.systemui'"
Start-Sleep -Seconds 12

# 4) 看 MetroBridge 有没有注册成功
adb shell "logcat -d | grep -E 'HyperIsland\[Metro\]'"

# 5) 合成数据自测（先验管线，不依赖高德）
adb shell "am broadcast -a io.github.hyperisland.action.METRO_SELF_TEST -p com.android.systemui"
adb shell "logcat -d | grep -E 'HyperIsland\[Metro\]|FocusPlugin' | tail -30"

# 6) 才去开高德地铁导航，看取数
adb shell "logcat -d | grep -E 'amap classes hit|snap secIdx|STATE line'"
```

**排查顺序**（失败时按这个走）：

1. `MetroBridge registered` 有没有 → 注册点对不对（`attachBaseContext`）
2. 自测广播有没有 `post ok=true` → 广播到达没、`pref_metro_island` 开没
3. 岛上有没有东西 → 上游 `IslandDispatcher` / 授权 / 模板问题（查 `FocusPlugin` 日志）
4. `amap classes hit=5/5` 有没有 → 高德类还在不在（版本漂移）
5. `STATE line=...` 有没有 → 取数成没成，看 `remain` 的来源是 `stationIndex` 还是 `suspect`

---

## 6. 必须守住的规矩

| 规矩 | 原因 |
|---|---|
| 只加新文件，改上游文件要登记到 `DOWNSTREAM.md §8` | 方便 `git merge upstream/main` |
| 不要在 `docs/` 下放我们的文档 | 那是 VitePress 源码目录，会被当页面构建 |
| 不要二次 hook 上游已 hook 的方法 | libxposed 二次 hook 是**覆盖**，会把上游功能顶掉 |
| 数字字段未知就 `null`，不要填 0 | 0 在岛上是「到站」语义，会造假到站 |
| 不要用 `Trip.station_left` 当剩余站数 | 那是车辆语义 |
| 不要在非 ASCII 路径构建 | AGP 直接拒绝 |
| 不要同时启用 `com.auto.superisland` | 与本模块冲突 |
| 改 `build.gradle.kts` 这类含中文的文件，用 `edit` 工具 | PowerShell `Get-Content -Raw` + `WriteAllText` 会把 UTF-8 写坏（已踩两次） |
