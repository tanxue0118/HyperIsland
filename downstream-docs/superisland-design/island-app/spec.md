> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 需求边界：做什么 / 不做什么

> 本文是**唯一的需求口径**。后续实现若有歧义，以本文为准。

---

## 1. 三句话定位

1. **做**：让**别的 App 的普通通知**也能变成超级岛（不需要那个 App 接小米 SDK）。
2. **做**：让岛**更好看**（配色、图标、可选的自绘布局）。
3. **不做**：不碰取餐码识别、不碰 voiceassist、不装无障碍、不读短信、不监听支付。

---

## 2. 做什么（范围内）

### P0 · 准入放开（核心，第一版只做这个）

| 能力 | 说明 | 依赖 |
|---|---|---|
| 第三方通知转岛 | 任意 App 发通知 → 注入岛参数 → 上岛 | 需要 hook 插件侧 `canShowFocus` + `SignatureChecker` |
| 白名单放开 | 用户在系统设置里显式关掉的包，也能强制放行 | 同上（`canShowFocus` 返回 true 即覆盖用户设置） |
| 每包开关 | 本 App 内维护"哪些包允许转岛"，默认全关，用户逐个开 | 本 App 自己的 SharedPreferences |
| 渠道过滤 | 只转指定 channel 的通知（避免营销推送也上岛） | 同上 |
| 防自噬 | 本 App 自己发的诊断通知不转岛 | extras 标记 |
| 详细日志 | 每次 hook 命中记录包名 / 渠道 / 结果，可导出 | 本 App 日志文件 |

### P1 · 外观（第二版）

| 能力 | 说明 | 依赖 |
|---|---|---|
| 高亮色 | 写 `param_island.highlightColor` | 纯 JSON，不需要 hook |
| 小图标 / 大图标 | 写 `miui.focus.pics` Bundle + JSON 里的 key | 纯 JSON |
| 外发光 | `outEffectSrc=outer_glow` + `outEffectColor` | 纯 JSON |
| 息屏标题/图标 | `aodTitle` / `aodPic` | 纯 JSON |
| 字号 / 圆角 / 背景 | 需要 hook View 层（`DynamicIslandBackgroundView` 等） | **高风险，P1 后期或 P2** |

### P2 · 内容扩展（远期）

| 能力 | 说明 | 风险 |
|---|---|---|
| 多按钮 | `textButton` 数组（1~2 个） | 低 |
| 进度条 | `progressInfo` / `multiProgressInfo` | 低 |
| 完全自绘 | `miui.focus.rv` RemoteViews + `miui.focus.param.custom` | 中（要过 `canCustomFocus` 静态白名单） |
| 岛内动画 | Lottie / 自定义 shader | **高，不建议做** |

---

## 3. 明确不做什么（范围外，写死）

| 不做 | 原因 |
|---|---|
| ❌ 取餐码 / 取件码识别 | 那是 `app-root` 的职责，本 App 不装无障碍、不读屏幕 |
| ❌ 注入 `com.miui.voiceassist` | 理由同上；scope 里不含它 |
| ❌ 监听支付通知 / 读短信 | 本 App 不需要任何"触发源"，它是被动改写别人的通知 |
| ❌ 写 `Settings.Secure.focus_notifs` | 已实证那是 SystemUI 写出去的分组状态，写它不影响上岛，反而干扰系统分组 |
| ❌ 改系统 SharedPreferences（`app_notification.xml`） | 同理，直接 hook 返回值更稳，且不需要重启 SystemUI |
| ❌ Hook XMS 鉴权（`com.xiaomi.xmsf`） | 第一版不碰。它是服务端判定，风险与复杂度都高；等 P0 验证通过后单独评估 |
| ❌ 自建通知代发 | 第一版只做"就地改造源通知"。代发会让通知栏多一条，且要处理 proxy action 的一堆坑 |
| ❌ 修改 `app-root` 任何文件 | 两个 App 彻底解耦 |

---

## 4. 与 app-root 的边界（最容易搞混的地方）

