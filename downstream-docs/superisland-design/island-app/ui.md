> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 界面设计

> 原则：**界面越少越好**。本 App 的所有实际逻辑都跑在 SystemUI 进程里，
> App 本体只是个"配置 + 状态显示"的壳。四个页面，全部纯 Java + AppCompat。

---

## 1. 页面总览

```
MainActivity（主页）
├─ 状态卡片       模块是否生效 / LSPosed 是否勾选 / hook 是否装上
├─ 总开关         准入放开（默认关）
├─ 注入开关       岛参数注入（默认关，P0 后期才接）
├─ 快速入口 →     AppListActivity / LogActivity / DiagActivity
└─ 提示文案       说明这个 App 到底做什么、不做什么

AppListActivity（应用列表）
├─ 搜索框
├─ 全部应用列表（每项一个开关）
└─ 已选计数

LogActivity（日志）
├─ 实时日志（最近 500 行）
├─ 清空
└─ 导出到文件

DiagActivity（诊断）
├─ 设备信息（OS 版本、SystemUI 版本）
├─ 关键设置值（notification_focus_protocol 等）
├─ hook 自检结果（每个锚点 ok/missing）
└─ ClassLoader 来源（factory / dynloader / lazy / none）
```

---

## 2. MainActivity

### 2.1 布局

```
┌──────────────────────────────────────┐
│  超级岛 Pro                           │
├──────────────────────────────────────┤
│                                      │
│  ┌────────────────────────────────┐  │
│  │ ⚠ 模块未生效                    │  │
│  │ 请在 LSPosed 中启用本模块，      │  │
│  │ 并勾选「系统界面」作用域。        │  │
│  │                    [去查看诊断]  │  │
│  └────────────────────────────────┘  │
│                                      │
│  ┌────────────────────────────────┐  │
│  │ 准入放开                [ ○ ]  │  │
│  │ 让别的应用的通知也能上岛         │  │
│  └────────────────────────────────┘  │
│                                      │
│  ┌────────────────────────────────┐  │
│  │ 岛参数注入              [ ○ ]  │  │
│  │ 自动给通知补上岛样式参数         │  │
│  │ （实验功能，可能影响通知外观）    │  │
│  └────────────────────────────────┘  │
│                                      │
│  ┌────────────────────────────────┐  │
│  │ 选择应用                    >   │  │
│  │ 已选 12 个                       │  │
│  └────────────────────────────────┘  │
│                                      │
│  ┌────────────────────────────────┐  │
│  │ 运行日志                    >   │  │
│  └────────────────────────────────┘  │
│                                      │
│  ┌────────────────────────────────┐  │
│  │ 诊断                        >   │  │
│  └────────────────────────────────┘  │
│                                      │
│  ─────────────────────────────────   │
│  本 App 只改「通知能不能上岛」，       │
│  不改取餐码识别。取餐码请用「自动上岛   │
│  Pro」。                              │
│                                      │
└──────────────────────────────────────┘
```

### 2.2 状态卡片的四种状态

| 状态 | 判定条件 | 显示 | 颜色 |
|---|---|---|---|
| 未装 | remote prefs 读不到 `diag_module_alive` | "模块未生效" + 安装/启用指引 | 橙 |
| 已装未生效 | `diag_module_alive=true` 但 `diag_gate_canShowFocus != "ok"` | "hook 未装上，可能系统版本变了" + 查看诊断 | 红 |
| 已生效但关闭 | hook 都 ok，但 `gate_enabled=false` | "已就绪，开关未打开" | 蓝 |
| 正常 | hook ok + `gate_enabled=true` | "运行中，已选 12 个应用" | 绿 |

**状态是怎么来的**：模块侧在 `onPackageReady` 完成后把自检结果写进 remote prefs，
App 侧 `onResume` 时读一次。没有设备时这个卡片永远显示"模块未生效"——这是正确的，
因为它本来就需要 LSPosed。

### 2.3 关键文案（必须写清楚，否则用户会误解）

