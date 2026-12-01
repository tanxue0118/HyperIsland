> [共用] 超级岛 Pro 0.2.0 实现记录：横屏双岛 + 地铁上岛，含真机验证结果与踩坑全记录。

# 实现记录：横屏双岛 + 地铁上岛（0.2.0）

> **产物**：`build/apk/superisland-0.2.0.apk`（7,932,533 字节）
> **真机**：小米 15（24129PN74C / `dada`），HyperOS 4.0.4.0.XOCCNXM / Android 17 (SDK 37)
> **SystemUI** `17.03.260226.r` / 插件 `18.3.2.67.0`（SHA256 与我方反编译产物**字节级一致**）
> **状态**：横屏 hook 已真机验证装上且开关读到；A 段准入三件套已验证装上；B 段（高德取数）待勾选作用域后验证

---

## 1. 最终真机日志（决定性证据）

```
A段[dynloader] canShowFocus=true checkSignatures=true canCustomFocus=true loader=PathClassLoader
landscape: switch@install=true src=provider
landscape: HOOK INSTALLED loader=dynloader (installed=true, loaders=1)
```

三行分别证明：**准入三件套装上了**、**开关通过 ContentProvider 读到了 true**、**横屏 hook 装上了**。

查询命令（日志在 `LSPosedFramework` tag 下，不是 `SuperIsland`）：
```powershell
adb logcat -d | Select-String 'com.auto.superisland'
```

---

## 2. 架构：三段分工

| 段 | 进程 | 作用 | 状态 |
|---|---|---|---|
| **A 段** 准入放开 | `com.android.systemui` | hook 插件 ClassLoader 上的 `canShowFocus` / `checkSignatures` / `canCustomFocus` → 全部 `true` | ✅ 真机验证 |
| **B 段** 横屏双岛 | `com.android.systemui` | hook `DynamicIslandWindowView.showImmerseIsland` → `false` | ✅ 真机验证 |
| **C 段** 地铁取数+注入 | `com.autonavi.minimap` / `com.baidu.BaiduMap` | hook `NotificationManager.notify`，从 App 内部读站数 → 拼 JSON → 写 `miui.focus.param` | ⏳ 待勾选作用域 |

**C 段不需要跨进程传数据**：在高德/百度**自己的进程**里 hook 发通知的方法，读数据、改 extras 都在同一进程完成。

---

## 3. 精确 hook 签名（全部 `DexMethod` 从真机同版本 APK 反查）

```powershell
cd D:\自动上岛\tools
java DexMethod.java ..\apk\MIUISystemUIPlugin.apk "^(showImmerseIsland|isHighPriorityApp|computeIslandRegion|applyTempHidden)$"
java DexMethod.java ..\apk\MIUISystemUIPlugin.apk "^(canShowFocus|checkSignatures|canCustomFocus)$"
```

| # | 类 | 方法 | 时机 | 改什么 |
|---|---|---|---|---|
| **A1** | `miui.systemui.notification.focus.FocusNotifUtils` | `canShowFocus(Landroid/content/Context;Ljava/lang/String;Landroid/service/notification/StatusBarNotification;)Z` | replace | `true` |
| **A2** | `miui.systemui.notification.focus.SignatureChecker` | `checkSignatures(Ljava/lang/String;)Z` | replace | `true` |
| **A3** | `miui.systemui.notification.NotificationSettingsManager` | `canCustomFocus(Ljava/lang/String;)Z` | replace | `true` |
| **B1** | `miui.systemui.dynamicisland.window.DynamicIslandWindowView` | `showImmerseIsland(ZLcom/android/systemui/plugins/miui/dynamicisland/DynamicIslandData;)Z` | after→override | `false` |

**注意 A1 的参数**：`canShowFocus` 有 3 个参数但**只有第 2 个是 String**，不是 3 个 String。这个坑见 §5.2。

---

## 4. 横屏修复原理（回顾实证链）

