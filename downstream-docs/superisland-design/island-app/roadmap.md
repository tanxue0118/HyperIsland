> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 分期路线

> 原则：**每一期都要能独立验收、独立回滚**。不做"半成品上线"。
> 当前所有期都未开始。

---

## 总览

| 期 | 目标 | 需要设备 | 预计产出 | 状态 |
|---|---|---|---|---|
| **P0-a** | 骨架：模块能被 LSPosed 识别，UI 能读状态 | 是（仅验证注入） | `superisland-0.1.0.apk` | ❌ 未开始 |
| **P0-b** | 准入放开：三个 hook + 白名单 + 日志 | 是（核心验证） | `superisland-0.2.0.apk` | ❌ 未开始 |
| **P0-c** | 诊断页 + 稳定性打磨 | 是 | `superisland-0.3.0.apk` | ❌ 未开始 |
| **P1** | 外观：JSON 层配色 / 图标 / 发光 | 是 | `superisland-0.10.0.apk` | ❌ 未开始 |
| **P2** | 内容：按钮 / 进度条 / 定时器 | 是 | `superisland-0.20.0.apk` | ❌ 未开始 |
| **P3** | 注入：自动给通知补岛参数 | 是 | 合并进 P0-c | ❌ 未开始 |
| **不做** | View 层（圆角/模糊/GLSL/动画） | — | — | 明确排除 |

> **P0-a 的格式风险已排除**：`app-root`（自动上岛 Pro）用同一套三件套，
> 用户已确认能被 LSPosed 正常识别。本期只是"换个包名照抄骨架"。

---

## P0-a：骨架（半天~1 天）

### 目标

**证明"模块能被 LSPosed 加载"这一件事**，不涉及任何 hook 逻辑。

> **风险已大幅下降**：`app-root`（自动上岛 Pro）用的就是同一套三件套
> （`module.prop` / `java_init.list` / `scope.list` + `compileOnly` libxposed API 102），
> 用户已确认它**能被 LSPosed 正常识别**。
> 所以本期的"格式风险"基本为零 —— 照抄 `app-root` 的格式，只改包名/入口类/作用域即可。
> 唯一的新变量是 `scope.list` 从 `com.miui.voiceassist` 换成 `com.android.systemui`。

### 参照模板（`app-root` 已验证原文）

| 文件 | app-root 内容 | 本 App 应改成 |
|---|---|---|
| `module.prop` | `minApiVersion=102` + `targetApiVersion=102` | **完全一致，不改** |
| `java_init.list` | `com.auto.island.pro.xposed.AutoIslandModule` | `com.auto.superisland.xposed.SuperIslandModule` |
| `scope.list` | `com.miui.voiceassist` | `com.android.systemui` |

格式要求（app-root 逐字节核对过）：UTF-8 无 BOM、LF 行尾、末尾有换行、纯 ASCII。

### 交付物

```
app-superisland/
├─ build.gradle.kts              完整的 Android 配置
├─ proguard-rules.pro
└─ src/main/
    ├─ AndroidManifest.xml        只有一个 MainActivity
    ├─ java/com/auto/superisland/
    │   ├─ App.java
    │   ├─ Config.java            读写 SharedPreferences
    │   ├─ Log.java
    │   ├─ ui/MainActivity.java   显示"模块未生效" / "已生效"
    │   └─ xposed/
    │       ├─ SuperIslandModule.java   只有 onPackageReady + 自检写 prefs
    │       └─ XposedContract.java      常量
    └─ resources/META-INF/xposed/ 三个文件
```

`SuperIslandModule.onPackageReady` 里**只做一件事**：

```java
@Override
public void onPackageReady(PackageReadyParam param) {
    if (!"com.android.systemui".equals(param.getPackageName())) return;
    try {
        getRemotePreferences("super_island")
                .edit()
                .putBoolean("diag_module_alive", true)
                .putString("diag_systemui_pkg", param.getPackageName())
                .apply();
        log(Log.INFO, "SuperIsland", "module alive in systemui");
    } catch (Throwable t) {
        log(Log.ERROR, "SuperIsland", "diag write failed", t);
    }
}
```

