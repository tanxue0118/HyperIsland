> [共用] 超级岛 Pro 0.2.3 修复记录：横屏单岛的真正入口是 statusBarAppearance（不是 applyTempHidden），以及地铁注入开关的简化。

# 修复记录：0.2.3

> 产物：`build/apk/superisland-0.2.3.apk`
> 真机：小米 15 / HyperOS 4.0.4.0 / SystemUI `17.03.260226.r` / 插件 `18.3.2.67.0`

---

## 一、横屏单岛：真正入口是 `statusBarAppearance`，不是 `applyTempHidden`

### 1.1 我上一版（0.2.1）判断错了

0.2.1 我 hook 了 `DynamicIslandWindowViewController.applyTempHidden(ZZ)V`，真机上装了但**从未被调用**：

```
landscape: applyTempHidden HOOK INSTALLED (loader=dynloader)
（之后没有任何 applyTempHidden 命中日志）
```

用户的实测结果不变：**仍然只有暂停视频才有双岛**。

### 1.2 正确入口（参考 HyperIsland 的 `TempHiddenBehaviorHook`）

`_hi/HyperIsland-main/.../behavior/TempHiddenBehaviorHook.kt` 里 hook 的是这一组方法，
**`applyTempHidden` 根本不在其中**：

| 方法 | 场景 |
|---|---|
| `lockScreen(boolean)` | 锁屏 |
| `notificationAppearance(boolean)` | 通知中心 |
| **`statusBarAppearance(boolean)`** | **状态栏外观（全屏视频走这条）** |
| `screenPinningActive(boolean)` | 屏幕固定 |
| `canEnterAppState(DynamicIslandContentView)` | 能否进 App 态 |
| `notificationPanelExpandHeightChanged(float, float)` | 通知面板高度 |
| `commandQueueDisable(int)` | 命令队列禁用 |

源码确认（`DynamicIslandWindowViewController.java`）：

```java
private final void statusBarAppearance(boolean z2) {
    this.windowState.updateStatusBarDisappearance(z2);   // ★ 关键：置「状态栏消失」标记
    getView().updateStatusBarVisible(!z2);
}
```

而 `DynamicIslandEventCoordinator.updateTouchRegion()` 里：

```java
boolean z2 = windowState.getStatusBarDisappearance()
          || !windowState.getShowNotificationIcons()
          || windowState.getBouncerShowing();
...
if (z2 && !screenPinning && !superSaveMode) {
    region = expandedStateHandler.getCurrent() != null ? expandedIslandRegion
           : windowState.isShowImmerseIsland() ? smallBigIslandRegion
           : NON_INTERACTIVE_REGION;      // ★ 空区域：岛不可点
}
```

### 1.3 完整因果链（这次对上了）

```
全屏播放视频
  → SystemUI 收到「状态栏隐藏」
  → statusBarAppearance(true)
  → windowState.updateStatusBarDisappearance(true)
      + getView().updateStatusBarVisible(false)      → 岛不可见
  → updateTouchRegion(): z2=true
      → region = NON_INTERACTIVE_REGION              → 岛不可点
  ⇒ 用户看到「只有一个岛（视频的）」

暂停视频
  → 状态栏恢复 → statusBarAppearance(false)
  → statusBarDisappearance=false
  ⇒ 岛重新可见可点 → 「双岛」
```

**这条链与用户描述的时间特征完全一致。**

### 1.4 修法（保留全屏体验）

不改状态栏的隐藏行为，只切断「状态栏消失」这个标记传给岛：

```kotlin
private fun installStatusBarAppearanceHook(...): Boolean {
    val target = cls.declaredMethods.firstOrNull { m ->
        m.name == "statusBarAppearance" &&
        m.parameterCount == 1 &&
        m.parameterTypes[0] == java.lang.Boolean.TYPE &&
        m.returnType == java.lang.Void.TYPE
    }
    // 重入保护：updateStatusBarVisible 内部可能再次触发本方法
    val reentering = ThreadLocal.withInitial { false }
    val viewMethod = cls.getMethod("getView")

    SafeHook.hook(module, target, "landscape:statusBarAppearance", logger) { chain ->
        if (reentering.get() == true) return@hook chain.proceed()
        val on = enabled()
        val z2 = chain.args.getOrNull(0) as? Boolean ?: false
        if (!on || !z2) return@hook chain.proceed()   // 只看「要隐藏」的方向

        reentering.set(true)
        try {
            val view = viewMethod.invoke(chain.thisObject) ?: return@hook chain.proceed()
            // 状态栏照常隐藏（不破坏全屏观感），但**不**设置 statusBarDisappearance
            view.javaClass.getMethod("updateStatusBarVisible", java.lang.Boolean.TYPE)
                .invoke(view, java.lang.Boolean.FALSE)
            null // void
        } catch (t: Throwable) {
            chain.proceed()   // 反射失败就退回原逻辑
        } finally {
            reentering.set(false)
        }
    }
}
```

**为什么不用「把参数改成 false」这种简单做法**：那样状态栏在全屏时也会一直显示，破坏全屏体验。
现在只跳过 `updateStatusBarDisappearance`，状态栏视觉照旧，岛却不再跟着消失。

### 1.5 真机验证

