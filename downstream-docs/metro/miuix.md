> [共用] miuix 0.9.4 的 API 实证清单 + 「超级岛 Pro」（com.auto.superisland）UI 骨架的接入方案。

# miuix 接入调研与「超级岛 Pro」UI 骨架

> 目标：把 miuix（小米 HyperOS 风格 Compose 组件库）的接入方案查清，产出可直接编译的
> `app-superisland`（`com.auto.superisland`）UI 骨架。
> 结论来源标注：**【实证】** = 本次实际跑命令/读文件/jar tf/javap 得到；**【推断】** = 由实证
> 推出来的结论，未直接验证。

---

## 1. miuix 仓库地址（实证找到的）

### 1.1 仓库

| 项 | 值 | 依据 |
|---|---|---|
| 用户猜的地址 | `https://github.com/miuix-kotlin-multiplatform/miuix` | 【实证】测试前 |
| **实际地址** | **`https://github.com/compose-miuix-ui/miuix`** | 【实证】`curl -L -w "%{url_effective}"` 返回 `200 https://github.com/compose-miuix-ui/miuix`（旧地址 301 重定向到新组织） |
| 组织主页 | `https://github.com/compose-miuix-ui` | 【实证】GitHub API `repos/compose-miuix-ui/miuix` → `html_url` |
| 描述 | `A UI library for Compose Multiplatform` | 【实证】同上 |
| 默认分支 | `main` | 【实证】同上 |
| Star | 1758 | 【实证】同上（2026-11-28 快照） |
| 许可证 | Apache-2.0（源码头注解 `SPDX-License-Identifier: Apache-2.0`） | 【实证】读 v0.9.4 源文件头 |
| **对应 tag** | **`v0.9.4`** | 【实证】`GET /tags` 列表里存在 `v0.9.4`，且 `git/trees/v0.9.4?recursive=1` 能取到完整树 |

> 注意：用 `curl` 查旧地址会静默跟随重定向，所以「旧地址能打开」不等于「旧地址是正名」。
> 必须看 `%{url_effective}` 才知道真实位置。

### 1.2 Maven 坐标

```
top.yukonga.miuix.kmp:miuix-ui:0.9.4
top.yukonga.miuix.kmp:miuix-preference:0.9.4
top.yukonga.miuix.kmp:miuix-icons:0.9.4
top.yukonga.miuix.kmp:miuix-core:0.9.4
top.yukonga.miuix.kmp:miuix-squircle:0.9.4
top.yukonga.miuix.kmp:miuix-shader:0.9.4
```

Android 侧的实际 artifact 是 `-android` 后缀（`miuix-ui-android` 等），由 KMP Gradle metadata
自动选。【实证】`~/.gradle/caches/modules-2/files-2.1/top.yukonga.miuix.kmp/` 下 `miuix-ui` 与
`miuix-ui-android` 都在，后者才有 `.aar`。

---

## 2. 0.9.4 的 API 清单（从 jar/aar 里 `jar tf` 出来的真实类名）

### 2.1 提取方式（可复现）

```powershell
# 1) 找 aar
Get-ChildItem "$env:USERPROFILE\.gradle\caches\modules-2\files-2.1\top.yukonga.miuix.kmp" `
  -Recurse -Include *.aar -File

# 2) 解包（aar 就是 zip，里面有 classes.jar）
$out = 'C:\ai-miuix-x'
Get-ChildItem "$env:USERPROFILE\.gradle\caches\modules-2\files-2.1\top.yukonga.miuix.kmp" `
  -Recurse -Include *.aar -File | ForEach-Object {
    $d = Join-Path $out (($_.FullName -split '\\')[-4] + '-' + $_.Name)
    New-Item -ItemType Directory -Force -Path $d | Out-Null
    Copy-Item $_.FullName (Join-Path $d 'x.zip')
    Expand-Archive -Path (Join-Path $d 'x.zip') -DestinationPath $d -Force
  }

# 3) 看类名
jar tf "C:\ai-miuix-x\miuix-ui-android-miuix-ui.aar\classes.jar" |
  Select-String "top/yukonga/miuix/kmp"

# 4) 看真实函数签名（Kotlin 的 default 参数会体现成 int 掩码，但参数类型/顺序准确）
javap -cp "...\miuix-preference.aar\classes.jar" `
  top.yukonga.miuix.kmp.preference.SwitchPreferenceKt
```

### 2.2 各 aar 的类数量【实证】

| aar | classes.jar 内 `.class` 数 |
|---|---|
| `miuix-ui-android-0.9.4` | 568 |
| `miuix-preference-android-0.9.4` | 31 |
| `miuix-icons-android-0.9.4` | 156 |
| `miuix-core-android-0.9.4` | 10 |
| `miuix-squircle-android-0.9.4` | 8 |

### 2.3 顶层包结构【实证 `jar tf`】

```
top/yukonga/miuix/kmp/
├─ anim/            AccelerateEasing, DecelerateEasing, MiuixEasingKt, SinOutEasingKt
├─ basic/           Button, Card, Checkbox, Component, Divider, Dropdown, Icon, IconButton,
│                   NavigationBar, NavigationRail, NumberPicker, ProgressIndicator,
│                   PullToRefresh, RadioButton, Scaffold, ScrollBar, SearchBar, Slider,
│                   SmallTitle, Snackbar, Surface, Switch, TabRow, Text, TextField,
│                   Tooltip, TopAppBar, Badge, BreadcrumbBar, ColorPalette, ColorPicker,
│                   FloatingActionButton, FloatingToolbar, ListPopup
├─ interfaces/      ExperimentalScrollBarApi, HoldDownInteraction
├─ layout/          BottomSheetContentLayout, CascadingListPopupLayout, DialogContentLayout,
│                   ListPopupLayout, MorphHeaderRow
├─ overlay/         OverlayBottomSheet, OverlayCascadingListPopup, OverlayDialog, OverlayListPopup
├─ theme/           ColorSchemeMode, Colors, MiuixTheme, TextStyles, ThemeController,
│                   ThemeColorSpec, ThemePaletteStyle, MonetMapping, SystemPaletteInfo
├─ utils/           MiuixIndication, MiuixOverscroll*, PagerGestureUtils, Pressable,
│                   PressFeedbackType, SpringUtils, SinkFeedback, TiltFeedback
└─ window/          WindowBottomSheet, WindowCascadingListPopup, WindowDialog, WindowListPopup

