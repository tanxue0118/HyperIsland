> [共用] 超级岛技术调查（本机 APK 静态实证）：仓库内所有依赖 SystemUI 准入的 App 共用这份底层事实。

# 官方协议权威说明（模板库 + View 图层）

> 来源（HyperIsland 仓库内官方资料副本，非第三方推测）：
> - `_hi/HyperIsland-main/小米超级岛通知模板库_AI版.md`（14857 B，小米官方模板库 20260129 版）
> - `_hi/HyperIsland-main/ISLAND.md`（77337 B，View 图层逆向权威参考）
> - `_hi/HyperIsland-main/AGENTS.md`（开发指引，含系统约束）

---

# 第一部分：官方模板库（21 种组合）

## 1.1 模板组合总表（直接照抄，别自己发明）

| # | 模板结构 | 场景示例 |
|---|---|---|
| 1 | 文本组件1 + 识别图形组件3 | 天气预警（左大文本，右大图） |
| 2 | 文本组件2 + 识别图形组件1 | 打车状态、预计等待 |
| 3 | IM图文 + 识别图形2 | 音视频通话邀请 |
| 4 | 文本组件2 + 识别图形1 + 进度组件1 | 外卖骑手位置、打车距离 |
| 5 | 文本组件1 + 识别图形1 + 进度组件2 | 餐厅排队叫号 |
| 6 | 文本组件2 + 识别图形1 + 进度组件2 | 停车计费、充电进度 |
| 7 | IM图文 + 识别图形1 + 进度组件2 | 文件上传/下载 |
| 8 | IM图文 + 识别图形1 + 按钮组件3 | 本地生活卡券 |
| 9 | 文本组件2 + 识别图形1 + 按钮组件2 | 电影票取票 |
| 10 | 文本组件2 + 识别图形1 + 按钮组件3 | **快递取件码** |
| 11 | 强调图文 + 识别图形1 + 按钮组件2 | 运动跑步 |
| 12 | IM图文 + 按钮组件1 | 通话中控制 |
| 13 | 强调图文 + 按钮组件1 | 录音机、倒计时 |
| 14-1 | 新图文组件 | 导航提醒（方向+距离） |
| 14-2 | 新图文 + 倒计时带图 | 导航红绿灯倒计时 |
| 15 | 新图文 + 按钮组件1 | **验证码提取与复制** |
| 16 | 新图文 + 识别图形1 + 按钮组件5 | 订单支付倒计时 |
| 17 | 新图文 + 识别图形1 + 按钮组件4 | 接收文件/照片确认 |
| 18 | 封面组件 + 识别图形1 + 按钮组件5 | 演唱会抢票 |
| 19 | 文本组件2 + 识别图形1 + 进度组件3 | 流量使用 |
| 20 | IM图文 + 进度组件2 | 游戏下载 |
| 21 | 新图文 + 识别图文1 + 进度组件3 | 洗衣机状态 |

## 1.2 文本组件 1 / 2（`baseInfo`, type=1 / 2）

| 字段 | 类型 | 必传 | 说明 |
|---|---|---|---|
| `type` | int | Y | 1 或 2 |
| `title` | String | Y | 主要文本1（大字） |
| `subTitle` | String | | 主要文本2 |
| `extraTitle` | String | | 补充文本 |
| `specialTitle` | String | | 特殊标签（需强调） |
| `showDivider` | boolean | | 主要文本间是否显示 `|` |
| `showContentDivider` | boolean | | 主要文本与补充文本间是否显示 `|` |
| `content` | String | Y | 次要文本1 |
| `subContent` | String | | 次要文本2 |
| `picFunction` | String | | 功能图标 |
| `colorTitle` 等 | String | | 所有文本都支持 `colorXxx` + `colorXxxDark` |
| `colorSpecialBg` | String | | 特殊标签背景色 |

**截断优先级**（重要，超长时官方按此丢弃）：
- 主要文本：`补充文本 → 主要文本1 → 主要文本2 → 特殊标签`
- 次要文本：`次要文本1 → 次要文本2 → 功能图标`

