# 首租避坑镜（FirstRentMirror）

给大学生第一次租房用的“租房合同体检”工具。

**一句话定位**：拍一张租房合同，标出需要确认的条款，用三句话解释，并生成“签约前要问房东什么”的问题清单。

> 本项目是《移动软件开发》综合课程设计。本文档描述当前仓库状态；正式需求见 [`docs/项目需求文档.md`](docs/项目需求文档.md)（项目需求规格说明书），任务分工和阶段安排见 [`docs/任务计划书.md`](docs/任务计划书.md)。

## 当前状态

当前仓库是可编译的 **Android 骨架工程**：

- Kotlin + Jetpack Compose + Material 3；
- 页面：首页 / 合同图片 / 体检报告 / 历史记录 / 设置与说明；
- 交互：系统 PhotoPicker 选图、示例报告、保存到内存历史、用隐式 Intent 分享报告；
- 数据：`data/sample` 中的演示报告；
- 尚未接入：OCR、风险规则引擎、真实红框证据、云端 LLM、SQLite/Room、真实分析流水线。

这些“尚未接入”的部分正是下一步开发内容，不是已完成功能。

## 运行

环境：Android Studio（AGP 9.x，compileSdk 37，minSdk 24），JDK 17+。

```powershell
# 命令行构建
.\gradlew.bat assembleDebug
```

也可以在 Android Studio 中直接打开 `FirstRentMirror` 目录。

> 如果本机 Gradle 配置了代理但代理暂不可用，可以先执行 `.\gradlew.bat assembleDebug --offline`（当前依赖已在本地缓存），或检查代理设置。

## 目录结构

```text
FirstRentMirror/
├── app/
│   └── src/main/
│       ├── java/com/example/firstrentmirror/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── model/        # RiskFinding、AnalysisReport 等数据模型
│       │   │   └── sample/       # 演示数据
│       │   └── ui/
│       │       ├── FirstRentApp.kt
│       │       ├── components/   # 共用顶栏等
│       │       ├── screens/      # 各页面
│       │       └── theme/        # 颜色、主题、字体
│       ├── assets/samples/       # 虚构示例合同文本
│       └── res/                  # 图标、字符串、主题、备份规则
├── docs/
│   ├── 项目需求文档.md    # 项目需求规格说明书（SRS）
│   ├── 任务计划书.md      # WBS、分工、阶段、Git 与质量计划
│   ├── 变更记录.md
│   └── 示例合同.md
├── gradle/                       # Gradle wrapper 与版本目录
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 核心数据流（目标形态）

```text
PhotoPicker 选图
  → OCR（文字 + 坐标）
  → 条款切分
  → 风险规则/检索
  → 风险结论（每个结论必须回链到原文坐标）
  → 三句话解释（这条说什么 / 可能什么后果 / 签前问什么）
  → 问题清单
  → 报告保存/分享
```

当前骨架中这条链路只实现了“选图 + 演示报告 + 保存/分享”；OCR 之后的环节是后续工作。

## 合规与隐私

- 本工具只做**风险提示**，不构成法律意见，不替代律师；
- 演示和仓库中只使用**虚构合同**；
- 真实合同是否上传云端、上传哪些内容，必须在界面中明确征得用户同意；
- 不要把 API key、合同图片或个人信息提交到 Git；
- 开发中使用了 AI 辅助的，按课程要求注明使用情况，并确保团队能讲清核心实现。

## 下一步

打开 [`docs/项目需求文档.md`](docs/项目需求文档.md) 和 [`docs/任务计划书.md`](docs/任务计划书.md)，按 P0 功能、阶段与里程碑和“先做窄、再做深”的原则推进。近期最优先的技术验证是：

1. 中文 OCR 能否稳定识别一张清晰的单页租房合同并返回坐标；
2. 风险条款库能否覆盖 6–10 类高频问题；
3. 红框坐标能否在 Compose 图片预览中正确对齐；
4. 断网/API 失败时能否用示例报告兜底。

可先用 [`docs/示例合同.md`](docs/示例合同.md) 做 OCR/规则/演示测试；它是虚构文本，不是真实合同。