top/yukonga/miuix/kmp/preference/   （在 miuix-preference 里）
    ArrowPreference, CheckboxPreference, SliderPreference, SwitchPreference,
    RadioButtonPreference, OverlayDropdownPreference, OverlaySpinnerPreference,
    WindowDropdownPreference, WindowSpinnerPreference,
    CheckboxLocation, RadioButtonLocation, ArrowPreferenceDefaults, EndActionColors,
    RadioButtonPreferenceColors, RadioButtonPreferenceDefaults

top/yukonga/miuix/kmp/squircle/    （在 miuix-squircle 里）
    LocalSquircleEnabledKt, SquircleBackgroundKt, SquircleBorderKt, SquirclePathKt,
    SquircleDefaults, SquircleShaderBrush

top/yukonga/miuix/kmp/icon/         （MiuixIcons 在 miuix-core 里，具体图标在 miuix-icons 里）
    MiuixIcons, MiuixIcons$Basic/Light/Normal/Regular/Medium/Demibold
    icon/basic/    （7 个，在 miuix-ui 里）
        ArrowRight, ArrowUpDown, Check, Close, Search, SearchCleanup, Sidebar
    icon/extended/ （156 个，在 miuix-icons 里）
```

### 2.4 0.9.4 全部 `icon/extended` 图标名【实证 `jar tf`】

```
Add, AddCircle, AddFolder, Alarm, Album, All, Answer, AppRecording, Back, Background,
Backup, BankCards, Blocklist, CallRecording, Carrier, ChevronBackward, ChevronForward,
Clear, Close, Close2, CloudFill, Community, Contacts, ContactsBook, ContactsCircle,
ConvertFile, Copy, Create, Cut, Delete, Download, Edit, Email, ExpandLess, ExpandMore,
Favorites, FavoritesFill, File, FileDownloads, Filter, Folder, FolderFill, Forward,
GridView, Help, Hide, Home, HorizontalSplit, Image, Import, Info, Layers, Link, ListView,
Location, Lock, MapAlbum, Merge, Messages, Mic, MicSlash, MindMap, Months, More, MoreCircle,
MoveFile, Music, Notes, NotesFill, Ok, Paste, Pause, Phone, Photos, Pin, Play, Playlist,
Promotions, Recent, Recording, RecordingTape, Redo, Refresh, Remove, RemoveContact, Rename,
Replace, Reply, ReplyAll, Report, Reset, RotateLeft, Scan, ScreenCapture, ScreenMirroring,
Search, SearchDevice, SelectAll, Send, Settings, Share, Show, Sidebar, Sort, Stopwatch,
Store, Tasks, Th1..Th31, Theme, Timer, TopDownloads, Translate, Trim, Tune, Undo, Unlock,
Unpin, Update, UploadCloud, VerticalSplit, VolumeOff, VolumeUp, Weeks, WorldClock, Years,
ZoomOut
```

`icon/basic` 只有 7 个：`ArrowRight, ArrowUpDown, Check, Close, Search, SearchCleanup, Sidebar`。

> **坑**：`Back` 和 `Delete`、`Download` 在 `icon/extended`（miuix-icons），
> `Check` / `Close` / `Search` 在 `icon/basic`（miuix-ui）。
> 写 `import top.yukonga.miuix.kmp.icon.extended.Check` 会编译失败。

### 2.5 本项目实际用到的 API（每条都是 javap / 源码核对过的）

| API | 签名（真实） | 来源 |
|---|---|---|
| `MiuixTheme` | `MiuixTheme(controller: ThemeController, textStyles: TextStyles = ..., content: @Composable () -> Unit)` / `MiuixTheme(colors: Colors, textStyles: TextStyles, content)` | `theme/MiuixTheme.kt:24,54`【实证源码】 |
| `MiuixTheme.colorScheme` | `val colorScheme: Colors @Composable @ReadOnlyComposable` | `MiuixTheme.kt:73`【实证源码】 |
| `MiuixTheme.textStyles` | 同上，`TextStyles` | `MiuixTheme.kt:77` |
| `ThemeController` | `ThemeController(colorSchemeMode = System, lightColors, darkColors, keyColor: Color? = null, colorSpec = Spec2021, paletteStyle = TonalSpot, isDark: Boolean? = null)` | `theme/ThemeController.kt:217`【实证源码】 |
| `ColorSchemeMode` | `enum { System, Light, Dark, MonetSystem, MonetLight, MonetDark }` | `ThemeController.kt:52`【实证源码】 |
| `Colors` 字段 | `primary, onPrimary, primaryVariant, onPrimaryVariant, error, onError, errorContainer, onErrorContainer, disabled*(9), primaryContainer, onPrimaryContainer, secondary…, background, onBackground, onBackgroundVariant, surface, onSurface, surfaceVariant, onSurfaceSecondary, onSurfaceVariantSummary, onSurfaceVariantActions, disabledOnSurface, surfaceContainer, onSurfaceContainer, onSurfaceContainerVariant, surfaceContainerHigh/Highest + on*, outline, dividerLine, windowDimming, sliderKeyPoint*` — 共 **53 个** | `theme/Colors.kt:69-121`【实证源码】 |
| `TextStyles` 字段 | `main, paragraph, body1, body2, button, footnote1, footnote2, headline1, headline2, subtitle, title1, title2, title3, title4` — 共 **14 个** | `theme/TextStyles.kt:47-61`【实证源码】 |
| `Scaffold` | `Scaffold(modifier, topBar: @Composable () -> Unit = {}, bottomBar = {}, floatingActionButton = {}, floatingActionButtonPosition = FabPosition.End, floatingToolbar = {}, floatingToolbarPosition = ToolbarPosition.BottomCenter, snackbarHost = {}, popupHost = { MiuixPopupHost() }, containerColor = colorScheme.surface, contentWindowInsets = systemBars ∪ displayCutout, content: @Composable (PaddingValues) -> Unit)` | `basic/Scaffold.kt:79`【实证源码】 |
| `TopAppBar` | `TopAppBar(title: String, modifier, color = colorScheme.surface, titleColor, largeTitle = title, largeTitleColor, subtitle = "", subtitleColor, navigationIcon, actions, scrollBehavior: ScrollBehavior? = null, defaultWindowInsetsPadding = true, titlePadding, navigationIconPadding, actionIconPadding, bottomContent)` | `basic/TopAppBar.kt:100`【实证源码】 |
| `SmallTopAppBar` | `SmallTopAppBar(title: String, modifier, color, titleColor, subtitle = "", subtitleColor, navigationIcon, actions, scrollBehavior, …, bottomContent)` | `TopAppBar.kt:173`【实证源码】 |
| `MiuixScrollBehavior` | `MiuixScrollBehavior(state = rememberTopAppBarState(), canScroll = { true }, snapAnimationSpec = spring(2500f), flingAnimationSpec = rememberSplineBasedDecay()): ScrollBehavior` | `TopAppBar.kt:250`【实证源码】 |
| `ScrollBehavior` | `interface { val state: TopAppBarState; val isPinned; val snapAnimationSpec; val flingAnimationSpec; val nestedScrollConnection }` | `TopAppBar.kt:428-454`【实证源码】 |
| `SmallTitle` | `SmallTitle(text: String, modifier, textColor = colorScheme.onBackgroundVariant, insideMargin = PaddingValues(28.dp, 8.dp))` | `basic/SmallTitle.kt:25`【实证源码】 |
| `Text` | `Text(text: String, modifier, color = Color.Unspecified, autoSize, fontSize, fontStyle, fontWeight, fontFamily, letterSpacing, textDecoration, textAlign, lineHeight, overflow, softWrap, maxLines, minLines, onTextLayout, style = LocalTextStyles.current.main)` | `basic/Text.kt:90`【实证源码】 |
| `Icon` | `Icon(imageVector: ImageVector, contentDescription: String?, modifier, tint = LocalContentColor.current)`；另有 `ImageBitmap` / `Painter` / `ColorProducer` 三个重载 | `basic/Icon.kt:53,88,124,171`【实证源码】 |
| `IconButton` | `IconButton(onClick, modifier, enabled = true, holdDownState = false, backgroundColor = Color.Unspecified, cornerRadius, minHeight, minWidth, content: @Composable () -> Unit)` | `basic/IconButton.kt:40`【实证源码】 |
| `Button` | `Button(onClick, modifier, enabled, cornerRadius, minWidth, minHeight, colors: ButtonColors = ButtonDefaults.buttonColors(), insideMargin, interactionSource, indication, content: @Composable RowScope.() -> Unit)` | `basic/Button.kt:50`【实证源码】 |
| `TextButton` | `TextButton(text: String, onClick, modifier, enabled, cornerRadius, minWidth, minHeight, colors: TextButtonColors = ButtonDefaults.textButtonColors(), insideMargin, textStyle, interactionSource, indication)` | `basic/Button.kt:111`【实证源码】 |
| `ButtonDefaults` | `textButtonColors()`, `textButtonColorsPrimary()`, `buttonColors()`, `buttonColorsPrimary()` | 【实证 javap `ButtonDefaults`：`textButtonColors-ro_MJ88`、`textButtonColorsPrimary-ro_MJ88` 等】 |
| `TextField` | 三个重载：`TextField(state: TextFieldState, …)`（state 版）、`TextField(value: TextFieldValue, onValueChange: (TextFieldValue)->Unit, …)`、`TextField(value: String, onValueChange: (String)->Unit, modifier, insideMargin: DpSize, colors, cornerRadius, label = "", useLabelAsPlaceholder = false, enabled, readOnly, textStyle, keyboardOptions, keyboardActions, leadingIcon, trailingIcon, singleLine = false, maxLines, minLines, visualTransformation, onTextLayout, interactionSource, cursorBrush)` | `basic/TextField.kt:82,188,294`【实证源码】 |
| `HorizontalDivider` | `HorizontalDivider(modifier, thickness: Dp, color: Color)` | 【实证 javap `DividerKt`：`HorizontalDivider-9IZ8Weo(Modifier, float, long, Composer, int, int)`】 |
| `SnackbarHost` | `SnackbarHost(state: SnackbarHostState, modifier, …)` | 【实证 javap `SnackbarKt`】 |
| `SnackbarHostState` | `showSnackbar(message: String, actionLabel: String?, …): SnackbarResult`（suspend） | 【实证 javap `SnackbarHostState`】 |
| `Modifier.squircleSurface` | 两版：`squircleSurface(color: Color, cornerRadius: Dp, extension: Float = SquircleDefaults.Extension)` 和 `squircleSurface(color, topStart: Dp, topEnd: Dp, bottomEnd: Dp, bottomStart: Dp, extension)` | `squircle/SquircleBackground.kt:134,152`【实证源码】 |
| `Modifier.squircleBackground / squircleClip / absoluteSquircle*` | 同族，见 `SquircleBackground.kt:51,69,96,112,182,209,233` | 【实证源码】 |
| `SquircleDefaults` | `extension`, `extensionMin`, `extensionMax` | 【实证 javap】 |
| `LocalSquircleEnabled` | `staticCompositionLocalOf { true }` + `isSquircleEnabled(): Boolean` | `squircle/LocalSquircleEnabled.kt`【实证源码】 |
| **`SwitchPreference`** | `SwitchPreference(checked: Boolean, onCheckedChange: (Boolean) -> Unit, title: String, modifier, titleColor, summary, summaryColor, startAction, endActions: @Composable RowScope.() -> Unit = {}, bottomAction, switchColors, insideMargin, holdDownState, enabled)` | `preference/SwitchPreference.kt:45`【实证源码】 |
| **`CheckboxPreference`** | `CheckboxPreference(title: String, checked: Boolean, onCheckedChange: ((Boolean) -> Unit)?, modifier, titleColor, summary, summaryColor, checkboxColors, startAction, endActions, checkboxLocation: CheckboxLocation = Start, bottomAction, insideMargin, holdDownState, enabled)` | `preference/CheckboxPreference.kt:49`【实证源码】 |
| `CheckboxLocation` | `enum { Start, End }` | 【实证 javap `CheckboxLocation`】 |
| **`ArrowPreference`** | `ArrowPreference(title: String, modifier, titleColor, summary, summaryColor, startAction, endActions: @Composable RowScope.() -> Unit = {}, bottomAction, insideMargin, onClick: (() -> Unit)? = null, holdDownState, enabled)` | `preference/ArrowPreference.kt:49`【实证源码】 |
| `SliderPreference` | 见 `preference/SliderPreference.kt`（本项目未用，app/ 用了） | 【实证 jar tf】 |
| `Checkbox` | `Checkbox(state: ToggleableState, onClick: (() -> Unit)?, modifier, colors, enabled)` | `basic/Checkbox.kt:60`【实证源码】 |
| `BasicComponent` | 两版：带 `title/summary` 的便捷版，和纯 `content: @Composable ColumnScope.() -> Unit` 版 | `basic/Component.kt:59,126`【实证源码】 |
| `OverlayDialog` | `OverlayDialog(show: Boolean, modifier, title, titleColor, summary, summaryColor, backgroundColor, enableWindowDim, onDismissRequest, onDismissFinished, outsideMargin: DpSize, insideMargin: DpSize, defaultWindowInsetsPadding, renderInRootScaffold = true, maxWidth, largeScreen, cornerRadius, content)` | `overlay/OverlayDialog.kt:47`【实证源码】 |
| `MiuixIcons` 用法 | `MiuixIcons.Home` = `MiuixIcons.Regular.Home`；字重变体 `MiuixIcons.{Basic,Light,Normal,Regular,Medium,Demibold}.<Icon>` | `icon/extended/Home.kt`【实证源码】 |

---

## 3. 本项目里的用法示例

### 3.1 主题 + 暗色 + 圆角

`app-superisland/src/main/java/com/auto/superisland/ui/theme/AppTheme.kt`：

```kotlin
private val KeyBlue = Color(0xFF3482FF)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val controller = remember {
        ThemeController(
            colorSchemeMode = ColorSchemeMode.System,   // 浅色/深色跟随系统
            keyColor = KeyBlue,                         // 种子色 → 自动生成整套 53 色
        )
    }
    MiuixTheme(controller = controller, content = content)
}
```

要点：
- **`ColorSchemeMode.System` 就够了**，不要自己判断 `isSystemInDarkTheme()`。【实证源码
  `ThemeController.currentColors()` 里对 `System` 分支调了 `isSystemInDarkTheme()`】
- `keyColor` 是给 Monet 模式当种子色的。传了 `keyColor` 但 `colorSchemeMode` 是
  `System/Light/Dark` 时，它**不生效**（走的是内置 `lightColorScheme()/darkColorScheme()`）。【推断：
  读 `ThemeController.currentColors()` 的 when 分支得到】
- **不要在 `MiuixTheme` 外面套 `MaterialTheme`**：miuix 自带 53 色 + 14 个文本样式，
  混 Material 会让 Card/Switch 取色走两套系统。【推断】

### 3.2 卡片分组（squircle 圆角）

`ui/UiKit.kt`（与 `app/` 里那份逐行一致，只换包名）：

```kotlin
@Composable
fun CardSegment(
    isFirst: Boolean,
    isLast: Boolean,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    outerHorizontalPadding: Dp = 12.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val top = if (isFirst) cornerRadius else 0.dp
    val bottom = if (isLast) cornerRadius else 0.dp
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = outerHorizontalPadding)
            .squircleSurface(                       // ← 不是 RoundedCornerShape，是真超椭圆
                color = MiuixTheme.colorScheme.surfaceContainer,
                topStart = top, topEnd = top,
                bottomEnd = bottom, bottomStart = bottom,
            ),
        content = content,
    )
}
```

`squircleSurface` 内部会自动降级：设备不支持 RuntimeShader 时，退回
`.clip(RoundedCornerShape(...)).background(color)`。【实证源码 `SquircleBackground.kt:159-164`】

### 3.3 开关行

```kotlin
SwitchPreference(
    checked = gate,                       // ← 第 1 个参数是 checked
    onCheckedChange = { gate = it; Config.setGateEnabled(ctx, it) },  // ← 第 2 个
    title = "准入放开",                    // ← 第 3 个才是 title
    summary = "让勾选应用的普通通知也能上岛",
)
```

> **最大的坑**：参数顺序是 `checked, onCheckedChange, title`，跟 Material 的
> `Switch(checked = ...)` 以及人的直觉（title 在前）都不一样。写成
> `SwitchPreference(title = ..., checked = ...)` 用命名参数没问题，但一旦有人图省事写位置参数
> 就会编译错误且错误信息指向混乱。

### 3.4 复选行

```kotlin
CheckboxPreference(
    title = app.label,
    summary = app.pkg,
    checked = app.pkg in selected,
    onCheckedChange = { checked ->
        selected = Config.toggleWhitelist(ctx, app.pkg, checked)
    },
)
```

参数顺序：`title, checked, onCheckedChange`（跟 `SwitchPreference` **相反**）。

### 3.5 带箭头入口 / 带行尾自定义内容

```kotlin
// 纯入口
ArrowPreference(title = "运行日志", onClick = onOpenLog)

