> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 真机验证计划

> **当前状态：一条都没执行。** `adb devices -l` 本轮再确认为空。
> 本文是拿到设备后按顺序执行的清单，**每条都写死了判定标准**，
> 不允许"看起来差不多就算通过"。

---

## 0. 铁律

1. **一次只改一个变量**。不允许多个 hook / 多个开关同时改。
2. **每条验证都要有"对照"**。没有对照的"岛出现了"不算证据。
3. **记录原始输出**。命令、输出、时间戳，原样贴进文档。
4. **失败就停**。某一步失败时不要跳过去试下一步。
5. **不要写设备设置**（`settings put secure focus_notifs` 等），
   已实证无效且会干扰系统分组。

---

## 1. 阶段 0：环境基线（必须先做）

### 1.1 确认设备连接

```bash
adb devices -l
```

**通过判据**：输出里有 `device`（不是 `unauthorized` / `offline` / 空列表）。

### 1.2 记录系统版本

```bash
adb shell getprop ro.build.version.release          # Android 大版本
adb shell getprop ro.mi.os.version.name             # HyperOS 版本
adb shell getprop ro.miui.ui.version.name           # MIUI/HyperOS 标识
adb shell dumpsys package com.android.systemui | findstr versionName
```

**记录到验证日志**。系统版本是后续所有 hook 结论的前提。

### 1.3 记录三个关键开关

```bash
adb shell settings get system notification_focus_protocol
adb shell getprop persist.sys.feature.island
adb shell getprop persist.sys.feature.xms.switcher
```

| 项 | 期望 | 实际值 | 不期望时 |
|---|---|---|---|
| `notification_focus_protocol` | **> 0**（通常是 3） | ______ | **为 0 则整条插件链路不执行，后续所有验证都没意义** |
| `persist.sys.feature.island` | `1` 或 null（默认 true） | ______ | 为 `0` 则岛功能被关 |
| `persist.sys.feature.xms.switcher` | `0` / null / `1` | ______ | 为 `1` 时签名校验被跳过，hook 的作用无法体现，需先置 0 再测 |

> **这是最重要的一步**。`notification_focus_protocol = 0` 的话，
> `FocusNotifPreHandler.onNotificationPosted:1756` 第一行就 `return false`，
> 无论 hook 装得多完美，任何 App 都不会成岛。

### 1.4 记录焦点通知的当前状态

```bash
adb shell settings get secure focus_notifs
adb shell settings get secure updatable_focus_notifs
```

**期望**：`[]` 或某个 JSON 数组。这是 SystemUI 写出去的状态镜像，
如果非空，说明当前有焦点通知在展示。

### 1.5 确认插件不是独立进程

```bash
adb shell ps -A | grep -i "miui.systemui.plugin"
adb shell ps -A | grep -i systemui
```

**通过判据**：**没有** `miui.systemui.plugin` 进程；有 `com.android.systemui`。
（本项目已有 `capture/ps.txt` 等历史快照作为旁证，但新设备要重测。）

---

## 2. 阶段 1：模块能被 LSPosed 识别

### 2.1 安装

```bash
adb install -r build/apk/superisland-0.1.0.apk
```

### 2.2 检查 LSPosed 是否扫描到模块

```bash
adb shell su -c "ls /data/adb/lspd/config/"
adb shell su -c "cat /data/adb/lspd/log/modules.log" | tail -50
```

或者直接在 LSPosed 管理器里看模块列表。

**通过判据**：模块列表里出现「超级岛 Pro」，且作用域里能勾选「系统界面」。

> 如果 LSPosed 里看不到模块 → `module.prop` / `java_init.list` / `scope.list`
> 三者之一有问题，或 `packaging { resources }` 没合并 `META-INF/xposed`。

### 2.3 勾选作用域并重启 SystemUI

在 LSPosed 里：
1. 启用「超级岛 Pro」
2. 勾选「系统界面」（`com.android.systemui`）
3. 重启 SystemUI 或重启手机

```bash
adb shell su -c "killall com.android.systemui"
# 或
adb shell su -c "am force-stop com.android.systemui"
```

### 2.4 确认模块进程被注入

```bash
adb logcat -c
adb logcat -s SuperIsland:* LSPosed:* | head -50
```

**通过判据**：logcat 里能看到模块的 `onPackageReady pkg=com.android.systemui` 日志。

