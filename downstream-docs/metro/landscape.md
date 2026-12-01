> [共用] 横屏单岛问题分析（本机 APK 静态实证）：沉浸岛机制、canExpanded 结构禁用、状态栏媒体图标缺失根因。

# 横屏单岛问题分析（第二个岛不可见 / 不可点 / 状态栏无音乐图标）

> 分析对象：HyperOS 超级岛（MIUISystemUIPlugin.apk + MiuiSystemUI.apk）
> 反编译产物：`capture\jadx_plugin_pkg\sources\`（6882 java）、`capture\jadx_sui_pkg\sources\`（31158 java）
> 参考实现：`_hi\HyperIsland-main`（libxposed 模块，已有可用 hook 先例）
> 标注约定：【实证】= 代码/资源可直接读到；【推断】= 由实证代码推出但未跑；【未真机验证】= 无真机（`adb devices` 为空），运行时行为未验证。

---

## 0. 结论速览

| 问题 | 结论 | 证据等级 |
|---|---|---|
| **Q1 横屏显示策略** | 系统原生**没有**「横屏 → 强制单岛」的开关。横屏真正的机制是**沉浸岛（immerse island）**：`横屏 && topAppImmerse && 包名不在 immerse_island_high_priority_apps(5 个)` → `showImmerseIsland()` 返回 true → 岛进入沉浸态 + **5 秒后 `collapseImmerseIslands()` 把大岛和小岛一起折叠成 Hidden** → `smallIslandStateHandler.getCurrent()` 变为 null → `computeIslandRegion()` 走 `computeBigIslandOnlyRegion()` → 物理上只剩一个岛。音乐包不在 5 包豁免里，视频/音乐都会被卷进去。 | 【实证】+【未真机验证】 |
| **Q2 为什么打不开第二个岛** | **不是「有区域但事件被吞」，是「没有可点的对象 + 可展开能力被结构性禁用」**。三重叠加：(a) `DynamicIslandTouchInteractor.onInterceptTouchEvent` 用小岛 state 是否存在判定命中，小岛被折叠后 `getCurrent()==null` → `downInSmallIsland=false`，点击落空；(b) `DynamicIslandParams.canExpanded()` 实现为 `expanded && !showImmerseIsland`，沉浸态**恒不可展开**；(c) `updateTouchRegion()` 在 `statusBarDisappearance || !showNotificationIcons || bouncerShowing` 且无展开岛时把整个可点区域设为 `NON_INTERACTIVE_REGION`（空 Region）。 | 【实证】+【未真机验证】 |
| **Q3 状态栏无音乐图标** | **主因是「音乐通知根本不是焦点通知」，跟横屏/沉浸无关。** `FocusUtils.showOnStatusBar()`（`FocusUtils.java:74-90`）第一道门槛就是 `if (!mIsFocusNotification) return false;`，第二道是 `ticker 空 && rvBar 为 null → false`。音乐播放器发的是 `MediaStyle` 通知，extras 里既无 `miui.focus.isFocus` 也无 `miui.focus.rv` → `isFocusNotification()==false` → **永远进不了 `mStatusBarFocusNotifications`**。横屏只叠加了第二个现象（视频焦点通知占岛 + 音乐岛被沉浸折叠，导致「岛里也看不到」）。另有独立候选通道：`com.miui.player` 不在主 APK `config_media_whitelist(20)` 里 → 不走 `canConvert2SystemMediaNotification` → 其 `statusBarIcon` 可能为 null → 被 `toIconInfo()` 丢弃（待真机）。 | 【实证】主因 +【推断】候选 |

---

## 1. 关键类与方法地图

| # | 类全名 | 方法 | 作用 | private? | 文件:行号 |
|---|---|---|---|---|---|
| 1 | `miui.systemui.dynamicisland.event.DynamicIslandEventCoordinator` | `computeIslandRegion()Landroid/graphics/Region;` | 计算「岛区域」（供主 APK 算状态栏岛宽），单岛/双岛总闸 | ✅ private final | `DynamicIslandEventCoordinator.java:830` |
| 2 | 同上 | `computeBigIslandOnlyRegion()Landroid/graphics/Region;` | **只要大岛**的区域 | ✅ private final | `:775` |
| 3 | 同上 | `computeBigWithSmallRegion(ContentView,ContentView)Region` | **大岛 + 小岛**合并区域 | ✅ private final | `:797` |
| 4 | 同上 | `computeTempShowRegion()` | 临时岛（tempShow）区域 | ✅ private final | `:852` |
| 5 | 同上 | `getSmallBigIslandRegion()` | **触摸命中**用的「大+小」区域 | ✅ private final | `:1035` |
| 6 | 同上 | `updateTouchRegion()` | 汇总并发布 `touchRegion`（真正决定能不能点） | public final | `:2791` |
| 7 | 同上 | `isTempHidden(DynamicIslandContentView)Z` | 单个岛是否被临时隐藏（转调 WindowState） | public final | `:2316` |
| 8 | 同上 | `hasSmallIsland()Z` | 是否存在可见小岛 | public final | `:2277` |
| 9 | 同上 | `isBigOrSmallIsland(ContentView)Z` | 该 View 是否占据大岛或小岛槽位 | public final | `:2293` |
| 10 | `miui.systemui.dynamicisland.window.DynamicIslandWindowView` | `showImmerseIsland(ZLcom/android/systemui/plugins/miui/dynamicisland/DynamicIslandData;)Z` | **横屏沉浸判定总闸（核心）** | ✅ private final | `:2328`（方法头 `:2328-2341`） |
| 11 | 同上 | `handleAfterDispatch(ContentView,DynamicIslandParams)` | 沉浸态副作用：`contentView.showImmerseIsland()` + 5s 自动折叠 | ✅ private final | `:1784-1812`（关键 `:1787-1796`） |
| 12 | 同上 | `isHighPriorityApp(String)Z` | 5 包豁免白名单判定 | ✅ private final | `:2032-2034` |
| 13 | 同上 | `isExcludeWindowState()Z` | 分屏/HiPlay/锁屏时排除沉浸 | ✅ private final | `:2027-2030` |
| 14 | 同上 | `getImmerseIslandHighPriorityApps()` | 读 `R.array.immerse_island_high_priority_apps` | ✅ private final | `:1755-1757` |
| 15 | 同上 | `DynamicIslandParams.canExpanded()Z` | `return expanded && !showImmerseIsland;` **不可展开的直接原因** | public final | `:3894-3896` |
| 16 | 同上 | `canExpanded(Z,View,String)Z` | 再叠加锁屏/通知面板/HiPlay/展开 View 判定 | public final | `:2540-2561` |
| 17 | 同上 | `updateExpanded(ContentView,DynamicIslandParams)` | 把 canExpanded 写进 state | ✅ private final | `:2396-2403` |
| 18 | 同上 | `immerseIslandStateChange(Z)V` | 把沉浸态广播给主 APK | public final | `:3155-3164` |
| 19 | 同上 | `collapseImmerseIslands()` | 折叠所有沉浸岛（大+小一起） | public final | `:2683-2694` |
| 20 | 同上 | `requestHasIsland(String)` | 查询某包是否占用岛（Q3 用） | public final | `:3504-3511` |
| 21 | `miui.systemui.dynamicisland.window.DynamicIslandWindowViewController` | `applyTempHidden(ZZ)V` | 横屏 + 沉浸 + 通知面板 → debounce 500ms 再恢复 | ✅ private final | `:1957-1976` |
| 22 | 同上 | `setTopAppImmerse(Bundle)` | 写 `topAppImmerse` | ✅ private final | `:2648-2652` |
| 23 | 同上 | `handleDynamicIsland(Bundle)` | 插件总入口（switch by action_key） | public | `:3084` |
| 24 | 同上 | `canEnterAppState(ContentView)Z` | 全屏白名单/业务豁免 | public final | `:2845-2856` |
| 25 | `miui.systemui.dynamicisland.window.DynamicIslandWindowState` | `isAdaptDesktopAnimation(Context)Z` | 横屏 && !分屏 && !tablet → 适配桌面动画 | public final | `:375-378` |
| 26 | 同上 | `getTopAppImmerse()Z` / `setTopAppImmerse(Z)` | 顶层应用是否全屏沉浸 | public / public | `:360-362` / `:579-583` |
| 27 | 同上 | `showImmerseIsland()Ljava/lang/Runnable;` | **注意：返回 Runnable，是调度器，不是判定** | public final | `:593-607` |
| 28 | 同上 | `isShowImmerseIsland()Z` | 沉浸岛是否在显示（无参版） | public final | `:623-625` |
| 29 | 同上 | `isShowImmerseIsland(Runnable)Z` | 某个 closer 是否仍注册 | public final | `:392-395` |
| 30 | 同上 | `collapseImmerseIslands()V` | 清 closerList + `_immerseIslandShow=false` | public final | `:224-230` |
| 31 | 同上 | `canSwipe()Z` | 状态栏消失/沉浸态时的滑动能力 | public final | `:220-222` |
| 32 | 同上 | `isTempHidden(DynamicIslandBaseContentView)Z` | 转调 `isTempHidden(Integer)` | public final | `:431-434` |
| 33 | 同上 | `isTempHidden(Integer)Z` | 转调 `DynamicIslandWindowStateExtKt.isTempHiddenExt` | public final | `:627-629` |
| 34 | 同上 | `TempHiddenType`（枚举 12 值） | 临时隐藏原因 | — | `:89-129` |
| 35 | `miui.systemui.dynamicisland.window.ext.DynamicIslandWindowStateExtKt` | `isTempHiddenExt(WindowState,Integer)Z` | 手机/平板分叉 | static | `:19-30` |
| 36 | 同上 | `isTempHiddenPhoneExt(...)` | 手机端：`tempHidden` 值的合成判定 | private static | `:32-37` |
| 37 | 同上 | `isTempHiddenTabletExt(...)` | 平板端 | private static | `:39-44` |
| 38 | `miui.systemui.dynamicisland.DynamicIslandWindowState$tempHidden$2$1` | `invokeSuspend` | `tempHidden = X \|\| (screenLocked && !showNotificationIcons)` | — | `:28-39` |
| 39 | `miui.systemui.dynamicisland.touch.domain.interactor.DynamicIslandTouchInteractor` | `onInterceptTouchEvent(MotionEvent,String)Boolean` | **触摸命中判定（Q2 核心）** | private final | `:264-435`（关键 `:294-315`） |
| 40 | 同上 | `performClick()` | 按 `downIn*` 分发点击 | public final | `:474-504` |
| 41 | `miui.systemui.dynamicisland.window.domain.interactor.DynamicIslandTouchRegionInteractor` | `getWindowViewTouchRegion()` | 窗口 touchableRegion 流 | public final | `:291-293` |
| 42 | 同上 | `mergeTouchRegions(Region...)` | UNION 合并 | public final | `:275-281` |
| 43 | `...DynamicIslandTouchRegionInteractor$windowViewTouchRegion$2$1` | `invokeSuspend` | `isFreeform ? (region.isEmpty()? fullscreen : merge) : region2` | — | `:41-51` |
| 44 | `miui.systemui.dynamicisland.window.DynamicIslandWindowView$DynamicIslandParams` | 构造 / `canExpanded` | 每次 add/update 都重算沉浸判定 | — | `:3863-3870` / `:3894` |
| 45 | `miui.systemui.dynamicisland.event.IslandTempHiddenEventCoordinator` | `handleAppEvent` | tempHidden 变化 → 折叠展开岛 + `setTempHide` | public | `:38-115` |
| 46 | `miui.systemui.dynamicisland.event.EventCoordinator` | `setTempHide(Z,Event,ArrayList)` | 决定大/小/隐藏/小窗各槽位去留 | public final | `:246-340+` |
| 47 | `miui.systemui.dynamicisland.event.CollapseEventCoordinator` | `handleAppEvent` → `CollapseImmerseIsland` 分支 | **把大岛和小岛一起 addState（折叠）** | public | `:39-51` |
| 48 | `miui.systemui.dynamicisland.window.content.DynamicIslandContentView` | `showImmerseIsland()V` | 把 closer 注册进 WindowState | public final | `:1584-1590` |
| 49 | 同上 | `isShowImmerseIsland()Z` | 查 closer 是否仍注册 | public | `:1139-1149` |
| 50 | 同上 | `closeImmerseIsland()V` | 注销 closer | public final | `:923-931` |
| 51 | `miui.systemui.dynamicisland.window.content.DynamicIslandBaseContentView` | `isShowImmerseIsland()Z` | 基类默认 false | public | `:1399-1401` |
| 52 | `miui.systemui.dynamicisland.window.DynamicIslandSafeguardsController` | `delayCollapsedImmerseIsland(long)` | 5 秒后 `collapseImmerseIslands()` | public final | `:126-133`（回调 `:91-95`） |
| 53 | `miui.systemui.controlcenter.ConfigUtils` | `isLandscape(Context)Z` | `configuration.orientation == 2`（无 tablet 例外） | public final | `:50-53` |
| 54 | `miui.systemui.notification.NotificationSettingsManager` | `mediaIslandSupportMiniWindow(String)Z` | 音乐小窗白名单（10 包） | public | `:149-151` |
| 55 | 同上 | `isDynamicIslandMiniWindowBlackList(String)Z` | 小窗活动黑名单（4 包） | public | `:141-143` |
| 56 | `miui.systemui.util.CommonUtils` | `getIS_TABLET()Z` | `Build.IS_TABLET` 静态值 | public final | `:567-569`（初始化 `:136-138`） |
| 57 | `com.android.systemui.statusbar.notification.utils.FocusUtils` | `showOnStatusBar(ExpandedNotification)Z` | 焦点通知是否进状态栏（ticker/rvBar 非空） | public static | `:75-89` |
| 58 | 同上 | `isFocusNotification(Notification)Z` | `miui.focus.isFocus \|\| miui.focus.rv instanceof RemoteViews` | public static | `:59-69` |
| 59 | `com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel$icons$1` | `invokeSuspend` | **唯一「因岛存在而剔除状态栏图标」的点** | package | `:41-83`（关键 `:67`） |
| 60 | `com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewDataKt` | `toIconInfo(model, Icon)` | `statusBarIcon==null → 返回 null`（图标被丢弃） | public static | `:20-32` |
| 61 | `com.android.systemui.statusbar.notification.focus.FocusCoordinator` | `mStatusBarFocusNotifications` 维护 | 焦点通知状态栏集合（只喂 dump/AOD/listener） | public | `:158-164`、`:266-280` |
| 62 | `com.android.systemui.statusbar.notification.interruption.NotificationInterruptStateProviderImplInjectorImpl` | `setTopAppHidesStatusBar(Z)` | **发 `action_set_top_app_immerse`**（topAppImmerse 唯一来源） | public | `:112-125` |
| 63 | `com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderInjector` | `hideNotificationIconArea(Z)` / `showNotificationIconArea(Z)` | 状态栏通知图标区显隐 | public final | `:536` / `:704-707` |
| 64 | `com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel` | 构造 | `areNotificationIconsEnabled = (131072&i)==0` | public | `:17-28` |

---

## 2. Q1：横屏显示策略

### 2.1 `computeIslandRegion()` 的完整逻辑【实证】

`capture\jadx_plugin_pkg\sources\miui\systemui\dynamicisland\event\DynamicIslandEventCoordinator.java:830-850`：

```java
830: private final Region computeIslandRegion() {
831:     boolean z2 = false;
832:     boolean z3 = (this.bigIslandStateHandler.getCurrent() == null
833:             || this.dynamicIslandWindowState.isTempHidden(this.bigIslandStateHandler.getCurrent())) ? false : true;
834:     if (this.bigIslandStateHandler.getCurrentTempShow() != null && CommonUtils.INSTANCE.getIS_TABLET()) {
835:         z2 = true;
836:     }
837:     if (this.bigIslandStateHandler.getCurrentTempShow() != null && !CommonUtils.INSTANCE.getIS_TABLET()) {
838:         return computeTempShowRegion();
839:     }
840:     if (!z3 && !z2) {
841:         return new Region();
842:     }
843:     if (this.smallIslandStateHandler.getCurrent() == null
844:             || this.dynamicIslandWindowState.isTempHidden(this.smallIslandStateHandler.getCurrent())) {
845:         return computeBigIslandOnlyRegion();
846:     }
847:     DynamicIslandContentView current = this.bigIslandStateHandler.getCurrent();
848:     l.c(current);
849:     DynamicIslandContentView current2 = this.smallIslandStateHandler.getCurrent();
850:     return computeBigWithSmallRegion(current, current2);   // ← 只有两个条件都过才双岛
851: }
```

> 注意：`z3`/`z2` 行号以源码 `:832-841` 为准，上表 `:830` 为方法头。

**关键点**：单岛的唯一机械原因是第 843 行 —— `smallIslandStateHandler.getCurrent() == null` **或** `isTempHidden(small)`。注意这不是「横屏判断」，横屏只是通过沉浸链**间接**把小岛清空/隐藏掉。

### 2.2 `computeBigIslandOnlyRegion()` vs `computeBigWithSmallRegion()`【实证】

`DynamicIslandEventCoordinator.java:775-795`：

```java
775: private final Region computeBigIslandOnlyRegion() {
776:     Region bigIslandRegion;
777:     if (CommonUtils.INSTANCE.getIS_TABLET()) {
778:         DynamicIslandContentView current = this.bigIslandStateHandler.getCurrent();
779:         if (current != null) {
780:             Region region = this.dynamicIslandWindowState.isTempHidden(current) ? new Region() : getBigIslandRegion(current);
781:             if (region != null) { return region; }
782:         }
783:         return new Region();
784:     }
785:     if (this.bigIslandStateHandler.getCurrentTempShow() != null) {
786:         DynamicIslandContentView currentTempShow = this.bigIslandStateHandler.getCurrentTempShow();
787:         if (!((currentTempShow != null ? currentTempShow.getState() : null) instanceof DynamicIslandState.Deleted)) {
788:             return getBigIslandRegion(this.bigIslandStateHandler.getCurrentTempShow());
789:         }
790:     }
791:     DynamicIslandContentView current2 = this.bigIslandStateHandler.getCurrent();
792:     return (current2 == null || (bigIslandRegion = getBigIslandRegion(current2)) == null) ? new Region() : bigIslandRegion;
793: }
```

`DynamicIslandEventCoordinator.java:797-808`（双岛区域 → **只算 x 范围，不含小岛独立命中判定**）：

```java
797: private final Region computeBigWithSmallRegion(DynamicIslandContentView c1, DynamicIslandContentView c2) {
798:     Region region = new Region();
799:     if (CommonUtils.isLayoutRtl(this.ctx)) {
800:         int smallIslandViewWidth = c2.getSmallIslandViewWidth();
801:         int space = c1.getSpace();
802:         int smallXInRtl = getSmallXInRtl();
803:         region.set(smallXInRtl, c1.getIslandViewMarginTop(),
804:                     DynamicIslandBaseContentView.getCurrentBigIslandWidth$default(c1, null, 1, null) + space + smallXInRtl + smallIslandViewWidth,
805:                     c1.getIslandViewHeight() + c1.getIslandViewMarginTop());
806:     } else {
807:         region.set(DynamicIslandBaseContentView.getCurrentBigIslandX$default(c1, null, 1, null),
808:                     c1.getIslandViewMarginTop(),
809:                     c2.getSmallIslandViewWidth() + c1.getSpace()
810:                         + DynamicIslandBaseContentView.getCurrentBigIslandWidth$default(c1, null, 1, null)
811:                         + DynamicIslandBaseContentView.getCurrentBigIslandX$default(c1, null, 1, null),
812:                     c1.getIslandViewHeight() + c1.getIslandViewMarginTop());
813:     }
814:     return region;
815: }
```

### 2.3 谁调用 `computeIslandRegion()`（全部调用点）【实证】

grep 全插件包，`computeIslandRegion` 只出现在 `DynamicIslandEventCoordinator.java`：

| 行 | 代码 | 位置 |
|---|---|---|
| `:830` | `private final Region computeIslandRegion() {` | 定义 |
| `:837` / `:843` / `:849` | `computeTempShowRegion()` / `computeBigIslandOnlyRegion()` / `computeBigWithSmallRegion(...)` | 方法内部 |
| **`:1124`** | `((b0) this._islandRegion).i(computeIslandRegion());` | **唯一外部写入点**，位于 `handleAnimScheduled(boolean,boolean,ContentView)`（`:1108-1129`） |

```java
1118: updateTouchRegion();
1119: if (CommonUtils.isFlipDevice() && CommonUtils.isTinyScreen(this.ctx, true)) {
1120:     ((b0) this._islandRegion).i(computeFlipScreenRegion());
1121:     ((b0) this._expandedViewRegion).i(new Region());
1122:     return;
1123: }
1124: ((b0) this._islandRegion).i(computeIslandRegion());     // ← 唯一
1125: ((b0) this._expandedViewRegion).i(computeExpandedViewRegion());
```

**`islandRegion` 的下游**【实证】：`DynamicIslandWindowView.java:511-548`，`initEventCoordinator()` 里 collect：

```java
517: if (eventCoordinator == null || (islandRegion = eventCoordinator.getIslandRegion()) == null) {
525:     Log.e(DynamicIslandWindowView.TAG, "islandRegion " + region + " " + zIsToScreenLockNoAnimation);
527:     bundle.putString(DynamicIslandConstants.ACTION_KEY, DynamicIslandConstants.ACTION_BACK_ISLAND_WIDTH_CHANGED);
529:     bundle.putParcelable(DynamicIslandConstants.EXTRA_BACK_ISLAND_REGION, region);
532:     dynamicIslandViewChangedListener.onIslandViewChanged(bundle);
```

→ 跨进程回给 **主 APK**（`com.android.systemui`）用于**状态栏岛宽/时钟让位**（`StatusBarIslandControllerImpl.islandStateHandler.islandRect` → `IslandMonitor.NotificationContainerIslandMonitor.updateContainerSize`，见 `IslandMonitor.java:226-259`）。
主 APK 侧唯一显式出现该 action 的位置是初始化清空：`DynamicIslandPluginController$$ExternalSyntheticLambda0.java:38-41`（`putParcelable("extra_back_island_region", new Region())`）。

> ⚠ **重要区分**【实证】：**触摸命中区**用的不是 `islandRegion`，而是 `touchRegion`（`updateTouchRegion()` @ `:2791` + `getSmallBigIslandRegion()` @ `:1035`）。`computeIslandRegion()` 影响的是「状态栏让位/岛宽」，不是「能不能点」。Q2 见 §3。

### 2.4 系统原生有没有「横屏 → 强制单岛」

**没有。** 全插件包 grep `ORIENTATION_LANDSCAPE|isLandscape|isLandscapeMode` 的**业务命中只有 4 处**（其余是 `androidx`/`miuix`/音量条/控制中心/埋点，与岛无关）：

| 文件:行号 | 代码 | 与岛的因果 |
|---|---|---|
| `DynamicIslandWindowState.java:377` | `return (!ConfigUtils.INSTANCE.isLandscape(context) \|\| screenPinning \|\| CommonUtils.INSTANCE.getIS_TABLET()) ? false : true;` （`isAdaptDesktopAnimation`） | 只是「横屏时用桌面动画参数」，**不影响岛数量** |
| `DynamicIslandWindowView.java:2334` | `if (configUtils.isLandscape(context) && windowState.getTopAppImmerse() && !isHighPriorityApp(getSourcePkgName(dynamicIslandData))) { return true; }` | **★ 核心：横屏沉浸判定** |
| `DynamicIslandWindowViewController.java:1963` | `if (configUtils.isLandscape(context) && windowState.getTopAppImmerse() && tempHiddenType == NOTIFICATION_APPEARANCE && !controlCenterExpanded) { ... debounceShow(); return; }` | 横屏时**延迟 500ms 才恢复**岛 |
| `PhoneDynamicIslandAnimationDelegateHelper.java:325/402` | `orientation != 1 && ... isShowImmerseIsland()` / `orientation == 1 \|\| (... && !isShowImmerseIsland())` | 沉浸态的动画定位参数 |

`ConfigUtils.isLandscape` 本体（`controlcenter\ConfigUtils.java:50-53`）：

```java
public final boolean isLandscape(Context context) {
    l.f(context, "<this>");
    return context.getResources().getConfiguration().orientation == 2;
}
```
→ **纯 `configuration.orientation == 2`，没有任何 tablet/机型例外。**

### 2.5 `IS_TABLET` 的作用；横屏手机 vs 平板

- `CommonUtils.java:136-138`：`boolean z2 = Build.IS_TABLET; IS_TABLET = z2; USING_LARGE_SCREEN = z2;` → **编译期/系统属性静态值**，横屏手机**永远是 false**。【实证】
- `ConfigUtils.isLandscape` 不看 `IS_TABLET`（§2.4）。【实证】
- `IS_TABLET` 只出现在沉浸链路的**豁免**位置：
  - `DynamicIslandWindowView.java:2330`：`... && !CommonUtils.INSTANCE.getIS_TABLET() && !isExcludeWindowState()` → **平板永不进沉浸分支**。
  - `DynamicIslandWindowState.java:377`：平板永不 `isAdaptDesktopAnimation`。
  - `computeBigIslandOnlyRegion():777`：平板用另一套（`isTempHidden ? Region() : getBigIslandRegion`）。
  - `computeIslandRegion():834/837`：平板走 `z2` 分支，手机走「tempShow 直接返回」。
  - `canSwipe():221`：`... && !CommonUtils.INSTANCE.getIS_TABLET()`。
- **结论**：横屏手机 = `IS_TABLET=false` → **完整吃满沉浸逻辑**；平板 = 免疫。所以「横屏手机」正好是最坏情况。【实证 + 推断】

### 2.6 胶囊（第二个岛）的可见性由谁控制

插件里**没有 `capsule` / `miniIsland` / `MiniIsland` 类名**（grep 无业务命中），"小岛"统一叫 **small island**，其可见性由 4 层决定：

1. **槽位状态**：`smallIslandStateHandler.getCurrent()`（`StateHandler.setCurrent` @ `StateHandler.java:363-365`）。被置 null 的 6 个路径【实证，grep `getSmallIslandStateHandler().setCurrent(null)`】：
   | 文件:行号 | 触发场景 |
   |---|---|
   | `AppEventCoordinator.java:136` | 应用进入 App 态 |
   | `ClickEventCoordinator.java:73` | 点击岛（切到 expanded） |
   | `DeletedEventCoordinator.java:277` | 岛被删除 |
   | `MiniWindowEventCoordinator.java:111` | 进小窗 |
   | `SwipeEventCoordinator.java:177` | 横向滑动 |
   | `UpdateEventCoordinator.java:181` | 更新事件 |
2. **tempHidden**：`WindowState.isTempHidden(view)` → `isTempHiddenExt`（`ext\DynamicIslandWindowStateExtKt.java:19-44`）：
   ```java
   26: if ((!dynamicIslandWindowState.getTempHidden().getValue() && statusBarViewShowing)
   27:     || (screenPinning && !screenLockedChange && !isShowOnceIsland)) { z2 = false; }
   29: return IS_TABLET ? isTempHiddenTabletExt(this, z3, z2) : isTempHiddenPhoneExt(this, num, z3, z2);
   32: private static final boolean isTempHiddenPhoneExt(..., Integer num, boolean z2, boolean z3) {
   33:     if (!bouncerShowing || num == null || num.intValue() != 0 || screenPinning) {
   34:         return z3 && (!isDeviceInteractive || bouncerShowing || z2);
   35:     }
   36:     return false;
   37: }
   ```
   `tempHidden` 流的合成：`DynamicIslandWindowState$tempHidden$2$1.java:38` →
   `return z2 || (z4 && !z3)`，日志 `:37` 打印 `tempHiddenResult / showNotificationIcons` → 即 **`tempHidden = (通知面板/锁屏/桌面动画/bouncer/分屏/HiPlay 任一) || (screenLocked && !showNotificationIcons)`**。【实证】
3. **折叠事件**：`CollapseImmerseIsland` 分支把大岛**和小岛**一起 `addState`（折叠）——`CollapseEventCoordinator.java:39-51`：
   ```java
   40: DynamicIslandContentView current = getBigIslandStateHandler().getCurrent();
   41: if (current != null) {
   42:     StateHandler.addState$default(getBigIslandStateHandler(), current, null, 2, null);
   43:     Log.i(TAG_DEBUG_EVENT, "collapse immerse big island");
   44: }
   45: DynamicIslandContentView current2 = getSmallIslandStateHandler().getCurrent();
   46: if (current2 != null) {
   47:     StateHandler.addState$default(getSmallIslandStateHandler(), current2, null, 2, null);
   48:     Log.i(TAG_DEBUG_EVENT, "collapse immerse small island");   // ★ 小岛被一起折叠
   49: }
   50: getStateHandler().stop();
   ```
4. **动画层**：`DynamicIslandAnimationDelegate` 的 `getHiddenAnimState*` 等按 `properties==0` / `IS_TABLET` 分叉（`:5081-5082`、`:6288`、`:6401`、`:6412`）。

### 2.7 结论（Q1）

**横屏不是「只允许一个岛」，而是「沉浸岛机制把小岛一起折叠掉了」。** 完整链【实证 + 未真机验证】：

```
【触发条件】横屏(ConfigUtils.isLandscape) && 顶层应用隐藏状态栏(topAppImmerse)
            && 包名 ∉ immerse_island_high_priority_apps(5 个)      [WindowView.java:2334]
   ↓
DynamicIslandWindowView.showImmerseIsland(z2, data) 返回 true      [WindowView.java:2328-2341]
   ↓  两个构造点都调它（每次 add / update 都重判）
DynamicIslandParams.showImmerseIsland = true                       [WindowView.java:295]、[:1189]
   ↓
handleAfterDispatch(...)                                          [WindowView.java:1787-1796]
   ├─ isBigOrSmallIsland(contentView) 为 true 才继续               [:1789]
   ├─ dynamicIslandContentView.showImmerseIsland()                 [:1793]
   │     → DynamicIslandContentView.showImmerseIsland()            [ContentView.java:1584-1590]
   │     → WindowState.showImmerseIsland() 返回 closer             [WindowState.java:593-607]
   │     → immerseIslandCloserList.add(closer); _immerseIslandShow = TRUE
   └─ safeguardsController.delayCollapsedImmerseIsland(5L)         [:1794]
         → 5 秒后 DynamicIslandWindowView.collapseImmerseIslands()  [Safeguards:91-95]
         → WindowState.collapseImmerseIslands()                    [WindowState.java:224-230]
         → dispatchEvent CollapseImmerseIsland                     [WindowView.java:2683-2694]
         → CollapseEventCoordinator 把「大岛 + 小岛」都 addState     [CollapseEventCoordinator:39-51]
   ↓
smallIslandStateHandler.getCurrent() → null
   ↓
computeIslandRegion() 走 computeBigIslandOnlyRegion()              [Coordinator.java:843-845]
   ↓
islandRegion 只含大岛 → 状态栏按「单岛宽度」让位
   ↓
【旁路】applyTempHidden 横屏 debounce 500ms 再恢复                 [ViewController.java:1963-1968]
   → 沉浸状态持续 → 恢复后 5s 又被折叠，形成「亮一下就没了」的观感
```

> 用户描述「另外一个缩小成胶囊的就看不见」，对应的就是**小岛被折叠成 Hidden 槽位**（不是画成胶囊藏起来）。

---

## 3. Q2：为什么横屏时打不开第二个岛

### 3.1 Region 的消费方（touch 命中判定链路）

**有两条完全独立的 Region 通道**（这是最容易搞混的地方）【实证】：

| 通道 | 生产 | 消费 | 用途 |
|---|---|---|---|
| **A. islandRegion** | `computeIslandRegion()` @ `:830` → `_islandRegion` @ `:1124` | `DynamicIslandWindowView$initEventCoordinator$1$1.emit` @ `WindowView.java:517-538` → bundle `action_back_island_width_changed` / `extra_back_island_region` | **跨进程给主 APK**，算状态栏时钟/图标让位宽度（`IslandMonitor`） |
| **B. touchRegion** | `updateTouchRegion()` @ `:2791` → `mergeTouchRegions(getExpandedIslandRegion(), getSmallBigIslandRegion())` @ `:2800-2802` → `_touchRegion` @ `:2821` | ① `DynamicIslandTouchRegionInteractor$windowViewTouchRegion$2` → `windowViewTouchRegion` → `internalInsetsInfo.touchableRegion.set(...)`（`DynamicIslandTouchRegionInteractor.java:199`，`setTouchableInsets(3)` @ `:198`）② `DynamicIslandWindowView.maybeCollapseExpand` @ `:3219`（`region.contains(i2,i3)`） | **窗口触摸热区（真正决定能不能点）** |

`DynamicIslandTouchRegionInteractor` 的关键代码【实证】：

```java
// DynamicIslandTouchRegionInteractor.java:193-201
194: public final Object emit(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo, d dVar) {
198:     internalInsetsInfo.setTouchableInsets(3);                       // TOUCHABLE_INSETS_REGION
199:     internalInsetsInfo.touchableRegion.set((Region) ...getWindowViewTouchRegion().getValue());
```

```java
// ...windowViewTouchRegion$2$1.invokeSuspend  :41-51
50: return z2 ? region.isEmpty() ? this.this$0.getFullscreenRegion() : this.this$0.mergeTouchRegions(region, region2) : region2;
// z2 = isFreeformAnimRunning；region = freeformAnimRegion；region2 = touchRegion
```

### 3.2 横屏时 Region 里有什么

`updateTouchRegion()`（`:2791-2823`）的判定顺序【实证】：

```java
2795: boolean zBooleanValue  = windowState.getNotificationAppearance();                       // 通知面板
2796: boolean z2 = windowState.getStatusBarDisappearance()
2797:              || !windowState.getShowNotificationIcons() || windowState.getBouncerShowing();  // ★ 三合一
2797: boolean zBooleanValue2 = windowState.getControlCenterExpanded();
2798: boolean zBooleanValue3 = windowState.getScreenPinning();
2799: boolean zBooleanValue4 = windowState.isSuperSaveMode();
2800: Region expandedIslandRegion = getExpandedIslandRegion();
2801: Region smallBigIslandRegion = getSmallBigIslandRegion();     // ← 大岛 + 小岛（含小岛宽度）
2802: Region regionMergeTouchRegions = mergeTouchRegions(expandedIslandRegion, smallBigIslandRegion);
2803: if (zBooleanValue && !zBooleanValue2) {                      // 通知面板出现且非控制中心
2804:     regionMergeTouchRegions = NON_INTERACTIVE_REGION;        // ★ 空 Region
2805:     if (expanded current != null && state.tempShow && !IS_TABLET) regionMergeTouchRegions = expandedIslandRegion;
2808: }
2809: if (z2 && !zBooleanValue3 && !zBooleanValue4) {               // 状态栏消失 / 关通知图标 / bouncer
2810:     regionMergeTouchRegions = expanded current != null ? expandedIslandRegion
2811:                             : windowState.isShowImmerseIsland() ? smallBigIslandRegion
2812:                             : NON_INTERACTIVE_REGION;        // ★★ 空 Region，整窗不可点
2813: }
2814: if (this.windowView.hasNoActiveDynamicIsland()) regionMergeTouchRegions = NON_INTERACTIVE_REGION;
2815: if (regionMergeTouchRegions.isEmpty() && hasTempShow()) regionMergeTouchRegions = smallBigIslandRegion;
```

**横屏 + 全屏视频时**：`topAppImmerse=true` 来自 `setTopAppHidesStatusBar`，但**这不等于** `statusBarDisappearance`（后者由 `statusBarAppearance(boolean)` @ `:2654-2657` 写，来源 `action_set_status_bar_window_visible` / `ACTION_IMMERSIVE_STATUS_INSETS`）。所以【推断】：
- 若状态栏仍显示 → 走 `:2802` 的 merge，`smallBigIslandRegion` **包含小岛宽度**（`getSmallBigIslandRegion():1046-1049` 用 `createBigIslandRegion(current2, current, islandMaxWidth)`，其中 `current` 是小岛 view，`smallIslandViewWidth` 被并进 x 范围，见 `:864`、`:867`）→ **区域是有的**。
- 若状态栏消失（沉浸全屏）→ `:2810-2812`：无展开岛 + `isShowImmerseIsland()` 为 true → 仍是 `smallBigIslandRegion`；若 `isShowImmerseIsland()` 为 false（5s 后已折叠）→ **`NON_INTERACTIVE_REGION`（空）→ 整个岛窗都不可点**。

### 3.3 是「无区域」还是「事件被吞」

**两层都存在，但主因是第二层（无对象 / 不可展开），不是事件被吞。**【实证】

**第 1 层：hit-test 依赖「小岛 state 是否存在」，而不是「小岛几何是否在区域内」** —— `DynamicIslandTouchInteractor.java:284-315`：

```java
284: DynamicIslandContentView current3 = ((SmallIslandStateHandler) this.smallIslandStateHandler.get()).getCurrent();
296: if (current == null || current3 == null) {
297:     zInRect = false;                                  // ★ 小岛 state 为 null → 直接判不中
298: } else {
299:     zInRect = TouchEvent.Companion.inRect(motionEvent, current3.getSmallIslandRect(
                    CommonUtils.isLayoutRtl(this.context)
                        ? (getCurrentBigIslandX$default(current,...) - current.getSpace()) - current.getSmallIslandViewWidth()
                        : current.getSpace() + getCurrentBigIslandWidth$default(current,...) + getCurrentBigIslandX$default(current,...)));
300: }
301: this.downInSmallIsland = zInRect;
```

→ 小岛被折叠后 `current3 == null` → `downInSmallIsland` 恒 false → `performClick()`（`:500-503`）与 `performLongClick()`（`:527-529`）都不会命中 → **点击落空（没有响应，不是被吞）**。

**第 2 层：即使点到大岛，也「不可展开」** —— `DynamicIslandWindowView$DynamicIslandParams.canExpanded()` @ `:3894-3896`：

```java
3894: public final boolean canExpanded() {
3895:     return this.expanded && !this.showImmerseIsland;     // ★ 沉浸态恒不可展开
3896: }
```

`updateExpanded()` @ `:2396-2403` 与 `handleInitState()` @ `:1866-1869` 都把它写进 state：

```java
2397: boolean z2 = dynamicIslandParams.canExpanded() && !dynamicIslandContentView.isShowImmerseIsland();
2402: state.setExpanded(canExpanded(z2, dynamicIslandParams.getIslandData().getView(), dynamicIslandParams.getIslandData().getKey()));
```

`canExpanded(Z,View,String)` @ `:2540-2561` 再叠加：`notificationAppearance`、`screenLocked`、`controlCenterExpanded`、`miPlayShow`、`view != null`。

**第 3 层：窗口热区可能直接为空**（§3.2 的 `:2812` `NON_INTERACTIVE_REGION`）。

### 3.4 结论（Q2）

**是「没有可点击对象 + 可展开能力被结构性禁用」，不是「有区域但事件被吞」。** 精确排序【实证 + 推断】：

1. 【主因-实证】`showImmerseIsland==true` → `canExpanded()` 恒 false（`:3895`）→ 大岛点了也展不开 → 用户感知「打不开第二个岛」。
2. 【主因-实证】沉浸 5s 后 `collapseImmerseIslands()` 把小岛一起折叠（`CollapseEventCoordinator:45-49`）→ `smallIslandStateHandler.getCurrent()==null` → `onInterceptTouchEvent` 的 `downInSmallIsland` 恒 false（`:296-298`）→ 小岛**根本没有可点的命中对象**。
3. 【次因-实证】状态栏消失 / 关通知图标 / bouncer 时 `updateTouchRegion()` 可能给出 `NON_INTERACTIVE_REGION`（`:2810-2812`）→ 连大岛都不可点。
4. 【非原因】`computeIslandRegion()` 只影响跨进程的岛宽让位（§3.1 通道 A），**不影响点击**——所以方案 C（只 hook `computeIslandRegion`）治不了「打不开」也不会让岛「看得见」。

---

## 4. Q3：为什么状态栏不显示音乐图标

### 4.1 `FocusUtils.isFocusNotification` / `showOnStatusBar` 的实际实现【实证】

`capture\jadx_sui_pkg\sources\com\android\systemui\statusbar\notification\utils\FocusUtils.java:59-69`：

```java
59: public static boolean isFocusNotification(Notification notification) {
60:     try {
61:         Parcelable parcelable = notification.extras.getParcelable("miui.focus.rv");
62:         if (notification.extras.getBoolean("miui.focus.isFocus")) return true;
65:         return parcelable instanceof RemoteViews;
66:     } catch (Exception unused) { return false; }
69: }
```

`FocusUtils.java:75-89`：

```java
75: public static boolean showOnStatusBar(ExpandedNotification expandedNotification) {
76:     boolean z = expandedNotification.mIsFocusNotification;
77:     if (!z) return false;                                     // ★ 非焦点通知恒 false
80:     String string = "";
82:         string = expandedNotification.getNotification().extras.getString("miui.focus.ticker", "");
84:     } catch (Exception unused) { return false; }
88:     return (TextUtils.isEmpty(string) && ((RemoteViews) extras.getParcelable("miui.focus.rvBar", RemoteViews.class)) == null) ? false : true;
89: }
```

→ 语义：**「焦点通知 && (有 ticker 文本 || 有 rvBar) 」= 应当在状态栏显示**。它只决定「焦点通知是否进状态栏集合」，**不决定普通通知（含媒体通知）的图标去留**。【实证】

`mIsFocusNotification` 的赋值点唯一一处【实证】：`NotificationEntry.java:289`
```java
289: expandedNotification2.mIsFocusNotification = FocusUtils.isFocusNotification(expandedNotification2.getNotification());
```

### 4.2 `mIsFocusNotification` 的全部消费点（全量 grep，按功能分类）

总计 60+ 处，**没有任何一处**做「焦点通知抢占唯一状态栏图标槽位」的逻辑。分类摘要【实证】：

| 类别 | 代表位置 | 作用 |
|---|---|---|
| 通知列表分区 / 提升置顶 | `FocusCoordinator.java:89, :98, :127, :142, :208, :242` | 焦点通知单独 section、promote 到 top-level |
| 焦点集合维护 | `FocusCoordinator.java:158-164, :266-280, :412` | 维护 `mFocusNotifications` / `mAodFocusNotifications` / `mStatusBarFocusNotifications` |
| 展开/折叠策略 | `NotificationUtil.java:226, :334`；`NotifCollection.java:458, :860` | 焦点通知不折叠、不忽略 |
| 锁屏/AOD | `AodFocusControllerV2.java:81, :160, :231`；`KeyguardNotificationController$$...0.java:33` | AOD 显示焦点通知 |
| 视图类型/背景 | `ExpandableNotificationRow.java:2020`；`MiuiNotificationCustomViewWrapper.java:30, :60` | 用 focus 布局 |
| 点击统计 | `NotificationClicker.java:188`、`NotificationStatImpl.java:410` | 埋点 |
| 视觉中断决策 | `VisualInterruptionDecisionProviderImplInjector.java:40, :44, :123, :141` | heads-up 免打扰规则 |
| **状态栏图标剔除** | **`NotificationIconContainerStatusBarViewModel$icons$1.java:67`** | **★ 唯一一处** |

### 4.3 焦点通知是否独占状态栏图标区

**否。** 状态栏图标区是 `NotificationIconContainer`（最多 `mMaxIcons`），焦点通知只是**被额外记录**在两个 Map 里。【实证】

唯一「因岛存在而剔除状态栏图标」的代码 —— `NotificationIconContainerStatusBarViewModel$icons$1.java:58-70`：

```java
58: DynamicIslandPluginController dynamicIslandPluginController = this.$dynamicIslandPluginController;
63: while (i3 < size) {
66:     ActiveNotificationIconModel activeNotificationIconModel = (ActiveNotificationIconModel) obj3;
67:     if (!DynamicFeatureConfig.FEATURE_DYNAMIC_ISLAND
68:             || !activeNotificationIconModel.isFocusNotification
69:             || !Intrinsics.areEqual(dynamicIslandPluginController.requestHasIslandInAppOrMiniWindow(0, activeNotificationIconModel.packageName, ""), Boolean.TRUE)) {
70:         arrayList2.add(obj3);        // 保留图标
71:     }
72: }                                 // 否则：丢弃 → 状态栏不画
```

即：**「焦点通知」且「插件回答该包正占着 App/小窗态的岛」→ 该通知的状态栏图标被剔除**（因为信息已在岛里）。注意判定条件里**没有横屏、没有 immersive、没有 tempHidden**。【实证】

第二条剔除通道：`NotificationIconsViewDataKt.toIconInfo()` @ `:20-23` —— `if (icon == null) return null;`（`statusBarIcon` 为 null 则图标消失）。这条是「模型里没有图标」，不是「被岛挤掉」。

### 4.4 MediaSession 图标的路径【实证】

音乐岛**不走焦点通知**，而是主 APK 直接读 MediaSession 造岛：

`com\android\systemui\statusbar\notification\mediaisland\MiuiIslandMediaControllerImpl.java`：

```java
119: public final void addDynamicIslandView(MiuiIslandMediaViewHolder h1, MiuiIslandMediaViewHolder h2, MediaData mediaData) {
126:     DynamicIslandData dynamicIslandData = new DynamicIslandData();
128:     dynamicIslandData.setExtras(new Bundle());
163:         extras3.putString("miui.pkg.name", mediaData.packageName);        // ← 来源包
167:         extras4.putInt("miui.user.id", mediaData.userId);
170:         extras.putParcelable("miui.pending.intent", mediaData.clickIntent); // ← isMediaApp 判定靠它
172:     JSONObject jSONObject6 = new JSONObject();
173:     jSONObject6.put("islandProperty", 2);                                 // ★ islandProperty = 2
174:     jSONObject6.put("islandPriority", 2);
175:     jSONObject6.put("bigIslandArea", jSONObject);
176:     jSONObject6.put("smallIslandArea", jSONObject4);
181:     dynamicIslandData2.setTickerData(jSONObject6.toString());
196:     dynamicIslandData5.setKey(mediaData.notificationKey);
```

→ 音乐岛 `islandProperty = 2`，不属于「一次性岛（0）」。因此 **§2.7 的沉浸判定会作用于音乐岛**（`:2330` 条件 `properties != 0` 通过）。【实证】

媒体通知本身仍是普通通知（`isMediaNotification`），`mIsFocusNotification` 一般为 false → **§4.3 的剔除逻辑对音乐不生效**。【推断，需真机 `dumpsys notification` 确认该通知 extras 是否有 `miui.focus.rv`】

### 4.5 横屏/全屏视频是否主动隐藏媒体图标

**逐条排除，全部没有直接关系**【实证】：

| 猜测 | 结论 | 依据 |
|---|---|---|
| 横屏 → 隐藏媒体图标 | ✗ 无此代码 | 全包 grep `hideMediaIcon / mediaIcon / MediaIcon` **0 命中** |
| 沉浸模式 → 状态栏不画内容 | ✗ 无此代码 | 沉浸链路只写 `topAppImmerse`，影响的是 `showImmerseIsland` / `applyTempHidden`；状态栏图标区只由 `HomeStatusBarViewBinderInjector.hideNotificationIconArea/showNotificationIconArea`（`:536` / `:704`）控制，其开关是 `applyMiuiNotificationLogic`（`bindPadDynamicIslandData$2:109-128`）和 `disableClock()`（`miuiPanel`/`flip`） |
| 视频焦点通知占唯一槽位 | ✗ 槽位非 1 | `NotificationIconContainer.setMaxIconsAmount(int)` 全包**无调用者**（仅定义 `:738-743`），默认 `mMaxIcons = Integer.MAX_VALUE`（`:375`） |
| `showNotificationIcons` 被闭 | 可能 | plugin `commandQueueDisable(int)` @ `DynamicIslandWindowViewController.java:2048-2052`：`(i2 & 131072) == 0` → `showNotificationIcons`；主 APK `DisableFlagsModel:23`：`areNotificationIconsEnabled = (131072 & i) == 0`（DISABLE_NOTIFICATION_ICONS）。这是**系统 disable flag**，与横屏无因果 |

### 4.6 结论（Q3）【实证】

`FocusUtils.showOnStatusBar` 的语义是**「这条焦点通知该不该进状态栏」**，不是「状态栏图标该不该画」。它有一道**双重门槛**：

```java
// FocusUtils.java:74-88
74: public static boolean showOnStatusBar(ExpandedNotification expandedNotification) {
75:     boolean z = expandedNotification.mIsFocusNotification;
76:     if (!z) {
77:         return false;                        // ★ 门槛 1：不是焦点通知 → 恒 false
78:     }
79:     String string = "";
80:     if (z) {
81:         try {
82:             string = expandedNotification.getNotification().extras.getString("miui.focus.ticker", "");
83:         } catch (Exception unused) {
84:             return false;
85:         }
86:     }
87:     return (TextUtils.isEmpty(string)
88:         && ((RemoteViews) expandedNotification.getNotification().extras.getParcelable("miui.focus.rvBar", RemoteViews.class)) == null)
89:         ? false : true;                      // ★ 门槛 2：ticker 空 且 rvBar 为 null → false
90: }
```

`showOnStatusBar` 在全主 APK **只有 3 处引用**（grep 实证）：`FocusCoordinator.java:158`、`:266`、`:268` + 定义 `FocusUtils.java:75`。

`FocusCoordinator.java:158-164`（进集合）：

```java
158: if (FocusUtils.showOnStatusBar(notificationEntry.mSbn)) {
159:     ((ArrayMap) focusCoordinator.mStatusBarFocusNotifications).put(str, notificationEntry);
160:     List list2 = focusCoordinator.mStatusBarFocusNotifListener;
161:     FocusCoordinator$3$$ExternalSyntheticLambda0 l0 = new FocusCoordinator$3$$ExternalSyntheticLambda0(1);
163:     ((ArrayList) list2).forEach(l0);
164: }
```

`FocusCoordinator.java:266-280`（更新时增删）：

```java
266: boolean zShowOnStatusBar = FocusUtils.showOnStatusBar(notificationEntry.mSbn);
267: Map map2 = focusCoordinator.mStatusBarFocusNotifications;
268: if (zShowOnStatusBar) {
269:     ((ArrayMap) map2).put(str, notificationEntry);
271:     ((ArrayList) focusCoordinator.mStatusBarFocusNotifListener).forEach(l0(2));
274: } else if (((ArrayMap) map2).containsKey(str)) {
275:     ((ArrayMap) map2).remove(str);
278:     ((ArrayList) focusCoordinator.mStatusBarFocusNotifListener).forEach(l1(3));
280: }
```

**三条原因（按贡献度排序，全部实证）**

| # | 原因 | 机制 | 证据 |
|---|---|---|---|
| **1（结构性主因）** | **音乐通知压根不是焦点通知** | 音乐播放器发的是 `MediaStyle` 通知，extras 里没有 `miui.focus.isFocus`，也没有 `miui.focus.rv` → `FocusUtils.isFocusNotification()` 返回 false（`FocusUtils.java:59-69`）→ `NotificationEntry:289` 写入 `mIsFocusNotification=false` → `showOnStatusBar()` 第 76-78 行**直接 return false** → 音乐**永远进不了** `mStatusBarFocusNotifications` | 【实证】 |
| **2（横屏叠加）** | 视频焦点通知占岛 + 音乐被沉浸 | 横屏全屏视频的进度通知是焦点通知，占住大岛槽位；音乐岛 `islandProperty=2`（`MiuiIslandMediaControllerImpl:173`）→ 命中沉浸判定（`WindowView:2330` 要求 `properties != 0`）→ 被折叠（§2.7）→ 岛里也看不到 | 【实证 + 推断】 |
| **3（岛内小图标，区分清楚）** | `showSmallIcon=false` 时**岛内**小图标被 GONE | `TemplateBaseProgress.java:35` 读 `Const.Param.SHOW_SMALL_ICON`（默认 true）；`:78-85` 若 false → `view.findViewById(R.id.focus_small_icon).setVisibility(8)`。**这条只影响岛内小图标，不影响状态栏**，不要混淆 | 【实证】 |

**两条已评估但不成立的路径（明确否掉）**

| 路径 | 为什么不成立 |
|---|---|
| A：横屏沉浸 → 状态栏不画媒体图标 | 沉浸链路（§2.7）只写 `topAppImmerse` / `_immerseIslandShow`，**完全没有触碰** `NotificationIconContainer`、`HomeStatusBarViewBinderInjector.show/hideNotificationIconArea`、`NotificationIconContainerStatusBarViewModel`。全包 grep `hideMediaIcon/mediaIcon/MediaIcon` **0 命中** |
| C：焦点通知「独占唯一槽位」把音乐挤掉 | 槽位不是 1 个。`NotificationIconContainer` 默认 `mMaxIcons = Integer.MAX_VALUE`（`:375`），`setMaxIconsAmount(int)`（`:738-743`）全包**无调用者**。焦点通知只是被额外记录，不占位、不排斥 |

**唯一「因岛存在而剔除状态栏图标」的代码仍只作用于焦点通知**（§4.3，`NotificationIconContainerStatusBarViewModel$icons$1:67`）——所以它解释「视频岛自己的状态栏图标消失」，但**不解释音乐**。

> ⚠ 关于「音乐图标到底有没有在状态栏出现」这一点，代码层能确定的是：**它不经过 `FocusUtils.showOnStatusBar` 这条焦点链**（因为它不是焦点通知），而是走普通通知图标集合（`NotificationIconsInteractor.filteredNotifSet` → `toIconInfo(model, statusBarIcon)`）。若媒体通知进的不是「系统媒体通知」路径，其 `statusBarIcon` 可能为 null（`toIconInfo():21-23` 会直接丢弃）→ 这才是音乐图标消失的**代码级候选通道**，但需要真机确认音乐 SBN 的 `statusBarIcon`。

#### 4.6.1 与 `com.miui.player` 的关联线索（值得优先验证）

主 APK 的 `config_media_whitelist`（20 包）里**没有 `com.miui.player`**（见 §7.1 矩阵）。而 `NotificationUtil.canConvert2SystemMediaNotification()` @ `:199-214`：

```java
206: List list2 = notificationSettingsManager.mMediaAppWhiteListLocal;
210: if (list.contains(str)) {
211:     return expandedNotification.mHasCustomMediaSessionToken && TextUtils.isEmpty(...extras.getString("android.template"));
212: }
213: return false;
```

→ 若 `com.miui.player` 不在该白名单，它不会被「转成系统媒体通知」（`canConvert2SystemMediaNotification` 恒 false）→ 它的图标路径与网易云/QQ音乐不同 → **可能是"某些音乐 App 有图标、某些没有"的原因**。【推断，需真机】

#### 4.6.2 下一步取证命令（必须真机）

```powershell
# 1) 复现（横屏全屏视频 + 后台放音乐）后立刻抓：
adb shell dumpsys activity activities | Select-String -Pattern 'mResumedActivity|topResumedActivity'
adb shell dumpsys notification --noredact > notif.txt
# 找音乐的 StatusBarNotification，确认 extras 里是否有：
#   miui.focus.rv / miui.focus.isFocus / miui.focus.ticker / miui.focus.rvBar
#   miui.pkg.name / islandProperty
# 2) 焦点通知集合（含 StatusBar: 段）：
adb shell dumpsys activity service com.android.systemui/.SystemUIService | Select-String -Pattern 'FocusNotification|StatusBar:|Aod:' -Context 0,20
# 3) 岛内部状态（插件 dump）：
adb shell dumpsys activity service com.android.systemui/.SystemUIService | Select-String -Pattern 'StatusBarIslandController|islandShowing|islandRect|DynamicIsland' -Context 0,30
# 4) 打开插件调试日志，直接看关键分支：
adb shell setprop log.tag.DynamicIslandTouchDebug DEBUG
adb shell setprop log.tag.DynamicIslandEventDebug DEBUG
adb logcat -s DynamicIslandTouchDebug DynamicIslandEventDebug DynamicIslandWindowView DynamicIslandSafeguardsController IslandController IIslandMonitor
# 期望看到（若主因是沉浸链）：
#   setTopAppImmerse: true
#   handleAfterDispatch| ... showImmerseIsland
#   collapse immerse big island / collapse immerse small island
#   islandRegion ... / touchRegion updated to: ...
```

---

## 5. 推荐修复方案（精确到 hook 签名）

### 5.0 精确实证签名（`DexMethod` 从 APK 反查，非 jadx 猜测）

**插件包（`MIUISystemUIPlugin.apk`，加载器 = 插件 ClassLoader）**

```
Lmiui.systemui.dynamicisland.window.DynamicIslandWindowView;        ::  showImmerseIsland(ZLcom/android/systemui/plugins/miui/dynamicisland/DynamicIslandData;)Z
Lmiui.systemui.dynamicisland.window.DynamicIslandWindowView;        ::  isHighPriorityApp(Ljava/lang/String;)Z
Lmiui.systemui.dynamicisland.event.DynamicIslandEventCoordinator;   ::  computeIslandRegion()Landroid/graphics/Region;
Lmiui.systemui.dynamicisland.event.DynamicIslandEventCoordinator;   ::  computeBigIslandOnlyRegion()Landroid/graphics/Region;
Lmiui.systemui.dynamicisland.event.DynamicIslandEventCoordinator;   ::  computeBigWithSmallRegion(Lmiui/systemui/dynamicisland/window/content/DynamicIslandContentView;Lmiui/systemui/dynamicisland/window/content/DynamicIslandContentView;)Landroid/graphics/Region;
Lmiui.systemui.dynamicisland.window.DynamicIslandWindowViewController; ::  applyTempHidden(ZZ)V
Lmiui.systemui.dynamicisland.window.content.DynamicIslandContentView;  ::  showImmerseIsland()V
```

**主 APK（`MiuiSystemUI.apk`，加载器 = 主 `param.classLoader`，不是插件 loader！）**

```
Lcom.android.systemui.statusbar.notification.utils.FocusUtils;  ::  showOnStatusBar(Lcom/android/systemui/statusbar/notification/ExpandedNotification;)Z
Lcom.android.systemui.statusbar.notification.utils.FocusUtils;  ::  isFocusNotification(Landroid/app/Notification;)Z
Lcom.android.systemui.statusbar.notification.utils.FocusUtils;  ::  isUpdatableFocusNotification(Landroid/app/Notification;)Z
```

复现命令：
```powershell
cd D:\自动上岛\tools
# 插件侧
java DexMethod.java ..\apk\MIUISystemUIPlugin.apk "^(showImmerseIsland|isHighPriorityApp|computeIslandRegion|applyTempHidden|isTempHidden|computeBigIslandOnlyRegion|computeBigWithSmallRegion)$" 2>$null
# 主 APK 侧（注意参数类型是 ExpandedNotification，不是 NotificationEntry）
java DexMethod.java ..\apk\MiuiSystemUI.apk "^(showOnStatusBar|isFocusNotification|isUpdatableFocusNotification)$" "FocusUtils" 2>$null
```

**⚠ ClassLoader 三级策略（实现时必踩的坑）**

| 目标 | 所在进程/APK | 用哪个 loader 注册 hook |
|---|---|---|
| `miui.systemui.dynamicisland.*` | `MIUISystemUIPlugin.apk`（插件，独立 loader） | `param.defaultClassLoader` 常拿不到 → 必须走 `HookUtils.hookDynamicClassLoaders(module, ...) { bind(module, it) }`（`SingleIslandDispatchHook.kt:67-69`）；判据用 `HookUtils.isIslandLoaderReady(loader)`（`HookUtils.kt:31-42`，它同时 `Class.forName` 了 `DynamicIslandBaseContentView` 和 `DynamicIslandBackgroundView` 并遍历 `declaredMethods`） |
| `com.android.systemui.statusbar.notification.utils.FocusUtils` | `MiuiSystemUI.apk`（主 APK） | **`param.defaultClassLoader`**（主 loader）。**不要**放进插件 loader 的 callback，否则 `loadClass` 抛 `ClassNotFoundException` |
| 两者都要 | — | 在一个 `BaseHook.onInit` 里分两段注册；主 APK 那段直接 `param.defaultClassLoader.loadClass("com.android.systemui...FocusUtils")`，插件那段走动态 loader 回调 |

### 5.1 ⚠ 三个必须注意的坑

**坑 1：`showImmerseIsland` 有 3 个同名但语义完全不同的方法**

| 类 | 签名 | 语义 | 能不能 hook |
|---|---|---|---|
| `DynamicIslandWindowView` | `showImmerseIsland(Z, DynamicIslandData)Z` | **判定：该岛是否应进沉浸态** | ★ **唯一正确目标** |
| `DynamicIslandWindowState` | `showImmerseIsland()Ljava/lang/Runnable;` | 调度器：注册 closer 并返回注销句柄（`WindowState.java:593-607`） | ❌ 别碰，返回值是 Runnable |
| `DynamicIslandContentView` | `showImmerseIsland()V` | 执行动作：把 closer 写进 WindowState（`ContentView.java:1584-1590`） | ❌ 别碰（可用作观测点） |

→ hook 必须**四重匹配：类名 + 方法名 + 参数类型 + 返回类型**。只按方法名会 hook 错。

**坑 2：`isTempHidden` 有 4 个签名、分布在 3 个类**

```
Lmiui.systemui.dynamicisland.event.DynamicIslandEventCoordinator;  ::  isTempHidden(L...DynamicIslandContentView;)Z          // 裸转调，:2316
Lmiui.systemui.dynamicisland.event.handler.StateHandler;           ::  isTempHidden(L...DynamicIslandContentView;)Z          // 又转调，:355-358
Lmiui.systemui.dynamicisland.window.DynamicIslandWindowState;      ::  isTempHidden(Ljava/lang/Integer;)Z                   // 真正实现入口，:627
Lmiui.systemui.dynamicisland.window.DynamicIslandWindowState;      ::  isTempHidden(L...DynamicIslandBaseContentView;)Z     // 取 properties 后转调，:431
```
另有 12 个 `isTempHidden()Z` 无参方法在 `miui.systemui.dynamicisland.anim.model.AnimTransitionType` 及其内部类里——那是**动画类型枚举的判位**，与本问题无关，**不要 hook**。
→ 要改「小岛被判 tempHidden」这件事，正确目标是最底层 **`DynamicIslandWindowState.isTempHidden(Lmiui/systemui/dynamicisland/window/content/DynamicIslandBaseContentView;)Z`**，或最上层 `DynamicIslandEventCoordinator.isTempHidden(...)Z`（单一入口，风险低）。

**坑 3：`FocusUtils` 在主 APK，且 `showOnStatusBar` 的参数是 `ExpandedNotification`**

- 参数类型是 `com.android.systemui.statusbar.notification.ExpandedNotification`（**不是** `NotificationEntry`，也不是 `Notification`）。jadx 里变量名叫 `expandedNotification` 就是这个类型。
- 用 `getDeclaredMethod("showOnStatusBar", loader.loadClass("com.android.systemui.statusbar.notification.ExpandedNotification"))` 精确取，不要用 `methods.single { it.name == ... }`（`FocusUtils` 里还有 `isFocusNotification(Notification)` / `isUpdatableFocusNotification(Notification)`，虽不同名但同类，容易在改造时改错）。
- **`FocusUtils` 是 `public abstract class`，方法是 `public static`**（`FocusUtils.java:14`、`:75`）→ libxposed 可直接 hook，不需要 `setAccessible`。


### 5.2 技术可行性依据【实证，来自开源代码】

`_hi\HyperIsland-main\...\behavior\SingleIslandDispatchHook.kt` 已经在真机上成功 hook 了同类 `private final` 方法：

```kotlin
// SingleIslandDispatchHook.kt:137-139
val onlyBigRegion = coordinator.getDeclaredMethod("computeBigIslandOnlyRegion").accessible()
val dualRegion = coordinator.declaredMethods.single { it.name == "computeBigWithSmallRegion" }
val dispatch = coordinator.declaredMethods.single { it.name == "dispatchEvent" && it.parameterCount == 2 }
// :146
private val isTempHidden = coordinator.getMethod("isTempHidden", real)

// :336-339  用 intercept 直接替换返回值
handles += module.profiledHook("SingleIslandDispatchHook", a.dualRegion).intercept { chain ->
    if (a.phoneCoordinator(chain.thisObject!!)) a.onlyBigRegion.invoke(chain.thisObject)
    else chain.proceed()
}
```
→ libxposed 的 `profiledHook(...).intercept { }` 可直接拦 `private final` 方法（模块内部处理 `setAccessible`）。**这条路已验证走得通。**

### 5.3 方案对比与最终 hook 表

| # | 方案 | 目标类全名 | 精确方法原型 | 时机 | 改什么 | 治「看不见」 | 治「点不到」 | 副作用 | 优先级 |
|---|---|---|---|---|---|---|---|---|---|
| **1** | **A（首选）** | `miui.systemui.dynamicisland.window.DynamicIslandWindowView` | `showImmerseIsland(ZLcom/android/systemui/plugins/miui/dynamicisland/DynamicIslandData;)Z` | **replace**（不进原方法） | `return false` | ✅ | ✅（间接） | 低：横屏全屏时岛照常显示（用户诉求）；打游戏时也会显示 → 建议加包名黑白名单 | **P0** |
| 2 | B（备选） | `miui.systemui.dynamicisland.window.DynamicIslandWindowView` | `isHighPriorityApp(Ljava/lang/String;)Z` | replace | `return true` | ✅ | ✅ | 低：语义上等于「白名单全放行」；来电本就在 5 包内，恒 true 与现状等价；但**同时会放宽所有依赖该白名单的分支**（当前只有 `:2334` 一处调用） | P1 |
| 3 | C（补强） | `miui.systemui.dynamicisland.event.DynamicIslandEventCoordinator` | `computeIslandRegion()Landroid/graphics/Region;` | **after** | 若返回 Region 只含大岛，则改返回 `computeBigWithSmallRegion(big, small)` | ❌ **治不了**（岛仍沉浸/折叠） | ⚠ 部分（但 `islandRegion` 只影响跨进程岛宽，见 §3.1） | 中：会改变状态栏让位宽度 | P2 |
| 4 | D（补强） | `miui.systemui.dynamicisland.window.DynamicIslandWindowViewController` | `applyTempHidden(ZZ)V` | **before** | 横屏时不写 tempHidden（强制走 `z2=false` 分支） | ⚠ 部分 | ⚠ 部分 | 中：会破坏通知面板/锁屏隐藏逻辑；`applyTempHidden` 有 9 个调用点（`:881,:942,:993,:1232,:1285,:1500,:1559,:1611,:1675`），一律改写风险高 | P2 |
| 5 | E（补强，谨慎） | `miui.systemui.dynamicisland.event.DynamicIslandEventCoordinator` | `isTempHidden(Lmiui/systemui/dynamicisland/window/content/DynamicIslandContentView;)Z` | replace | 仅当「该 view 是小岛槽位 且 原因是沉浸」时返回 false | ⚠ 部分 | ✅ | 中：需区分是否小岛槽位，否则会破坏通知面板隐藏 | P2 |
| — | **❌ 已否决** | `miui.systemui.controlcenter.ConfigUtils` | `isLandscape(Landroid/content/Context;)Z` | replace | `return false` | — | — | **极高**：会连带把桌面动画（`DynamicIslandWindowState:377`）、音量条（`MiuiVolumeDialogMotion:392/410/498/688`）、控制中心（`MiuiControlsUiControllerImpl:779/860`、`ControlAdapter:106`）、`PhoneDynamicIslandAnimationDelegateHelper:325/402/402` 全部按竖屏处理 | **否决** |
| — | **Q3 方案 A（兜底）** | `com.android.systemui.statusbar.notification.utils.FocusUtils` | `showOnStatusBar(Lcom/android/systemui/statusbar/notification/ExpandedNotification;)Z` | replace | 对音乐包返回 `true` | — | — | **中**：见 §5.5；它只登记 `mStatusBarFocusNotifications`，不直接画图标，且会让音乐走 focus 布局。**优先用 §5.5 的 B（补 extras）而不是这条** | P2 |

### 5.4 为什么方案 C 治不了「看不见」

- `computeIslandRegion()` 的输出只进 `_islandRegion`（`Coordinator.java:1124`）→ `DynamicIslandWindowView:517-538` → **跨进程 bundle** 给主 APK 算**状态栏岛宽/时钟让位**（§3.1 通道 A）。
- 它**不是**窗口触摸热区（那是 `_touchRegion`，`updateTouchRegion():2800-2821`），也**不是**可见性开关。
- 而「看不见」的成因在**状态机**：`smallIslandStateHandler.getCurrent()==null`（被 `CollapseEventCoordinator:45-49` 折叠）+ 动画 `addState` 把 View 收进 Hidden 槽位。Region 再大，View 也不会被画出来。
- 结论：C 最多让「区域算对」，**治不了「看不见」「打不开」**。

### 5.5 Q3 修复方案对比（状态栏音乐图标）

| 方案 | 做法 | 精确签名 | 效果 | 风险 | 优先级 |
|---|---|---|---|---|---|
| **A** | hook `FocusUtils.showOnStatusBar`，对音乐类包（`config_dynamic_island_miniwindow_media_whitelist` 那 10 个）强制 `true` | `com.android.systemui.statusbar.notification.utils.FocusUtils.showOnStatusBar(Lcom/android/systemui/statusbar/notification/ExpandedNotification;)Z`（主 APK，`public static`），replace | 音乐进 `mStatusBarFocusNotifications` | **中**：`showOnStatusBar` 只是「登记集合」，真正画图标走 `NotificationIconContainerStatusBarViewModel$icons$1`（`isFocusNotification` 那一支）→ **强制 true 未必真画出图标**；且会让音乐被当成焦点通知走 focus 布局 | P2 |
| **B** | 在通知进岛前给音乐通知补 `miui.focus.isFocus=true` + `miui.focus.ticker` | 需要 hook 通知发布点（`FocusNotifPreHandler` / `TemplateFactoryV3`），非单点 | 走正常焦点链路，不改系统判定逻辑 | 低（改数据不改逻辑，符合「一次只改一个变量」） | **P1（Q3 首选）** |
| **C** | 只修横屏沉浸（§5.3 方案 1），不动状态栏 | `showImmerseIsland(Z,DynamicIslandData)Z` replace | 音乐岛能看见了，但状态栏音乐图标仍按原逻辑（大概率仍不显示） | 低 | P0（与 B 并行） |

> 推荐顺序：**C（P0，先让岛可见可点）→ B（P1，补焦点字段让状态栏有图标）→ A（P2，兜底）**。
> 理由：C 直接解决用户主诉（横屏只有一个岛、打不开第二个岛）；B 是「改数据」而非「改系统逻辑」，最可控；A 是「改系统判定」，副作用面最不可预测。

### 5.6 推荐组合（P0 横屏 + P1 状态栏 + 观测）

```
P0：hook DynamicIslandWindowView.showImmerseIsland(Z,DynamicIslandData)Z  → replace 返回 false
    可选加固：hook 内读 chain.args[1].getExtras().getString("miui.pkg.name")，
             按包名白名单决定是否放行（例如对 com.android.incallui 仍返回原值）
P1：hook 音乐通知进岛点（FocusNotif 链），补 miui.focus.isFocus + miui.focus.ticker
观测：hook DynamicIslandContentView.showImmerseIsland()V（after）打日志，
             确认 showImmerseIsland 是否真的被调用（验证 P0 生效）
观测：hook DynamicIslandEventCoordinator.isTempHidden(...)Z（after）打日志 small/big，
             确认 computeIslandRegion 走哪一支
观测：hook DynamicIslandWindowView.requestHasIsland(String)（after）打日志，
             看插件回给主 APK 的 hasIsland 结果（验证 Q3 的剔除通道是否触发）
风险控制：hook 失败要能整体回滚（参考 SingleIslandDispatchHook:461-466 的 handles.asReversed().forEach { unhook() }）
```

---

## 6. HyperIsland 现有做法的评价

### 6.1 能借鉴的

| 借鉴点 | 位置 | 说明 |
|---|---|---|
| **private final 方法的 hook 范式** | `SingleIslandDispatchHook.kt:137-139, :146` | `getDeclaredMethod(...).accessible()` / `declaredMethods.single { name == ... }` + `isAccessible = true`，已在真机验证 |
| **整体回滚机制** | `SingleIslandDispatchHook.kt:461-466` | `onFailure { handles.asReversed().forEach { runCatching { it.unhook() } } }`，必须照抄 |
| **用 `phone()` 限定手机** | `SingleIslandDispatchHook.kt:256-257` | `smallestScreenWidthDp < 600`。对我们的方案有意义：只在手机上改横屏行为 |
| **`tempHidden` 的正确读法** | `SingleIslandDispatchHook.kt:146, :228-231` | `isTempHidden = coordinator.getMethod("isTempHidden", real)` + `tempHidden(view)`，说明「必须按参数类型反射」 |
| **`availability()` 读 hiddenList 的思路** | `SingleIslandDispatchHook.kt:237-252` | 反射读 `hiddenList` 判断队列里还有哪些岛——可用于**观测「小岛是否被折叠」** |
| **场景开关（不硬编码）** | `TempHiddenBehaviorHook.kt:229-237` | `HideBehavior` 枚举 + `ConfigManager.getBoolean(prefKey, true)`：给用户开关，默认开 |
| **临时隐藏的旁路标志** | `TempHiddenBehaviorHook.kt:114, :217-227` | `invokingWithFilteredArgs` ThreadLocal：**自己发起的调用不要被自己的 hook 再拦一次**，这个坑我们也需要（防止 showImmerseIsland hook 递归/自噬） |

### 6.2 不能照抄的

| 不能抄的点 | 位置 | 原因 |
|---|---|---|
| **`SingleIslandDispatchHook` 的「单岛模式」整体思路** | 整个文件（`IslandBehaviorConfig.SINGLE` @ `IslandBehaviorConfig.kt:14, :19`） | 它是**主动去掉小岛**（把 `computeBigWithSmallRegion` 换成 `computeBigIslandOnlyRegion` @ `:336-339`、把小岛 alpha 置 0 @ `:476-479`），与我们「恢复双岛」的目标**方向相反**。它只在用户显式选 `style == SINGLE` 时安装（`:60-62`），默认不装 |
| **`isAdaptDesktopAnimation` 的豁免位置** | `DynamicIslandWindowState.java:377` | HyperIsland 没有动这里；但**不要**为了修横屏去改它（它只管动画参数） |
| **`TempHiddenBehaviorHook` 的 `statusBarAppearance` 直改** | `TempHiddenBehaviorHook.kt:128-158` | 它把 `statusBarAppearance(true)` 强行改成 false（横屏可豁免）。这是**「状态栏消失」**层面的开关，与「沉浸岛」是两个机制；照抄会掩盖问题且影响状态栏显隐策略 |
| **`commandQueueDisable` 位运算改参数** | `TempHiddenBehaviorHook.kt:191-215`（`0x200000`） | 注意它掩的是 `0x200000`（bit21），而 DISABLE_NOTIFICATION_ICONS 是 `0x20000`（131072，bit17，见 `DisableFlagsModel:23`）。**HyperIsland 这里掩的位与通知图标无关**，不要误以为它处理了 Q3 |
| **`UnlockAllFocusHook` 之类「全放开焦点」** | `extensions\UnlockAllFocusHook.kt` | 与 Q3 的「图标不显示」无因果（§4.2），不要拿它当 Q3 的修法 |

---

## 7. 未取得 / 必须真机才能验证的

| # | 未取得的内容 | 已知边界 | 验证方法（必须真机） |
|---|---|---|---|
| 1 | **Q3 剩余未知**：音乐通知的 `statusBarIcon` 是否真的为 null（即它是否因 `toIconInfo` 丢弃而消失），而不是被别的策略收走 | 已确定主因**不是**焦点链（`showOnStatusBar` 对非焦点通知恒 false，音乐压根不参与）；已确定唯一「因岛剔除图标」通道只作用于焦点通知（§4.3）；剩下的是「媒体通知 → 状态栏图标集合」这条普通链 | §4.6.2 的 `dumpsys notification --noredact`，看音乐 SBN 的 `extras` 是否含 `miui.focus.rv` / `miui.focus.isFocus` / `miui.focus.rvBar`，以及 `NotificationEntry.mSbn.isMediaNotification` / `statusBarIcon` 是否非空 |
| 2 | 横屏全屏时 `statusBarDisappearance` / `showNotificationIcons` / `topAppImmerse` 三者的实际取值组合 | 代码路径已理清（`statusBarAppearance():2654`、`commandQueueDisable():2048`、`setTopAppImmerse():2648`），但取值取决于运行时 | logcat `DynamicIslandWindowViewController` 的 `setTopAppImmerse:`、`statusBarVisible:`、`commandQueueDisable original=` 日志 |
| 3 | `applyTempHidden` 的 500ms debounce（`tempHiddenShowDebounceMs = 500L` @ `:1948`）在真机上是否造成「岛闪一下就消失」 | 代码确定存在（`:1957-1976` + `debounceShow():2054-2056` + `C06691` 协程 `:304-382`，最终 `onIslandTempHide(false, ...)`） | 拍 60fps 录屏 / logcat 看 `applyTempHidden debounce show` 与 `collapse immerse` 的时序 |
| 4 | `hiddenList`（`ArrayList<DynamicIslandContentView>`）在横屏时是否容纳了音乐岛 | HyperIsland 用反射读它（`SingleIslandDispatchHook.kt:140`），说明字段名稳定 | hook `CollapseEventCoordinator.handleAppEvent` 打 `arrayList` 内容 |
| 5 | 沉浸折叠后**是否会自动重新建岛**（用户说"音乐不会暂停" → 通知还在，但岛没回来） | 代码里只有 `delayCollapsedImmerseIsland(5L)` 单向折叠；重建依赖新事件（`AddEventCoordinator`） | logcat 看是否有 `addDynamicIslandView` 在折叠后再次触发 |
| 6 | 方案 A 的副作用面：`showImmerseIsland` 恒 false 后，`immersiveIslandCloserList` 是否有残留 | `collapseImmerseIslands()`（`WindowState:224-230`）会 `clear()` list，理论上安全；但 `showImmerseIsland()` 不再被调用 → list 恒空 → `isShowImmerseIsland()` 恒 false → `updateTouchRegion():2810` 会走 `NON_INTERACTIVE_REGION` 分支 | 真机验证：改完后横屏全屏时窗口是否仍可点（若不可点，需同时改 `isShowImmerseIsland()Z` 或 `updateTouchRegion`） |
| 7 | `DynamicIslandData` 的 `properties` 在音乐岛真实取值 | 代码读的是 `IslandTemplate.getIslandProperty()`，媒体岛显式写 `"islandProperty": 2`（`MiuiIslandMediaControllerImpl:173`）；`FocusNotifUtils:339/382/452` 写 1；`Const.DynamicIsland.ISLAND_PROPERTY_ONCE = 0`（`Const.java:62`） | 真机 dump `DynamicIslandData.properties`，或在 `showImmerseIsland` hook 里打印 `chain.args[1].getProperties()` |
| 8 | 真机上 `islandProperty == 0` 的岛（一次性岛）是否真的绕过沉浸 | 代码条件明确（`WindowView:2330` 要求 `properties != 0` 才继续） | 用「微信红包/验证码一次性岛 + 横屏视频」复现，观察是否仍双岛 |

### 7.1 白名单矩阵（资源实证，`aapt2 dump resources`）

拉取命令（可复现）：
```powershell
$f="$env:LOCALAPPDATA\Android\Sdk\build-tools\36.0.0\aapt2.exe"
& $f dump resources "apk\MIUISystemUIPlugin.apk" | Select-String -Pattern 'array/(immerse_island_high_priority_apps|fullscreen_island_whitelist|config_canShowFocusPackages|config_canShowCustomFocusPackages|config_dynamic_island_miniwindow_media_whitelist|config_dynamic_island_miniwindow_activity_blacklist|config_focus_notification_deleted_blacklist|config_dynamic_island_live_update_blacklist|config_pass_xms_permission)' -Context 0,8
& $f dump resources "apk\MiuiSystemUI.apk" | Select-String -Pattern 'array/config_media_whitelist' -Context 0,20
```

| 资源 | 条数 | 内容 |
|---|---|---|
| `immerse_island_high_priority_apps` (0x7f030026) | **5** | `com.android.incallui`, `com.xiaomi.incallui`, `com.os.callservice`, `com.android.deskclock`, `com.google.android.dialer` |
| `fullscreen_island_whitelist` (0x7f030023) | **1** | `com.google.android.dialer` |
| `config_canShowFocusPackages` (0x7f030012) | **31** | `com.autonavi.minimap`, `com.sankuai.meituan`, `com.sankuai.meituan.takeoutnew`, `me.ele`, `com.eg.android.AlipayGphone`, `com.xiaomi.smarthome`, `com.android.calendar`, `com.xiaomi.calendar`, `com.android.soundrecorder`, `com.android.deskclock`, `com.android.mms`, `com.android.settings`, `com.android.incallui`, `com.android.server.telecom`, `com.miui.personalassistant`, `com.xiaomi.xmsf`, `com.xiaomi.mipushdemo`, `com.miui.securitycenter`, `com.dianping.v1`, `com.jingyao.easybike`, `com.xiaoai.aireco`, `com.sdu.didi.psnger`, `com.cainiao.wireless`, `com.mi.health`, `com.miui.weather2`, `com.mipay.wallet`, `com.android.keyguard`, `com.miui.guardprovider`, `com.miui.mishare.connectivity`, `miui.systemui.plugin`, `com.miui.voiceassist` |
| `config_canShowCustomFocusPackages` (0x7f030011) | **13** | `com.android.incallui`, `com.miui.personalassistant`, `com.android.keyguard`, `com.xiaoai.aireco`, `com.miui.mishare.connectivity`, `com.android.updater`, `com.xiaomi.aicr`, `com.xiaomi.incallui`, `com.miui.securitycenter`, `com.miui.tsmclient`, `com.xiaomi.mihomemanager`, `com.xiaomi.voiceassistant`, `com.miui.voiceassist` |
| `config_dynamic_island_miniwindow_media_whitelist` (0x7f030016) | **10** | `com.miui.player`, `com.netease.cloudmusic`, `com.tencent.qqmusic`, `com.kugou.android.lite`, `cn.kuwo.player`, `com.kugou.android`, `com.ximalaya.ting.android`, `com.miui.fm`, `com.apple.android.music`, `com.spotify.music` |
| `config_dynamic_island_miniwindow_activity_blacklist` (0x7f030015) | **4** | `com.android.incallui`, `com.android.deskclock`, `com.miui.securitycenter`, `com.android.htmlviewer` |
| `config_focus_notification_deleted_blacklist` (0x7f030017) | **6** | `com.android.soundrecorder`, `com.android.deskclock`, `com.android.settings`, `com.android.incallui`, `com.android.server.telecom`, `com.miui.securitycenter` |
| `config_dynamic_island_live_update_blacklist` (0x7f030014) | **0** | 空数组（全放行，与本问题无关） |
| `config_pass_xms_permission` (0x7f030018) | **3** | `com.android.keyguard`, `com.xiaomi.mipushdemo`, `com.os.callservice` |
| `config_media_whitelist`（主 APK, 0x7f03006f） | **20** | `com.netease.cloudmusic`, `com.netease.cloudmusic.lite`, `com.tencent.qqmusic`, `com.tencent.qqmusiclite`, `cn.kuwo.player`, `cn.kuwo.kwmusichd`, `com.kugou.android.lite`, `cn.wenyu.bodian`, `cmccwm.mobilemusic`, `com.ximalaya.ting.android`, `com.ximalaya.ting.lite`, `com.ximalaya.ting.kid`, `com.ximalayaos.pad.tingkid`, `com.miui.fm`, `fm.qingting.qtradio`, `com.shinyv.cnr`, `com.tencent.radio`, `com.yibasan.lizhifm`, `app.podcast.cosmos`, `bubei.tingshu` |

**包名 × 白名单矩阵（★ = 命中）**

| 包名 | 类别 | immerse 豁免(5) | miniwindow 媒体白名单(10) | 焦点白名单(31) | 自绘焦点白名单(13) | 主 APK 媒体白名单(20) |
|---|---|:--:|:--:|:--:|:--:|:--:|
| `com.miui.player` | 音乐 | ✗ | ★ | ✗ | ✗ | ✗ |
| `com.netease.cloudmusic` | 音乐 | ✗ | ★ | ✗ | ✗ | ★ |
| `com.tencent.qqmusic` | 音乐 | ✗ | ★ | ✗ | ✗ | ★ |
| `cn.kuwo.player` | 音乐 | ✗ | ★ | ✗ | ✗ | ★ |
| `com.kugou.android` | 音乐 | ✗ | ★ | ✗ | ✗ | ✗(仅 lite 在列) |
| `com.ximalaya.ting.android` | 音频 | ✗ | ★ | ✗ | ✗ | ★ |
| `com.miui.fm` | 广播 | ✗ | ★ | ✗ | ✗ | ★ |
| `com.spotify.music` | 音乐 | ✗ | ★ | ✗ | ✗ | ✗ |
| `com.apple.android.music` | 音乐 | ✗ | ★ | ✗ | ✗ | ✗ |
| `com.android.incallui` | 来电 | ★ | ✗ | ★ | ★ | ✗ |
| `com.xiaomi.incallui` | 来电 | ★ | ✗ | ✗ | ★ | ✗ |
| `com.os.callservice` | 通话 | ★ | ✗ | ✗ | ✗ | ✗ |
| `com.android.deskclock` | 时钟 | ★ | ✗ | ★ | ✗ | ✗ |
| `com.google.android.dialer` | 拨号 | ★ | ✗ | ✗ | ✗ | ✗ |
| `com.android.settings` | 设置 | ✗ | ✗ | ★ | ✗ | ✗ |
| `com.miui.securitycenter` | 安全 | ✗ | ✗ | ★ | ★ | ✗ |
| `com.xiaomi.smarthome` | 米家 | ✗ | ✗ | ★ | ✗ | ✗ |
| `com.autonavi.minimap` | 导航 | ✗ | ✗ | ★ | ✗ | ✗ |
| `com.sankuai.meituan` | 外卖 | ✗ | ✗ | ★ | ✗ | ✗ |
| `me.ele` | 外卖 | ✗ | ✗ | ★ | ✗ | ✗ |
| `com.eg.android.AlipayGphone` | 支付 | ✗ | ✗ | ★ | ✗ | ✗ |

**矩阵结论【实证】**：
1. **音乐包 10 个全部不在 immerse 豁免 5 包里** → 横屏全屏时**音乐岛 100% 命中 `showImmerseIsland == true`**。
2. **音乐包只在 miniwindow 白名单里** → 它们「能进小窗」，但**白名单不决定岛是否显示**（判定只在滑动转小窗时用，`DynamicIslandBaseContentView:426-429`）。
3. **`com.miui.player` 不在主 APK 的 `config_media_whitelist(20)` 里** → 它的媒体通知可能不走「系统媒体通知」路径（`NotificationUtil.canConvert2SystemMediaNotification():199-214` 需要 `mMediaAppWhiteListLocal.contains(pkg)`）→ **这可能是 Q3「音乐图标不显示」的真正候选原因**（待真机确认）。【推断】
4. `fullscreen_island_whitelist` 只有 `com.google.android.dialer`，用在 `DynamicIslandWindowViewController.canEnterAppState():2849-2851`：
   ```java
   2849: if (pkgName != null && getFullscreenIslandWhitelist().contains(pkgName)) {
   2850:     return !checkFullScreenInfo(dynamicIslandContentView);
   2851: }
   ```
   → 决定「Google 拨号能否进 App 态」，**与沉浸岛是两套完全不同的机制**，不要混用。
5. `config_focus_notification_deleted_blacklist(6)`：这 6 个包的焦点通知被删除时**不走** `HideDeletedFocusController` 的恢复逻辑（`HideDeletedFocusController.java:223-231` `isFocusNotificationDeletedBlackList` 判定）。与横屏无因果，仅备注。

---

## 附录 A：复现路径速查（每条结论对应一行代码）

| 结论 | 一行证据 |
|---|---|
| 横屏判定无 tablet 例外 | `ConfigUtils.java:52` `configuration.orientation == 2` |
| 沉浸判定三条件 | `DynamicIslandWindowView.java:2334` `isLandscape && getTopAppImmerse() && !isHighPriorityApp(pkg)` |
| 音乐包必命中沉浸 | `immerse_island_high_priority_apps` = 5 个对讲/时钟包，无音乐 |
| 沉浸后岛被折叠（大小岛一起） | `CollapseEventCoordinator.java:45-49` |
| 沉浸 5s 后自动折叠 | `DynamicIslandWindowView.java:1794` `delayCollapsedImmerseIsland(5L)` |
| 沉浸态不可展开 | `DynamicIslandWindowView.java:3895` `expanded && !showImmerseIsland` |
| 小岛点不到 | `DynamicIslandTouchInteractor.java:296-301` `current3 == null → downInSmallIsland=false` |
| 单岛 Region 的机械原因 | `DynamicIslandEventCoordinator.java:843-845` `small current == null → computeBigIslandOnlyRegion()` |
| 触摸热区可能为空 | `DynamicIslandEventCoordinator.java:2810-2812` `NON_INTERACTIVE_REGION` |
| 岛宽 Region 不影响点击 | `DynamicIslandWindowView.java:517-538`（跨进程 `extra_back_island_region`） |
| 唯一「因岛剔除状态栏图标」 | `NotificationIconContainerStatusBarViewModel$icons$1.java:67`（仅焦点通知） |
| 焦点通知状态栏判定 | `FocusUtils.java:88` `ticker 非空 \|\| rvBar 非空` |
| `mIsFocusNotification` 赋值唯一 | `NotificationEntry.java:289` |
| 媒体岛由 MediaSession 直造 | `MiuiIslandMediaControllerImpl.java:126-196`，`islandProperty=2` @ `:173` |
| topAppImmerse 唯一来源 | `NotificationInterruptStateProviderImplInjectorImpl.java:112-125`（`setTopAppHidesStatusBar`） |
| 状态栏图标区显隐 | `HomeStatusBarViewBinderInjector.java:536`（hide）/ `:704`（show） |
| 通知图标 disable flag | `DisableFlagsModel.java:23` `(131072 & i) == 0` |