## 1.3 IM 图文组件（`chatInfo`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `picProfile` | Y | 头像类小图 |
| `picProfileDark` | | 暗色版 |
| `appiconPkg` | | 自定义应用图标包名（用别的 App 的图标） |
| `title` / `content` | Y | 主/次文本 |
| `timerInfo` | 二选一 | 计时信息（与普通文本二选一） |

## 1.4 强调图文组件（`highlightInfo`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `title` | 二选一 | 强调文本 |
| `timerInfo` | 二选一 | 计时信息 |
| `content` / `subContent` | | 辅助文本 1/2 |
| `picFunction` | Y | 功能图标 |
| `type` | | `1` = 隐藏辅助文本1 |

## 1.5 识别图形组件（`picInfo`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `type` | Y | `1`=appicon, `2`=middle, `3`=large |
| `pic` / `picDark` | Y | 图片资源（type=1 时系统取桌面图标；2/3 必须指定 pic） |
| `actionInfo` | | 点击行为 |
| `clickWithCollapse` | | 点击是否收起面板（Activity 类型默认收起） |

## 1.6 倒计时带图组件（`picInfo`, type=5）

| 字段 | 必传 | 说明 |
|---|---|---|
| `type` | Y | 固定 `5` |
| `pic` / `picDark` | Y | 状态图标（如红灯） |
| `title` | Y | 组件文字（如 `120`） |
| `colorTitle` | Y | ARGB |

## 1.7 进度组件 1 / 2 / 3

**进度组件1（带实体图形，`progressInfo`）** —— 外卖、打车

| 字段 | 必传 | 说明 |
|---|---|---|
| `progress` | Y | 百分比 |
| `colorProgress` / `colorProgressEnd` | | 起止色 |
| `picForward` | Y | 前进图形（外卖小哥）60×47dp，240×188px，<100KB，主体在 44×39dp 安全区，底边对齐 |
| `picMiddle` / `picMiddleUnselected` | Y | 中间节点 30×47dp，120×188px |
| `picEnd` / `picEndUnselected` | Y | 目标点 |

**进度组件2（纯净版）**：**不传任何 `picXXX` 即为组件2**，只需 `progress` / `colorProgress` / `colorProgressEnd`。

**进度组件3（多段/带节点，`multiProgressInfo`）**

| 字段 | 必传 | 说明 |
|---|---|---|
| `title` | Y | 描述文本 |
| `progress` | Y | 当前进度 |
| `color` | | 高亮色，默认系统蓝 |
| `points` | | 节点数 0~4，均分进度条 |

> 区分方式：`points` 存在 → 走 3；只 `progress` → 2；带 `picXXX` → 1。

## 1.8 按钮组件 1（`actions`，最多 3 个）

| 字段 | 必传 | 说明 |
|---|---|---|
| `actions` | Y | `[actionInfo, actionInfo, ...]` |
| `type`（内层） | Y | `0`=普通, `1`=进度按钮, `2`=文字按钮（仅 1 个，不可混用） |
| `action` | 二选一 | 系统预设动作 `miui.focus.action_xxx` |
| `actionIcon` | 二选一 | 自定义图标 |
| `actionTitle` | | 按钮文字 |
| `actionIntentType` | | `1`=Activity, `2`=Broadcast, `3`=Service |
| `actionIntent` | | Intent URI（`intent:#Intent;...;end`） |
| `progressInfo` | type=1 必传 | 含 `progress` / `colorProgress` / `isCCW` / `isAutoProgress` |

## 1.9 按钮组件 2 / 3（`hintInfo`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `type` | Y | `1`=组件3（带特殊标签）, `2`=组件2（普通小字） |
| `title` / `subTitle` | Y | 小文本 1/2 |
| `content` / `subContent` | Y | 前置文本 / 特殊标签文本（`subContent` 仅 type=2 有效） |
| `picContent` | | 特殊标签图标（仅 type=1 有效） |
| `actionInfo` | Y | 圆头图文按钮 |

