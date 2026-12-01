> [root] root + LSPosed 版（com.auto.superisland）：规划中的独立 App，需 LSPosed Pro。

# 构建接入

> 本文给出把 `app-superisland` 接进现有构建体系的具体步骤。
> **这些步骤本轮未执行**（用户尚未开始编码），编码后再照此操作。

---

## 1. 前置事实（本轮实测确认）

| 项 | 值 | 验证方式 |
|---|---|---|
| Gradle | `C:\gradle\gradle-9.7.1\bin\gradle.bat` | `Test-Path` → True |
| JDK | `D:\jdk21\bin\java.exe` | `Test-Path` → True |
| AGP | `9.4.1`（顶层 `build.gradle.kts` 声明） | 读 `build.gradle.kts` |
| Kotlin Compose 插件 | `2.4.20` | 同上 |
| compileSdk | `37` | 读 `app-root/build.gradle.kts` |
| keystore | `build/keystore/debug.keystore`（storePass/keyPass 都是 `android`，别名 `debug`） | 读 `app-root/build.gradle.kts` |
| libxposed API | `102.0.0`（`compileOnly`），已在本机缓存 | `~/.gradle/caches/.../io.github.libxposed/api/102.0.0/` |
| appcompat 可用版本 | **`1.6.1`**（缓存里只有这个） | `~/.gradle/caches/.../androidx.appcompat/appcompat/1.6.1` |
| material 库 | **缓存里没有** | 不要引入 |
| 镜像目录 | `C:\ai-build-root`（纯 ASCII） | `build/build.ps1` 硬编码 |

---

## 2. 接入步骤（按顺序）

### 步骤 1：`settings.gradle.kts` 加一行

```kotlin
include(":shared", ":app", ":app-root", ":app-ledger", ":app-superisland")
```

并在注释区补一行：

```kotlin
// app-superisland = 超级岛 Pro（com.auto.superisland）—— 独立 App，不依赖 shared
```

### 步骤 2：创建 `app-superisland/` 目录结构

```
app-superisland/
├─ build.gradle.kts              ← 见 architecture.md §3.2
├─ proguard-rules.pro            ← 见 architecture.md §6
└─ src/main/
    ├─ AndroidManifest.xml       ← 见 architecture.md §5
    ├─ java/com/auto/superisland/
    └─ resources/META-INF/xposed/
        ├─ java_init.list        ← 单行：入口类全名
        ├─ module.prop           ← minApiVersion=102 / targetApiVersion=102
        └─ scope.list            ← com.android.systemui
```

**⚠ 三个 xposed 资源文件的格式要求**（踩过的坑）：

| 文件 | 要求 |
|---|---|
| encoding | UTF-8 **无 BOM**、纯 ASCII 内容 |
| 行尾 | LF（`\n`），不要 CRLF |
| 结尾 | 每行都要有换行，包括最后一行 |
| 内容 | 无注释、无空行 |

验证命令：

```powershell
$b = [IO.File]::ReadAllBytes('app-superisland\src\main\resources\META-INF\xposed\scope.list')
# 不应以 EF BB BF 开头
$b[0..2] -join ','
# 应看到 CRLF 不存在
($b -contains 13)
```

### 步骤 3：把 `build.ps1` 的 targets 表加一项（可选）

现有 `build/build.ps1` 的 `$targets` 只有 `lite` / `root`。加第三项：

```powershell
$targets = @{
    lite = @{ ... }
    root = @{ ... }
    si   = @{
        Work = 'C:\ai-build-si'
        Task = ':app-superisland:assembleRelease'
        Apk  = 'app-superisland/build/outputs/apk/release/app-superisland-release.apk'
        Out  = 'superisland-0.1.0.apk'
    }
}
```

并把 `$Variant` 的 `ValidateSet` 改为 `('all', 'lite', 'root', 'si')`。

**⚠ 但 `build.ps1` 当前有编码问题跑不起来**（见 §4），所以在修好之前，
直接手工跑 Gradle 更省事。

### 步骤 4：手工构建（推荐，绕过 `build.ps1` 的编码问题）

