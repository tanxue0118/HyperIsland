> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 架构设计

> 目标：给出"照着就能建模块"的完整骨架。所有 Gradle / Manifest / ProGuard 细节都写全。
> 代码尚未编写，本文是编码依据。

---

## 1. 模块位置与命名

```
D:\自动上岛\
├─ app-superisland/                  ← 新增模块（本文档描述的）
│   ├─ build.gradle.kts
│   ├─ proguard-rules.pro
│   └─ src/main/
│       ├─ AndroidManifest.xml
│       ├─ java/com/auto/superisland/
│       └─ resources/META-INF/xposed/
│           ├─ java_init.list
│           ├─ module.prop
│           └─ scope.list
├─ app/                              免 root 版（不动）
├─ app-root/                         root 版（不动）
├─ app-ledger/                       记账（不动）
└─ shared/                           不依赖（本 App 用不到页面判定引擎）
```

**不依赖 `:shared`**：本 App 不需要码号抽取、页面规则、`Agent$SuperIsland` 契约，
这些都是 voiceassist 侧的东西。独立模块、零依赖，编译快、APK 小。

---

## 2. 包结构

```
com.auto.superisland
├─ App.java                          Application，初始化日志
├─ Config.java                       开关 / 白名单 / 渠道过滤的读写
├─ Log.java                          日志（logcat + 落盘）
├─ ui/
│   ├─ MainActivity.java             主页（总开关 + 状态自检）
│   ├─ AppListActivity.java          应用白名单选择
│   ├─ LogActivity.java              日志查看/导出
│   └─ DiagActivity.java             诊断页（协议开关、hook 命中情况）
└─ xposed/
    ├─ SuperIslandModule.java        LSPosed 入口（java_init.list 指向它）
    ├─ XposedContract.java           常量（包名、prefs、方法名、日志 tag）
    ├─ PluginLoader.java             插件 ClassLoader 发现（多级兜底）
    ├─ FocusGateHook.java            准入 hook（canShowFocus / checkSignatures / canCustomFocus）
    ├─ NotificationInjector.java     岛参数注入（改 extras）
    └─ IslandSpec.java               岛 JSON 构造器（纯 Java，无依赖）
```

**为什么 UI 用纯 Java + AppCompat 而不是 Compose/miuix**：
本 App 的界面只有三个页面（开关、应用列表、日志），引入 miuix + Compose 会让
APK 从约 100KB 涨到 8MB，且多一堆依赖。用 AppCompat 足够。

---

## 3. Gradle 接入

### 3.1 `settings.gradle.kts` 加一行

```kotlin
include(":shared", ":app", ":app-root", ":app-ledger", ":app-superisland")
```

同时把注释补上（与现有风格一致）：

```kotlin
// app-superisland = 超级岛 Pro（com.auto.superisland）—— 独立 App，不依赖 shared
```

### 3.2 `app-superisland/build.gradle.kts`

```kotlin
plugins {
    id("com.android.application")
}

android {
    namespace = "com.auto.superisland"
    compileSdk = 37

    signingConfigs {
        create("stable") {
            storeFile = rootProject.file("build/keystore/debug.keystore")
            storePassword = "android"
            keyAlias = "debug"
            keyPassword = "android"
        }
    }

    defaultConfig {
        applicationId = "com.auto.superisland"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }

    packaging {
        resources {
            excludes += setOf(
                "/META-INF/{AL2.0,LGPL2.1}",
                "/META-INF/*.kotlin_module",
            )
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfig = signingConfigs.getByName("stable")
        }
        debug {
            signingConfig = signingConfigs.getByName("stable")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // LSPosed 2.x modern API；compileOnly：运行时由框架提供，绝不打包进 APK
    compileOnly("io.github.libxposed:api:102.0.0")

    implementation("androidx.appcompat:appcompat:1.6.1")
}
```

> **版本注意**：`androidx.appcompat:appcompat:1.6.1` 是本机 Gradle 缓存里已有的版本
> （`~/.gradle/caches/modules-2/files-2.1/androidx.appcompat/appcompat/1.6.1`）。
> 不要写 `1.7.x`，缓存里没有，离线构建会失败。
> **不要引入 `com.google.android.material`**，缓存里没有。

### 3.3 为什么 `compileOnly` 而不是 `implementation`

libxposed 的 API 由 LSPosed 框架在**运行时**注入，打进 APK 会与框架自带的类冲突
（两个 `XposedModule` 类 → `ClassNotFoundException` 或行为异常）。

---

## 4. `META-INF/xposed/` 三个文件

> **好消息：这套体系已经在真机上验证过**。
> `app-root/`（自动上岛 Pro，`com.auto.island.pro`）用的就是同一套三件套，
> 用户确认其模块**能被 LSPosed 正常识别**。
> 所以本 App 照抄这套格式即可，格式风险已排除；唯一需要改的是**内容**（包名/入口类/作用域）。

### 4.0 `app-root` 的已验证原文（逐字节核对过）