**总开关下方**：

> 打开后，你勾选的应用的普通通知也会变成超级岛。
> 注意：如果你在系统设置里手动关掉过某个应用的「焦点通知」，
> 这个开关会把它重新打开。

**注入开关下方**：

> 实验功能：自动给通知补上岛的颜色、图标、布局参数。
> 如果打开后发现通知外观异常（比如标题丢了、图标变空白），请关掉它。

**页面底部**：

> 本 App 只负责「让更多通知能上岛」。
> 取餐码自动上岛是另一个 App（自动上岛 Pro）的功能，两者可以同时安装。

---

## 3. AppListActivity

### 3.1 布局

```
┌──────────────────────────────────────┐
│  ← 选择应用            [全不选]      │
├──────────────────────────────────────┤
│  🔍 搜索应用                          │
├──────────────────────────────────────┤
│  ☑ 微信                              │
│  ☑ QQ                                │
│  ☐ 支付宝                            │
│  ☐ 哔哩哔哩                          │
│  ☑ 网易云音乐                        │
│  ...                                 │
├──────────────────────────────────────┤
│  已选 3 个              [保存]       │
└──────────────────────────────────────┘
```

### 3.2 数据来源

```java
PackageManager pm = getPackageManager();
Intent launcher = new Intent(Intent.ACTION_MAIN)
        .addCategory(Intent.CATEGORY_LAUNCHER);
List<ResolveInfo> apps = pm.queryIntentActivities(launcher, 0);
```

**只列有桌面图标的应用** —— 这样不需要 `QUERY_ALL_PACKAGES` 权限（见 `architecture.md` §5.1）。

### 3.3 排除清单（不显示、也不允许勾选）

| 包名 | 原因 |
|---|---|
| `com.auto.superisland` | 自己（防自噬） |
| `com.android.systemui` | hook 宿主，转了会死循环 |
| `com.miui.voiceassist` | 它自己有完整的岛链路，转了会双岛 |
| `com.xiaomi.xmsf` | 系统服务 |
| `android` | 系统 |

### 3.4 排序与显示

- 排序：已勾选的排前面，其余按应用名拼音排序
- 显示：图标 + 应用名 + 包名（小字灰色）
- 长按：显示"该应用当前的通知渠道"（从 `NotificationManager.getNotificationChannels()` 读，
  需要 `NotificationListenerService` 才能拿到全部——本 App 没有，所以**这个功能砍掉**，
  渠道过滤简化为"手动输入 channelId"）

---

## 4. LogActivity

### 4.1 布局

```
┌──────────────────────────────────────┐
│  ← 日志         [清空]  [导出]       │
├──────────────────────────────────────┤
│  11-28 12:34:56 I GATE                │
│    pkg=com.tencent.mm                 │
│    canShowFocus → true                │
│                                       │
│  11-28 12:34:57 I SKIP                │
│    pkg=com.android.systemui           │
│    reason=self                        │
│  ...                                  │
└──────────────────────────────────────┘
```

### 4.2 实现

- 直接读 `/data/data/com.auto.superisland/files/superisland.log`
- 用 `FileObserver` 监听变化，追加显示（不做轮询）
- 最多显示最近 500 行（内存里环形缓冲）

### 4.3 导出

`ACTION_CREATE_DOCUMENT` 让用户选位置，把日志文件复制过去。
不需要任何存储权限。

---

## 5. DiagActivity（诊断页）

这是**最重要的页面** —— 出问题时全靠它定位。

### 5.1 内容