## 1.10 按钮组件 4（`textButton`，1~2 个）

```json
"textButton": [ { "...actionInfo..." }, { "...actionInfo..." } ]
```

⚠ **HyperOS V3 只认 `action` 字段，不认 `actionIntent`**（HyperIsland 用过，踩过坑，有 `fixTextButtonJson()` 兜底）。

## 1.11 按钮组件 5（`highlightInfoV3`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `primaryText` | Y | 高亮大字（如 `4899元`） |
| `secondaryText` | | 补充文本 |
| `showSecondaryLine` | | 补充文本是否带删除线 |
| `highLightText` | | 文字标签（`限时优惠`） |
| `actionInfo` | Y | 圆头图文按钮 |
| `xxxColor` | | 各文本颜色 + 暗色 |

## 1.12 封面组件（`coverInfo`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `picCover` | Y | 竖版封面 |
| `title` / `content` / `subContent` | Y | 三级文本 |

## 1.13 新图文组件（`iconTextInfo`）

| 字段 | 必传 | 说明 |
|---|---|---|
| `animIconInfo` | Y | `{ type: 0(静态), src, srcDark }` |
| `title` / `content` | Y | 主 / 次文本 |
| `subContent` | | 次文本2 |

## 1.14 模板背景（`bgInfo`）

| 字段 | 说明 |
|---|---|
| `type` | `1`=全屏（默认）, `2`=右侧 |
| `picBg` | 背景图资源 |
| `colorBg` | 背景色 |

---

# 第二部分：岛（摘要态）

## 2.1 大岛：A 区 + B 区

**A 区（`imageTextInfoLeft`）只有两种：**

```json
"imageTextInfoLeft": {
  "type": 1,                              // 或 5
  "picInfo": { "type": 1, "pic": "xxx" },
  "textInfo": {
    "frontTitle": "接驾中",               // 前置小字
    "title": "5",                         // 大字
    "content": "分钟",                    // 后置小字
    "narrowFont": false,
    "showHighlightColor": true
  }
}
```
- `type=1`：图标 + 前置小字 + 大字 + 后置小字
- `type=5`：仅图标 + 数字/小字

**B 区有 10 种可选（互斥）：**

| 组件 | 字段 | type | 结构 |
|---|---|---|---|
| 空 | — | — | — |
| 文本组件 | `textInfo` | — | 前置小字 + 大字 + 后置小字 |
| 图文组件2 | `imageTextInfoRight` | `2` | 前置小字 + 大字 + 后置小字 + 最右图标 |
| 图文组件3 | `imageTextInfoRight` | `3` | 大图标 + 大字 |
| 图文组件4 | `imageTextInfoRight` | `4` | **充电专用**（电池图标+进度） |
| 图文组件6 | `imageTextInfoRight` | `6` | 状态大图 + 悬浮数字（红绿灯秒数） |
| 等宽数字 | `sameWidthDigitInfo` | — | `{ digit:"06:23", content:"开场", timerInfo:{...} }` |
| 定宽数字 | `fixedWidthDigitInfo` | — | `{ digit:"1.02", content:"km", showHighlightColor:true }` |
| 进度文本 | `progressTextInfo` | — | `{ progressInfo:{progress:40,colorReach:"..."}, textInfo:{...} }` |
| 大图 | `picInfo` | — | 宽幅图片/动画 |

## 2.2 小岛：3 种

**取值优先级**：开发者上传的图标组件 → 大岛 A 区左侧图标 → 兜底应用桌面图标

1. **图标组件**（`picInfo`）：正方形静态/应用图标，至少 **88×88px**
2. **图标组合**（`combinePicInfo`）：中心图标 + 外圈环形进度

```json
"combinePicInfo": {
  "picInfo": { "type": 1, "pic": "miui.land.pic_xxx" },
  "progressInfo": {
    "progress": 60,
    "colorReach": "#00FF00",
    "colorUnReach": "#333333",
    "isCCW": false
  }
}
```

3. **图标文本**：复用 B 区 `imageTextInfoRight` (type=6)