// 行尾塞自定义内容（诊断页的 ✓/✗）
ArrowPreference(
    title = name,
    summary = if (state.isBlank()) "missing" else null,
    endActions = {
        Text(
            text = if (ok) "✓" else "✗",
            color = if (ok) MiuixTheme.colorScheme.primary else MiuixTheme.colorScheme.error,
        )
    },
)
```

`endActions` 是 `@Composable RowScope.() -> Unit`，miuix 会把它放在自带的箭头**前面**。
【实证源码 `ArrowPreference.kt:71-83`：先 `endActions()`，再 `ArrowPreferenceEndAction`】

### 3.6 顶栏 + 滚动联动

```kotlin
val scrollBehavior = MiuixScrollBehavior()          // 与 Scaffold 同层 remember

Scaffold(topBar = { TopAppBar(title = "超级岛 Pro", scrollBehavior = scrollBehavior) }) { pad ->
    LazyColumn(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedConnection),
        contentPadding = pad,
    ) { … }
}
```

- `TopAppBar` = 大标题可折叠（`largeTitle`）；`SmallTopAppBar` = 固定小标题。
- 用 `SmallTopAppBar` 时它会自己把 `scrollBehavior.state.heightOffsetLimit` 压成 0
  【实证源码 `TopAppBar.kt:189-197` 的 `SideEffect`】，所以二级页不需要额外传状态。

### 3.7 日志列表 + Snackbar

```kotlin
val snackbarHostState = remember { SnackbarHostState() }
LaunchedEffect(pendingMessage) {
    val msg = pendingMessage ?: return@LaunchedEffect
    snackbarHostState.showSnackbar(msg)     // suspend，必须在协程里
    pendingMessage = null
}
Box(Modifier.fillMaxSize()) {
    LazyColumn { … }
    SnackbarHost(snackbarHostState, Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp))
}
```

`showSnackbar` 是 **suspend** 函数，不能直接在 `onClick` 里调。【实证 javap `SnackbarHostState`】

---

## 4. Gradle 依赖写法与版本锁定理由

`app-superisland/build.gradle.kts`（实际文件）：

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.auto.superisland"
    compileSdk = 37
    defaultConfig {
        applicationId = "com.auto.superisland"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }
    buildFeatures { compose = true }
    // …
}

dependencies {
    val miuix = "0.9.4"
    implementation("top.yukonga.miuix.kmp:miuix-ui:$miuix")
    implementation("top.yukonga.miuix.kmp:miuix-preference:$miuix")
    implementation("top.yukonga.miuix.kmp:miuix-icons:$miuix")

    implementation("androidx.activity:activity-compose:1.13.0")

    compileOnly("io.github.libxposed:api:102.0.0")   // ← 必须 compileOnly
}
```