| 文件 | 字节数 | BOM | CRLF | 内容 |
|---|---|---|---|---|
| `scope.list` | 21 | 无 | 无 | `com.miui.voiceassist\n` |
| `module.prop` | 39 | 无 | 无 | `minApiVersion=102\ntargetApiVersion=102\n` |
| `java_init.list` | 44 | 无 | 无 | `com.auto.island.pro.xposed.AutoIslandModule\n` |

**格式规范（照这个来，已实证可被 LSPosed 识别）**：
- UTF-8，**无 BOM**
- **LF** 行尾（不是 CRLF）
- 每个文件**末尾有换行**
- 纯 ASCII，无注释、无空行

### 4.1 `module.prop`

```
minApiVersion=102
targetApiVersion=102
```

> 与 app-root **完全一致**（app-root 已验证可识别）。`staticScope` 不需要（app-root 也没写）。

### 4.2 `java_init.list`

```
com.auto.superisland.xposed.SuperIslandModule
```

单行、末尾换行、纯 ASCII、无 BOM。
格式与 app-root 的 `com.auto.island.pro.xposed.AutoIslandModule\n` 同构，只换包名。

### 4.3 `scope.list`

```
com.android.systemui
```

**这是本 App 与 app-root 唯一的实质区别**（app-root 写的是 `com.miui.voiceassist`）。

理由（实证）：

- 超级岛的准入与渲染全在 SystemUI 进程 —— 插件 `MIUISystemUIPlugin.apk`
  的包名是 `miui.systemui.plugin`，但**没有独立进程**：
  设备 `ps` 快照 960 行里没有它，manifest 组件也没声明 `android:process`。
  它由 `PluginInstance$PluginFactory.createPluginContext` 加载成**同进程的独立 ClassLoader**。
- 所以**不要**在 scope.list 里写 `miui.systemui.plugin` —— LSPosed 找不到那个进程，等于没写。
- 也**不要**写 `com.miui.voiceassist` —— 本 App 不碰 voiceassist。

P1 若要做息屏外观，再加一行：

```
com.miui.aod
```

---

## 5. `AndroidManifest.xml`

> **App 名字规范**：桌面显示名 = **超级岛 Pro**。
> 必须在 `res/values/strings.xml` 里定义 `app_name = 超级岛 Pro`，
> Manifest 用 `android:label="@string/app_name"` 引用，不要硬编码字符串。
>
> ⚠ 注意与 `app-root` 的 **自动上岛 Pro**（`com.auto.island.pro`）区分 ——
> 两个 App 都带「Pro」，在 LSPosed 模块列表里会同时出现，**按包名区分**。

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!--
      只需要一个权限：查已安装应用列表（用于白名单选择页）。
      QUERY_ALL_PACKAGES 在 Android 11+ 需要向用户解释；
      如果只列有桌面的应用，可以改用 <queries> + LAUNCHER intent 替代，见 §5.1。
    -->
    <uses-permission android:name="android.permission.QUERY_ALL_PACKAGES" />

    <application
        android:name=".App"
        android:label="@string/app_name"
        android:icon="@android:drawable/ic_menu_compass"
        android:allowBackup="true"
        android:theme="@style/Theme.AppCompat.DayNight.NoActionBar"
        android:usesCleartextTraffic="false">

        <activity
            android:name=".ui.MainActivity"
            android:exported="true"
            android:label="@string/app_name">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".ui.AppListActivity"
            android:exported="false"
            android:label="选择应用" />

        <activity
            android:name=".ui.LogActivity"
            android:exported="false"
            android:label="日志" />

        <activity
            android:name=".ui.DiagActivity"
            android:exported="false"
            android:label="诊断" />

    </application>
</manifest>
```

### 5.1 如果不想申请 `QUERY_ALL_PACKAGES`

改用 `<queries>` 只列有启动图标的应用（覆盖绝大多数使用场景）：

```xml
<queries>
    <intent>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent>
</queries>
```

两种方式二选一。**推荐 `<queries>`**，安装时用户不会看到"读取应用列表"的提示。

### 5.2 本 App **不需要**的权限（写在这里是为了防止后续被误加）

```
❌ BIND_ACCESSIBILITY_SERVICE    ← 不装无障碍
❌ BIND_NOTIFICATION_LISTENER_SERVICE ← 不监听通知（我们是 hook，不是 listener）
❌ RECEIVE_SMS / READ_SMS        ← 不读短信
❌ RECEIVE_BOOT_COMPLETED        ← 不需要开机启动
❌ FOREGROUND_SERVICE            ← 不需要常驻（hook 活在 SystemUI 进程里）
❌ POST_NOTIFICATIONS            ← 不需要发通知（诊断用 Toast/日志即可）
```

**这是与 app-root 最大的差异**：本 App 是个"纯配置 + hook"的壳，所有实际逻辑
都跑在 SystemUI 进程内。

---

## 6. `proguard-rules.pro`

```proguard
# 本 App 自己的类全部保留（UI 反射、manifest 引用、hook 类都按名找）
-keep class com.auto.superisland.** { *; }

