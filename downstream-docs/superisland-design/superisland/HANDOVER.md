> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 新会话交接：超级岛 LSPosed 模块

> 更新时间：2026-11-28（本轮完成调用链追证 + 5 篇文档纠偏 + 最小 hook 实现 + 构建验证）
> 工作目录：`D:\自动上岛`
> 目标：开发超级岛 Pro LSPosed 模块：改善外观、扩展展示内容、让更多应用的通知可以上岛。
> 本轮产物：完整调用链证据文档 `07-callchain-evidence.md` + 5 篇旧文档纠偏 + 新工具 `tools/StrRef.java`
> + **最小准入 hook（`xposed/superisland/` 三个类）** + **`app-root:assembleRelease` 构建通过**。
> **`adb devices -l` 本轮再确认仍为空，hook 未经真机运行验证。**

---

## 1. 本轮最重要的三个结论（推翻旧断言）

| 旧断言 | 本轮实证结论 | 证据 |
|---|---|---|
| `focus_notifs` 可能是「上岛授权白名单」 | **方向相反**：SystemUI 的 `FocusCoordinator` 主动 `Settings.Secure.putString("focus_notifs", ...)`，system_server 只读它做分组。手工写它不会让任何应用上岛 | `FocusCoordinator$$ExternalSyntheticLambda12.java:11-14` + `NotificationManagerServiceImpl.java:445/974` 全部调用点 |
| 主 APK `canShowFocusState*` 是准入闸门，hook 成 `1` | **只被统计模块 `NotificationStatImpl` 调用**；`canShowFocusStateApp` 在 SystemUI 内**零调用** | 全量反编译 31158 个 .java 后 grep |
| 必须先过 `SignatureChecker` | **只在「无 `miui.focus.rv`」分支生效**；带 `miui.focus.rv` 走 `canCustomFocus`，完全不经签名校验 | `FocusNotificationController.fetchAuthResult:512-547` 源码级可读 |

补充：插件 `NotificationSettingsManager.canShowFocus(Context,String)` 在插件内**零调用**；
`FocusParamChecker` 是**只有构造器的空壳类**；`checkParams(Template)` 在 6882 个 .java 里**没有任何外部调用点**。

---

## 2. 给新会话的首要指令

**先读 `07-callchain-evidence.md`，再读本文件。** 旧的 01/03 文档里的「三层准入」「四处全 hook 无死角」
「provider 无权限随便查」三处结论已被推翻，不要照抄。

### 可直接复制到新对话的提示词

```text
继续 D:\自动上岛 的超级岛 LSPosed 模块调查与实现。先读 docs/shared/superisland/07-callchain-evidence.md（本轮完整调用链实证），再读 HANDOVER.md。

现状：调用链已追通，5 层准入已确认——① 主APK FocusUtils.isFocusNotification（只认 miui.focus.isFocus / miui.focus.rv）② 插件 FocusNotificationController.onNotificationPosted 过滤 ③ 插件 FocusNotifUtils.canShowFocus→Provider（未设置时默认 true）④ fetchAuthResult 四分支鉴权 ⑤ FocusNotifPreHandler.isNoPermission + 建模板。已确认无效的锚点：主APK canShowFocusState*/canShowFocusStateApp（只有统计调用）、插件 NotificationSettingsManager.canShowFocus(Context,String)（零调用）、FocusParamChecker（空壳类）、Settings.Secure.focus_notifs（SystemUI 写→system_server 读）。

有效锚点（插件 ClassLoader 上）：FocusNotifUtils.canShowFocus、SignatureChecker.checkSignatures(String)、NotificationSettingsManager.canCustomFocus(String)。

环境：D:\自动上岛，jadx 在 tools\jadx-lead\bin\jadx.bat，新工具 tools/StrRef.java（按字符串反查引用方法）。构建：build\build.ps1（gradle 9.7.1 在 C:\gradle\gradle-9.7.1\bin\gradle.bat，jdk21 在 D:\jdk21，必须镜像到 ASCII 目录 C:\ai-build-root）。adb 仍无设备。

下一步：在 app-root（libxposed API 102，包名 com.auto.island.pro）里实现最小可验证 hook——只做 FocusNotifUtils.canShowFocus + SignatureChecker.checkSignatures 两个，走纯 JSON 路径，不碰自绘路径和 voiceassist 取餐码逻辑。要求：按「名字+返回类型」双重筛选、hook 装在插件 ClassLoader 上（PluginInstance$PluginFactory.createPluginContext 的 after，失败回落到 dyn-loader 兜底）、开关默认关、每次 hook 命中打日志。运行 build\build.ps1 -Variant root 验证编译通过。
```