| 维度 | app-root（自动上岛 Pro） | 本 App（超级岛 Pro） |
|---|---|---|
| 包名 | `com.auto.island.pro` | `com.auto.superisland` |
| versionCode | 1000+ | 1 起 |
| LSPosed scope | `com.miui.voiceassist`（+ 可选 systemui/aod） | `com.android.systemui`（+ 可选 `com.miui.aod`） |
| 注入进程 | voiceassist 为主 | SystemUI 为主 |
| 上岛方式 | 在 voiceassist 进程内调 `memory.island.d.notify(...)` | 改写其它 App 通知的 extras，让系统自己渲染 |
| 触发源 | 无障碍识屏 + 支付武装 + 短信 | 无触发源（被动拦截通知） |
| 需要的权限 | 无障碍、通知监听、短信、前台服务 | **只需要 LSPosed 模块作用域**，App 本身几乎无权限 |
| 出问题时的表现 | 取餐码不自动上岛，退化成免 root 版 | 第三方通知不上岛，系统行为回到官方 |
| 能否共存 | 能 | 能，但建议只启用本 App 的准入开关 |

**关键**：两者的 hook 目标**不重叠**。app-root 只 hook voiceassist 进程的方法，
本 App 只 hook SystemUI 进程的方法。同时安装不会互相干扰。

---

## 5. 用户可见行为

### 5.1 首次安装

1. 装 APK → 打开 → 看到一页开关，**全部默认关**。
2. 提示"需要在 LSPosed 里勾选本模块并作用到「系统界面」"。
3. 用户去 LSPosed 勾选 → 重启 SystemUI（或重启手机）。
4. 回到 App，主页显示"模块已生效"（通过 hook 自检）。

### 5.2 日常使用

1. 用户在"应用列表"里勾选想上岛的 App（默认一个都没勾）。
2. 该 App 发通知 → 本 App 的 hook 命中 → 注入岛参数 → 岛上出现。
3. 日志页能看到每次拦截的记录（时间 / 包名 / 渠道 / 是否成功）。

### 5.3 关闭

- 关总开关 → hook 立刻停止注入（不需要重启 SystemUI，因为判断在 hook 内部）。
- 关单个 App → 该 App 的通知恢复正常（不上岛）。

### 5.4 卸载 / 失效

- 卸载本 App → LSPosed 模块消失 → 系统完全回到官方行为。
- LSPosed 关闭本模块 → 同上。

---

## 6. 验收标准（怎么算做完）

### P0 完成判据（全部满足才算）

1. ✅ 装本 App + LSPosed 勾选后，**第三方 App（如微信）的普通通知能在岛上出现**。
2. ✅ 关掉本 App 总开关后，同一条通知**不再上岛**（可复现的对照）。
3. ✅ 只勾选了的 App 才上岛，未勾选的 App 行为不变。
4. ✅ 本 App 自己发的诊断通知**不会**上岛（防自噬有效）。
5. ✅ 日志页能正确显示每次拦截的包名与结果。
6. ✅ 连续发 50 条通知不崩、不泄漏（内存稳定）。
7. ✅ 卸载本 App 后，系统行为完全恢复官方（无需清数据）。

### 不算完成的

- ❌ "岛上出现了但状态栏小图标被吃掉" —— 这是已知的 `mIsFocusNotification` 副作用，必须一并处理或在文档里明确告知用户。
- ❌ "只有某个特定 App 能上岛" —— 那说明 hook 没真正放开。
- ❌ "要重启 SystemUI 才生效" —— 说明 hook 装错了位置。

---

## 7. 已知风险与限制

| 风险 | 影响 | 缓解 |
|---|---|---|
| `notification_focus_protocol` 为 0 | 整条插件链路不执行，hook 再多也没用 | 启动时自检并明确提示用户 |
| 插件加载时机早于 hook | `createPluginContext` 不触发，拿不到 loader | 多重兜底（详见 `hooks.md`） |
| 放开后状态栏小图标消失 | 用户会觉得"通知没了" | P0 就要处理（`miui.focus.isFocus` 或 `FocusUtils` 侧调整） |
| 系统 OTA 升级改方法名 | hook 全部失效 | 全部按"名字 + 返回类型"筛选 + 失败降级 + 自检页提示 |
| 与 HyperIsland 等模块冲突 | 两层 hook 叠加，行为不可预期 | 文档里明确"不要同时启用两个准入放开模块" |
| 用户开了太多 App | 岛上频繁被抢占 | 渠道过滤 + 优先级配置 |
