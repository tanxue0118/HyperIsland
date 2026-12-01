> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 超级岛模块 · 开发总方案

> 目标：做一个 LSPosed 模块，**让岛更好看** + **让更多东西能上岛** + **支持更多应用**。
> 本文是入口，把 4 份实证文档串成可执行路线。所有类名/签名都有本地或源码证据，不是猜的。

---

## 0. 先讲结论：三条独立的路，别混着做

你提的三件事其实分属三个完全不同的技术层，混在一起做会互相阻塞：

| 你的诉求 | 技术层 | 注入进程 | 关键锚点（本轮已核实） | 难度 | 优先级 |
|---|---|---|---|---|---|
| **支持更多应用**（任意 App 通知变岛） | SystemUI 准入层 | `com.android.systemui`（插件类在同进程独立 ClassLoader） | `FocusNotifUtils.canShowFocus` + `SignatureChecker.checkSignatures` + 插件 `NotificationSettingsManager.canCustomFocus` | 中 | **P0** |
| **让更多东西能上岛**（自定义内容/按钮/进度） | 协议层（JSON） | 只发通知，不用注入 | `miui.focus.param` + `param_island` 模块 | 低 | **P0** |
| **让岛更好看**（颜色/圆角/背景/动画） | View 层 | `com.android.systemui` | `DynamicIslandBackgroundView.setDrawable` 等 | 高 | P1 |
| （你自己的取餐码主链路） | voiceassist 进程 | `com.miui.voiceassist` | `d.notify` | 已实现 | 保留 |

**P0 先做前两个**：它们用到的锚点少、失败不炸机、效果立刻可见。

---

## ⚠ 0.5 `focus_notifs`：方向已查明（SystemUI 写 → system_server 读）

本机 `miui-services.jar` 的 JADX 结果 + `MiuiSystemUI.apk` 全量反编译交叉确认：

```
SystemUI（FocusCoordinator）  --Settings.Secure.putString-->  focus_notifs
                                                                    ↓
                                    system_server（NotificationManagerServiceImpl）读取
                                                                    ↓
                                              只影响通知分组 / 一键清理保留
```

写入方实证（`capture/jadx_sui_pkg/.../FocusCoordinator$$ExternalSyntheticLambda12.java:11-14`）：

```java
public final void run() {
    Settings.Secure.putString(cr, "focus_notifs", focusCoordinator.mCurFocusNotifs);
}
```

读取方实证：`isFocusNotification(String)` 只被 `skipGroup()` 与 `checkUngrouped()` 调用。

**结论：手工写这个 setting 不会让任何应用上岛。** 完整证据与全部调用点见
[`06-services-focus-whitelist.md`](06-services-focus-whitelist.md) 与
[`07-callchain-evidence.md`](07-callchain-evidence.md)。

本机采集的 `capture/settings_secure.xml` 中：

```
focus_notifs           = []
updatable_focus_notifs = []
```

与「设备当前没有焦点通知在展示」一致（SystemUI 把空集合写出去了）。

---

## 1. 推荐架构：一个模块，三条独立通道

```
com.auto.island.pro（现有包，不新建）
├─ xposed/
│   ├─ AutoIslandModule.java      ← 现有入口，扩充分发
│   ├─ VoiceAssistHook.java       ← 现有，取餐码直达（不动）
│   ├─ SystemUiHook.java          ← 现有，改造/替换
│   └─ superisland/               ← 新增包
│       ├─ FocusGateHook.java     准入层：canShowFocus / checkSignatures / isNoPermission
│       ├─ IslandInjectHook.java  内容层：generateInnerNotifBean 注入
│       ├─ IslandAppearanceHook.java  外观层：背景/圆角/尺寸
│       ├─ PluginLoader.java      插件 ClassLoader 发现
│       └─ IslandSpec.java        JSON 构造器（DSL）
```

**为什么复用 `com.auto.island.pro` 而不是新建 App**：
- 签名 keystore 已有（`build/keystore/debug.keystore`），换包名会丢 LSPosed 作用域授权
- `scope.list` / `module.prop` / remote prefs / PayloadProvider 全套现成
- 取餐码逻辑和岛增强共享同一份配置 UI