> 模块侧用 tag `SuperIsland`，与 app-root 的 `AutoIslandPro` 区分。

**记录**：`diag_loader_source` 的值（factory / dynloader / lazy / none）。
`none` 说明拿不到插件 loader，P0 无法继续。

---

## 3. 阶段 2：准入放开是否真的生效

### 3.1 正向对照：装模块但**关**开关

准备一个测试用 App（可以是仓库里现成的 `app-root`，用它的「自建岛」功能发通知；
或者写一个 20 行的 Demo App 发带 `miui.focus.param` 的通知）。

```bash
# 关总开关
# 在 App UI 里关掉「准入放开」
adb logcat -c
# 触发测试通知
adb logcat -s SuperIsland:* | head -30
```

**通过判据**：
- 日志里应显示 `gate_enabled=false, skip`
- **岛不出现**
- 通知在通知栏里正常显示（作为普通通知）

### 3.2 正向实验：装模块且**开**开关

```bash
# 开总开关，勾选测试 App
adb logcat -c
# 触发同一条测试通知
adb logcat -s SuperIsland:* | head -50
```

**通过判据**（全部满足）：

1. 日志里有 `canShowFocus -> true, pkg=<测试App>`
2. 日志里有 `checkSignatures -> true, pkg=<测试App>`
3. **岛上出现了**
4. 通知栏里那条通知还在

**记录**：
- 从发通知到岛出现的时间（用 logcat 时间戳算）
- 岛的截图（`adb exec-out screencap -p > capture/si_p0_ok.png`）

### 3.3 反向对照：**卸载**模块后

```bash
# 关闭 LSPosed 里的模块（不用卸载，关掉作用域即可）
adb shell su -c "killall com.android.systemui"
adb logcat -c
# 触发同一条通知
```

**通过判据**：岛**不出现**，系统行为完全回到官方。

**这一步是关键**：如果卸载后岛还出现，说明有残留状态（可能是 hook 把某个值写进了 prefs）。

### 3.4 用户关闭了系统焦点开关的情况

1. 去系统设置 → 通知与状态栏 → 某个 App → **关掉「焦点通知」**
2. 确认关掉后：不带模块时该 App 通知**不上岛**（先验证这一点）
3. 开模块 + 勾选该 App
4. 触发通知

**通过判据**：岛**出现**（因为我们 hook 了 `canShowFocus` 返回 true）。

**这一条验证的是「hook 真的覆盖了用户的显式关闭」**，
是对 `FocusNotifUtils.canShowFocus` hook 是否生效的**最直接证据**。

> ⚠ 如果这一条失败（岛仍然不出现），说明：
> - hook 没装上（看 `diag_gate_canShowFocus`）
> - 或者 `SignatureChecker` 挡下了（看日志有没有 `checkSignatures -> true`）
> - 或者 `canCustomFocus` 挡下了（如果通知带 `rv`）
> - 或者 `AuthManager` 走了 XMS 服务端鉴权（看日志有没有走 `AuthManager`）

### 3.5 白名单与渠道过滤

1. 勾选 2 个 App，不勾第 3 个
2. 三个 App 各发一条通知

**通过判据**：
- 勾选的 2 个上岛
- 未勾选的第 3 个**不上岛**，日志里显示 `SKIP pkg=<第3个> reason=not_whitelisted`

3. 给勾选的 App 设一个渠道过滤（只允许 `message` 渠道）
4. 同一个 App 分别发 `message` 和 `promo` 渠道的通知

**通过判据**：`message` 上岛，`promo` 不上岛，日志显示 `reason=channel_blocked`

---

## 4. 阶段 3：已知副作用的观察

### 4.1 状态栏小图标

**这是最可能出问题的地方**。因为 `FocusUtils.isFocusNotification` 只认
`miui.focus.isFocus` / `miui.focus.rv`，纯 `miui.focus.param` 时
`mIsFocusNotification = false`。

测试：

1. 让测试 App 发一条**只带 `miui.focus.param`** 的通知（不带 `isFocus`，不带 `rv`）
2. 观察：
   - 岛是否出现（应该出现）
   - **状态栏左上角的小图标是否还在**
   - 息屏时 AOD 是否显示该通知

**记录三种可能的结果**：

