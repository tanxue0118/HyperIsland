# DOWNSTREAM.md —— 本仓库作为 HyperIsland 下游的说明

本仓库是 [1812z/HyperIsland](https://github.com/1812z/HyperIsland) 的**下游分支（downstream fork）**，
主人在其上开发「超级岛 Pro」的地铁导航等自有功能，并定期合并上游。

上游许可：**MIT License, Copyright (c) 2026 1812z**（见 `LICENSE`）。
本仓库的所有改动同样受 MIT 约束：保留原版权声明即可，无需开源衍生作品。

---

## 1. 远端与分支

```text
origin    https://github.com/tanxue0118/HyperIsland.git   ← 你的 fork（推送目标）
upstream  https://github.com/1812z/HyperIsland.git        ← 上游（只读拉取）
```

| 分支 | 用途 |
|---|---|
| `main` | 与上游保持一致的干净基线，**不放自己的改动** |
| `metro` | 本站的日常开发分支（地铁导航、自有功能） |

初始化命令（已执行过，记录备查）：

```powershell
git remote add origin https://github.com/tanxue0118/HyperIsland.git
git fetch origin
git branch --set-upstream-to=origin/main main
git push -u origin metro
```

## 2. 同步上游

```powershell
git fetch upstream
git checkout main
git merge --ff-only upstream/main      # main 永远快进，不留自己的提交
git push origin main

git checkout metro
git merge main                         # 把上游更新并进开发分支，解冲突
```

`metro` 上只放**独立目录/独立文件**的新功能（见 §5），尽量不改上游文件，
这样 `git merge main` 几乎不会冲突。

## 3. 本机构建（Windows）

**必须放在纯 ASCII 路径**：AGP 会拒绝含非 ASCII 字符的工程路径
（`Your project path contains non-ASCII characters`）。本仓库当前位于 `D:\hyperisland`。

首次准备：

```powershell
cd D:\hyperisland\android
# SDK 路径（该文件已被 android/.gitignore 忽略，不会进版本库）
"sdk.dir=C\:\\Users\\Tanxue0118\\AppData\\Local\\Android\\Sdk" | Set-Content local.properties -Encoding ascii
```

构建：

```powershell
$env:JAVA_HOME = 'D:\jdk21'
cd D:\hyperisland\android

# 快速包（不跑 R8 / 资源压缩，日常调试用，约 4~5 分钟首次）
.\gradlew.bat :app:assembleReleaseFast --no-daemon --console=plain

# 正式包（R8 + 资源压缩，仅 arm64）
.\gradlew.bat :app:assembleRelease --no-daemon --console=plain
```

产物：

```text
build/app/outputs/apk/releaseFast/app-releaseFast.apk     ← 快速包（本地已验证 16.0 MB）
build/app/outputs/apk/release/app-release.apk             ← 正式包
```

本机环境（已实测可用）：

| 项 | 值 |
|---|---|
| Gradle | 9.9.0（wrapper 自动下载，缓存于 `~/.gradle/wrapper/dists`） |
| JDK | `D:\jdk21`（Temurin 21） |
| AGP / Kotlin | 9.5.1 / 2.4.21 |
| NDK | 28.2.13676358（已装） |
| SDK Platform | android-37 / android-37.0（已装；工程声明 `compileSdk release(37){minorApiLevel=2}`，实测可编译） |

## 4. 装机（小米 HyperOS，普通 `adb install` 会被拦）

```powershell
adb push 'D:\hyperisland\build\app\outputs\apk\releaseFast\app-releaseFast.apk' /data/local/tmp/hi.apk
adb shell "su -c 'pm install -r -g /data/local/tmp/hi.apk'"
# 改完模块必须重启 SystemUI 才会重新注入
adb shell "su -c 'killall com.android.systemui'"
adb shell "logcat -d | grep -i hyperisland | tail -30"
```

包名：`io.github.hyperisland`

---

## 5. 自有功能放哪（避免与上游冲突）

**原则：只加新文件、新目录，不改上游文件。** 必须改上游文件时，
在 §7 的「本地改动登记」里记一笔，方便合并时重点看。

| 功能 | 建议路径 | 说明 |
|---|---|---|
| 地铁导航 hook | `android/app/src/main/kotlin/io/github/hyperisland/xposed/metro/` | 整包新增。含高德/百度取数、状态归一化、发布调度 |
| 地铁岛模板 | `.../xposed/template/` 下新增 `MetroNaviIslandNotification.kt` | 走上游已有的 `TemplateRegistry` / `IslandRenderer` 体系，**不改**现有模板 |
| 地铁配置项 | 新增 `pref_metro_*` 键 | 必须走上游 `ConfigManager` + `FlutterPrefsRepository` + `ConfigSectionRegistry` 三处登记（见 `AGENTS.md`） |
| 上游 Hook 注册 | `HyperIslandModule.kt` 里加一行 | **这属于改上游文件**，登记到 §7 |
| 地铁 UI 页面 | `compose/page/metro/` | 复用上游 `component/` 下的 Miuix 组件 |

## 6. 文档放哪

| 位置 | 内容 |
|---|---|
| `downstream-docs/` | **本站自有文档**（地铁方案、取数语义、岛协议、上游整合分析、旧模块设计归档）。索引见 [downstream-docs/README.md](downstream-docs/README.md) |
| `docs/` | **上游的 VitePress 文档站**，不要往里放我们的文件（会被当成页面参与构建） |
| `ISLAND.md` / `AGENTS.md` | 上游权威参考（改视觉类 Hook 前必读 `ISLAND.md`） |

## 7. 与旧工程 `com.auto.superisland` 的关系

旧工程（`D:\自动上岛\app-superisland`）是本仓库出现之前独立开发的版本，已完成：

- 高德/百度取数骨架（`Amprobe` / `BaiduProbe`，含 `Trip.station_left` 语义定论）
- 岛协议 protocol 1/3 双骨架手写实现（`IslandPayload`）
- 待机发布器（`LiveIslandPublisher`，2s 心跳 + 9s 重发）
- **XMS 授权旁路两段**：插件侧 `AuthManager#auth`（白名单）+ XMSF 侧 `AuthSession#b`（全局）
- 合成载荷自测入口（`SelfTestReceiver`）

其中「XMSF 侧全局解锁」这一条，思路来自上游的 `hook/XMSF/UnlockFocusAuthHook.kt`。
上游自带 `hook/XMSF/UnlockFocusAuthHook.kt`，**本仓库直接用它即可，无需再移植**。

⚠ **不要同时启用两个模块**：`io.github.hyperisland` 与本仓库会同时 hook SystemUI 的同一批方法，
libxposed 对同一 `Executable` 的二次 hook 是**覆盖**而非叠加，会出现互相顶掉、行为不可预期。
用本仓库后，应停用 `com.auto.superisland`。

## 8. 本地改动登记（改到上游文件时在此记录）

| 日期 | 文件 | 改动 | 冲突风险 |
|---|---|---|---|
| 2026-11-30 | `android/local.properties` | 新建（已被 gitignore，不入库） | 无 |
| — | `HyperIslandModule.kt` | 待加：注册地铁 hook | 中（上游常改此文件，改动尽量压在末尾一行） |

---

## 9. 上游合并时的注意事项

1. `HyperIslandModule.kt`、`ConfigManager.kt`、`ConfigSectionRegistry.kt` 是上游高频改动文件，冲突优先看这三个。
2. 上游改了 `islanddispatch` 的 `IslandRequest` 字段，我们的调用点要跟着改（编译器会直接报错，不会静默出错）。
3. 上游可能重命名混淆类短名（如 `AuthSession#b`）；这类 hook 上游自己也一直在修，合并后需真机验证。
4. 每次合并后至少跑一次 `:app:assembleReleaseFast` + 装机 + 冒烟（地铁自测通知能上岛）。