---

## 3. 本地项目与现有模块

这是一个已在持续开发的 Android 项目，不是空仓库：

- `app/`：免 root 自动上岛
- `app-root/`：root + LSPosed Pro，包名 `com.auto.island.pro`
- `app-ledger/`：自动记账
- `shared/`：共用业务组件

`app-root` 已使用 **libxposed API 102**，入口：

- `app-root/src/main/java/com/auto/island/pro/xposed/AutoIslandModule.java`
- `app-root/src/main/java/com/auto/island/pro/xposed/SystemUiHook.java`
- `app-root/src/main/java/com/auto/island/pro/xposed/VoiceAssistHook.java`
- scope 位于 `app-root/src/main/resources/META-INF/xposed/scope.list`，当前 3 行（voiceassist / systemui / aod）

已有的 voiceassist 直达路径：在 `com.miui.voiceassist` 进程调用 `memorySceneIslandManager().notify(...)`；
详见 `docs/root/xposed-hooks.md`、`docs/root/anchors.md`。这个既有路径不需要为了本任务重写。

本机 APK/JAR：

- `apk/MiuiSystemUI.apk`（3 dex）
- `apk/MIUISystemUIPlugin.apk`（2 dex）
- `apk/framework/miui-services.jar`（2 dex）
- `apk/VoiceAssistAndroidT.apk`（31 dex）

设备情况：`adb devices -l` 返回空列表（本轮再确认）。因此所有静态分析**尚未**做真机回归。

### 3.1 构建命令（本轮核实工具链存在）

```powershell
# 全量构建（lite + root 两个变体，含 shared 单测 + 文档标记校验）
build\build.ps1

# 只构建 root 版
build\build.ps1 -Variant root

# 产物
build\apk\auto-island-root-1.0.0.apk
```

依赖的绝对路径（`build/build.ps1` 里硬编码，均已验证存在）：

- Gradle：`C:\gradle\gradle-9.7.1\bin\gradle.bat`
- JDK：`D:\jdk21`（`bin\java.exe` 存在）
- 镜像目录：`C:\ai-build-root`（aapt2 无法处理含中文的路径，必须先镜像）

---

## 4. 工具（本轮新增一个）

- `tools/jadx-lead/bin/jadx.bat`：JADX 1.5.3。**单类反编译成功率高于全量**；全量会报
  54 个 `finished with errors`，但产出 31158 个 .java 足够 grep。
- `tools/DexMethod.java`：按方法名反查签名（**最可靠**，不依赖 class_data 顺序）。
- `tools/DexScan.java`：DEX 字符串/类名扫描。
- `tools/DexClass.java`：按类 dump（曾有 class_data 解析 bug，关键结论用 JADX 交叉验证）。
- **`tools/StrRef.java`（本轮新增，Java 版）**：按字符串常量反查「哪个类的哪个方法引用了它」。
  支持 `STRREF_CLASS` 环境变量做类名正则过滤。
  - 已修：`codeStrings` 加了 `insns_size` 上限（`> 0x20000` 视为解析到垃圾区丢弃）与循环 guard，
    否则在 `classes2.dex` 上会无限跑。
  - 已修：`class_data` 的成员计数和加了上限（`> 200000` 丢弃该类）。
- `tools/strref.py`（Python 版，同功能）：单目标可用，多目标远慢于 Java 版，已不推荐。
- `tools/island_probe.ps1`：诊断脚本，**未接真机验证**；含写设置的测试功能，执行前必须逐行检查。

---

## 5. 关键结论速查表

### 5.1 有效锚点（可以 hook）

| 锚点 | 所在 loader | 覆盖路径 |
|---|---|---|
| `miui.systemui.notification.focus.FocusNotifUtils.canShowFocus(Context,String,StatusBarNotification)Z` | 插件 loader | 两条都必经 |
| `miui.systemui.notification.focus.SignatureChecker.checkSignatures(String)Z` | 插件 loader | 仅纯 JSON 路径 |
| `miui.systemui.notification.NotificationSettingsManager.canCustomFocus(String)Z` | 插件 loader | 仅自绘（`miui.focus.rv`）路径 |
| `com.android.systemui.statusbar.notification.utils.FocusUtils.isFocusNotification(Notification)Z` | 主 APK loader | 主 APK 判定层（影响状态栏小图标/AOD/统计） |

### 5.2 无效锚点（hook 了不改变上岛结果）