**scope.list 改造**（现在是 3 行：`com.miui.voiceassist` / `com.android.systemui` / `com.miui.aod`）：

```
com.miui.voiceassist      ← 必需（直达取餐码）
com.android.systemui      ← 必需（任意 App 上岛 + 外观）
com.miui.aod              ← 可选（息屏岛）
```

> **本轮修正**：旧版本这里建议加 `com.miui.systemui.plugin`，已删除。
> 证据：`capture/ps.txt` / `ps2.txt`（960 行设备进程快照）中**不存在** `miui.systemui.plugin` 进程；
> `MIUISystemUIPlugin.apk` 的 manifest 组件也没有声明 `android:process`（`py -3 capture/axml.py` 实证）。
> 插件类由 SystemUI 的 `PluginInstance$PluginFactory.createPluginContext` 动态加载为**独立 ClassLoader**，
> 与主 APK **同进程**。LSPosed scope 写一个不存在的进程没有意义。
>
> `com.xiaomi.xmsf` 也一并删除：本模块不准备 hook XMS 鉴权服务；如果将来要做，
> 需要先分析 `com.xiaomi.xmsf` 的 dex（本机 `apk/` 下没有这个 APK）。

---

## 2. 三阶段开发路线

### 阶段一：协议层（不注入，先跑通「发岛」）

**目标**：自己写一个 App，发一条通知就能上岛。

**要做的**：
1. 写 `IslandSpec` —— 一个拼 `miui.focus.param` JSON 的 builder
2. `NotificationManager.notify()` 带上 `miui.focus.param` + `miui.focus.pics`
3. 用 `docs/shared/superisland/04-const-dictionary.md` 的字段表填内容

**最小可行 JSON**（本地模板实证）：

```json
{
  "param_v2": {
    "protocol": 3,
    "business": "superisland",
    "isShowNotification": true,
    "enableFloat": false,
    "islandFirstFloat": false,
    "updatable": true,
    "param_island": {
      "islandProperty": 1,
      "islandPriority": 2,
      "islandTimeout": 3600,
      "expandedTime": 5,
      "highlightColor": "#3482FF",
      "bigIslandArea": {
        "imageTextInfoLeft": {
          "type": 1,
          "picInfo": { "type": 1, "pic": "my_icon_key" },
          "textInfo": { "title": "标题" }
        },
        "textInfo": { "title": "主体内容", "showHighlightColor": true }
      },
      "smallIslandArea": {
        "picInfo": { "type": 1, "pic": "my_icon_key" }
      }
    }
  }
}
```

配套 extras：
```java
extras.putString("miui.focus.param", json);
Bundle pics = new Bundle();
pics.putParcelable("my_icon_key", Icon.createWithBitmap(bmp));   // 注意：放 Icon 不是 Bitmap
extras.putBundle("miui.focus.pics", pics);
```

**验证标准**：
- 不装模块、不开白名单 → 岛**不出现**（说明准入生效）
- 装了模块、开了白名单 → 岛**出现**，颜色/文案正确
- ★ **本轮新增的反向对照**：不装模块、只带 `miui.focus.param` → 对**从未设置过焦点开关**的包，
  `canShowFocus` 走 Provider 默认返回 true，可能**本来就能上岛**。所以「岛不出现」这一条
  必须先确认设备上 `notification_focus_protocol > 0`，否则整条插件链路在
  `FocusNotifPreHandler.onNotificationPosted:1756` 第一行就 return，任何 App 都不会成岛。

**这一步不需要任何 hook**，先跑通它，后面加 hook 才有对照。

---

### 阶段二：准入层（让任意应用上岛）

**目标**：任何 App 的普通通知，都能被转成岛。

**两个子方案，建议都实现，用开关切**：

#### 方案 A：就地改造（推荐，HyperIsland 主用）

hook 点：`com.miui.systemui.notification.MiuiBaseNotifUtil.generateInnerNotifBean(StatusBarNotification)` **before**

