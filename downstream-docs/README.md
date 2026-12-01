# 下游文档索引

这里是**本站自有功能**的文档，与上游 `docs/`（VitePress 文档站）完全隔离，
互不影响构建。

> 仓库本身怎么用（远端、同步上游、构建、装机、改动登记）见根目录 [DOWNSTREAM.md](../DOWNSTREAM.md)。

---

## 1. 地铁导航（当前主线）

| 文档 | 内容 |
|---|---|
| [HANDOVER.md](HANDOVER.md) | **交接：当前状态**。已完成 / 未验证 / 没设备时能做什么 / 设备回来后第一件事 |
| [NEXT-PROMPT.md](NEXT-PROMPT.md) | **新对话可直接粘贴的提示词** |
| [metro-port.md](metro-port.md) | **移植方案**：为什么不能照搬旧工程、三条路对比、文件布局、数据流、能力对照、实施顺序 |
| [metro/fixes-0.7.0.md](metro/fixes-0.7.0.md) | 旧工程的 0.7.0 修复记录：**岛被撤的真因是小米 XMS 授权**（不是准入、不是载荷），含完整真机日志证据 |
| [metro/amap-callback-semantics.md](metro/amap-callback-semantics.md) | **高德取数语义定论**：`Trip.station_left` 是车辆语义、哪些是死字段、当前段怎么判定、剩余站数算法 |
| [metro/island-injection-protocol.md](metro/island-injection-protocol.md) | SystemUI 侧解析链：v1/v3 分流、15 条 scene→模板映射、`param_island` 真实结构、`miui.focus.*` 全键清单、真实 JSON 样本 |
| [metro/ref-subwayisland-0.10.1.md](metro/ref-subwayisland-0.10.1.md) | 参考包「地铁岛」全量逆向：它 hook 了谁、怎么取数、怎么自建通知、协议原文 |
| [metro/hyperisland-integration.md](metro/hyperisland-integration.md) | 上游 HyperIsland 的能力清单与移植优先级（152 个 Xposed 文件的用途分类） |

### 历史调查（含未验证推断，仅供追溯）

| 文档 | 说明 |
|---|---|
| [metro/amap.md](metro/amap.md) | 高德初步调查（92KB）。**结论已被 `amap-callback-semantics.md` 覆盖** |
| [metro/baidu.md](metro/baidu.md) | 百度地图调查。设备未装百度，未验证 |
| [metro/scene.md](metro/scene.md) | 岛 scene 与模板调查。**v1/v3 分流结论已被 `island-injection-protocol.md` 修正** |
| [metro/impl.md](metro/impl.md) | 旧模块实现说明 |
| [metro/known-issues.md](metro/known-issues.md) | 旧模块已知问题 |
| [metro/SUMMARY.md](metro/SUMMARY.md) | 旧模块阶段总结 |
| [metro/fixes-0.2.1.md](metro/fixes-0.2.1.md) · [0.2.3](metro/fixes-0.2.3.md) · [0.5.0](metro/fixes-0.5.0.md) | 旧模块历次修复。**其中「已修复/最终根因」的说法均未成立**，真因见 fixes-0.7.0 |
| [metro/landscape.md](metro/landscape.md) | 横屏/视频导致岛消失的调查（79KB）。相关代码已删除，仅存档 |
| [metro/miuix.md](metro/miuix.md) | miuix 组件调查（旧模块 UI 用） |
| [metro/NEXT-PROMPT.md](metro/NEXT-PROMPT.md) | 旧工程交接文档。顶部有 0.7.0 覆盖声明 |

## 2. 旧模块（`com.auto.superisland`）设计资料

已归档，供移植时查证用。旧模块本身**已停止维护**，功能并入本仓库。

| 文档 | 内容 |
|---|---|
| [superisland-design/island-app/README.md](superisland-design/island-app/README.md) | 设计约束总览 |
| [.../hooks.md](superisland-design/island-app/hooks.md) | 插件 ClassLoader 与 hook 基础 |
| [.../architecture.md](superisland-design/island-app/architecture.md) | 架构 |
| [.../build.md](superisland-design/island-app/build.md) | 构建 |
| [.../spec.md](superisland-design/island-app/spec.md) | 规格 |
| [.../test-plan.md](superisland-design/island-app/test-plan.md) | 测试计划 |
| [.../ui.md](superisland-design/island-app/ui.md) | UI 设计（miuix 与 HyperCeiler 视觉要求） |
| [.../roadmap.md](superisland-design/island-app/roadmap.md) | 路线图 |
| [superisland-design/superisland/00-README-方案总览.md](superisland-design/superisland/00-README-方案总览.md) | 方案总览 |
| [.../02-systemui-plugin-pipeline.md](superisland-design/superisland/02-systemui-plugin-pipeline.md) | SystemUI 插件管线 |
| [.../03-hook-anchors-table.md](superisland-design/superisland/03-hook-anchors-table.md) | Hook 锚点表 |
| [.../04-const-dictionary.md](superisland-design/superisland/04-const-dictionary.md) | 常量字典 |
| [.../05-official-protocol.md](superisland-design/superisland/05-official-protocol.md) | 官方协议 |
| [.../07-callchain-evidence.md](superisland-design/superisland/07-callchain-evidence.md) | 调用链证据 |

---

## 3. 阅读顺序（新人/新对话）

1. 根目录 [DOWNSTREAM.md](../DOWNSTREAM.md) —— 仓库怎么用
2. [HANDOVER.md](HANDOVER.md) —— 现在做到哪了、下一步做什么
3. [metro-port.md](metro-port.md) —— 地铁怎么搬
4. [metro/amap-callback-semantics.md](metro/amap-callback-semantics.md) —— 取数规则（**最容易踩坑的一篇**）
5. [metro/fixes-0.7.0.md](metro/fixes-0.7.0.md) —— 岛为什么以前上不去
6. [metro/island-injection-protocol.md](metro/island-injection-protocol.md) —— 岛协议细节（需要动载荷时读）

开新对话时直接粘贴 [NEXT-PROMPT.md](NEXT-PROMPT.md) 里的提示词。

> 所有历史文档里的「最终根因 / 已修复」字样都要先质疑，
> 以 `fixes-0.7.0.md` 和 `amap-callback-semantics.md` 为准。