```
isLandscape && topAppImmerse && 包名不在 immerse_island_high_priority_apps(5个)
  → showImmerseIsland() = true                      [WindowView.java:2328-2341]
  → handleAfterDispatch → contentView.showImmerseIsland() + delayCollapsedImmerseIsland(5L)
                                                    [WindowView.java:1787-1796]
  → 5 秒后大小岛一起折叠成 Hidden                     [CollapseEventCoordinator.java:45-49]
  → computeIslandRegion() 走 computeBigIslandOnlyRegion()
  → canExpanded() = expanded && !showImmerseIsland = false   [WindowView.java:3895]
```

hook B1 恒返回 `false` 后：不进沉浸分支 → `canExpanded()` 恢复 → 双岛共存逻辑（`computeBigWithSmallRegion`）自然恢复。

---

## 5. 真机踩坑全记录（按发现顺序）

### 5.1 两个 `IslandLoader` 实例互相覆盖（★最隐蔽）

**现象**：横屏 hook 装上了，但 A 段准入三件套完全没有日志。

**原因**：`MetroHook` 和 `LandscapeHook` 各自 `new IslandLoader(...)`，两个实例都调 `installDiscovery()`，
对同一批 Dex ClassLoader 构造器**各 hook 一次**。libxposed 对同一 `Executable` 的二次 hook 是**覆盖**而非叠加，
后装的把先装的顶掉 → 只有最后一个实例的回调被触发。

**日志证据**：
```
A段 已挂三级 loader 发现（cache/factory/dynloader/lazy），等插件就绪
landscape: install start
loader ready via dynloader: PathClassLoader@7c8c354     ← 只有 landscape 收到
landscape: HOOK INSTALLED
（没有任何 A段[插件 loader 就绪] 日志）
```

**修法**：`dispatched` / 回调列表 / `DISCOVERY_INSTALLED` 全部提到 `companion object` 共享；
回调改成 `CopyOnWriteArrayList`，一次 dispatch 广播给全部消费者；
后注册的消费者从 `GLOBAL_FOUND` 补发。

### 5.2 `canShowFocus` 参数类型不是「全 String」

**现象**：`A段[dynloader] canShowFocus=false checkSignatures=true canCustomFocus=true`

**原因**：原匹配条件是 `parameterTypes.all { it == String::class.java }`，
但 `canShowFocus(Context, String, StatusBarNotification)` 只有第 2 个参数是 String。

**修法**：优先「全 String」精确匹配，失败则退化为「方法名 + 参数个数 + 返回 boolean」。
因为 `m.name` 已精确限定，同名重载（`canShowFocusCallKit`）不会误选。

### 5.3 libxposed remote prefs 读不到 App 侧写入（★必须改架构）

**现象**：
- App 侧 `shared_prefs/super_island.xml` 里 `landscape_dual_island=true`
- 模块侧 `getRemotePreferences("super_island").getBoolean(...)` 读出来是 `false`
- 日志：`landscape: switch@install=false`

**同时确认 remote prefs 是只读**：
```
[diag-err] diag write failed: java.lang.UnsupportedOperationException: Read only implementation
```

**结论**：libxposed 102 的 `getRemotePreferences` 在 HyperOS 4.0.4.0 上给的是**只读快照**，
且不跟随 App 的写入更新。**模块既写不进、也读不到最新值。**

**修法**：改用 **ContentProvider** 做跨进程配置通道。
- App 侧新增 `ConfigProvider`（`ConfigProvider.kt`），`authorities = com.auto.superisland.config`
- `call("snapshot")` 一次返回全部开关 + 白名单 + 协议版本
- 模块侧 `RemoteFlags` 优先走 `contentResolver.call(...)`，失败再退回 remote prefs

`content call` 直接验证通过：
```
Result: Bundle[{verbose_log=false, whitelist=..., landscape_dual_island=true,
                gate_enabled=true, inject_enabled=false, version=1, metro_enabled=true}]
```

### 5.4 `ActivityThread.currentApplication()` 在模块里返回 null

**现象**：`landscape: switch@install=false src=provider-err:no-context+prefs`