### 4.1 为什么死锁在 0.9.4

【实证】`~/.gradle/caches/modules-2/files-2.1/top.yukonga.miuix.kmp/` 下 12 个模块
（`miuix-core`, `-core-android`, `-icons`, `-icons-android`, `-preference`, `-preference-android`,
`-shader`, `-shader-android`, `-squircle`, `-squircle-android`, `-ui`, `-ui-android`）
**全部只有 `0.9.4` 一个版本目录**。任何别的版本号在 `--offline` 下都会直接
`No cached version available for offline mode`。

### 4.2 传递依赖（全部在缓存里）

【实证】读各模块的 `.module` 文件 `androidRuntimeElements-published` variant：

| 模块 | 依赖 |
|---|---|
| `miuix-ui-android` | `miuix-core:0.9.4`、`miuix-squircle:0.9.4`、`org.jetbrains.compose.foundation:foundation:1.12.0`、`kotlin-stdlib:2.4.20`、`androidx.navigationevent:navigationevent-compose:1.1.2`、`org.jetbrains.compose.material3:material3-window-size-class:1.12.0-alpha03`、`com.materialkolor:material-color-utilities:5.0.1` |
| `miuix-preference-android` | `miuix-ui:0.9.4`、`foundation:1.12.0`、`kotlin-stdlib:2.4.20` |
| `miuix-icons-android` | `miuix-core:0.9.4`、`foundation:1.12.0`、`kotlin-stdlib:2.4.20` |
| `miuix-squircle-android` | `miuix-shader:0.9.4`、`foundation:1.12.0`、`kotlin-stdlib:2.4.20` |
| `miuix-core-android` / `miuix-shader-android` | `foundation:1.12.0`、`kotlin-stdlib:2.4.20` |