```java
// 在 chain.proceed() 之前，往源通知的 extras 写岛参数
StatusBarNotification sbn = (StatusBarNotification) chain.getArg(0);
Notification n = sbn.getNotification();
if (shouldIsland(sbn)) {
    n.extras.putString("miui.focus.param", buildJson(sbn));
    n.extras.putBundle("miui.focus.pics", buildPics(sbn));
    n.extras.putString("owned_by_auto_island", "1");   // 防自噬标记
}
return chain.proceed();
```

**为什么必须在 `generateInnerNotifBean` 之前**：bean 一旦用原始 extras 建好，
后面改 extras 就不影响「要不要成岛」的判定（HyperIsland 源码注释原文）。

#### 方案 B：代发（改不动源通知时用）

自己 `NotificationManager.notify()` 一条新通知，channel 自建，id 固定。
代价：通知栏会多一条；好处：完全可控。

**准入层必须 hook 的点（本轮修正：从「四点」改为「按路径两点」）**：

| # | 类（在哪个 ClassLoader） | 方法 | 返回 | 覆盖哪条路径 |
|---|---|---|---|---|
| 1 | `miui.systemui.notification.focus.FocusNotifUtils`（插件 loader） | `canShowFocus(Context,String,StatusBarNotification)` | boolean → true | 两条路径都必经 |
| 2 | `miui.systemui.notification.NotificationSettingsManager`（插件 loader） | `canCustomFocus(String)` | boolean → true | 只有「带 `miui.focus.rv`」路径 |
| 3 | `miui.systemui.notification.focus.SignatureChecker`（插件 loader） | `checkSignatures(String)` | boolean → true | 只有「纯 JSON」路径 |

> **已作废的旧「四点」**：主 APK 的 `canShowFocusState(Context,String):int` 与
> `canShowFocusStateApp(...):int` 经全量调用点扫描，**只有 `NotificationStatImpl`（统计）调用**，
> hook 成 1 只改设置页显示，不改变上岛结果。插件侧同名的
> `NotificationSettingsManager.canShowFocus(Context,String)` **插件内零调用**。
> 详见 [`07-callchain-evidence.md`](07-callchain-evidence.md)。

**插件 ClassLoader 三个拿法（按稳定性排序）**：

1. **懒加载法（最稳，我自己推的，HyperIsland 没这么做）**
   ```java
   // 先 hook 主 APK 的 NotificationProvider.call 或任意一个一定会被调的方法
   // 在 intercept 里从 thisObject 的 ClassLoader 反查
   ClassLoader pcl = chain.getThisObject().getClass().getClassLoader();
   ```
   优点：不依赖插件加载时机。

2. **`PluginInstance$PluginFactory.createPluginContext` after**（HyperIsland 用）
   ```java
   Object result = chain.proceed();
   ClassLoader pcl = ((Context) result).getClassLoader();
   ```
   缺点：插件可能比这个 hook 更早就加载完了。

3. **Hook 所有 `BaseDexClassLoader` 构造器**（HyperIsland 的 `hookDynamicClassLoaders`）
   ```java
   // 每个新 loader 构造完，试探能不能 loadClass 目标类
   ```
   最暴力，也最保险。

**验证标准**：
- `adb shell su -c "content call --uri content://keyguard.notification --method canShowFocusStateApp --arg <pkg>"` 结果不变（说明我们只是 hook 不改持久配置）
- 任意第三方 App（微信/QQ/B站）发一条通知 → 岛出现

---

### 阶段三：外观层（让岛更好看）

分成「JSON 能改的」和「只能改 View 的」两类，后者难度高一个数量级。

#### 3.1 JSON 能改的（先做，性价比最高）