## 2.3 `actionInfo` 的硬约束（官方原文）

> 如果 `actionIntentType` 为 `2`(BroadcastReceiver) 或 `3`(Service)，**必须**在 `AndroidManifest.xml` 中显式声明 `android:exported="true"`，否则**无法响应点击**。

---

# 第三部分：View 图层（`ISLAND.md` 权威参考）

## 3.1 关键类清单

| 用途 | 类 |
|---|---|
| 岛内容基类 | `miui.systemui.dynamicisland.window.content.DynamicIslandBaseContentView` |
| 正常内容实例 | `miui.systemui.dynamicisland.window.content.DynamicIslandContentView` |
| 动画替身 | `miui.systemui.dynamicisland.window.content.DynamicIslandContentFakeView` |
| 外层岛背景 | `miui.systemui.dynamicisland.DynamicIslandBackgroundView` |
| 大岛内容 | `miui.systemui.dynamicisland.view.DynamicIslandBigIslandView` |
| 焦点/展开内容 | `miui.systemui.dynamicisland.view.DynamicIslandExpandedView` |
| 动画控制 | `miui.systemui.dynamicisland.anim.DynamicIslandAnimationDelegate` |
| 事件协调 | `miui.systemui.dynamicisland.event.DynamicIslandEventCoordinator` |
| 岛状态 | `miui.systemui.dynamicisland.event.DynamicIslandState` |
| 模糊兼容 | `miui.systemui.util.MiBlurCompat` / `miui.util.MiBlurCompat` |
| 原生实时模糊 | `com.android.internal.graphics.drawable.BackgroundBlurDrawable` |

## 3.2 View 层级（三态）

```
DynamicIslandBackgroundView (id=island_container)      ← 外层轮廓 / 背景 / 自定义图
└── DynamicIslandContentView (id=island_content)
    ├── FrameLayout (id=container)                      ← 内容布局容器（不是背景目标！）
    ├── FrameLayout (id=small_island_view)              ← SMALL 态
    ├── DynamicIslandBigIslandView (id=big_island_view) ← BIG 态
    ├── ViewStub (expandedViewStub)
    └── DynamicIslandExpandedView (id=expanded_view)    ← EXPAND 态（焦点通知）
```

| View | 状态 | 职责 |
|---|---|---|
| `small_island_view` | `SMALL` | 小岛内容和背景宿主 |
| `big_island_view` | `BIG` | 大岛内容和背景宿主 |
| `expanded_view` | `EXPAND` | 焦点通知真实内容 + 背景宿主 |
| `container` | 共享 | 内容布局容器，**不要当背景目标** |
| `island_container` | 共享 | 画外层轮廓 / 黑底 / 自定义背景 |

## 3.3 改背景的唯一正确写法

**自定义背景图 和 焦点 BlurDrawable 都写进同一个 `DynamicIslandBackgroundView.drawable`，二者互斥。**

```java
// 正确
DynamicIslandBackgroundView bgView = ...;
bgView.setDrawable(myDrawable);

// 错误：往 expanded_view / container 写
```

官方明说：`expanded_view` 是「形状/遮罩参考」，不是「最终 Drawable 宿主」。

## 3.4 圆角

| 场景 | 圆角来源 |
|---|---|
| 小岛 / 大岛 | `com.android.systemui:dimen/island_radius`，资源不存在时回退 `view.height / 2` |
| 焦点通知 | **不能**用共享岛 Outline 半径（实测读到 `77dp` 是胶囊半径，不是焦点卡片半径）；当前回退值 `32dp`，**不是已证实的系统真值** |
| fake 动画层 | 用 SystemUI 的 `updateOutline()` / `updateExpandViewBlur()`，**不要**用固定焦点圆角覆盖 |

## 3.5 多岛实例（双岛场景）

**不能假设只有一个内容实例。**

安全建模：
```
DynamicIslandBackgroundView 实例 -> OuterBlur           （弱键 Map）
DynamicIslandContentView/View  -> 弱引用刷新目标
```

