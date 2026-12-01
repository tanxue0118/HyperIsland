> [共用] 超级岛 Pro 0.2.0 已知问题记录：启动初期卡顿的设计缺陷分析与改进方案。

# 已知问题：启动初期卡顿（0.2.0）

> 记录时间：2026-11-30
> 状态：**已确认现象，根因已定位，尚未修复**（用户实测功能本身正常，故此债暂缓）
> 责任归属：**本模块的设计缺陷，不是系统问题**

---

## 1. 现象

装 0.2.0 并重启 SystemUI 后：

- **最开始一段时间系统明显卡顿**（掉帧、触摸延迟）
- **过一段时间自行恢复正常**
- 功能本身没问题（横屏双岛、准入放开都工作）

---

## 2. 根因：主线程做 ContentProvider 跨进程调用

### 2.1 代码路径

`HookCore.kt` → `RemoteFlags.bool(key, def)`：

```kotlin
fun bool(key: String, def: Boolean = false): Boolean {
    val now = SystemClock.elapsedRealtime()
    synchronized(cache) {
        val hit = cache[key]
        if (hit != null && now - hit.first < ttlMs) return hit.second   // ttlMs = 800L
    }
    val fromProvider = readProvider()        // ★ 这里做 contentResolver.call()，同步阻塞
    ...
}
```

`readProvider()` 内部：

```kotlin
val out = ctx.contentResolver.call(
    Uri.parse("content://" + XposedContract.CONFIG_AUTHORITY),
    XposedContract.METHOD_SNAPSHOT,
    null,
    null,
)   // ★ Binder 同步调用，调用方线程一直阻塞到 provider 返回
```

### 2.2 为什么这会卡

三个叠加因素：

| # | 因素 | 影响 |
|---|---|---|
| **1** | **调用发生在主线程** | `showImmerseIsland`、`canShowFocus` 等 hook 的 intercept 都跑在宿主**主线程**上 |
| **2** | **调用频率高** | `canShowFocus` 有 3 个调用点、每条通知都走；`showImmerseIsland` 每次岛状态更新都走 |
| **3** | **`contentResolver.call()` 会拉起 App 进程** | App 没运行时，首次 call 要**冷启动** `com.auto.superisland`（几百毫秒），这期间主线程全程阻塞 |

### 2.3 为什么"过一会就好了"

App 进程被首次 `call()` 拉起后会**常驻一段时间**。之后每次 `call()` 变成进程间热调用（几毫秒），
加上 800ms TTL 缓存，跨进程次数下降，卡顿就消失了。

这解释了"最开始卡、后来正常"的时间特征。

---

## 3. 为什么当初要这么设计

因为 libxposed 的 `getRemotePreferences` 在真机上**读不到 App 侧写入的值**（详见 `impl.md` §5.3）：

```
App 侧 shared_prefs/super_island.xml: landscape_dual_island=true
模块侧 getRemotePreferences("super_island").getBoolean(...) → false
日志：landscape: switch@install=false
```

同时 remote prefs 是**只读**的：

```
[diag-err] diag write failed: java.lang.UnsupportedOperationException: Read only implementation
```

所以改用 ContentProvider。**方向是对的，但实现方式错了**——不该同步读、不该在主线程读。

---

## 4. 修复方案（待实施）

### 4.1 核心原则

> **hook 的 intercept 里绝对不允许出现任何阻塞式 IPC / IO。**

### 4.2 正确实现：后台预取 + 主线程只读内存