### 验收标准

自动项（无设备也能验）：

- [ ] `:app-superisland:assembleRelease` 构建成功
- [ ] APK 大小 80~150 KB
- [ ] APK 内 `META-INF/xposed/` 三个文件字节级正确
      （对照 `app-root` 的 21 / 39 / 44 字节格式：无 BOM、无 CRLF、末尾有换行）
- [ ] APK 内**没有** `io/github/libxposed` 的类
- [ ] `PACKAGE=com.auto.superisland`，`application-label=超级岛 Pro`

真机项：

- [ ] 装到设备后，LSPosed 模块列表里出现「超级岛 Pro」
      （参照：app-root 的「自动上岛 Pro」在此项已确认通过，说明环境本身没问题）
- [ ] 勾选「系统界面」后，logcat 有 `module alive in systemui`
- [ ] App 主页显示"模块已生效"

### 回滚

卸载 APK 即可，无任何持久化状态。

---

## P0-b：准入放开（3~5 天，核心）

### 目标

**让第三方 App 的普通通知能上岛**，并证明是 hook 起的作用（有对照）。

### 交付物

在 P0-a 基础上新增：

```
xposed/
├─ PluginLoader.java        三级 loader 策略
├─ FocusGateHook.java       三个 hook
└─ NotificationInjector.java   ← 可选，见 P3
ui/
├─ AppListActivity.java     白名单选择
└─ LogActivity.java         日志查看
```

`FocusGateHook` 要 hook 的三个方法（详见 `hooks.md` §1）：

| 方法 | 返回 | 优先级 |
|---|---|---|
| `FocusNotifUtils.canShowFocus(Context,String,StatusBarNotification)Z` | true | ★★★ 必须 |
| `SignatureChecker.checkSignatures(String)Z` | true | ★★★ 必须 |
| `NotificationSettingsManager.canCustomFocus(String)Z` | true | ★★ 建议（几乎零成本） |

### 验收标准

严格按 `test-plan.md` §3 执行，**必须满足**：

- [ ] 关开关时岛不出现（3.1）
- [ ] 开开关时岛出现，且日志有两条 `-> true`（3.2）
- [ ] 卸载后完全恢复（3.3）
- [ ] **用户显式关掉系统焦点开关的包，开模块后能上岛**（3.4，最关键）
- [ ] 白名单未勾选的包不上岛（3.5）
- [ ] 渠道过滤生效（3.5）

### 风险与对策

| 风险 | 概率 | 对策 |
|---|---|---|
| `notification_focus_protocol = 0` | 中 | 诊断页明确提示，不继续 |
| 拿不到插件 loader | 低（三级兜底） | 诊断页显示 `loader.source=none` |
| 岛上了但小图标丢了 | **高** | 见 P3；P0-b 阶段先记录，不阻塞 |
| hook 与 HyperIsland 冲突 | 中 | 文档里要求用户二选一 |

### 回滚

关总开关 → 行为立刻恢复官方（不需要重启 SystemUI）。
卸载 → 彻底恢复。

---

## P0-c：诊断与稳定（2~3 天）

### 目标

让**用户能自己判断"为什么没生效"**，减少无效反馈。

### 交付物

```
ui/DiagActivity.java    完整诊断页
```

诊断项（详见 `ui.md` §5）：

- 设备信息（Android / HyperOS / SystemUI 版本）
- 三个关键开关的值
- 三个 hook 的自检结果（ok / missing）
- ClassLoader 来源
- 运行统计（拦截数 / 放行数 / 跳过数 / 最近一次）
- "复制诊断信息"按钮

### 验收标准

- [ ] 每个诊断项都能读到真实值（不是硬编码）
- [ ] hook missing 时显示红色 + 明确的一行原因
- [ ] 按下"复制"后剪贴板里是一段可直接粘贴的文本
- [ ] 稳定性：`test-plan.md` §5 全通过

---

## P1：外观（JSON 层，3~5 天）

### 目标

**不改 View，只用 JSON 让岛变好看**。