```powershell
$Proj = 'D:\自动上岛'
$Work = 'C:\ai-build-si'
$Ks   = Join-Path $Proj 'build\keystore\debug.keystore'

# 1) 镜像到 ASCII 目录（aapt2 打不开含中文的路径）
if (Test-Path $Work) { Remove-Item -Recurse -Force $Work }
New-Item -ItemType Directory -Force -Path $Work | Out-Null
foreach ($i in @('app-superisland','build.gradle.kts','settings.gradle.kts','gradle.properties','local.properties')) {
    Copy-Item -Recurse -Force (Join-Path $Proj $i) (Join-Path $Work $i)
}
New-Item -ItemType Directory -Force -Path (Join-Path $Work 'build\keystore') | Out-Null
Copy-Item -Force $Ks (Join-Path $Work 'build\keystore\debug.keystore')

# 2) 构建
$env:JAVA_HOME = 'D:\jdk21'
Push-Location $Work
try {
    & 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleRelease --no-daemon --console=plain
} finally { Pop-Location }

# 3) 回拷
Copy-Item -Force "$Work\app-superisland\build\outputs\apk\release\app-superisland-release.apk" `
    "$Proj\build\apk\superisland-0.1.0.apk"
```

> **注意**：镜像时**不需要** `app` / `app-root` / `app-ledger` / `shared`，
> 因为 `settings.gradle.kts` 里 `include` 了它们，Gradle 会去找。
> **所以必须要么全部镜像，要么临时改 `settings.gradle.kts`。**
>
> 推荐做法：全部镜像（跟现有 `build.ps1` 一致），这样 `include` 不用改。

---

## 3. 构建后验证（必须逐条做）

### 3.1 APK 存在且大小合理

```powershell
Get-Item build\apk\superisland-0.1.0.apk | Select-Object Name,Length
```

**预期大小**：约 **80~150 KB**（纯 Java + AppCompat，无 Compose/miuix）。
如果超过 2MB，说明有依赖意外打进来了（最可能是 `implementation` 误写成 `compileOnly` 的反面）。

### 3.2 xposed 三个文件正确合并

```powershell
py -3 -c "
import zipfile
z = zipfile.ZipFile(r'build\apk\superisland-0.1.0.apk')
for n in z.namelist():
    if 'xposed' in n.lower():
        print(n, '->', z.read(n))