| 想改什么 | 写哪个字段 | 格式 |
|---|---|---|
| 高亮色 / 描边色 | `param_island.highlightColor` | `#RRGGBB` 或 `#AARRGGBB` |
| 标题色 | `colorTitle` / `colorTitleDark` | 同上 |
| 正文色 | `colorContent` / `colorContentDark` | 同上 |
| 进度条色 | `progressTextInfo.progressInfo.colorProgress` | 同上 |
| 外发光 | `param_island.outEffectSrc="outer_glow"` + `outEffectColor` | 需要同时写 extras `miui.bigIsland.effect.src=outer_glow` |
| 息屏标题 | `aodTitle` | String |
| 息屏图标 | `aodPic` = `miui.focus.pic_aod` | key |
| 按钮配色 | `textButton[i].actionBgColor` / `actionTitleColor` | 同上 |
| 常驻不消失 | `islandTimeout = Int.MAX_VALUE` | int |
| 只发焦点通知不要岛 | `param_island.dismissIsland = true` | boolean |
| Ticker 文本 | `ticker` / `tickerPic` | String / key |

#### 3.2 只能改 View 的（第二阶段再做）

| 想改什么 | hook 点 | 做法 |
|---|---|---|
| 背景图 / 高斯模糊 / 玻璃 | `miui.systemui.dynamicisland.DynamicIslandBackgroundView.setDrawable(Drawable)` | **replace**，塞自己的 Drawable |
| 圆角 | `DynamicIslandBaseContentView.setOutlineProvider` / `IslandCornerHook` | after 改 Outline |
| 字号 | `miui.systemui.dynamicisland.module.*ViewHolder.bind(...)` | after 改 TextView |
| 亮度/位置 | `AvoidScreenBurnInHelper.updateViewForAvoidingScreenBurnIn` | after 同步位移 |
| 外发光 GLSL | `com.mi.widget.core.AbsShader.readRawString(int)` | **after 改 GLSL 源码字符串** |
| 岛展开动画 | `DynamicIslandAnimationController.onStateChange` | before/after |

#### 3.3 完全自绘（终极方案）

`miui.focus.rv` + `miui.focus.param.custom`，把 RemoteViews 全自己写。

**注意本地反编译实证的一个硬约束**：

```java
// FocusNotifUtils.hasIslandData() 原文
JSONObject v2 = j != null ? j.optJSONObject("param_v2") : null;
if (v2 == null && hasCustomFocusView(sbn)) {          // ← 只有带 rv 才读 custom
    String s = extras.getString("miui.focus.param.custom");
    j = s != null ? new JSONObject(s) : null;
}
```

**`miui.focus.param.custom` 必须与 `miui.focus.rv` 同时存在才会被读！**
单独写 custom 等于没写。这是为什么取餐码必须走 voiceassist 的 `d.notify`。

---

## 3. 实验一：不写代码先看官方参数（强烈建议先做这一步）

本地反编译发现的后门：

```java
// FocusNotifUtils.parseFocusParamObject 原文
String logged = (CommonUtils.isUserRoot() || CommonUtils.isUserDebug())
        ? string                                   // ← root/eng 设备直接明文
        : CommonUtils.encodeDataToBase64(string);
LoggerKt.logfileAsync$default(context, TAG, ..., logged, ...);
NotificationUtil.debugLog(TAG, str + " plugin param= " + logged);
```

**你的设备已经是 root + LSPosed，所以直接看 logcat 就能拿到明文 JSON：**

```bash
adb logcat -c
adb logcat -s FocusNotifUtils:* FocusPlugin:*
# 然后手动触发任意一个会发岛的场景（外卖通知、录音、打电话）
# 会看到：miui.focus.param custom plugin param= {"param_island":{...}}
```

**这是最快的学习方式**：把真实 JSON 抄下来，改一改就是你的模板。

---

## 4. 实验二：先用 provider 确认设备现状

> ⚠ 以下命令**本轮均未在本机执行**（`adb devices -l` 为空）。命令形态已按
> `NotificationProvider.call` 的 switch 分支与 manifest 权限逐字核对。

```bash
# 1. 三个独立开关（不要混为一谈）
adb shell getprop persist.sys.feature.island                          # 主 APK 特性位，默认 true
adb shell getprop persist.sys.feature.xms.switcher                    # 为 1 时完全跳过 SignatureChecker
adb shell settings get system notification_focus_protocol              # ★ 插件总开关，必须 > 0

# 2. 某个包的焦点状态（-1=未设置 0=关 1=开）
adb shell su -c "content call --uri content://keyguard.notification --method canShowFocusStateApp --arg com.tencent.mm"

# 3. 看用户级焦点开关（不是「白名单」，是每包开关）
adb shell su -c "cat /data/data/com.android.systemui/shared_prefs/app_notification.xml" | findstr "_focus"

# 4. 焦点通知日志（插件实际 TAG 见 Const.TAG）
adb logcat -s FocusNotifUtils:* FocusCoordinator:* FocusNotificationController:*

# 5. 插件进程（本轮已知结论：不存在，插件是 SystemUI 里的独立 ClassLoader）
adb shell ps -A | findstr -i plugin
```