```kotlin
class RemoteFlags(
    private val module: XposedModule,
    private val refreshMs: Long = 2000L,
) {
    @Volatile private var snap: Snapshot? = null          // 主线程只读这个
    private val started = AtomicBoolean(false)
    private val ticker = Executors.newSingleThreadScheduledExecutor { r ->
        Thread(r, "SuperIsland-cfg").apply { isDaemon = true }
    }

    /** 主线程调用：纯内存读，零阻塞。 */
    fun bool(key: String, def: Boolean = false): Boolean {
        ensureTicker()
        return snap?.get(key) ?: def                       // 没数据就用默认值，绝不等待
    }

    private fun ensureTicker() {
        if (!started.compareAndSet(false, true)) return
        ticker.scheduleWithFixedDelay(
            { runCatching { snap = fetchBlocking() } },    // 后台线程做 IPC
            0L, refreshMs, TimeUnit.MILLISECONDS,
        )
    }

    private fun fetchBlocking(): Snapshot? = /* 原来的 readProvider 逻辑，现在只在后台线程跑 */
}
```

### 4.3 配套改动

| 项 | 现状 | 改成 |
|---|---|---|
| TTL | 800ms | 2000~5000ms（本来就不需要快） |
| 读取线程 | 调用方线程（主线程） | 专门的 daemon 线程 |
| 首次取值 | 同步等待 provider | 立即返回默认值，等后台填充 |
| provider 失败 | 5 秒静默期 | 指数退避，最长 60 秒 |
| App 进程常驻 | 靠 provider 被动拉起 | App 侧可选加前台服务保活，或接受冷启动一次 |

### 4.4 更彻底的替代方案（评估中）

| 方案 | 优点 | 缺点 |
|---|---|---|
| **A. 后台预取 + 内存读**（上面 §4.2） | 改动小、主线程零阻塞 | 开关生效最多延迟 2~5 秒 |
| **B. 通知式推送**：App 改开关时发广播，模块侧注册 receiver 更新内存 | 实时生效 | 模块侧注册 receiver 需要 Context，且广播跨进程仍有一次开销 |
| **C. 打开 App 时才写、写入共享内存**（`MemoryFile` / `ashmem`） | 零 IPC 开销 | 实现复杂，跨进程 mmap 在 Android 14+ 有 SELinux 限制 |
| **D. 干脆不用跨进程**：把开关默认值编译进 APK，App 只做展示 | 零开销 | 失去"用户可配置"能力，不可接受 |

**推荐 A**，必要时叠加 B。

---

## 5. 当前状态与建议

| 项 | 状态 |
|---|---|
| 功能正确性 | ✅ 实测正常（横屏双岛、准入放开都工作） |
| 启动初期卡顿 | ⚠️ 存在，约持续到 App 进程被拉起并预热完成 |
| 长时间使用 | ✅ 正常（App 进程常驻后无感） |
| 是否需要立即修 | 建议下个迭代修，因为"装完卡一下"会严重影响首次体验 |

**临时缓解**（不改代码）：
1. 装完模块后，**先手动打开一次「超级岛 Pro」App**，让进程预热，再重启 SystemUI
2. 或者在 LSPosed 里暂时不勾选高德/百度作用域（减少 provider 调用来源）

---

## 6. 教训

1. **hook 的 intercept 是热路径，任何 IO 都会被放大**。`canShowFocus` 每条通知调一次，`showImmerseIsland` 每次岛更新调一次——在这种位置做 Binder 同步调用，等于把主线程交给别的进程。
2. **ContentProvider 的 `call()` 有隐式进程拉起语义**。它不是"读个变量"，而是"确保对方进程活着并让它执行代码"。冷启动成本必须计入。
3. **缓存 TTL 要按调用频率定，不是按"配置变更频率"定**。800ms 对"用户改配置"足够快，但对"每帧/每条通知调用一次"就太短。
4. 这个缺陷在静态审查时不容易发现（代码看着很干净），**只有真机跑起来才暴露**——这也是为什么必须真机验证。

---

## 7. 相关文档

- [`impl.md`](impl.md) — 0.2.0 完整实现记录与 6 个真机踩坑
- [`SUMMARY.md`](SUMMARY.md) — 两大任务的结论汇总
- [`landscape.md`](landscape.md) — 横屏问题的完整实证分析
- [`scene.md`](scene.md) — scene 协议与模板映射