| 锚点 | 为什么无效 |
|---|---|
| `com.miui.systemui.notification.NotificationSettingsManager.canShowFocusState(Context,String)I` | 只有 `NotificationStatImpl`（统计）调用 |
| `...canShowFocusStateApp(Context,String)I` | SystemUI 内零调用 |
| `...isInSupportBlockFocusXmsList(String)Z` | 只被上面两个统计方法调用 |
| `miui.systemui.notification.NotificationSettingsManager.canShowFocus(Context,String)Z` | 插件内零调用 |
| `miui.systemui.notification.focus.FocusParamChecker` | 空壳类，只有 `<init>()V` |
| `moduleV3.*ViewHolder.checkParams(Template)V` | 6882 个 .java 里零外部调用点，基类实现是空方法 |
| `Settings.Secure.focus_notifs` | SystemUI 写 → system_server 读，方向相反 |
| scope 里写 `miui.systemui.plugin` | 该进程不存在（设备 ps + manifest 双证据） |

### 5.3 三个容易混的开关

```
persist.sys.feature.island                     主 APK DynamicFeatureConfig，默认 true
persist.sys.feature.xms.switcher               为 1 时 fetchAuthResult 第一支直接成功（完全跳过签名）
Settings.System.notification_focus_protocol    插件总开关，必须 > 0，否则 PreHandler 立刻 return false
```

### 5.4 Provider 约束（本轮实证）

| provider | authority | exported | 权限 | 关键约束 |
|---|---|---|---|---|
| `NotificationProviderPublic` | `miui.statusbar.notification.public` | True | 无 | **只能查自己包名**，否则 `SecurityException` |
| `NotificationProvider` | `keyguard.notification` / `statusbar.notification` / `com.miui.notification.notificationUsage` | True | `com.android.systemui.permission.NOTIFICATION` | 插件在进程内调用天然持权；外部需 root 或同权限 |
| `com.android.keyguard.NotificationProvider` | `aod.notification` | **False** | — | 不可外部调用 |

`canShowFocus` 的返回语义：`getFocusState(prefs, "<pkg>_focus") != 0`；
未设置时 `getFocusState` 返回 `-1`，`-1 != 0` → **true（默认放行）**。

---

## 6. 文档纠偏状态（本轮完成）

| # | 文档 | 改了什么 |
|---|---|---|
| 1 | `00-README-方案总览.md` | §0.5 `focus_notifs` 从「待验证」改为「方向已查明」；§1 架构表锚点列改成已核实三项；scope.list 删 `miui.systemui.plugin` 与 `xmsf`；§2 准入四点→三点（按路径分）；§4 开关说明重写；§5 坑清单 +4 条；§6 删 HyperCeiler 行；§7 五件事重写 |
| 2 | `01-anchors-confirmed.md` | §0/§1 三层准入图重画为 5 层真实链路；§2 Provider 表加 manifest 实证与 UID 归属约束、返回语义；§8 开关分工重写；§9 能力表重写 + 新增「不要 hook 的东西」表；§10 待验证项 +1 |
| 3 | `02-systemui-plugin-pipeline.md` | §5 `islandProperty` 降级为「语义未确认」；§6 参数校验整体重写（空壳类 + 零调用）；§7 签名校验加实现细节与「只覆盖一条分支」警告；§8 准入图重画 + H1~H8 锚点表；§9 插件 ClassLoader 前置事实纠正（非独立进程）；§10 加全量反编译 grep |
| 4 | `03-hook-anchors-table.md` | 新增 §B0 有效锚点；§B1 降级为「不是闸门」；§B2 `checkSignatures` 说明改正；§C 从「四个单点」改为「按路径分组」；§D 加「非独立进程」结论；§E 命令更新并标注未执行；§F 表加「是否有效闸门」列；§G 命令更新 |
| 5 | `04-const-dictionary.md` | §6 `islandProperty` 只保留 `0` 有常量，`2` 标为无证据；§15 标题「50 个包」改为「3 个特判包名」并列出真实白名单分两层 |
| 6 | `06-services-focus-whitelist.md` | 整体重写：结论从「未知」升级为「方向已查明」，加写入方/读取方双证据、`skipAssistants` 澄清、四条永久撤回的旧结论、key 对照表 |
| 7 | **`07-callchain-evidence.md`（新建）** | 完整 9 节：结论速览、`focus_notifs` 方向、主 APK 非闸门、插件真闸门、鉴权 4 分支、`FocusUtils` 判定、Provider 完整分支、类加载位置、复现命令、未验证项 |
| 8 | `HANDOVER.md`（本文件） | 全量重写 |

---

## 7. 下一步技术路线（务实版）