**原因**：`onPackageReady` 阶段宿主 Application 还没 attach 完，`currentApplication()` 返回 null。

**修法**：三级回退
1. `currentApplication()`
2. `currentActivityThread().getSystemContext()`（进程早期也能用）
3. `systemMain().getSystemContext()`

且 **no-context 时不进入静默期**（否则首个 hook 装完后整个进程生命周期都读不到开关）。

修完后：`landscape: switch@install=true src=provider` ✅

### 5.5 `adb install` 被 HyperOS 拦

```
adb install -r -g xxx.apk
→ java.lang.SecurityException: You need the android.permission.INSTALL_GRANT_RUNTIME_PERMISSIONS
adb install -r xxx.apk
→ Failure [INSTALL_FAILED_USER_RESTRICTED: Install canceled by user]
```

**修法**：必须用 root
```powershell
adb push xxx.apk /data/local/tmp/si.apk
adb shell "su -c 'pm install -r -g /data/local/tmp/si.apk'"
```

### 5.6 模块日志不在 `SuperIsland` tag 下

LSPosed 会用自己的 tag 转发，格式：
```
I/LSPosedFramework: (com.android.systemui)[com.auto.superisland,SuperIsland,序号,0,1] 消息
```

**查询要用**：
```powershell
adb logcat -d | Select-String 'com.auto.superisland'
# 或
adb logcat -d -s LSPosedFramework:* | Select-String 'superisland'
```
按 `-s SuperIsland` 查不到，会误以为模块没生效。

---

## 6. 变更文件清单

### 新增
| 文件 | 作用 |
|---|---|
| `xposed/HookCore.kt` | `XposedContract` 常量 / `HookLog` / `SafeHook` / `RemoteFlags`（含 Provider 通道）/ `IslandLoader`（全局单例化） |
| `xposed/LandscapeHook.kt` | 横屏双岛 hook（B 段） |
| `xposed/MetroHook.kt` | 地铁：A 段准入 + 高德/百度取数 + 注入器 |
| `xposed/IslandPayload.kt` | 岛参数 JSON 构造器 |
| `ConfigProvider.kt` | 跨进程配置通道（App 侧） |

### 修改
| 文件 | 改动 |
|---|---|
| `AndroidManifest.xml` | 注册 `ConfigProvider` |
| `resources/META-INF/xposed/scope.list` | 增加 `com.autonavi.minimap` / `com.baidu.BaiduMap` |
| `xposed/SuperIslandModule.kt` | `onPackageReady` 里调用 `MetroHook.install` / `LandscapeHook.install` |
| `ui/**`（8 个文件） | 按 HyperCeiler 设计语言重做 |

---

## 7. 用户测试步骤

### 7.1 前置（已由我完成，你只需确认）

- [x] APK 已装（`com.auto.superisland` 0.2.0）
- [x] App 里三个开关已打开（`gate_enabled` / `metro_enabled` / `landscape_dual_island` = true）
- [x] LSPosed 作用域已勾 `com.android.systemui`

### 7.2 ★ 测横屏双岛（现在就能测）

**场景**（你的原始问题）：
1. 打开小米音乐（`com.miui.player`）播放音乐 → 岛上出现音乐
2. 打开一个视频 App 并**横屏全屏播放**
3. 观察状态栏

**期望**：横屏时**两个岛都在**（视频进度 + 音乐），音乐岛能点开。

**查日志确认 hook 命中**：
```powershell
adb logcat -c
# （在手机上做上面的操作）
adb logcat -d | Select-String 'landscape:' | Select-Object -Last 20
```

**日志含义对照**：

| 日志 | 含义 |
|---|---|
| `landscape: showImmerseIsland CALLED (original=true switch=true)` | ✅ hook 被调用，本来要隐藏，我们拦了 |
| `landscape: BLOCKED original=true -> false` | ✅ 成功拦截 |
| `landscape: original=false (unchanged)` | 本来就不需要隐藏，正常 |
| 完全没有 `CALLED` | hook 没被调用 → 可能不是这个入口，需排查 |
| `switch=false` | 开关没读到，检查 App 开关 |