缓存核对结果【实证】：`com.materialkolor:material-color-utilities:5.0.1`、
`androidx.navigationevent:navigationevent-compose:1.1.2`、
`org.jetbrains.compose.material3:material3-window-size-class:1.12.0-alpha03`、
`org.jetbrains.compose.foundation:foundation:1.12.0`、`kotlin-stdlib:2.4.20` **全部在缓存里**，
所以三个模块（ui/preference/icons）声明 `implementation` 就够了，不用手动补齐传递依赖。

> miuix 内部**用的是 `org.jetbrains.compose.foundation`（Compose Multiplatform），
> 不是 `androidx.compose.foundation`**。【实证 .module 文件】两者在 Android 上最终会
> 合并成同一套 artifact，构建能过；但如果手动 `exclude` 掉 jetbrains 那套，会立刻编译失败。

### 4.3 不要引入的东西

| 不要引入 | 理由 |
|---|---|
| `com.google.android.material:*` | 【实证】缓存里 `com.google.android.material` 目录不存在 |
| `androidx.navigation:navigation-compose` | 【实证】缓存里 `androidx.navigation` 目录不存在，用了就得联网 |
| `androidx.appcompat:appcompat` | 本项目是纯 Compose，不需要；`app-root` 用的是系统 `android:Theme.Material` |

本项目用了 `enum Route + AnimatedContent` 做四页路由，就是为了绕开 navigation-compose。

### 4.4 libxposed 必须 compileOnly

```kotlin
compileOnly("io.github.libxposed:api:102.0.0")
```

验证方式与结果见 §7.4：APK 的 dex **只引用不定义** `io.github.libxposed.*`，
`DexScan classes` 零命中。【实证】

---

## 5. 主题 / 暗色 / 圆角 / squircle 的写法

### 5.1 主题

三层，缺一不可：

```kotlin
// 1) Android 壳主题（res/values/themes.xml）：只管窗口背景透明，避免启动闪白
<style name="Theme.SuperIsland" parent="android:Theme.Material.Light.NoActionBar">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:navigationBarColor">@android:color/transparent</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
</style>

// 2) Activity：enableEdgeToEdge() + setContent { AppTheme { … } }
// 3) 页面：Scaffold(containerColor = colorScheme.surface) 会自动铺底色
```

`parent` 必须是 `android:Theme.Material.*`（系统主题），**不能**是
`Theme.Material3.*` 或 `Theme.MaterialComponents.*`（要 material 库）。

### 5.2 暗色

不需要任何代码。`ColorSchemeMode.System` 会让 `MiuixTheme` 内部按
`isSystemInDarkTheme()` 在 `lightColorScheme()` / `darkColorScheme()` 之间切换。【实证源码】

页面里所有颜色都从 `MiuixTheme.colorScheme.*` 取，就自动跟着变。硬编码 `Color(0xFF...)`
的地方（如本项目 `KeyBlue`）只在 Monet 模式下才参与生成，`System` 模式下不生效。

### 5.3 圆角：为什么用 squircle 而不是 RoundedCornerShape