---

## 5. 坑清单（本地 + HyperIsland 双重实证）

| # | 坑 | 后果 | 正确做法 |
|---|---|---|---|
| 1 | `canShowFocusState*` 返回 **int**，但同名插件版返回 **boolean** | 返错类型 → libxposed 抛异常 → **SystemUI boot loop** | 按「名字 + 返回类型」双重筛选 |
| 2 | 插件类在主 ClassLoader 上 `ClassNotFoundException` | hook 静默失败，用户以为模块没生效 | 必须走插件 ClassLoader |
| 3 | `miui.focus.param.custom` 单独写无效 | 岛不出现，且没有任何报错 | 必须同时带 `miui.focus.rv` |
| 4 | `miui.focus.pics` 里放 **Bitmap** | 岛不显示图标 | 必须放 `Icon`（`Icon.createWithBitmap`） |
| 5 | JSON 里的 `pic` 填**资源 ID 或资源名** | 图标空白 | 填 `miui.focus.pics` 里的 **key 字符串** |
| 6 | `textButton[i].actionIntent` | 按钮点了没反应（HyperOS V3 只认 `action`） | 用 `action` 字段 |
| 7 | `actionIntentType=2/3` 但目标 receiver 未 exported | 按钮无响应 | Manifest 里 `android:exported="true"` |
| 8 | 场景值写 `pickup_code` | 小爱打 `notify ignored, unsupported scene=` 静默丢弃 | 用 `delivery`（6 个合法值见文档） |
| 9 | `brandName` 不在 48 个里 | 岛无图标无配色，但**仍然出现** | 允许失败，别当错误 |
| 10 | 想靠改 `app_notification.xml` 加白 | 只改用户开关，改不了插件静态资源白名单 `canCustomFocus` | 直接 hook 返回值 |
| 11 | 以为 `canShowFocusState*` 是闸门 | hook 了没效果，白折腾 | 它不是闸门（只有统计模块调用） |
| 12 | 以为 `miui.focus.param` 就等于「焦点通知」 | 主 APK 的 `FocusUtils.isFocusNotification` 只认 `miui.focus.isFocus` / `miui.focus.rv`，可能导致岛上了但状态栏小图标/AOD 不配合 | 要完整效果就同时写 `miui.focus.isFocus=true` |
| 13 | 把 `miui.systemui.plugin` 写进 scope.list | 该进程不存在，LSPosed 无从注入 | 只勾 `com.android.systemui` |
| 14 | 只带 `miui.focus.param` 却以为必须 hook 才能上岛 | 对新装包 Provider 默认返回 true，可能本来就能上 | 先确认设备 `notification_focus_protocol > 0`，再判断是否真的被拦 |

---

## 6. 参考实现对照

| 项目 | 定位 | 可借鉴什么 | 本地路径 |
|---|---|---|---|
| **HyperIsland** (1812z) | 功能最全，36 条 hook | 整套架构、模板渲染、外观 hook 全套 | `docs/shared/hyperisland-analysis.md` + `_hi/HyperIsland-main/` |
| **本工程 root 版** | 取餐码直达 | `d.notify` 直达通道、失败回落设计 | `docs/root/xposed-hooks.md` |

**结论**：抄 HyperIsland 的**架构**，抄本工程的**直达通道**，两者互补不冲突。

> HyperCeiler 一路子 agent 上轮失败退出，未交付任何结论，原表该行已移除。

---

## 7. 立即可以做的 5 件事（本轮修正版，按顺序）

1. **跑 §4 的诊断命令**，确认 `notification_focus_protocol > 0`。这是整条插件链路的**必要条件**，
   不通则后续任何 hook 都没有意义。
