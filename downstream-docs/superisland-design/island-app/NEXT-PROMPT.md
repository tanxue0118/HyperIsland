> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 新对话交接：开始做「超级岛 Pro」App

> 项目目录：`D:\自动上岛`
> 当前状态：**文档已定稿，代码一行未写**。本文件是给新对话用的启动提示词 + 交接事实。
> 上一轮曾在 `app-root` 里错误实现过一版 hook 并构建通过，**已全部回滚**
> （`app-root` 的 `AutoIslandModule.java` / `scope.list` 已恢复原状，`xposed/superisland/` 包已删除）。

---

## 1. 直接复制下面这段给新对话

```text
在 D:\自动上岛 里开始实现一个新的独立 App，名字叫「超级岛 Pro」，包名 com.auto.superisland。
注意：
- 这是全新 App，不是改 app-root。
- app-root 是「自动上岛 Pro」（com.auto.island.pro，取餐码直达），一个字都不要动。
- 两个 App 都带「Pro」，别搞混：本 App 桌面名是「超级岛 Pro」，包名 com.auto.superisland。

【先读这些文档，按顺序】
1. docs/island-app/README.md          —— 为什么要独立成 App、与 app-root 的分工
2. docs/island-app/spec.md            —— 需求边界：做什么 / 明确不做什么
3. docs/island-app/architecture.md    —— 模块结构、Gradle、Manifest、ProGuard 全文
4. docs/island-app/hooks.md           —— 要 hook 哪三个方法、ClassLoader 三级策略
5. docs/island-app/build.md           —— 构建接入步骤、环境已知问题
6. docs/island-app/roadmap.md         —— 分期：P0-a → P0-b → P0-c → P3 → P1 → P2
底层事实来源（需要核实细节时再查）：
- docs/shared/superisland/07-callchain-evidence.md   —— 5 层准入链路完整实证
- docs/shared/superisland/03-hook-anchors-table.md   —— 锚点总表（含「哪些无效」对照表）

【本次任务范围】
只做 roadmap.md 里的 P0-a：骨架。目标是证明「模块能被 LSPosed 识别」，不写任何 hook 逻辑。
具体：
- 建 app-superisland/ 模块目录，照 architecture.md §3.2 写 build.gradle.kts
- settings.gradle.kts 加一行 include(":app-superisland")
- 写 AndroidManifest.xml（照 architecture.md §5，用 <queries> 而非 QUERY_ALL_PACKAGES）
- 写 proguard-rules.pro（照 architecture.md §6）
- 写三个 META-INF/xposed 文件：module.prop / java_init.list / scope.list
  ★ 直接照抄 app-root 的（它已验证能被 LSPosed 识别），只改内容不改格式：
      module.prop    与 app-root 完全一致：
                       minApiVersion=102
                       targetApiVersion=102
      java_init.list app-root 是 com.auto.island.pro.xposed.AutoIslandModule
                     本 App 改成 com.auto.superisland.xposed.SuperIslandModule
      scope.list     app-root 是 com.miui.voiceassist
                     本 App 改成 com.android.systemui（这是唯一的实质区别）
  格式要求（app-root 逐字节核对过）：UTF-8 无 BOM、LF 行尾、末尾有换行、纯 ASCII
- 只写这六个类（不要多写）：
    App.java                       Application，初始化 Log
    Config.java                    读写 SharedPreferences（文件名 super_island）
    Log.java                       logcat + 落盘
    ui/MainActivity.java           一页：显示「模块未生效 / 已生效」
    xposed/SuperIslandModule.java  只有 onPackageReady，往 remote prefs 写 diag_module_alive=true
    xposed/XposedContract.java     常量
- App 名字：桌面显示名必须是「超级岛 Pro」
  · 在 res/values/strings.xml 定义 <string name="app_name">超级岛 Pro</string>
  · Manifest 用 android:label="@string/app_name"，不要硬编码
- UI 用纯 Java + AppCompat（androidx.appcompat:appcompat:1.6.1，本机缓存只有这个版本）
  ⚠ 不要引入 Compose / miuix / com.google.android.material（缓存的没有）

【硬约束】
- libxposed API 用 compileOnly，绝不能是 implementation（否则与框架冲突）
- scope.list 只写 com.android.systemui，不要写 miui.systemui.plugin（该进程不存在）
- 不要申请无障碍、通知监听、短信、前台服务权限
- 不要碰 app-root / app / app-ledger / shared 的任何文件
- prefs 名必须是 super_island（不是 auto_island_pro）
- 日志 tag 必须是 SuperIsland（不是 AutoIslandPro）
- 版本号 versionCode=1 / versionName=0.1.0

【构建】
不要直接跑 build/build.ps1（它是 UTF-8 无 BOM + 中文，PowerShell 解析会失败，见 build.md §4.1）。
手工执行：
  1. 镜像到 C:\ai-build-si（要连 shared/app/app-root/app-ledger 一起镜像，因为 settings.gradle.kts include 了它们）
  2. $env:JAVA_HOME='D:\jdk21'
  3. & 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleRelease --no-daemon --console=plain
  4. 回拷到 build\apk\superisland-0.1.0.apk

【构建后必须逐条验证，把结果报给我】
1. APK 大小 80~150 KB（超 2MB 说明依赖打错了）
2. APK 内 META-INF/xposed/ 三个文件内容正确（用 python zipfile 读，逐字贴出来）
3. java DexMethod.java "..\build\apk\superisland-0.1.0.apk" "^(onPackageReady)$" "superisland" 能看到入口类
4. java DexScan.java classes "..\build\apk\superisland-0.1.0.apk" "io/github/libxposed" 必须零命中
5. py -3 capture\axml.py build\apk\superisland-0.1.0.apk 首行是 PACKAGE=com.auto.superisland
6. py -3 docs\check_docs.py 和 py -3 tools\check_links.py 都要 exit 0

【禁止】
- 不要顺手实现 hook（P0-b 才做）
- 不要为了让构建通过去改 app-root 或 shared
- 不要写任何设备设置（settings put 之类）
- 没有真机就明确说「未真机验证」，不要把静态推断写成已验证
```