# ── libxposed module 入口必须按名保留，否则框架找不到入口类 ──
-dontwarn io.github.libxposed.annotation.**
-adaptresourcefilecontents META-INF/xposed/java_init.list
-keep,allowoptimization,allowobfuscation public class * extends io.github.libxposed.api.XposedModule {
    public <init>();
}

# ── hook 目标类名/方法名是字符串常量，不能被裁 ──
# （R8 不会删字符串，但会怀疑反射用法而报警告，这里显式静音）
-dontwarn miui.systemui.notification.**
-dontwarn com.android.systemui.**

# AppCompat
-dontwarn androidx.appcompat.**
```

> ⚠ **不要**写 `-keep class miui.systemui.**` 之类的规则 —— 那些类是**目标进程**里的，
> 不在本 APK 内，`-keep` 无意义且会让 R8 困惑。

---

## 7. 运行时结构（进程视角）

```
┌─────────────────────────────────────────────────────┐
│ com.auto.superisland 进程（App 自己的界面）           │
│   MainActivity / AppListActivity / LogActivity        │
│   Config（SharedPreferences: super_island）           │
│   ↓ 通过 LSPosed remote prefs 传给模块侧              │
└─────────────────────────────────────────────────────┘
                        │
                        │ getRemotePreferences("super_island")
                        ▼
┌─────────────────────────────────────────────────────┐
│ com.android.systemui 进程                            │
│                                                      │
│  SuperIslandModule（LSPosed 入口）                    │
│    ├─ 读 remote prefs → 开关 / 白名单 / 渠道          │
│    ├─ PluginLoader.install()  ← 挂 factory hook       │
│    └─ (等 createPluginContext 触发)                   │
│                                                      │
│  ┌───────────────────────────────────────────────┐  │
│  │ 插件 ClassLoader（miui.systemui.plugin 的类）  │  │
│  │   FocusGateHook:                               │  │
│  │     · FocusNotifUtils.canShowFocus  → true     │  │
│  │     · SignatureChecker.checkSignatures → true  │  │
│  │     · NotificationSettingsManager.canCustomFocus│ │
│  └───────────────────────────────────────────────┘  │
│                                                      │
│  主 APK ClassLoader：                                 │
│    NotificationInjector（可选，P0 后期）              │
│     · MiuiBaseNotifUtil.generateInnerNotifBean before │
└─────────────────────────────────────────────────────┘
```

### 7.1 跨进程配置通道

用 LSPosed 的 `getRemotePreferences`，与 app-root 同一套机制：

```
App 侧 SharedPreferences 文件名   super_island
模块侧 getRemotePreferences 名     super_island
```

**注意**：app-root 用的是 `auto_island_pro`，两个 App 的 prefs 名必须不同，
否则模块侧会读到对方的配置。

| key | 类型 | 默认 | 说明 |
|---|---|---|---|
| `gate_enabled` | boolean | **false** | 准入放开总开关 |
| `inject_enabled` | boolean | false | 岛参数注入总开关（P0 后期） |
| `whitelist` | StringSet | 空 | 允许上岛的包名集合 |
| `channel_filter` | StringSet | 空 | `pkg|channelId` 形式的渠道白名单，空 = 不限渠道 |
| `verbose_log` | boolean | false | 详细日志 |

---

## 8. 日志设计

```
logcat tag    SuperIsland
App 日志文件  /data/data/com.auto.superisland/files/superisland.log
```

模块侧（SystemUI 进程）也能写这个文件 —— 因为 LSPosed 模块运行在 SystemUI 进程，
但模块代码以本 App 的身份运行，`getFilesDir()` 指向本 App 的数据目录。
**这是 LSPosed 模块的便利之处：跨进程也能共享同一份日志文件。**

日志格式（每行一条）：

```
11-28 12:34:56.789 I GATE  pkg=com.tencent.mm    canShowFocus->true
11-28 12:34:56.801 I GATE  pkg=com.tencent.mm    checkSignatures->true
11-28 12:34:57.012 I INJECT pkg=com.tencent.mm  ch=message  island=1  ok
11-28 12:34:57.013 I SKIP  pkg=com.android.systemui  reason=self
```

---

## 9. 与 app-root 的代码隔离检查清单

编码完成后逐条核对，确保没有意外耦合：

- [ ] `app-superisland` 的 `build.gradle.kts` 里**没有** `implementation(project(":shared"))`
- [ ] `app-superisland` 的 scope.list **不含** `com.miui.voiceassist`
- [ ] `app-superisland` 的 prefs 名是 `super_island`，**不是** `auto_island_pro`
- [ ] `app-superisland` 的日志 tag 是 `SuperIsland`，**不是** `AutoIslandPro`
- [ ] `app-root` 的 `AutoIslandModule.java` / `scope.list` / `SystemUiHook.java` **未被修改**
- [ ] 两个 APK 用同一个 keystore（覆盖安装不撞签名），但 `applicationId` 不同
- [ ] `settings.gradle.kts` 只加了一行 `include`