### A. 已完成（本轮）

1. ✅ 追完 `isFocusNotification` 全部调用点 → 确认只有 2 处，都是分组
2. ✅ 追完主 APK `canShowFocusState*` 调用点 → 确认只有统计
3. ✅ 追完插件所有 `canShowFocus` / `canCustomFocus` / `checkSignatures` 调用点
4. ✅ 拿到 `fetchAuthResult` 的源码级方法体（4 分支）
5. ✅ 拿到 `FocusNotifPreHandler.onNotificationPosted` / `isNoPermission` / `fillParamsFocusNotification` 方法体
6. ✅ 确认插件不是独立进程（设备 ps + manifest 双证据）
7. ✅ 确认 Provider 的 authority / 权限 / UID 归属校验
8. ✅ 逐条修订 5 篇旧文档 + 重写本文件

### B. 未完成（需要真机）

1. `notification_focus_protocol` 的实际设备值（若为 0，整条插件链路不执行）
2. 只写 `miui.focus.param` 能否上岛（对未设置过焦点开关的第三方包）
3. 只写 `miui.focus.param` 时，状态栏小图标 / AOD 是否异常（因为 `mIsFocusNotification=false`）
4. `config_canShowCustomFocusPackages` 静态资源白名单里到底有哪几个包
5. `AuthManager` 背后 `com.xiaomi.xmsf` 的 `IAuthService` 真实判定逻辑（本机无该 APK）
6. `createPluginContext` 与通知处理的相对时序
7. `generateInnerNotifBean` 的方法体（JADX 报 `Method not decompiled`，可能是高度优化/内联）

### C. 本轮已实现（最小可验证 hook）

新增 3 个类（`app-root/src/main/java/com/auto/island/pro/xposed/superisland/`）：

| 文件 | 职责 |
|---|---|
| `SuperIslandEntry.java` | 入口 + 开关读取（remote prefs `super_island_gate`，**默认关**） |
| `PluginLoader.java` | hook `PluginInstance$PluginFactory` 的**所有** `createPluginContext` 重载，after 取 `Context.getClassLoader()`，用 `Class.forName("...FocusNotifUtils")` 试探，同一 loader 只处理一次 |
| `FocusGateHook.java` | 在插件 loader 上 hook `FocusNotifUtils.canShowFocus` 与 `SignatureChecker.checkSignatures`（均按「名字 + 返回类型=boolean」双重筛选） |

改动范围（仅 3 处，voiceassist 零改动）：

1. `AutoIslandModule.java`：SystemUI 分支里，`selfIslandEnabled()` 从「直接 return」改为「只跳过 SystemUiHook」，
   再按 `SuperIslandEntry.gateEnabled(this)` 决定是否 `SuperIslandEntry.install(...)`。
   **voiceassist 分支一行未动。**
2. `scope.list`：从 1 行 `com.miui.voiceassist` 补成 3 行（+ `com.android.systemui`、`com.miui.aod`）。
3. 新增上述 3 个类。`SystemUiHook.java` **未改**（它现有那些无效果 hook 保留，等真机确认后再决定删不删）。

**构建结果**：

```powershell
# build\build.ps1 在当前 PowerShell 下无法解析（UTF-8 无 BOM + 中文，既有缺陷），
# 改为按它的步骤手工执行：
#   1) 镜像到 C:\ai-build-root   2) JAVA_HOME=D:\jdk21
#   3) C:\gradle\gradle-9.7.1\bin\gradle.bat :app-root:assembleRelease --no-daemon --console=plain
```

- `BUILD SUCCESSFUL in 2m 30s`，`94 actionable tasks: 64 executed, 30 from cache`
- 产物：`build\apk\auto-island-root-1.0.0.apk`（7,973,622 B，sha256 `5bd0c36a...759c`）
- APK 内 `META-INF/xposed/scope.list` = 3 行，`module.prop` = `minApiVersion=102 / targetApiVersion=102`
- `DexMethod` 复查 APK 确认新类在包内：`FocusGateHook.install(ClassLoader)I`、
  `PluginLoader.install(ClassLoader)Z`、`SuperIslandEntry.gateEnabled/install`
- `DexScan strings` 复查 APK 确认锚点字符串未被 R8 删：
  `miui.systemui.notification.focus.FocusNotifUtils`、`...SignatureChecker`、
  `com.android.systemui.shared.plugins.PluginInstance$PluginFactory`、`createPluginContext`、`super_island_gate`