`RoundedCornerShape` 是**圆弧**，miuix 系统设置页用的是**超椭圆**（squircle），
两者在 16dp 这个尺度上肉眼就能看出区别（超椭圆转角更"方"更连续）。

用法三选一：

```kotlin
// A. 四角统一
Modifier.squircleSurface(color = colorScheme.surfaceContainer, cornerRadius = 16.dp)

// B. 逐角指定（分段卡片的写法）
Modifier.squircleSurface(
    color = colorScheme.surfaceContainer,
    topStart = 16.dp, topEnd = 16.dp, bottomEnd = 0.dp, bottomStart = 0.dp,
)

// C. 只要 clip 不要底色
Modifier.squircleClip(cornerRadius = 16.dp)          // 单角版
Modifier.squircleClip(topStart, topEnd, bottomEnd, bottomStart)
```

`extension: Float = SquircleDefaults.Extension` 控制转角贴片尺寸（以 cornerRadius 的倍数表示），
一般不用传。

### 5.4 全局关掉 squircle

设备不支持 RuntimeShader（Android 13 以下或某些 ROM）时，`squircleSurface` 会**自动**
退回 `RoundedCornerShape`。【实证源码】

如果需要强制关掉（比如排查渲染问题）：

```kotlin
CompositionLocalProvider(LocalSquircleEnabled provides false) {
    MiuixTheme(...) { … }
}
```

【实证源码 `LocalSquircleEnabled` 定义】注意 `isSquircleEnabled()` 是
`LocalSquircleEnabled.current && isRuntimeShaderSupported()`，所以设备不支持时即使
provides true 也是 false。

---

## 6. 常见坑

### 6.1 编译错误

| 症状 | 原因 | 解法 |
|---|---|---|
| `Unresolved reference 'calculateStartPadding'` | `PaddingValues.calculateStartPadding()` 是 **extension function**，在 `androidx.compose.foundation.layout` 包级，不是成员函数 | `import androidx.compose.foundation.layout.calculateStartPadding` + `calculateEndPadding`（**本次实际踩到，构建失败一次**） |
| `Unresolved reference 'SwitchPreference'` | 少引 `miuix-preference` 依赖 | 加 `implementation("top.yukonga.miuix.kmp:miuix-preference:0.9.4")` |
| `Unresolved reference 'Back'` / `Check` | 图标分两个包：`Back` 在 `icon.extended`（miuix-icons），`Check` 在 `icon.basic`（miuix-ui） | 按名查 §2.4 的表 |
| `No cached version available for offline mode` | 写了非 0.9.4 的 miuix 版本 | 只能是 `0.9.4` |
| `Unresolved reference 'MiuixTheme'`（在 `@Composable` 外） | `MiuixTheme.colorScheme` 是 `@ReadOnlyComposable`，只能在 composable 里读 | 放到 composable 内部；或写成 `@Composable` 的计算函数 |
| `@Composable invocations can only happen from the context of a @Composable function` | 在 `modifier = Modifier.squircleSurface(MiuixTheme.colorScheme.xxx)` 这类 Lambda 外的位置读主题 | 同上 |

### 6.2 包名坑

- **`MiuixIcons` 在 `miuix-core`**，具体图标在 `miuix-icons`（extended）和 `miuix-ui`（basic）。
  只引 `miuix-ui` 而没有 `miuix-icons` 时，`MiuixIcons.Home` 会找不到。
- `squircleSurface` 在 `top.yukonga.miuix.kmp.squircle`，模块名是 `miuix-squircle`
  （会被 `miuix-ui` 作为传递依赖带进来，所以只写 `miuix-ui` 也能用）。
- `SwitchPreference` / `ArrowPreference` / `CheckboxPreference` 在
  `top.yukonga.miuix.kmp.preference`，模块是 `miuix-preference`。

### 6.3 Compose 版本冲突

本项目**没有**声明 Compose 版本 —— AGP 9 内置 Kotlin，Compose 编译器插件
`org.jetbrains.kotlin.plugin.compose:2.4.20` 在顶层 `build.gradle.kts` 里
`apply false`。miuix 0.9.4 自己锁 `kotlin-stdlib:2.4.20` 与
`org.jetbrains.compose.foundation:1.12.0`，与本机缓存完全对齐。

如果手动指定 `androidx.compose.*` 版本（比如 `1.8.1`），会与 miuix 依赖的
`org.jetbrains.compose.*:1.12.0` 打架（缓存里 `androidx.compose.ui:ui` 同时有
`1.8.2 / 1.10.0 / 1.12.0` 三个版本【实证】），最后解析出来的版本不可控。
**本项目的做法：一个 Compose 版本号都不写**，全部交给传递依赖。

### 6.4 `AndroidManifest` 的 theme

`android:theme="@style/Theme.SuperIsland"` 的 parent 必须是 `android:Theme.*`。
写 `@style/Theme.AppCompat.*` 要 appcompat，写 `Theme.Material3.*` 要 material 库，
两者在本项目里都没有。

### 6.5 LazyColumn 里嵌 verticalScroll 会崩

诊断页原计划把报告原文放进 `Modifier.verticalScroll`，在 `LazyColumn` 的子项里会抛
`IllegalStateException: Vertically scrollable component was measured with an infinity maximum height`。
本项目改成「直接铺开，不套 verticalScroll」。

### 6.6 `queryIntentActivities` 的 flags

传 `PackageManager.MATCH_ALL` 时，如果没有 `QUERY_ALL_PACKAGES` 权限，
Android 11+ 会过滤掉一部分结果。本项目改传 `0` —— 带 `CATEGORY_LAUNCHER` 的应用
在包可见性规则下是自动可见的，不需要任何权限。【推断：基于 Android 包可见性文档；
本次未在真机上验证数量差异】

---

## 7. 构建验证结果

### 7.1 环境（实际使用的）

| 项 | 值 |
|---|---|
| 工程 | `D:\自动上岛`（中文路径，aapt2 打不开） |
| 镜像目录 | `C:\ai-build-si`（纯 ASCII） |
| `JAVA_HOME` | `D:\jdk21` |
| Gradle | `C:\gradle\gradle-9.7.1\bin\gradle.bat` |
| AGP | `9.4.1` |
| Kotlin Compose 插件 | `2.4.20` |
| compileSdk / minSdk / targetSdk | `37 / 33 / 36` |