"
```

**必须看到三行**：

```
META-INF/xposed/java_init.list -> b'com.auto.superisland.xposed.SuperIslandModule\n'
META-INF/xposed/module.prop    -> b'minApiVersion=102\ntargetApiVersion=102\n'
META-INF/xposed/scope.list     -> b'com.android.systemui\n'
```

**如果看不到** → `packaging { resources { ... } }` 配置有问题，
或者 `src/main/resources/` 目录层级写错（必须是 `src/main/resources/META-INF/xposed/`）。

### 3.3 入口类真的在 dex 里

```powershell
cd tools
java DexMethod.java "..\build\apk\superisland-0.1.0.apk" "^(onPackageReady)$" "superisland" 2>&1
```

**预期**：能看到 `Lcom/auto/superisland/xposed/SuperIslandModule;  ::  onPackageReady(...)`

### 3.4 libxposed 类**没有**被打进 APK

```powershell
cd tools
java DexScan.java classes "..\build\apk\superisland-0.1.0.apk" "io/github/libxposed" 2>&1
```

**预期：零命中**。如果有命中，说明写成了 `implementation` 而不是 `compileOnly`，
运行时会和框架冲突。

### 3.5 关键字符串常量没被 R8 裁掉

```powershell
cd tools
java DexScan.java strings "..\build\apk\superisland-0.1.0.apk" "FocusNotifUtils|SignatureChecker|createPluginContext|PluginFactory|canCustomFocus" 2>&1
```

**预期**：全部命中。R8 一般不删字符串常量，但如果用了 `-keep` 之外的奇怪规则可能被优化。

### 3.6 包名与 versionCode 正确

```powershell
py -3 capture\axml.py build\apk\superisland-0.1.0.apk
```

**预期首行**：`PACKAGE=com.auto.superisland`

（`axml.py` 不输出 versionCode，需要另用 `aapt2 dump badging` 或读 `AndroidManifest.xml` 的二进制）

---

## 4. 已知构建环境问题（既有缺陷，本轮实测）

### 4.1 `build/build.ps1` 在当前 PowerShell 下解析失败

**现象**：

```
所在位置 D:\自动上岛\build\build.ps1:31 字符: 1
+ }
+ ~
表达式或语句中包含意外的标记"}"。
```

**原因**（已用字节级验证）：

```
first non-ascii at 82 : 232,135,170,229,138,168,228,184
as UTF8 : 自动上岛
as GBK  : 鑷姩涓婂矝
```

文件是 **UTF-8 无 BOM**，而 PowerShell 7 与 Windows PowerShell 5.1
在无 BOM 时都会按 **ANSI（GBK）** 解码中文，导致多字节被拆成无效字符，
注释里的引号/括号错位 → 解析失败。

**本轮未修**（避免改动用户既有脚本）。

**修法（三选一）**：

| 方法 | 操作 | 副作用 |
|---|---|---|
| A（最小） | 给 `build.ps1` 加 UTF-8 BOM | 无。但会让该文件在 git 里显示为修改 |
| B | 把 `build.ps1` 存成 GBK | 与仓库其它文件的 UTF-8 约定不符，不推荐 |
| C（推荐） | 绕开它，手工跑 Gradle（见 §2 步骤 4） | 无 |

**加 BOM 的命令**（如果选 A）：

```powershell
$p = 'D:\自动上岛\build\build.ps1'
$t = [IO.File]::ReadAllText($p, [Text.Encoding]::UTF8)
[IO.File]::WriteAllText($p, $t, [Text.UTF8Encoding]::new($true))
```

> 同理 `build/build-gradle.ps1` 也有这个问题。

### 4.2 `docs/check_docs.py` 的目录白名单（已修）

**曾经的症状**：`docs/shared/superisland/` 下的**任何** .md 都无法通过校验，
即使内容完全正确。

**原因**：`ALLOWED` 只登记了 `shared` / `lite` / `root` / `ledger`，
没有登记 `island-app`（以及重组前的旧目录名）。

**现在的状态**（已修，45 篇全部通过）：

```python
ALLOWED = {
    "共用": {"shared", ""},
    "lite": {"lite", ""},
    "root": {"root", "island-app", ""},
    "ledger": {"ledger"},
}
```

> 目录重组后语义变清晰了：
> - `shared/` 里全部是 `[共用]`（含 `shared/superisland/` 的 9 篇技术调查）
> - `island-app/` 是本 App 专属，用 `[root]` 标记
>
> 如果以后再加新目录，**必须同时改 `ALLOWED`**，否则那个目录下的所有文档都会报错。

校验命令：

```powershell
py -3 docs\check_docs.py      # 标记与目录一致性
py -3 tools\check_links.py    # 所有 markdown 相对链接是否真实存在
```

两个都要 exit 0。

---

## 5. 开发期快速迭代（不进 release）

调试 hook 时用 debug 变体更快（不跑 R8，改一行就能重装）：

```powershell
& 'C:\gradle\gradle-9.7.1\bin\gradle.bat' :app-superisland:assembleDebug --no-daemon
# 产物：app-superisland/build/outputs/apk/debug/app-superisland-debug.apk
```

装到设备：

```powershell
adb install -r app-superisland\build\outputs\apk\debug\app-superisland-debug.apk
```

**但 debug 变体也用了同一个 `stable` 签名**（`build.gradle.kts` 里 `debug { signingConfig = ... }`），
所以 debug / release 可以互相覆盖安装，不会撞签名。

---

## 6. 版本号规划

| versionCode | versionName | 阶段 | 内容 |
|---|---|---|---|
| 1 | 0.1.0 | P0 骨架 | 只有 UI + 空 hook，验证构建与 scope 能被 LSPosed 识别 |
| 2 | 0.2.0 | P0 准入 | `canShowFocus` + `checkSignatures` + `canCustomFocus` |
| 3 | 0.3.0 | P0 完整 | 加白名单、渠道过滤、日志、诊断页 |
| 10 | 0.10.0 | P1 外观 | JSON 层配色/图标/发光 |
| 20 | 0.20.0 | P2 内容 | 按钮、进度条 |
| 100 | 1.0.0 | 正式 | 上述全部稳定 |

**与其它 App 的号段不冲突**：`app` 用 1/2/3，`app-root` 用 1000+，`ledger` 用 1。
本 App 用 1~999，理论上会和 `app`/`ledger` 撞号，但**因为 `applicationId` 不同，撞号无影响**
（versionCode 只在同一个 applicationId 内比较）。

---

## 7. 构建产物命名

沿用现有 `build/apk/` 目录，命名规则：

```
superisland-<versionName>.apk
```

例：`superisland-0.1.0.apk`、`superisland-0.2.0.apk`

在 `build/apk/` 里与现有产物并列：

```
build/apk/
├─ auto-island-lite-0.3.0.apk          免 root
├─ auto-island-root-1.0.0.apk          root
├─ auto-ledger-debug-0.1.0.apk         记账
└─ superisland-0.1.0.apk               ← 本 App
```