| 结果 | 说明 | 后续处理 |
|---|---|---|
| 岛出现 + 小图标在 + AOD 正常 | 最理想 | 无需处理 |
| 岛出现 + 小图标**消失** | `mIsFocusNotification=false` 的副作用 | 用 `hooks.md` §3.1 方案 A（注入 `isFocus=true`） |
| 岛**不出现** | 第 1 层判定拦住了 | 需要 hook `FocusUtils.isFocusNotification`（方案 B） |

3. **再用带 `isFocus=true` 的版本对照测试**

**通过判据**：两种写法的差异被明确记录，且 `hooks.md` §3.1 的结论与实际一致。

### 4.2 同一条通知重复更新

1. 测试 App 用同一个 notification id 连续更新 10 次（每次改标题）
2. 观察岛是否每次都正确更新，还是每次新建一个岛

**通过判据**：岛上内容跟着更新，不出现"岛堆叠"。

### 4.3 通知被撤销

1. 发通知 → 岛出现
2. 撤销通知（`NotificationManager.cancel()`）
3. 观察岛是否跟着消失

**通过判据**：岛消失。如果岛残留，说明需要处理 `onNotificationRemoved`。

---

## 5. 阶段 4：稳定性

### 5.1 批量通知

写一个脚本连续发 50 条通知（不同 id、不同包名、不同渠道）：

```bash
for i in $(seq 1 50); do
  # 用测试 App 的 DebugReceiver 或 adb 触发
  sleep 0.2
done
```

**通过判据**：
- SystemUI 不崩（`adb logcat | grep -i "FATAL\|ANR"` 无输出）
- 内存不持续增长（`adb shell dumpsys meminfo com.android.systemui` 前后对比，
  PSS 增长 < 20MB）
- 日志文件不超过 512KB（有滚动）

### 5.2 开关切换压力

反复开关总开关 20 次，每次触发一条通知。

**通过判据**：行为每次都一致，无状态残留。

### 5.3 SystemUI 重启

```bash
adb shell su -c "killall com.android.systemui"
```

**通过判据**：SystemUI 起来后，模块自动重新注入（logcat 有 `onPackageReady`），
功能正常，不需要重装。

---

## 6. 阶段 5：卸载清理

### 6.1 卸载后完全恢复

```bash
adb uninstall com.auto.superisland
adb shell su -c "killall com.android.systemui"
```

**通过判据**：
- 岛功能完全回到官方行为（未勾选的 App 不上岛，勾选过的也不上岛）
- 系统设置里的「焦点通知」开关未被修改（对比阶段 0 的 prefs）
- `/data/data/com.android.systemui/shared_prefs/app_notification.xml` 无新增 key

### 6.2 检查 no 残留

```bash
adb shell su -c "ls /data/data/com.auto.superisland"
# 期望：No such file or directory
```

---

## 7. 记录模板

每完成一个阶段，把结果填进这个模板：

```markdown
### 阶段 N：<名称>

- 执行时间：2026-XX-XX HH:MM
- 设备：<型号> / <Android 版本> / <HyperOS 版本>
- 模块版本：superisland-0.X.0

#### 命令

```bash
<原样贴命令>
```

#### 输出

```
<原样贴输出>
```

#### 结论

- [ ] 通过
- [ ] 失败：<具体现象>
- [ ] 部分通过：<哪部分>

#### 截图

`capture/si_stageN_xxx.png`

#### 新增的未验证项

1. ...
```

---

## 8. 如果全都没法验证怎么办

`adb devices -l` 一直为空的情况下，能做的是：

1. **继续静态分析**：用 `tools/StrRef.java` + 全量反编译 grep 追更多调用链。
2. **用 HyperIsland 的现成结论做交叉验证**：它的源码在 `_hi/HyperIsland-main/`，
   看它 hook 了什么、有没有踩过相同的坑（`docs/shared/hyperisland-analysis.md`）。
3. **写纯静态的单元测试**：`IslandSpec`（JSON 构造器）可以不依赖设备，
   用 JUnit 验证生成的 JSON 结构是否符合 `docs/shared/superisland/04-const-dictionary.md`。
4. **明确标注"未验证"**：所有文档里，凡是没真机跑过的结论都标 `【推断】`，
   不要写成既成事实。

**不要做的事**：不要因为"没设备"就把静态推断写成已验证的结论。
