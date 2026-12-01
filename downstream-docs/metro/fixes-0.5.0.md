> [共用] 超级岛 Pro 0.5.0 试验记录：用户确认视频播放时音乐岛仍消失，修复失败，暂停此方向。

# 0.5.0：hideAllElementSurface 试验未解决问题

> **最新用户反馈：仍然消失。**
> 用户决定停止视频/横屏问题排查，回到地铁导航上岛。
> 新对话先读 [`NEXT-PROMPT.md`](NEXT-PROMPT.md)。

## 1. 必须更正的结论

本文旧版本曾将 `hideAllElementSurface()` 写成“最终根因”，不成立。

- 【实证】反编译中存在 `BaseViewAction.performUpdateState()` 在 `requestHasIsland(pkg)` 为空时调用 `hideAllElementSurface()` 的分支。
- 【实证】历史日志出现过该方法调用和空岛区域。
- 【未证实】本次音乐岛消失是否由该分支导致，是否确有动画包名与岛包名不匹配。
- 【用户实测】安装带 guard 的 0.5.0 后，音乐岛在播放视频时仍消失，暂停后恢复；横屏和竖屏都发生。

**代码路径存在、hook 已安装，都不等于找到用户现象的原因，也不等于修复成功。**

## 2. 本版改动（历史记录，不继续推广）

新增候选 guard：

```text
miui.systemui.dynamicisland.window.DynamicIslandWindowView
hideAllElementSurface()V
```

当前实现尝试在大岛或小岛的 `current` 非空时跳过整体隐藏。
它与此前多个横屏/沉浸/临时隐藏试验共存，未完成单变量验证和清理。

## 3. 已取得的安装证据

上一轮工具输出记录 root 安装返回 `Success`，SystemUI 中出现：

```text
A段[dynloader] canShowFocus=true checkSignatures=true canCustomFocus=true
landscape: switch@install=true src=provider
landscape: applyTempHidden HOOK INSTALLED
landscape: statusBarAppearance HOOK INSTALLED
landscape: WindowState immerse HOOK INSTALLED
landscape: hideAllElementSurface guard INSTALLED
landscape: HOOK INSTALLED loader=dynloader
```

这只证明相应代码可安装/加载，**没有证明 guard 有效处理了出问题的那次视频播放**。

## 4. 本轮暂停后的状态

- 【用户决定】不再处理视频/横屏，继续地铁上岛。
- 【源码】构建文件仍为 0.5.0 / versionCode 11。
- 【设备】最近安装的是该试验版；本次记录不再操作手机，不修改开关，不卸载或重启。
- 【代码】视频实验 hook 仍保留，没有在此次交接中回滚。
- 下一轮专注地铁前，应先明确隔离视频试验的方式；不要把本版当作可依赖的已修复基线。

完整交接与地铁待办见 [`NEXT-PROMPT.md`](NEXT-PROMPT.md)。