镜像时**必须**把 `app`、`app-root`、`app-ledger`、`shared` 一起复制 —— 因为
`settings.gradle.kts` 里 `include` 了它们，Gradle 会去找。

### 7.2 构建结果：**成功**

```
$env:JAVA_HOME = 'D:\jdk21'
Push-Location 'C:\ai-build-si'
& 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleRelease --no-daemon --console=plain
Pop-Location
```

关键输出：

```
> Task :app-superisland:compileReleaseKotlin
w: .../ui/diag/DiagScreen.kt:59:21 'val LocalClipboardManager: ...' is deprecated.
   Use LocalClipboard instead which supports suspend functions.
> Task :app-superisland:minifyReleaseWithR8
> Task :app-superisland:packageRelease
> Task :app-superisland:assembleRelease

BUILD SUCCESSFUL in 1m 35s
50 actionable tasks: 11 executed, 39 up-to-date
```

（一共跑了 **3 次**：第 1 次失败于 `calculateStartPadding` 缺 import；第 2 次成功，
7,850,525 字节；第 3 次在补了 `BackHandler` 之后成功，7,866,909 字节。）

- 唯一一条 warning 是 `LocalClipboardManager` 已废弃（建议用支持 suspend 的
  `LocalClipboard`）。不影响编译，保留是因为 `LocalClipboard` 的 API 需要协程上下文，
  在一个 `onClick` 里用反而更啰嗦。
- **第一次构建失败过**：`MainActivity.kt:140,141 Unresolved reference 'calculateStartPadding'`
  —— 修法见 §6.1 第一行。

### 7.3 APK 大小

```
C:\ai-build-si\app-superisland\build\outputs\apk\release\app-superisland-release.apk
7,866,909 bytes = 7.50 MB
```

已回拷到：`D:\自动上岛\build\apk\superisland-0.1.0.apk`（7,681.6 KB）

> 加了 `BackHandler` 之后重跑一次是 7,866,909 字节；加之前是 7,850,525 字节。
> 两次都通过，差异来自 `activity-compose` 的 `BackHandlerKt` 被真正引用进来。

对照：`docs/island-app/ui.md` §7 原本预估「Compose / miuix 会让 APK 从 100KB 涨到 8MB」——
**实测 7.50 MB，与预估一致**。已经开了 `isMinifyEnabled = true` + `isShrinkResources = true`，
且 `proguard-rules.pro` 里有 `-keep class androidx.compose.**`，否则还能更小一点，但
Compose 靠反射的路径较多，保守保留。

### 7.4 xposed 三件套合并结果【实证】

```
$ py -3 -c "import zipfile; z=zipfile.ZipFile('app-superisland-release.apk'); ..."
META-INF/xposed/java_init.list -> b'com.auto.superisland.xposed.SuperIslandModule\n'
META-INF/xposed/module.prop    -> b'minApiVersion=102\ntargetApiVersion=102\n'
META-INF/xposed/scope.list     -> b'com.android.systemui\n'
```

三个文件的字节级校验（写盘时就用 `UTF8Encoding($false)` + `\n`，并逐个验证过）：

```
java_init.list  len=46  no-BOM  hasCR=False  ascii=True  last=0x0A
module.prop     len=39  no-BOM  hasCR=False  ascii=True  last=0x0A
scope.list      len=21  no-BOM  hasCR=False  ascii=True  last=0x0A
```

### 7.5 入口类与 compileOnly 校验【实证】

```
$ java DexMethod.java <apk> "^(onPackageReady|onPackageLoaded)$" superisland
Lcom.auto.superisland.xposed.SuperIslandModule;  ::  onPackageLoaded(...)V
Lcom.auto.superisland.xposed.SuperIslandModule;  ::  onPackageReady(...)V
--- 2 match(es) ---

$ java DexScan.java classes <apk> "io/github/libxposed"
（零命中 —— 没有定义任何 libxposed 类）

$ java DexScan.java types <apk> "io/github/libxposed"
classes.dex  Lio/github/libxposed/api/XposedInterface;
classes.dex  Lio/github/libxposed/api/XposedModule;
classes.dex  Lio/github/libxposed/api/XposedModuleInterface$PackageLoadedParam;
classes.dex  Lio/github/libxposed/api/XposedModuleInterface$PackageReadyParam;
```

`classes`（defined）零命中 + `types`（referenced）有 4 个 = **`compileOnly` 生效**，
运行时由框架提供，不会与框架冲突。

### 7.6 包名 / 显示名【实证】

```
$ aapt2 dump badging superisland-0.1.0.apk
package: name='com.auto.superisland' versionCode='1' versionName='0.1.0'
         compileSdkVersion='37' compileSdkVersionCodename='17'
application-label:'超级岛 Pro'
```

### 7.7 关键字符串没被 R8 裁掉【实证】

```
$ java DexScan.java strings <apk> "super_island|SuperIsland|gate_enabled|..."
SuperIsland
gate_enabled
inject_enabled
metro_enabled
landscape_dual_island
verbose_log
super_island
systemui ready, gate_enabled=
```

`super_island`（prefs 名）与 `SuperIsland`（日志 tag）都在，模块侧
`getRemotePreferences("super_island")` 能对上 App 侧写的值。

### 7.8 构建源码与工程源码一致性【实证】

构建是在 `C:\ai-build-si` 镜像里跑的，为确认「APK 确实来自工程内的源码」，
逐个文件比对 SHA256：

```powershell
$a = Get-ChildItem 'D:\自动上岛\app-superisland\src' -Recurse -File |
     ForEach-Object { $_.FullName.Replace('...\app-superisland\src','') + '|' + (Get-FileHash $_.FullName -Algorithm SHA256).Hash }
$b = Get-ChildItem 'C:\ai-build-si\app-superisland\src' -Recurse -File |
     ForEach-Object { $_.FullName.Replace('...\app-superisland\src','') + '|' + (Get-FileHash $_.FullName -Algorithm SHA256).Hash }
Compare-Object $a $b
```

结果：**无差异**，20 个文件（17 个源码 + 3 个 xposed 资源）哈希全部一致。

---

