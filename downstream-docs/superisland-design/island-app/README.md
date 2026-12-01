> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。本文档集在编码前写定，用于约束后续实现。

# 超级岛 Pro · 文档总览

> 本文是**规划文档**，不是已完成的功能说明。
> 截至 2026-11-28，本 App **一行代码都还没写**；所有"将要做"的内容都标了状态。

---

## 0. 这个 App 是什么

**名字：超级岛 Pro**（桌面显示名）
**包名：`com.auto.superisland`**

一个独立的新 App，与仓库里已有的三个 App 完全无关：

| App | 桌面名 | 包名 | 关系 |
|---|---|---|---|
| 免 root 版 | 自动上岛 | `com.auto.island` | 无关 |
| root 版 | 自动上岛 Pro | `com.auto.island.pro` | **无关**，它的取餐码主链路一个字都不用改 |
| 自动记账 | 自动记账 | `com.auto.ledger` | 无关 |
| **本 App** | **超级岛 Pro** | **`com.auto.superisland`** | 只做"让更多应用的通知上岛 + 岛外观" |

> ⚠ **命名注意**：两个带「Pro」的 App 容易混，但它们是不同 App：
>
> | | 自动上岛 Pro | 超级岛 Pro |
> |---|---|---|
> | 包名 | `com.auto.island.pro` | `com.auto.superisland` |
> | 目录 | `app-root/` | `app-superisland/` |
> | 做什么 | 取餐码自动上岛 | 让别的 App 的通知上岛 |
> | 注入进程 | `com.miui.voiceassist` | `com.android.systemui` |
> | 权限 | 无障碍 + 通知监听 + 短信 | 几乎无 |
>
> 在 LSPosed 模块列表里会同时看到两个，按**包名**区分，不要按名字。

**一句话**：app-root 解决"取餐码自动上岛"，超级岛 Pro 解决"别的 App 的普通通知也能上岛"。
两件事技术层不同、进程不同、失败域不同，所以拆成两个 App。

---

## 1. 为什么必须独立成 App（不是塞进 app-root）

| 理由 | 说明 |
|---|---|
| **职责隔离** | 本 App 只碰 SystemUI 进程。不装无障碍、不监听支付、不读短信、不注入 voiceassist。app-root 那套取餐码逻辑完全不受影响，也不会因为本 App 出问题而退化 |
| **失败域隔离** | 本 App 的核心是"放开 SystemUI 白名单判定"，属于改变系统行为。万一 hook 出问题导致 SystemUI 异常，不会连累取餐码功能 |
| **包名清晰** | `com.auto.superisland` 在 LSPosed 作用域页里一眼能认出是哪个，不会和免 root 版 / root 版看混 |
| **版本独立** | 从 `versionCode = 1` 起，可以单独迭代、单独卸载回滚，不占用 app-root 的 1000+ 号段 |
| **可以不做 UI 之外的权限** | app-root 需要 `RECEIVE_SMS` / `READ_SMS` / 无障碍，本 App 一个都不需要，安装时更干净 |

**代价**：两个 App 都装时，用户在 LSPosed 里要勾两个模块。且"准入放开"是全局行为，**建议只启用本 App 的开关**，避免两套 hook 同时改同一批方法。

---

## 2. 文档索引

| 文件 | 内容 | 状态 |
|---|---|---|
| [`NEXT-PROMPT.md`](NEXT-PROMPT.md) | ★ **新开对话时直接复制这里的提示词** | 已定稿 |
| [`spec.md`](spec.md) | 需求边界：做什么 / 明确不做什么 / 与 app-root 的分工 | 已定稿 |
| [`architecture.md`](architecture.md) | 模块结构、包名、Gradle 接入、Manifest、权限、ProGuard | 已定稿（待编码） |
| [`hooks.md`](hooks.md) | 实际要 hook 的锚点、ClassLoader 策略、返回值、降级 | 已定稿（证据来自实证） |
| [`ui.md`](ui.md) | 界面设计：只有一页开关 + 一个诊断页 | 已定稿（待编码） |
| [`build.md`](build.md) | 构建脚本接入步骤、产物体积预估、验证命令 | 已定稿（待编码） |
| [`test-plan.md`](test-plan.md) | 真机验证计划：分阶段、单变量、判定标准 | 已定稿（待执行） |
| [`roadmap.md`](roadmap.md) | 分期计划：P0 准入 → P1 外观 → P2 内容扩展 | 已定稿 |

**上游证据文档**（本 App 所有 hook 决策的依据，必读）：

- [`../shared/superisland/07-callchain-evidence.md`](../shared/superisland/07-callchain-evidence.md) —— 完整调用链实证
- [`../shared/superisland/03-hook-anchors-table.md`](../shared/superisland/03-hook-anchors-table.md) —— 锚点总表（含"哪些无效"）
- [`../shared/superisland/06-services-focus-whitelist.md`](../shared/superisland/06-services-focus-whitelist.md) —— `focus_notifs` 方向已查明
- [`../shared/superisland/01-anchors-confirmed.md`](../shared/superisland/01-anchors-confirmed.md) —— 协议键 / MemoryBrand 配色
- [`../shared/superisland/04-const-dictionary.md`](../shared/superisland/04-const-dictionary.md) —— 参数字典
- [`../shared/superisland/05-official-protocol.md`](../shared/superisland/05-official-protocol.md) —— 官方模板库 / View 图层
- [`../shared/superisland/HANDOVER.md`](../shared/superisland/HANDOVER.md) —— 上一轮交接（含全部未验证项）

---

## 3. 技术结论速查（一句话版）

影响本 App 设计的硬结论，全部来自本机 APK 静态反编译实证：

1. **准入不是"某个数变成 1"**。真实链路 5 层，其中插件侧 `FocusNotifUtils.canShowFocus` 走
   Provider 读 `<pkg>_focus`，**未设置时 `-1 != 0` → 默认放行**。所以"让更多应用上岛"的
   瓶颈往往不是白名单，而是**通知本身没带岛参数**。
2. **`SignatureChecker` 只在"无 `miui.focus.rv`"分支生效**；带 `rv` 走 `canCustomFocus`。
3. **主 APK 的 `canShowFocusState*` 不是闸门**（只有统计模块调用），hook 它没用。
4. **插件不是独立进程**，是 SystemUI 内的独立 ClassLoader。scope 只需 `com.android.systemui`。
5. **`Settings.Secure.focus_notifs` 是 SystemUI 写出去的**，手工写它不影响上岛。
6. **`notification_focus_protocol` 才是插件侧总开关**，为 0 时整条链路第一行就 return。

---

## 4. 当前状态

| 项 | 状态 |
|---|---|
| 需求边界 | ✅ 定稿（[spec.md](spec.md)） |
| 架构设计 | ✅ 定稿（[architecture.md](architecture.md)） |
| Hook 锚点 | ✅ 定稿，证据充分（[hooks.md](hooks.md)） |
| UI 设计 | ✅ 定稿（[ui.md](ui.md)） |
| 构建接入 | ✅ 步骤写定，**未执行**（[build.md](build.md)） |
| 代码 | ❌ **未开始** |
| 真机验证 | ❌ **未开始**（`adb devices -l` 为空） |
| 文档 | ✅ 本目录 7 篇 |

> 上一轮（2026-11-28）曾在 `app-root` 里临时实现过一版 hook 并构建通过，
> 但那是错误方向（用户要的是独立 App），已全部回滚：`app-root` 的
> `AutoIslandModule.java` 与 `scope.list` 已恢复原状，`xposed/superisland/` 包已删除。
> 相关经验保留在 [`hooks.md`](hooks.md) 的"实现注意"一节。
