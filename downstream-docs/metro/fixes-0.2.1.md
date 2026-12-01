> [共用] 超级岛 Pro 0.2.1 修复记录：用户实测反馈的三个问题，逐条定位与修复。

# 修复记录：0.2.1（用户实测反馈三问题）

> 用户反馈原文：
> 1. 「原本超级岛缩小的时候是不会显示取件码的现在会显示了」
> 2. 「横屏播放视频时，只有暂停视频才有双岛，继续播放视频就没有了」
> 3. 「高德地图的地铁没上岛」
>
> 产物：`build/apk/superisland-0.2.1.apk`（7,948,917 字节，构建通过）
> **状态**：1 已撤销（用户确认非问题）；2 已修并构建；3 需设备验证 + 用户勾选作用域

---

## 问题 1：取件码显示 —— ❌ 已撤销（用户确认属正常行为）

### 结论

**用户复核后确认：取件码在岛上显示是正常行为，不是 bug。本项不作修改。**

原先我判断为「准入放开把取件码通知也放上岛了」，属于**误判**。
实际上取件码走的是 voiceassist 的专用通道（`memory.island.d.notify`），
与插件侧的 `canShowFocus` 准入判定无直接冲突，「显示出来」正是该功能应有的表现。

### 保留的最小防护

虽然问题不成立，但 A 段仍然保留了一条**技术上必要**的黑名单，与取件码无关：

```kotlin
/**
 * 永远不放开准入的包（仅保留技术上必要的两条）。
 *
 * - com.android.systemui : 放开系统自身通知会形成回环（通知 → 上岛 → 又产生通知）
 * - com.auto.superisland : 放开本模块自己的诊断通知会自噬
 */
private val NEVER_GATE = setOf(
    "com.android.systemui",
    "com.auto.superisland",
)
```

> 曾一度还排除了 `com.auto.island.pro` / `com.auto.island`，已按用户复核结果移除。

其余行为保持原样：**白名单为空时仍然全放行**，即「准入放开」的原始语义不变。
用户若想收紧，可在 App 白名单页勾选具体应用，届时只对名单内的包放开。

---

## 问题 2：横屏播放视频时没有双岛，暂停才有

### 定位（这是最关键的发现）

只 hook `showImmerseIsland` **不够**。还有第二个隐藏点：`applyTempHidden`。

`DynamicIslandWindowViewController.applyTempHidden(ZZ)V`（`DynamicIslandWindowViewController.java:1957`）：

```java
public final void applyTempHidden(boolean z2, boolean z3) {
    DynamicIslandWindowState.TempHiddenType tempHiddenType = this.windowState.getTempHiddenType();
    if (z3 && !z2) {
        if (configUtils.isLandscape(context)
                && this.windowState.getTopAppImmerse()
                && tempHiddenType == TempHiddenType.NOTIFICATION_APPEARANCE
                && !controlCenterExpanded) {
            cancelDebouncedShow();
            debounceShow();          // 延迟 500ms 再显示
            return;
        }
    }
    if (z2) {
        cancelDebouncedShow();
        getView().onIslandTempHide(true, tempHiddenType);    // ★ 真正隐藏岛
    } else if (this.debouncedShowJob == null) {
        getView().onIslandTempHide(false, tempHiddenType);
    }
}
```

**为什么「播放时没岛、暂停有岛」**：

| 状态 | 视频 App 行为 | `applyTempHidden` 触发 | 结果 |
|---|---|---|---|
| **播放中** | 持续更新进度通知 | 反复以 `z2=true` 进来 → `onIslandTempHide(true)` | 岛被反复临时隐藏，看起来「没有岛」 |
| **暂停** | 通知不再更新 | 不再触发隐藏 | 岛稳定显示 → 「有双岛」 |

这条时间特征与用户描述**完全吻合**。

### 修复

新增 `installApplyTempHiddenHook`，横屏 + 开关开时把 `hide` 参数强制改成 `false`：

```kotlin
val handle = SafeHook.hook(module, target, "landscape:applyTempHidden", logger) { chain ->
    val on = enabled()
    val args: List<Any?> = chain.args            // libxposed 102: getArgs() 返回 List
    val hide = args.getOrNull(0) as? Boolean ?: false
    if (!on || !hide) return@hook chain.proceed()

    val patched = arrayOfNulls<Any?>(args.size)
    for (i in args.indices) patched[i] = args[i]
    patched[0] = java.lang.Boolean.FALSE
    logger.always("landscape: applyTempHidden BLOCKED hide=true -> false")
    chain.proceed(patched)                        // libxposed 102: proceed(Object[])
}
```

### 顺带确认的 API 签名（踩坑）

`javap` 反查 `io.github.libxposed.api.XposedInterface$Chain`：

```
getExecutable   ()Ljava/lang/reflect/Executable;
getThisObject   ()Ljava/lang/Object;
getArgs         ()Ljava/util/List;                       ← List，不是数组
proceed         ()Ljava/lang/Object;
proceed         ([Ljava/lang/Object;)Ljava/lang/Object;   ← 数组入参
proceedWith     (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
```

**坑**：`chain.args` 是 `List<Object>`，直接 `args.copyOf()` 会被 Kotlin 解析到 `UIntArray.copyOf` 等无符号类型重载，
编译报 `INITIALIZER_TYPE_MISMATCH`。必须显式 `arrayOfNulls<Any?>(...)` 逐元素拷贝。

---

## 问题 3：高德地铁没上岛

### 两个独立原因，都需要处理

#### 3.1 LSPosed 作用域没勾高德（必须用户操作）

`scope.list` 已加 `com.autonavi.minimap`，但 **LSPosed 不会自动应用新的作用域**。

验证方法：
```powershell
adb shell "su -c 'cat /data/adb/lspd/config/modules_config.db'" > lspd.db
# 在 lspd.db 里搜 autonavi，搜不到就是没勾
```

**用户需要做**：LSPosed → 模块 → 超级岛 Pro → 作用域 → 勾选「高德地图」。

#### 3.2 B 段取数可能失败（待验证）

`MetroHook` 的 B 段要拿 `RouteBusResultData.getFocusBusPath()`。
但**这个类的持有者没定位到**（8 个 dex 里没有静态入口，`mNearTrip` 怀疑 native 回填）。

如果 B 段取不到数据，日志会显示 `PROBE ok` 但 `snapshot=null`。

**需要设备上跑一次高德地铁导航，看日志才能确认。**

---

## 变更清单（0.2.0 → 0.2.1）

| 文件 | 改动 |
|---|---|
| `xposed/MetroHook.kt` | `NEVER_GATE` 黑名单 + 白名单过滤 |
| `xposed/LandscapeHook.kt` | 新增 `installApplyTempHiddenHook` |
| `xposed/HookCore.kt` | 新增 `CLS_WINDOW_VIEW_CONTROLLER` / `M_APPLY_TEMP_HIDDEN` 常量 |

## 待验证（需设备）

| # | 项 | 验证方式 |
|---|---|---|
| 1 | 取件码不再乱显示 | 开 App 看岛缩小时是否还有取件码 |
| 2 | 横屏播放视频时双岛常在 | 播音乐 + 横屏全屏视频，看是否有两个岛 |
| 3 | `applyTempHidden` hook 是否命中 | `adb logcat -d \| Select-String 'applyTempHidden'` |
| 4 | 高德地铁上岛 | 勾作用域后跑导航，看日志 |