---

## 2. 如果只想先做 P0-b（跳过骨架）该怎么说

不推荐，但如果你已经确认骨架没问题，把上面提示词的「本次任务范围」替换成：

```text
【本次任务范围】
做 roadmap.md 的 P0-b：准入放开。三个 hook：
1. miui.systemui.notification.focus.FocusNotifUtils.canShowFocus(Context,String,StatusBarNotification)Z → true
2. miui.systemui.notification.focus.SignatureChecker.checkSignatures(String)Z → true
3. miui.systemui.notification.NotificationSettingsManager.canCustomFocus(String)Z → true
全部按「名字 + 返回类型=boolean」双重筛选，不许只按名字取。
hook 必须装在插件 ClassLoader 上（三级策略见 hooks.md §4）：
  ① hook PluginInstance$PluginFactory 的所有 createPluginContext 重载，after 取 Context.getClassLoader()
  ② hook BaseDexClassLoader/PathClassLoader/DexClassLoader/DelegateLastClassLoader 所有构造器做兜底
  ③ 懒加载：hook 主 APK 里必被插件调用的方法，取 chain.getThisObject().getClass().getClassLoader()
必须有幂等保护（同一 loader 只装一次）。
intercept 内部所有异常都要吞掉并 chain.proceed()。
开关 super_island_gate 默认关。
```

---

## 3. 交接事实（新对话需要知道的硬信息）

### 3.1 环境

| 项 | 值 |
|---|---|
| 项目根 | `D:\自动上岛` |
| Gradle | `C:\gradle\gradle-9.7.1\bin\gradle.bat`（已验证存在） |
| JDK | `D:\jdk21`（`bin\java.exe` 已验证存在） |
| AGP | `9.4.1`（顶层 `build.gradle.kts` 声明） |
| compileSdk | `37` |
| keystore | `build/keystore/debug.keystore`（storePass/keyPass = `android`，alias = `debug`） |
| libxposed API | `102.0.0`，本机 Gradle 缓存已有 |
| appcompat 可用版本 | **只有 `1.6.1`** |
| material 库 | **缓存里没有，不要用** |
| 镜像目录 | `C:\ai-build-si`（原项目目录含中文，aapt2 打不开） |
| adb | 配了，但 `adb devices -l` 长期为空 |

### 3.2 现有 App（全部不要动）

| App | 目录 | 包名 | 桌面名 | versionCode | LSPosed 状态 |
|---|---|---|---|---|---|
| 免 root 版 | `app/` | `com.auto.island` | 自动上岛 | 1/2/3 | 不用 LSPosed |
| root 版 | `app-root/` | `com.auto.island.pro` | 自动上岛 Pro | 1000+（现 1007） | ✅ **已验证可被 LSPosed 识别** |
| 自动记账 | `app-ledger/` | `com.auto.ledger` | 自动记账 | 1 | 独立模块 |
| **超级岛 Pro（本次要做）** | `app-superisland/` | `com.auto.superisland` | 超级岛 Pro | 从 1 起 | ❌ 未创建 |

### 3.2.1 重要：app-root 的模块已被 LSPosed 成功识别

用户已确认「自动上岛 Pro 能被 LSPosed 识别」。这意味着：

- ✅ `module.prop` / `java_init.list` / `scope.list` 的**格式**已在真机验证通过
- ✅ `compileOnly("io.github.libxposed:api:102.0.0")` 的依赖方式已验证
- ✅ `-adaptresourcefilecontents META-INF/xposed/java_init.list` 的 ProGuard 规则已验证
- ✅ `packaging { resources { excludes += ... } }` 没有误删 `META-INF/xposed`