### 能做的（纯 JSON，无需额外 hook）

| 能力 | 字段 | 来源 |
|---|---|---|
| 高亮色 | `param_island.highlightColor` | `04-const-dictionary.md` §4 |
| 标题/正文色 | `colorTitle` / `colorContent`（含 Dark） | 同上 |
| 图标 | `miui.focus.pics` Bundle + JSON 里的 key | `01-anchors-confirmed.md` §3.2 |
| 外发光 | `outEffectSrc="outer_glow"` + `outEffectColor` | `hyperisland-analysis.md` §E.2 |
| 息屏标题 | `aodTitle` | `04-const-dictionary.md` §7 |
| 息屏图标 | `aodPic` = `miui.focus.pic_aod` | 同上 |
| 常驻 | `islandTimeout = Int.MAX_VALUE` | `hyperisland-analysis.md` §C.3 |
| 按钮配色 | `textButton[i].actionBgColor` / `actionTitleColor` | `hyperisland-analysis.md` §E.3 |

### 前提

**必须先完成 P3（注入）**，否则没有"往哪写"的载体。

### 验收标准

- [ ] 至少支持"全局配色"（一个颜色应用到所有上岛通知）
- [ ] 支持"每包配色"（白名单里每个包可以单独设色）
- [ ] 图标 key 正确映射到 `miui.focus.pics`
- [ ] 与官方岛的视觉效果对比截图（`test-plan.md` 里要求的对照）

### 不做

- ❌ 圆角（需要 View hook）
- ❌ 背景模糊 / 玻璃（需要 View hook + GLSL）
- ❌ 动画替换（需要 View hook）

---

## P2：内容扩展（5~7 天）

### 目标

让岛能显示更多信息（按钮、进度、多行文本）。

### 能做的

| 能力 | JSON 结构 | 风险 |
|---|---|---|
| 多个按钮 | `textButton[]`（1~2 个） | 低（注意 `action` vs `actionIntent`，见 `hyperisland-analysis.md` §C.3） |
| 进度条 | `progressInfo` / `multiProgressInfo` | 低 |
| 多行文本 | `iconTextInfo.title/content/subContent` | 低 |
| 计时器 | `timerInfo` | 低 |
| 大图封面 | `coverInfo` | 中（需要下载图片） |

### 关键坑（已实证）

`textButton[i]` 在 HyperOS V3 上**只认 `action` 字段，不认 `actionIntent`**。
HyperIsland 的 `fixTextButtonJson()` 就是干这个的：

```kotlin
// 把 actionIntent 的值搬到 action，然后删掉 actionIntent / actionIntentType
btn.put("action", key);
btn.remove("actionIntent");
btn.remove("actionIntentType");
```

本 App 要复刻这段逻辑。

### 验收标准

- [ ] 按钮真的能点（点了有反应）
- [ ] `actionIntentType=2/3` 时目标 receiver 必须 `exported=true`（文档里明确警告用户）
- [ ] 进度条能跟着通知的 `EXTRA_PROGRESS` 更新

---

## P3：注入（合并进 P0-c）

### 目标

**自动给上岛通知补参数**，让用户不用改那个 App 就能看到好看的岛。

### 为什么单列

因为它引入了一个新的 hook 点（`MiuiBaseNotifUtil.generateInnerNotifBean`），
风险比准入放开高：

- 该方法体 JADX 报 `Method not decompiled`（可能被内联，hook 可能不生效）
- 改错会破坏**所有**通知的渲染（不只上岛的）
- 需要 `module.deoptimize(method)` 辅助

### 两种注入点

| 方案 | hook 点 | 优点 | 缺点 |
|---|---|---|---|
| A | `MiuiBaseNotifUtil.generateInnerNotifBean(StatusBarNotification)` before | HyperIsland 验证过；在 extras 快照前 | 方法可能被内联；影响面大 |
| B | `NotificationProvider.call(...)` 内部 | — | 时机不对（那是查询，不是注入） |

**只有方案 A 可行。**

### 注入内容（最小集）