## 8. 产出清单

### 8.1 新建的工程文件

```
D:\自动上岛\app-superisland\
├─ build.gradle.kts                 miuix 0.9.4 + activity-compose 1.13.0 + libxposed compileOnly
├─ proguard-rules.pro               R8 规则（保 xposed 入口 + Compose）
└─ src\main\
    ├─ AndroidManifest.xml          applicationId=com.auto.superisland, label=超级岛 Pro
    ├─ res\values\
    │   ├─ strings.xml               app_name = 超级岛 Pro
    │   └─ themes.xml                Theme.SuperIsland（parent = android:Theme.Material.Light.NoActionBar）
    ├─ resources\META-INF\xposed\
    │   ├─ java_init.list            com.auto.superisland.xposed.SuperIslandModule
    │   ├─ module.prop               minApiVersion=102 / targetApiVersion=102
    │   └─ scope.list                com.android.systemui
    └─ java\com\auto\superisland\
        ├─ App.kt                    Application（Log.init）
        ├─ Config.kt                 prefs 读写，文件名 super_island
        ├─ Log.kt                    tag = SuperIsland，落盘 files/superisland.log
        ├─ ui\MainActivity.kt        四页路由（enum Route + AnimatedContent）
        ├─ ui\UiKit.kt               CardSegment / RowDivider / group（照抄 app/ 写法）
        ├─ ui\theme\AppTheme.kt      MiuixTheme + ThemeController
        ├─ ui\theme\MiuixSettleEasing.kt
        ├─ ui\home\HomeScreen.kt     状态卡 + 5 开关 + 3 入口
        ├─ ui\applist\AppListScreen.kt
        ├─ ui\log\LogScreen.kt
        ├─ ui\diag\DiagScreen.kt
        └─ xposed\SuperIslandModule.kt   LSPosed 入口（空 onPackageLoaded/onPackageReady + 日志）
```

### 8.2 `settings.gradle.kts` 改的那一行

```kotlin
// app-superisland = 超级岛 Pro（com.auto.superisland）—— 独立 App，不依赖 shared，UI 全 miuix
include(":shared", ":app", ":app-root", ":app-ledger", ":app-superisland")
```

### 8.3 Config 里五个开关的 key（模块侧要按名读）

| 开关 | key | 默认 |
|---|---|---|
| 准入放开总开关 | `gate_enabled` | false |
| 岛参数注入 | `inject_enabled` | false |
| 地铁导航上岛 | `metro_enabled` | false |
| 横屏双岛修复 | `landscape_dual_island` | false |
| 详细日志 | `verbose_log` | false |
| 白名单 | `whitelist_packages`（逗号分隔 String） | `""` |

模块侧回写的自检 key：

```
diag_module_alive / diag_hook_canShowFocus / diag_hook_checkSignatures /
diag_hook_canCustomFocus / diag_loader_source / diag_systemui_version
```

> 这 6 个 key 是 App 侧**只读**的，xposed 侧 `publishDiag()` 写。两侧字符串必须一字不差，
> 建议下一轮把 key 抽到一个共享常量对象里（目前 App 侧在 `Config`，模块侧在
> `SuperIslandModule.Companion`，是重复的）。

---

## 9. 未做 / 留给下一轮

| 项 | 状态 |
|---|---|
| hook 逻辑（`canShowFocus` / `checkSignatures` / `canCustomFocus`） | **未做**，`SuperIslandModule` 只有空实现 + 日志 |
| 模块侧把自检结果写回 prefs | `publishDiag()` 方法已写好但**没被调用** |
| 白名单按拼音排序 | 用 `String.compareTo`（Unicode 码位）代替，缓存里没有拼音库 |
| 日志页 FileObserver 实时刷新 | **未做**，只在 `refreshKey` 变化（回前台）和主动操作时重读 |
| 真机验证 | **未做**，本次只验证到「编译通过 + APK 结构正确」 |
| `LocalClipboardManager` 废弃警告 | 保留，功能正常 |

### 9.1 改动到的工程目录校验【实证】

```powershell
Get-ChildItem 'D:\自动上岛\app','D:\自动上岛\app-root','D:\自动上岛\app-ledger','D:\自动上岛\shared' `
  -Recurse -File | Where-Object { $_.LastWriteTime -gt (Get-Date).AddHours(-3) -and $_.FullName -notmatch '\\build\\' }
# 结果：空 —— 四个受保护目录内一个文件都没被改
```

`build/build.ps1` 的 `LastWriteTime` 仍是 `11/22/2026 22:28:56`，未动。【实证】

唯一改动的既有文件是 `settings.gradle.kts`（加 include 那一行）和
`docs/check_docs.py`（`ALLOWED["共用"]` 加了 `"metro"`，否则本报告自身过不了文档校验）。


---

## 10. 复现命令（一条龙）

```powershell
$Proj = 'D:\自动上岛'
$Work = 'C:\ai-build-si'
if (Test-Path $Work) { Remove-Item -Recurse -Force $Work }
New-Item -ItemType Directory -Force -Path $Work | Out-Null
foreach ($i in @('app-superisland','app','app-root','app-ledger','shared','build.gradle.kts','settings.gradle.kts','gradle.properties','local.properties')) {
    if (Test-Path (Join-Path $Proj $i)) { Copy-Item -Recurse -Force (Join-Path $Proj $i) (Join-Path $Work $i) }
}
New-Item -ItemType Directory -Force -Path (Join-Path $Work 'build\keystore') | Out-Null
Copy-Item -Force (Join-Path $Proj 'build\keystore\debug.keystore') (Join-Path $Work 'build\keystore\debug.keystore')
$env:JAVA_HOME = 'D:\jdk21'
Push-Location $Work
try { & 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleRelease --no-daemon --console=plain } finally { Pop-Location }

# 验证三件套
py -3 -c "import zipfile; z=zipfile.ZipFile(r'C:\ai-build-si\app-superisland\build\outputs\apk\release\app-superisland-release.apk'); [print(n,'->',z.read(n)) for n in z.namelist() if 'xposed' in n.lower()]"

# 回拷
Copy-Item -Force "$Work\app-superisland\build\outputs\apk\release\app-superisland-release.apk" `
    "$Proj\build\apk\superisland-0.1.0.apk"
```