2. **跑 §3 的 logcat 抓包**，抄 3~5 个真实 JSON 当模板。
3. **写 `IslandSpec` builder**（纯 Java，不涉及 hook），先做出一个能上岛的 Demo App ——
   这一步用来验证「不装模块能不能上岛」，是后续所有 hook 的对照基线。
4. **写最小准入 hook**：只 hook `FocusNotifUtils.canShowFocus` + `SignatureChecker.checkSignatures`
   两个（纯 JSON 路径），先不要碰 `canCustomFocus` 和自绘路径。
5. **接 `generateInnerNotifBean` 注入**，把 hook 和 JSON 接起来。

> **关于 `generateInnerNotifBean` 的一个实测细节**：它的方法体在 JADX 里
> `Method not decompiled`（`capture/jadx_sui_bad/.../MiuiBaseNotifUtil.java:123`），
> 说明它是被高度优化/内联的复杂方法。hook 它本身没问题（签名已确认：
> `generateInnerNotifBean(StatusBarNotification) → MiuiBaseNotifUtil$InnerNotifBean`），
> 但**目标方法被内联时 hook 可能不生效**，需要运行时用 `module.deoptimize(method)` 辅助
> （HyperIsland 在 `sendWithCollapse` 上就是这么做的）。

---

## 8. 文档索引

| 文件 | 内容 |
|---|---|
| [`01-anchors-confirmed.md`](01-anchors-confirmed.md) | 本地已确认锚点、真实准入链（本轮修正）、MemoryBrand 配色表、48 品牌 |
| [`02-systemui-plugin-pipeline.md`](02-systemui-plugin-pipeline.md) | 插件侧渲染管线全解、moduleV3 40+ 组件、FocusParamChecker（空壳） |
| [`03-hook-anchors-table.md`](03-hook-anchors-table.md) | **所有 hook 锚点总表**（含「哪些无效」的对照表） |
| [`04-const-dictionary.md`](04-const-dictionary.md) | **官方接口字典**（param key + 模块 + 场景 + 动作） |
| [`05-official-protocol.md`](05-official-protocol.md) | **官方模板库 21 种组合 + 16 类组件字段 + View 图层权威参考** |
| [`06-services-focus-whitelist.md`](06-services-focus-whitelist.md) | `focus_notifs` 方向已查明（SystemUI 写、system_server 读） |
| [`07-callchain-evidence.md`](07-callchain-evidence.md) | **本轮完整调用链实证**：5 层准入、4 条鉴权分支、全部调用点 |
| [`HANDOVER.md`](HANDOVER.md) | 新会话交接、已核实事实、待验证项与可复制提示词 |
| [`../island-app/README.md`](../../island-app/README.md) | **新 App 设计文档入口**（`com.auto.superisland`，独立 App，未编码） |
| [`../ref/hyperisland-analysis.md`](../hyperisland-analysis.md) | HyperIsland 36 条 hook + 完整调用链 + 源码片段 |
| [`../root/xposed-hooks.md`](../../root/xposed-hooks.md) | 本工程现有 hook 清单与设计原则 |
| [`../shared/island-contract.md`](../island-contract.md) | 上岛参数契约（取餐码链路） |

**官方参考资料（HyperIsland 仓库自带，可当规范用）**：
- `_hi/HyperIsland-main/小米超级岛通知模板库_AI版.md` —— 小米官方模板库 20260129 版
- `_hi/HyperIsland-main/ISLAND.md` —— View 图层逆向权威参考（77KB）
- `_hi/HyperIsland-main/AGENTS.md` —— 开发指引（含系统约束、性能红线）

工具：
- `tools/DexScan.java` —— dex 字符串/类名扫描
- `tools/DexClass.java` —— 按类 dump 字段与方法
- `tools/DexMethod.java` —— **按方法名反查签名（最可靠）**
- `tools/StrRef.java` —— **按字符串常量反查「哪个方法引用了它」（本轮新增，全 dex 扫描）**
- `tools/jadx-lead/bin/jadx.bat` —— 完整反编译