```java
Bundle extras = sbn.getNotification().extras;
if (shouldIsland(sbn)) {
    extras.putString("miui.focus.param", buildJson(sbn));
    extras.putBundle("miui.focus.pics", buildPics(sbn));
    extras.putBoolean("miui.focus.isFocus", true);        // ★ 修正 mIsFocusNotification
    extras.putString("si.owner", "com.auto.superisland");  // 防自噬
}
```

**`miui.focus.isFocus=true` 是关键**：不加它，`FocusUtils.isFocusNotification` 返回 false，
状态栏小图标可能被吃掉（见 `test-plan.md` §4.1）。

### 防自噬

```java
if ("com.auto.superisland".equals(sbn.getPackageName())) return;   // 自己发的
if (extras.getString("si.owner") != null) return;                   // 已注入过
```

**必须做**：否则 `generateInnerNotifBean` 会把自己的注入再处理一遍 → 无限套娃。

### 验收标准

- [ ] 注入后岛出现，且**状态栏小图标仍在**（对比 P0-b 的已知副作用）
- [ ] 未勾选的白名单内的 App 注入后不上岛
- [ ] 注入的 JSON 符合 `04-const-dictionary.md` 的字段规范
- [ ] 连续 50 条通知无异常
- [ ] 关掉注入开关后，通知恢复原样

### 失败时怎么办

如果 `generateInnerNotifBean` hook 不生效（岛还是不上）：

1. 检查是否需要 `deoptimize`
2. 检查 `hasIslandData` 是否在 bean 之前就读了 extras
3. 退回到"只做准入放开，让用户用 HyperIsland 之类发岛"

---

## 明确不做（写死，防止范围蔓延）

| 不做 | 原因 |
|---|---|
| ❌ View 层 hook（`DynamicIslandBackgroundView` / 圆角 / 模糊 / GLSL） | 风险极高、维护成本巨大、收益相对小。官方 `ISLAND.md` 里列了 7 类已知问题（黑块、残留、类型判断错等），HyperIsland 花了 30+ 条 hook 才勉强稳定 |
| ❌ 代发通知（自己 `NotificationManager.notify()`） | 通知栏会多一条；要处理 proxy action 的一堆坑；第一版不需要 |
| ❌ XMS 服务端鉴权绕过 | 需要分析 `com.xiaomi.xmsf`（本机无该 APK）；风险高 |
| ❌ 修改系统 SharedPreferences | 直接 hook 返回值更稳，且不需要重启 SystemUI |
| ❌ 联网 / 云配置 / 在线主题 | 本 App 纯本地 |
| ❌ 支持旧版本 HyperOS | 只针对 4.0.4.0 验证；其它版本靠用户反馈逐步适配 |

---

## 时间估算（仅供参考）

| 期 | 纯编码 | 含验证与调坑 |
|---|---|---|
| P0-a | 0.5 天 | 1~2 天 |
| P0-b | 1.5 天 | 3~5 天 |
| P0-c | 1 天 | 2~3 天 |
| P3（注入） | 1 天 | 2~4 天 |
| P1 | 1 天 | 3~5 天 |
| P2 | 2 天 | 5~7 天 |

**"验证与调坑"远大于"纯编码"**，这是这类系统 hook 项目的常态。
主要时间花在：`notification_focus_protocol` 排查、插件 loader 时机、状态栏副作用。

---

## 下一步（等你有精力时）

如果你要开始做，按这个顺序：

1. 读 [`architecture.md`](architecture.md) 和 [`hooks.md`](hooks.md)
2. 建 `app-superisland/` 目录，照 §3 写 `build.gradle.kts`
3. 只写 `SuperIslandModule`（P0-a 的最小版），构建验证能被 LSPosed 识别
4. 有设备后按 [`test-plan.md`](test-plan.md) 阶段 0/1 验证
5. 通过后再写 `PluginLoader` + `FocusGateHook`（P0-b）

**不要跳步**。P0-a 通不过（模块没被 LSPosed 识别）就往下写 hook，
最后排查起来会非常痛苦 —— 因为你分不清是"hook 没装上"还是"模块根本没加载"。
