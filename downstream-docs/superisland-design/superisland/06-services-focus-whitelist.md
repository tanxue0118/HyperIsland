> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# system_server `focus_notifs`：方向已查明（SystemUI 写、system_server 读）

> 分析对象：`apk/framework/miui-services.jar` → `com.android.server.notification.NotificationManagerServiceImpl`
> 交叉对象：`apk/MiuiSystemUI.apk` → `com.android.systemui.statusbar.notification.focus.FocusCoordinator`
> JADX 产物：`capture/jadx_svc/sources/com/android/server/notification/NotificationManagerServiceImpl.java`（66 KB）、`capture/jadx_sui_pkg/sources/com/android/systemui/statusbar/notification/focus/`（全量反编译）
> 结论等级：**静态分析**；`adb devices -l` 本轮仍为空，未真机复测。
> 完整调用链与全部实证见 [`07-callchain-evidence.md`](07-callchain-evidence.md)。

---

## 结论（已从「未知」升级为「已查明」）

`focus_notifs` **不是准入白名单**。它的方向是：

```
SystemUI（FocusCoordinator）  --Settings.Secure.putString-->  focus_notifs
                                                                    ↓
                                    system_server（NotificationManagerServiceImpl）读取
                                                                    ↓
                                              只影响通知分组 / 一键清理保留
```

**写入方证据**（`capture/jadx_sui_pkg/.../FocusCoordinator$$ExternalSyntheticLambda12.java:11-14`）：

```java
public final void run() {
    Settings.Secure.putString(focusCoordinator.mContext.getContentResolver(),
                              "focus_notifs", focusCoordinator.mCurFocusNotifs);
}
```

`mCurFocusNotifs` 由 `m1574$$Nest$mupdatableFocusSettings`（`FocusCoordinator.java:348-362`）在
`onEntryAdded` / `onEntryRemoved` 时，把 `mFocusNotifications` 里所有通知的 **key** 收集成 JSONArray 后写入。

**因此：手工 `settings put secure focus_notifs ...` 只会让 system_server 误以为某通知是焦点通知，
从而改变分组/清理行为；它不会让 SystemUI 把该通知当焦点通知渲染，也不会让它上岛。**

---

## system_server 侧的已确认事实

`NotificationManagerServiceImpl`：

| 成员 | 位置 | 说明 |
|---|---|---|
| `FOCUS_NOTIF_SETTINGS = "focus_notifs"` | :107 | `Settings.Secure` 的 key |
| `mFocusNotifs`（JSONArray） | :144 / :459 | 内存缓存 |
| `updateFocusNotifs()` | :456-463 | 从 `Settings.Secure` 读取并解析 |
| `registerFocusNotifsObserver(Handler)` | :894-901 | `ContentObserver`，变化时重载 |
| `isFocusNotification(String key)` | :465-472 | 在数组里线性查找 key |
| `isUpdatableFocusNotification(Context,String)` | :426-440 | 读 `updatable_focus_notifs` |

`isFocusNotification(String)` 的**全部**调用点（全 dex 扫描 + JADX 交叉确认，共 2 处）：

| 行 | 方法 | 行为 |
|---|---|---|
| :445 | `checkUngrouped(ArrayMap)` | 把这些 key 从 ungroup 集合移除 → 不被自动分组 |
| :974 | `skipGroup(StatusBarNotification)` | `... \|\| isFocusNotification(sbn.getKey())` → 跳过强制分组 |

`updatable_focus_notifs` 只被 `isUpdatableFocusNotification` 读取，调用者是：

| 行 | 方法 | 行为 |
|---|---|---|
| :418 | `skipClearAll(record, reason==9 且包在 skipCancelFocusNotifList)` | 可更新通知在清理时保留 |
| :423 | `skipClearAll(record, reason==3 或 11)` | 同上 |

**没有任何一处调用通往 SystemUI 的焦点通知准入。**

本机 `capture/settings_secure.xml` 中两个 key 均为空数组：

```text
focus_notifs           = []
updatable_focus_notifs = []
```

与被分析代码一致：设备当前没有焦点通知在展示，所以 SystemUI 写出去的就是空数组。

---

## 另一个相邻但不同的方法（容易被混淆）

`NotificationManagerServiceImpl.skipAssistants(StatusBarNotification)`（:977-999）才是 system_server 里
**直接读通知 extras** 判断「这是不是焦点通知」的地方：