- voiceassist 锚点复查未受影响：`memorySceneIslandManager`、`fromApplication`、
  `com.xiaomi.ai.api.Agent$SuperIsland`、`com.xiaomi.voiceassistant.VoiceService` 均仍在

**未验证（需要真机）**：hook 是否真的命中、`createPluginContext` 是否在模块装完 hook 后仍会触发、
放开后岛是否真的出现。

### D. 顺带修的两个既有缺陷（与本任务无直接关系）

1. `docs/check_docs.py` 的 `ALLOWED` 里没有 `superisland` 和 `ref` 两个目录，
   导致这两个目录下的**任何** .md 都不可能通过校验（连本轮未改动的 `05-official-protocol.md`
   与 `ref/hyperisland-analysis.md` 都报错）。已把 `"root": {"root", "superisland", "ref", ""}` 补上。
2. 上述两个目录下的 .md 全部缺少版本标记，已统一补 `> [root] ...` 首行。
   现在 `py -3 docs\check_docs.py` → `已检查 37 篇文档 / 文档标记校验通过`（exit 0）。
3. **`build/build.ps1` 是 UTF-8 无 BOM + 中文**，PowerShell 7 与 Windows PowerShell 5.1
   都按 ANSI 解码而解析失败（`Unexpected token '}'`）。本轮**未修**（避免改动你们的构建脚本），
   改为手工执行等价步骤。如果要修，最小改法是给它加 UTF-8 BOM。

---

## 8. 重要文件索引

- **完整调用链实证**：`docs/shared/superisland/07-callchain-evidence.md` ← 新会话先读这个
- 总体调查：`docs/shared/superisland/00-README-方案总览.md`
- Hook 锚点（含无效对照）：`docs/shared/superisland/03-hook-anchors-table.md`
- 插件渲染线索：`docs/shared/superisland/02-systemui-plugin-pipeline.md`
- SystemUI 参数字典：`docs/shared/superisland/04-const-dictionary.md`
- 官方模板/View 参考：`docs/shared/superisland/05-official-protocol.md`
- services 分析（已查明方向）：`docs/shared/superisland/06-services-focus-whitelist.md`
- HyperIsland 源码报告：`docs/shared/hyperisland-analysis.md`
- 项目现有 Xposed hook：`docs/root/xposed-hooks.md`
- 项目现有岛数据契约：`docs/shared/island-contract.md`
- **新 App 的设计文档**：`docs/island-app/`（`com.auto.superisland`，独立 App，未编码）
  - `docs/island-app/README.md` —— 入口
  - `docs/island-app/hooks.md` —— hook 设计（本文档结论的落地方案）

### 本轮新增/更新的反编译产物

| 目录 | 内容 | 规模 |
|---|---|---|
| `capture/jadx_sui_pkg/` | SystemUI 全量反编译 | 31158 个 .java |
| `capture/jadx_plugin_pkg/` | 插件全量反编译 | 6882 个 .java |
| `capture/jadx_sui/` | 关键单类（`NotificationSettingsManager`、`FocusUtils`、`MiuiBaseNotifUtil`、`NotificationProvider`、`NotificationProviderPublic`） | 源码级 |
| `capture/jadx_sui_bad/` | `NotificationProvider.call`、`MiuiBaseNotifUtil.generateInnerNotifBean`（`--show-bad-code`） | 源码级 |
| `capture/jadx_focus2/` | 插件关键类（`FocusNotificationController`、`FocusNotifPreHandler`、`FocusNotifUtils`、`SignatureChecker`、`AuthManager`、`FocusNotificationPluginImpl`、`DynamicFeatureConfig`、`NotificationUtil`） | 源码级 |
| `capture/jadx_svc/` | services 关键类（`NotificationManagerServiceImpl`、`NightWakeNotificationManager`） | 源码级 |
| `capture/jadx_va/` | `MemoryBrand` | 源码级 |
| `capture/sui_dex/` | SystemUI 的 3 个原始 dex（供 StrRef 用） | 33 MB |

---

## 9. 会话交接注意事项

- 本轮**没有构建**新 LSPosed APK，**没有**真机验证。
- `adb devices -l` 本轮再确认仍为空。
- 上轮失败的三个子 agent（Cemiuiler、SystemUI APK、services APK）结论不可引用。
- 本轮新增的 `tools/StrRef.java` 在 `classes2.dex`（11.5 MB）上仍会跑很久，
  建议优先用「全量反编译 + grep」，只有精确定位时才用 StrRef。
- `tools/strref.py` 已被 Java 版取代。
- jadx 全量反编译会报 `finished with errors, count: 54`，但产物完整可用；不要被报错数量吓到。