每个 `OuterBlur` 独立保存：当前 `BackgroundBlurDrawable`、系统原始 Drawable、active 状态。

View detach 时必须：
1. 模糊半径设 `0`
2. 断开 Drawable callback
3. 从缓存移除 `OuterBlur`
4. 移除 attach-state listener

## 3.6 主动刷新的坑（会改坏系统行为）

SystemUI **不一定**为小岛/大岛自然调用 `updateBackgroundBg()`。要主动刷：

```java
getSmallIslandView() / getBigIslandView()
updateBackgroundBg(view, false)
```

**但必须满足两个条件，否则会把纯黑岛变成灰色**：
1. 只在 `BlurConfig.isActive == true` 时调用
2. 必须检查 `current state == refresh target type`

原因：模糊全关时主动调用会进入 MiBlur 分支（设置 blur mode + BlendColor + 清空 View background）。

## 3.7 已知问题清单（官方踩坑记录）

| 现象 | 原因 |
|---|---|
| 过渡出现黑块 | fake 层与真实层背景 alpha 没交接好 |
| 到达后透明再渐显 | 同上 |
| 模糊缩小时不连续 | 没走连续几何更新 |
| 模糊停留在旧位置 | 未监听 density/layout 变化 |
| 焦点变大岛后残留 | `expanded_view` 在 state=BIG 时仍被重新测量 |
| 类型判断错 | **不能只看 View 类名，必须看 `DynamicIslandContentView.state`** |
| 功能全关时缺纯黑遮罩 | 背景 Hook 全关时没有恢复默认 Drawable |

## 3.8 性能与安全约束（官方原文）

- Hook 持有对象一律**弱引用**
- 缓存必须有**清理**和**数量上限**
- 真实内容 View 和 `DynamicIslandContentFakeView` 必须**同步**（稳定态由真实 View 画，过渡/手势由 fake 画）
- 轮廓三态与柔光互斥
- 动态 Hook 安装失败必须优雅降级

---

# 第四部分：对本项目的直接影响

## 4.1 若只做「发岛 + 图标颜色」（P0）

**完全不需要碰 View 层**。
用模板库第一部分（展开态）+ 第二部分（大岛/小岛）+ `highlightColor` 就够了。
所有内容都是 JSON，一个 `NotificationManager.notify()` 搞定。

## 4.2 若要做「改圆角 / 换背景 / 玻璃质感」（P1）

必须注入 SystemUI，按 §3.2~§3.6 的规则来：
1. 写 `DynamicIslandBackgroundView.setDrawable`（**唯一入口**）
2. 圆角改 `island_radius` dimen 或 Outline
3. 弱引用 + 缓存上限 + detach 清理

## 4.3 若要做「测试」时的对照

模板库 §1.1 给了 21 个官方组合，每个都有场景示例。
**做出来的岛和官方同场景对比**，就是最直接的正确性验证。

---

# 附：与本地反编译结论的一致性核验

| 项 | 本地反编译（`04-const-dictionary.md`） | 官方模板库 | 一致？ |
|---|---|---|---|
| `param_island` 字段 | 19 个 key | 见 §2.1 结构 | ✅ |
| `picInfo.type` | 1/2/3/4/5 + 7(扩展) | `1`=appicon, `2`=middle, `3`=large | ✅ |
| `imageTextInfoLeft` type | 1 / 5 | 1 / 5 | ✅ |
| `imageTextInfoRight` type | 2 / 3 / 4 / 6 | 2 / 3 / 4 / 6 | ✅ |
| `islandProperty` | 0/1/2 | 未在模板库定义 | 需真机验证 |
| `actionIntent` vs `action` | `Const.Param` 有 `ACTION_VId_1/2` | V3 只认 `action` | ✅ |
| `combinePicInfo` | 字符串表有 | §2.2 有完整结构 | ✅ |
| 小岛图标最小尺寸 | 未知 | **88×88px** | 新信息 |
| 文本截断优先级 | 未知 | 有明确顺序 | 新信息 |
| 进度组件区分 | 未知 | 按 picXXX / points 区分 | 新信息 |