**所以 P0-a 只是「换个包名照抄骨架」**，不要在这些已验证的点上做"改进"或"重写"，
照 app-root 来即可。唯一的新变量是 `scope.list` 从 `com.miui.voiceassist`
换成 `com.android.systemui`。

### 3.3 上一轮的关键技术结论（已在 `docs/shared/superisland/` 实证）

必须知道的六条，否则会写错 hook：

1. **准入不是「某个数变成 1」**。真实链路 5 层，插件的 `FocusNotifUtils.canShowFocus`
   走 Provider 读 `<pkg>_focus`，**未设置时 `-1 != 0` → 默认放行**。
   所以 hook 它的真实作用是「把用户显式关掉的重新打开」。
2. **`SignatureChecker` 只在「无 `miui.focus.rv`」分支生效**；带 `rv` 走 `canCustomFocus`。
3. **主 APK 的 `canShowFocusState*` 不是闸门**（只有 `NotificationStatImpl` 统计模块调用）。
   `app-root/src/main/java/com/auto/island/pro/xposed/SystemUiHook.java` 里现在还在 hook 它们，
   **那段代码是确认无效的，不要复制**。
4. **插件不是独立进程**，是 SystemUI 内的独立 ClassLoader。
   scope 只写 `com.android.systemui`。
5. **`Settings.Secure.focus_notifs` 是 SystemUI 写出去的**，手工写它不影响上岛。
6. **`Settings.System.notification_focus_protocol` 才是插件侧总开关**，为 0 时
   `FocusNotifPreHandler.onNotificationPosted:1756` 第一行就 return，任何 App 都不会成岛。

### 3.4 已确认无效的锚点（不要 hook）

| 锚点 | 原因 |
|---|---|
| 主 APK `canShowFocusState(Context,String)I` | 只有统计模块调用 |
| 主 APK `canShowFocusStateApp(Context,String)I` | SystemUI 内零调用 |
| 主 APK `isInSupportBlockFocusXmsList(String)Z` | 只被上面两个统计方法调用 |
| 插件 `NotificationSettingsManager.canShowFocus(Context,String)Z` | 插件内零调用 |
| `FocusParamChecker` | 空壳类，只有 `<init>()V` |
| `moduleV3.*ViewHolder.checkParams(Template)V` | 零外部调用点 |
| scope 里写 `miui.systemui.plugin` | 该进程不存在 |

### 3.5 文档校验（改完文档要跑）

```powershell
py -3 docs\check_docs.py      # 标记与目录一致性，当前 45 篇通过
py -3 tools\check_links.py    # markdown 相对链接是否存在，当前 74 条通过
```

两个都要 exit 0。

---

## 4. 验收：什么叫「P0-a 做完了」

- [ ] `:app-superisland:assembleRelease` BUILD SUCCESSFUL
- [ ] APK 大小 80~150 KB
- [ ] APK 内 `META-INF/xposed/` 三个文件内容逐字正确
- [ ] APK 内**没有** `io/github/libxposed` 的类
- [ ] `PACKAGE=com.auto.superisland`
- [ ] **桌面显示名是「超级岛 Pro」**（`aapt2 dump badging` 的 `application-label` 应为 `超级岛 Pro`）
- [ ] 文档校验两个脚本都 exit 0
- [ ] `app-root/` 与 `shared/` 的 diff 为空

**真机项（没设备就标未验证，不要假装通过）**：

- [ ] 装到设备后 LSPosed 模块列表里出现「超级岛 Pro」
- [ ] 勾选「系统界面」后 logcat 有 `module alive in systemui`
- [ ] App 主页显示「模块已生效」

---

## 5. 常见坑（上一轮实际遇到过的）

| 坑 | 现象 | 正确做法 |
|---|---|---|
| 在主 loader 上 `loadClass` 插件类 | 静默 `ClassNotFoundException`，看起来模块没生效 | 用 hooks.md §4 的三级 loader 策略 |
| hook 没做幂等 | `createPluginContext` 多次触发 → 同一方法被 hook 多次 | 用 loader 列表去重 |
| `compileOnly` 写成 `implementation` | APK 里打包了 libxposed，与框架冲突 | 必须 `compileOnly` |
| 直接用 `build/build.ps1` | PowerShell 报 `意外的标记"}"` | 手工跑 Gradle 步骤（见 §3.1） |
| 引入 material 库 | 离线构建 `Could not resolve` | 缓存里没有，不要用 |
| `appcompat` 写 1.7.x | 同上 | 用 1.6.1 |
| scope.list 带 BOM / CRLF | LSPosed 认不出作用域 | UTF-8 无 BOM + LF |