```java
public boolean skipAssistants(StatusBarNotification sbn) {
    Bundle extras;
    if (sbn == null || (extras = sbn.getNotification().extras) == null) return false;
    if (extras.getParcelable(KEY_FOCUS_CUSTOM_LAYOUT, RemoteViews.class) != null) return true;   // "miui.focus.rv"
    String param = extras.getString(KEY_FOCUS_PARAMS, "");                                        // "miui.focus.param"
    if (!TextUtils.isEmpty(param)) {
        JSONObject jsonObject = new JSONObject(param);
        if (jsonObject.length() >= 1) return true;
    }
    if (!TextUtils.equals(XMSF_PACKAGE_NAME, sbn.getOpPkg())
            || !extras.getBoolean(EXTRA_SKIP_NOTIFICATION_ASSISTANTS, false)) return false;
    return true;
}
```

**这才是 system_server 里唯一直接按岛参数判定的方法**，它决定的是「要不要跳过通知助手（小爱/识屏辅助）」，也不是上岛准入。
（`KEY_FOCUS_CUSTOM_LAYOUT = "miui.focus.rv"`、`KEY_FOCUS_PARAMS = "miui.focus.param"`，:110-111）

---

## 不要重复的错误结论

以下是已被本轮证据推翻、**永久撤回**的说法：

1. ~~"`focus_notifs` 是焦点通知授权白名单"~~ → 方向相反，是 SystemUI 写出的状态镜像。
2. ~~"root 一条命令写 `focus_notifs` 就能让任意应用上岛"~~ → 写入只改分组，不影响渲染。
3. ~~"手工构造通知 key 写进 `focus_notifs` 即可"~~ → key 由 `StatusBarNotification.getKey()` 生成，
   且写了也没有准入效果。
4. ~~"`updatable_focus_notifs` 是准入相关"~~ → 只控制 `skipClearAll` 的保留行为。

---

## 复现静态分析

```powershell
# 1) 关键单类（能读出源码级方法体）
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.android.systemui.statusbar.notification.focus.FocusCoordinator apk\MiuiSystemUI.apk -d capture\jadx_sui
tools\jadx-lead\bin\jadx.bat --no-res --single-class com.android.server.display.NightWakeNotificationManager apk\framework\miui-services.jar -d capture\jadx_svc

# 2) 全量反编译后 grep（最可靠）
tools\jadx-lead\bin\jadx.bat --no-res --no-inline-anonymous -d capture\jadx_sui_pkg apk\MiuiSystemUI.apk
Get-ChildItem capture\jadx_sui_pkg\sources -Recurse -Filter *.java |
    Select-String -Pattern 'focus_notifs'

# 3) 方法签名反查
cd tools
java DexMethod.java "..\apk\framework\miui-services.jar" "^(updateFocusNotifs|isFocusNotification|isUpdatableFocusNotification|registerFocusNotifsObserver|skipGroup|skipClearAll|checkUngrouped|skipAssistants)$"

# 4) 字符串→方法 反查（本轮新增）
java StrRef.java "..\apk\framework\miui-services.jar" focus_notifs updatable_focus_notifs
```

`StrRef` 输出（本轮实测）指向：`-$$Nest$mupdateFocusNotifs`、`isFocusNotification`、
`isUpdatableFocusNotification`、`registerFocusNotifsObserver`、`updateFocusNotifs`、
`skipCancelFocusNotifList`、`ungroupedFocusNotifs`、`mFocusNotifs`、`createFocusNotifcationBundle`
（最后一个在 `NightWakeNotificationManager`，是**构造岛 JSON**，不是写 settings）。

---

## 与上岛真正相关的 key 对照（避免再混）

| key | 存储位置 | 方向 | 作用 |
|---|---|---|---|
| `focus_notifs` | `Settings.Secure` | SystemUI → system_server | 分组/清理状态镜像 |
| `updatable_focus_notifs` | `Settings.Secure` | SystemUI → system_server | 一键清理时保留 |
| `notification_focus_protocol` | `Settings.System` | 系统设置 → 插件读 | **真正的功能总开关**，`> 0` 才处理焦点通知 |
| `<pkg>_focus` | `SharedPreferences` `app_notification` | 用户设置 → Provider 读 | 每包焦点开关（未设置时 `-1`，`-1 != 0` → 默认放行） |
| `persist.sys.feature.island` | SystemProperties | 系统属性 | 岛功能特性位（主 APK `DynamicFeatureConfig` 与插件各读一份） |
| `persist.sys.feature.xms.switcher` | SystemProperties | 系统属性 | XMS 鉴权开关，为 true 时**完全跳过签名校验** |