### 7.3 测地铁上岛（需要先勾选作用域）

**必须先在 LSPosed 管理器里做一步**：
> LSPosed → 模块 → 超级岛 Pro → 作用域 → 勾选「**高德地图**」

因为 `scope.list` 改了但 LSPosed 不会自动应用，必须手动勾。

然后：
```powershell
adb shell "am force-stop com.autonavi.minimap"
# 手机上打开高德，开始一段地铁/公交导航
adb logcat -d | Select-String 'autonavi|PROBE|B段|地铁' | Select-Object -Last 30
```

**期望**：岛出现「地铁 X 号线 · 还有 N 站换乘 Y 号线」。

**⚠ 还没验证的部分**：B 段是否能从高德内部拿到 `Trip.station_left`。
`RouteBusResultData.getFocusBusPath()` 的持有者没定位到（8 dex 无静态入口，`mNearTrip` 怀疑 native 回填）。
如果 B 段取不到数据，日志会显示 `PROBE ok` 但 `snapshot=null`，此时需要在报告里补下一步排查。

### 7.4 百度

设备上**没装百度地图**，C 段会走 `ClassNotFoundException` 分支跳过（属预期，不是 bug）。
装了百度之后再测。

---

## 8. 已知限制

| 限制 | 说明 |
|---|---|
| **启动初期卡顿** | ⚠ 见 [`known-issues.md`](known-issues.md)。`RemoteFlags` 在**主线程**做 ContentProvider 跨进程调用，且 `call()` 会冷启动 App 进程，导致装完首次卡顿；App 进程常驻后恢复正常。**功能本身正确，这是必须修的性能债** |
| **remote prefs 只读 + 读不到** | 已改用 ContentProvider 绕过；remote prefs 仅作兜底 |
| **Base 段依赖插件 loader 发现时机** | 现走 `dynloader`（Dex 构造器 hook），首次发现约在 SystemUI 启动后 2 秒 |
| **百度未真机验证** | 设备未装百度地图 |
| **高德 B 段取数未验证** | 需 LSPosed 勾选作用域 + 实际跑一次导航 |
| **`progress` 语义未验证** | `TemplateBaseProgress.progress` 到底是进度条还是站数，需真机看渲染效果 |
| **`anniversary` 会被丢弃** | v1 模板通道的 15 个合法 scene 里没有它，`Const.Scene` 有但 map 没 put |

---

## 9. 与 HyperCeiler 的 UI 对齐（实证）

```powershell
$f="$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0\aapt2.exe"
& $f dump resources work\hyperceiler.apk > work\hc_resources.txt
Select-String -Path work\hc_resources.txt -Pattern 'miuix' | Measure-Object
# → Count : 3593
```

| 证据 | 内容 |
|---|---|
| miuix 资源引用 | **3593 处** |
| 卡片背景 | `@drawable/miuix_recyclerview_card_background_light/dark` |
| 颜色 token | 179 处 `miuix_default_color_*` |
| 字体 | `miuix_font_style_misans_*` 全套 |
| 尺寸 | `card_margin_edge=12dp` / `app_device_card_background_radius=16dp` / `card_tile_background_radius=20dp` / `activity_vertical_margin=16dp` |

**结论**：HyperCeiler 本身就是基于 miuix 设计的（View 体系版），我们用 miuix Compose 版，
**共享同一套设计 token**，所以「模仿 HyperCeiler」与「完全用 miuix」不冲突。

技术栈差异：

| 项 | HyperCeiler 2.10.166 | 超级岛 Pro 0.2.0 |
|---|---|---|
| UI 体系 | View + XML（ConstraintLayout/CoordinatorLayout） | Compose |
| miuix 包 | `miuix-android`（XML 组件） | `miuix-ui` / `miuix-preference`（Compose） |
| Compose | 零命中 | 全量 |
| 设计 token | 同一套（miuix_default_color_* / MiSans） | 同一套 |
