# 第三方组件归属声明（Third-Party Notices）

本项目（超级岛 Pro / `com.auto.superisland`）包含或参考了以下第三方开源作品。
按各自许可条款在此保留原始版权声明与许可文本。

---

## 1. HyperIsland

- 项目：https://github.com/1812z/HyperIsland
- 包名：`io.github.hyperisland`
- 版权：Copyright (c) 2026 1812z
- 许可：**MIT License**（全文见下）
- 本项目使用情况：
  - `XmsUnlockHook.kt` —— 参考其 `xposed/hook/XMSF/UnlockFocusAuthHook.kt` 的实现思路与 hook 目标
  - 后续计划移植：`islanddispatch`（通用岛投递 API）、`template`（岛模板与渲染器）、`KeepIslandHook`、视觉/几何类 Hook

## 2. hyperisland_kit

- 坐标：`io.github.d4viddf:hyperisland_kit:0.4.5`
- 来源：Maven Central
  https://repo1.maven.org/maven2/io/github/d4viddf/hyperisland_kit/0.4.5/
- 用途：岛协议类型模型（`HyperIslandNotification` / `HyperPicture` / `HyperAction` 及 `models.*`），
  通过 `buildJsonParam()` 生成 `miui.focus.param`
- 许可：随 AAR 未附带 LICENSE 文件；上游为公开 Maven Central 产物。**使用前请自行确认其许可条款**，
  如有疑义可改用本项目自带的 `IslandPayload`（手写 JSON，不依赖该库）。

## 3. 地铁岛（com.subwayisland）

- 文件：`D:\subwayisland-0.10.1.apk.1`（用户提供的参考包）
- 本项目**未使用其代码**，仅做只读逆向分析以确认岛参数协议字段语义。
- 分析结论记录在 `docs/metro/ref-subwayisland-0.10.1.md`。

## 4. 其它参考

- miuix（`top.yukonga.miuix.kmp`）—— 本项目 UI 基础组件，按 Maven Central 依赖引入
- LSPosed / libxposed —— 运行框架，`compileOnly` 依赖，不打包

---

## MIT License（HyperIsland）

```
MIT License

Copyright (c) 2026 1812z

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```
