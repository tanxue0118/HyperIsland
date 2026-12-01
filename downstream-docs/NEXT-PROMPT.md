# 新对话可直接粘贴（提示词）

> 用途：交给下一个对话窗口。复制下面 `---` 之间的全部内容即可。

---

继续「超级岛 Pro」的地铁导航功能。工程已经迁到 **`D:\hyperisland`**（不再是 `D:\自动上岛`）。

**第一步先读这些文件**（按顺序，别跳）：
1. `D:\hyperisland\DOWNSTREAM.md` —— 仓库怎么用（远端、同步上游、构建、装机、改动登记）
2. `D:\hyperisland\downstream-docs\HANDOVER.md` —— 当前状态、已完成、未验证、下一步
3. `D:\hyperisland\downstream-docs\metro-port.md` —— 地铁移植方案与取数纪律
4. `D:\hyperisland\downstream-docs\metro\amap-callback-semantics.md` —— 高德取数语义（**最容易踩坑的一篇**）
5. `D:\hyperisland\downstream-docs\metro\fixes-0.7.0.md` —— 岛为什么以前上不去（真因是 XMS 授权）
6. `D:\hyperisland\downstream-docs\metro\island-injection-protocol.md` —— 岛协议细节（要动载荷时读）

**工程背景**：这是 MIT 上游 [1812z/HyperIsland](https://github.com/1812z/HyperIsland) 的下游 fork（`origin`=tanxue0118/HyperIsland，`upstream`=1812z/HyperIsland），分支 `metro` 干活、`main` 跟上游快进。地铁功能全部放在新增的 `android/app/src/main/kotlin/io/github/hyperisland/xposed/metro/` 里，**只加新文件、不改上游业务代码**（唯一例外是 `HyperIslandModule.kt` 的注册行，已登记 `DOWNSTREAM.md §8`）。

**已完成**：地铁骨架 5 个文件（`MetroContract` / `MetroState` / `MetroIslandMapper` / `MetroBridge` / `AmapMetroHook`），`.\gradlew.bat :app:assembleReleaseFast` 编译通过，已提交推送。架构是「高德进程只取数 → 私有广播 → SystemUI 侧复用上游 `IslandDispatcher` 渲染」。

**注意：设备还没连上**（小米15 掉线，现在插的是 Redmi `xaga`/SDK 31，装不上 minSdk 33 的包）。所以这一轮**先做不需要真机的事**，按价值排序：

1. **v2 载荷升级**（最值得先做）：现在走 `IslandRequest` 只有两个文字位；改成在 SystemUI 侧直接构造 `HyperIslandNotification`（`hyperisland_kit:0.4.5` 已在依赖里），用上大岛左右分区、小岛环形进度、岛内「结束行程」按钮。能力清单见 `downstream-docs/metro/hyperisland-integration.md` §2.1
2. **单元测试**：`MetroState` 是纯 Kotlin，可测文案/进度/签名/`MetroContract` 序列化往返，无设备也能跑
3. **百度侧 `BaiduMetroHook.kt`**：照 `AmapMetroHook` 的结构写，设备没装百度所以只求能编译
4. **地铁配置项**：按上游 `AGENTS.md` 的三处登记规则加 `pref_metro_*`（`FlutterPrefsRepository` / `ConfigSectionRegistry` / `ConfigManager`）。目前代码里是 `ConfigManager.getBoolean("pref_metro_island", true)` 默认开，接 UI 后建议改默认关
5. **地铁设置页** `compose/page/metro/`：复用上游 Miuix 组件

**设备一旦连上，第一件事按 `HANDOVER.md` §5 的顺序来**：装包 → 停用旧模块 `com.auto.superisland` → 重启 SystemUI → 看 `MetroBridge registered` → **先跑自测广播验管线**（`adb shell am broadcast -a io.github.hyperisland.action.METRO_SELF_TEST -p com.android.systemui`）→ 最后才开高德地铁导航验取数。不要一上来就测真实行程，那样失败了分不清是管线还是取数的问题。

**硬性约束**：
- 构建必须在纯 ASCII 路径（`D:\hyperisland`），到 `D:\hyperisland\android` 下跑 `.\gradlew.bat :app:assembleReleaseFast --no-daemon --console=plain`，`$env:JAVA_HOME='D:\jdk21'`
- 不要在 `docs/` 下放我们的文档（那是上游 VitePress 源码目录），自有文档放 `downstream-docs/`
- **不要二次 hook 上游已 hook 的方法**（libxposed 二次 hook 是覆盖，会顶掉上游功能）
- 数字字段未知就 `null`，不要填 0（0 在岛上是「到站」语义）
- **不要用 `Trip.station_left` 当剩余站数**（车辆语义）
- 改 `build.gradle.kts` 这类含中文的文件用 `edit` 工具，别用 PowerShell 读写（会把 UTF-8 写坏）
- 旧的 `com.auto.superisland` 模块已停止维护，源码归档在 `_legacy/app-superisland/`，只读参考，不要再去构建它

先给我一个这一轮的实现计划（改哪些文件、每个文件做什么、怎么验证），确认后再动手。

---