```
┌──────────────────────────────────────┐
│  ← 诊断                              │
├──────────────────────────────────────┤
│  设备                                 │
│    Android        17                 │
│    HyperOS        4.0.4.0.XOCCNXM    │
│    SystemUI 版本  17                │
├──────────────────────────────────────┤
│  关键设置                             │
│    notification_focus_protocol   3   │
│    persist.sys.feature.island    1   │
│    xms.switcher                  null│
├──────────────────────────────────────┤
│  Hook 自检                            │
│    FocusNotifUtils.canShowFocus   ✓  │
│    SignatureChecker.checkSignatures ✓│
│    SettingsManager.canCustomFocus  ✓ │
│    ClassLoader 来源              factory│
├──────────────────────────────────────┤
│  运行统计                             │
│    已拦截通知      1,234             │
│    已放行          1,102             │
│    跳过（未勾选）   132               │
│    最近一次       12:34:56 微信       │
├──────────────────────────────────────┤
│  [复制诊断信息]                       │
└──────────────────────────────────────┘
```

### 5.2 各项怎么读

| 项 | 读取方式 | 异常时怎么办 |
|---|---|---|
| `notification_focus_protocol` | `Settings.System.getInt(cr, "notification_focus_protocol", 0)` | 为 0 → 整条插件链路不执行，提示用户检查系统版本 |
| `persist.sys.feature.island` | `SystemProperties.get("persist.sys.feature.island")` | 为 0 → 岛功能被系统关了 |
| `xms.switcher` | `SystemProperties.get("persist.sys.feature.xms.switcher")` | 为 1 → 签名校验被跳过，说明 hook 可能不必要 |
| hook 自检 | 模块侧写进 remote prefs 的 `diag_*` | 任一 missing → 显示"系统版本可能已变" |
| ClassLoader 来源 | `factory` / `dynloader` / `lazy` / `none` | `none` → 根本拿不到插件 loader，功能完全不可用 |
| 运行统计 | 模块侧维护的计数器，写进 remote prefs | — |

> **`SystemProperties.get` 需要反射**（`android.os.SystemProperties` 是隐藏 API）。
> 在 App 进程里可用（非 SDK 限制），用 `Class.forName("android.os.SystemProperties")` +
> `getMethod("get", String.class)` 即可。

### 5.3 "复制诊断信息" 的格式

```
=== 超级岛 Pro 诊断 ===
时间: 2026-11-28 12:34:56
Android: 17
HyperOS: 4.0.4.0.XOCCNXM
SystemUI: 17

notification_focus_protocol = 3
persist.sys.feature.island = 1
persist.sys.feature.xms.switcher = null

hook.canShowFocus     = ok
hook.checkSignatures  = ok
hook.canCustomFocus   = ok
loader.source         = factory

gate_enabled = true
inject_enabled = false
whitelist.size = 12

stat.intercepted = 1234
stat.passed = 1102
stat.skipped = 132
stat.last_pkg = com.tencent.mm
stat.last_time = 12:34:56
```

**这段文本是给用户反馈问题用的**，要能直接粘到聊天窗口。

---

## 6. 视觉与交互规范

| 项 | 规范 |
|---|---|
| 主题 | `Theme.AppCompat.DayNight.NoActionBar`，跟随系统深色 |
| 主色 | 跟系统强调色（不自定义，避免和 HyperOS 冲突） |
| 卡片圆角 | 16dp |
| 卡片间距 | 8dp |
| 字号 | 标题 16sp / 正文 14sp / 说明 12sp |
| 开关组件 | `SwitchCompat`（不用 Material 的，缓存里没有 material 库） |
| 列表项高度 | 56dp |
| 无进入动画 | 不做转场，直接 startActivity |

---

## 7. 完全不做的东西

| 不做 | 原因 |
|---|---|
| ❌ 应用图标自动抓取做缩略图 | 需要额外权限，且列表只需要图标 |
| ❌ 通知预览 / 历史通知列表 | 需要 `NotificationListenerService`，本 App 故意不申请 |
| ❌ 在线主题 / 云端配置 | 本 App 不联网 |
| ❌ 岛外观实时预览 | 做不到（预览需要真的发一条通知，会污染用户通知栏） |
| ❌ 分割线 | 用卡片 + 间距代替 |
| ❌ 底部导航 | 只有四个页面，全用"进入-返回"导航 |
| ❌ Compose / miuix | APK 会从 100KB 涨到 8MB，不值得 |