```
landscape: switch@install=true src=provider
landscape: applyTempHidden HOOK INSTALLED (loader=dynloader)
landscape: statusBarAppearance HOOK INSTALLED (loader=dynloader)   ← 新的关键 hook
landscape: HOOK INSTALLED loader=dynloader (installed=true, loaders=1)
```

---

## 二、地铁不上岛：`inject_enabled` 未开导致静默失效

### 2.1 定位

高德进程里 B 段全部装上了（真机日志）：

```
PROBE ok   com.autonavi.minimap.route.bus.localbus.RouteBusResultData
PROBE ok   com.autonavi.bundle.routecommon.entity.BusPath
PROBE ok   com.autonavi.bundle.routecommon.entity.BusPathSection
PROBE ok   com.autonavi.bundle.routecommon.entity.Trip
PROBE ok   com.autonavi.bundle.routecommon.entity.Station
B段 高德：5/5 个类命中
HOOK ok  RouteBusResultData#getFocusBusPath
HOOK ok  BusPathSection#getNearRealTimeBusTrip
HOOK ok  RouteBusResultData#parse(JSONObject,int)
HOOK ok  NotificationManager#notify/2
HOOK ok  NotificationManager#notify/3
HOOK ok  Service#startForeground/2
HOOK ok  Service#startForeground/3
注入器[amap] 装上 4 个 hook（需 metro_enabled + inject_enabled 同时开）
```

**最后一行的双开关要求就是根因**：用户只开了 `metro_enabled`，
`inject_enabled` 默认 false，于是注入器虽然装上了却每次都提前 return → 静默失效。

用户的 prefs 实际内容：
```xml
<boolean name="landscape_dual_island" value="true" />
<boolean name="gate_enabled" value="true" />
<boolean name="metro_enabled" value="true" />
<!-- inject_enabled 根本不存在 -->
```

### 2.2 修复

**地铁上岛 = 取数 + 注入，是一个整体功能**，开了 `metro_enabled` 就该全套工作：

```kotlin
// 改前
if (!flags.bool(K_INJECT, false) || !flags.bool(K_METRO, false)) return

// 改后
if (!flags.bool(K_METRO, false)) return
```

`inject_enabled` 保留为「对非地铁场景也注入」的进阶开关，不再作为地铁的前置条件。

真机验证：
```
注入器[amap] 装上 4 个 hook（需 metro_enabled 开）
```

---

## 三、LSPosed 作用域：`scope.list` 不会自动全部勾选

### 3.1 现象

APK 里的 `scope.list` 是正确的三行：

```
com.android.systemui
com.autonavi.minimap
com.baidu.BaiduMap
```

但 LSPosed 配置库里只有第一行生效：

```
com.auto.superislandcom.android.systemui+V
```

### 3.2 结论

`scope.list` 只是「建议作用域」，**装模块时不会自动全部勾选**，需要用户在
LSPosed 管理器里手动勾选目标应用。

用户勾选后的库内容：
```
com.auto.superislandcom.android.systemui+V
com.auto.superislandcom.autonavi.minimap,X     ← 加上了
```

### 3.3 副产品：PowerShell 重定向读二进制会坏

`adb shell "su -c 'cat xxx.db'" > out.db` 得到的是 **UTF-16LE**（PowerShell 默认编码），
SQLite 头变成 `\xff\xfeS\x00Q\x00L\x00...`，解析必然失败。

正确做法（见 `work/dump_lspd.py`）：
```python
subprocess.run(['adb', 'exec-out', 'su', '-c', 'cat /data/adb/lspd/config/modules_config.db'],
               capture_output=True)   # 拿 bytes，不经 PowerShell 重定向
```

---

## 四、变更清单（0.2.2 → 0.2.3）

| 文件 | 改动 |
|---|---|
| `xposed/LandscapeHook.kt` | 新增 `installStatusBarAppearanceHook` |
| `xposed/HookCore.kt` | 新增 `M_STATUS_BAR_APPEARANCE` 常量 |
| `xposed/MetroHook.kt` | 注入器开关从 `metro && inject` 改为只看 `metro` |

## 五、待用户实测

| # | 项 | 判据 |
|---|---|---|
| 1 | 横屏播放视频时双岛常在 | 状态栏同时有视频进度 + 音乐两个岛，音乐岛能点开 |
| 2 | 岛是否命中 hook | `adb logcat -d \| Select-String 'statusBarAppearance'` 出现 `BLOCKED disappearance` |
| 3 | 高德地铁上岛 | 跑一段地铁导航，岛上出现「地铁 X 号线 · 还有 N 站」 |
| 4 | B 段能否取到站数 | `adb logcat -d \| Select-String 'snapshot|Trip|station_left'` |

## 六、参考致谢

- **`Ralsei1337/dsha-island`** —— HyperOS 4 Super Island for DSHA，LSPosed 模块 + 免 root 伴生；SystemUI 侧注入、焦点权限与签名放行的实现参考
- **`1812z/HyperIsland`** —— 通知拦截与富化链路；本次横屏修复的直接启发来自其 `TempHiddenBehaviorHook.kt`（真机 hook 的那 7 个方法才是完整入口集合）
- **LSPosed 与 Xposed 的维护者** —— 模块框架本身
