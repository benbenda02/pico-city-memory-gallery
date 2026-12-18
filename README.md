# 城市记忆展厅（City Memory Gallery）

【PICO Space Program 参赛作品】《城市记忆展厅》把老城门、旧车票、老街招牌与河畔老桥搬进空间：参观者在主窗口挑选展品，完成 12 项观展任务并记录记忆发现，一键生成参观报告；左右子窗口分别承载报告与可选的 AI 讲解识别，构成看展—打卡—记录—分享的完整闭环。

> 在空间展厅里看老物件、完成观展任务、记录城市记忆。

![海报](docs/assets/poster.png)

## 功能闭环

- 展品台账：4 件示例展品，可切换选择
- 12 项观展任务：手动打卡、记录记忆发现与记忆温度
- 一键生成参观报告：左子窗口展示，可复制分享
- 右子窗口 AI 讲解识别：可选填 Key，无 Key 时手动打卡照常完成
- 保留 PICO Spatial 多窗口与预打包空间场景 bundle（轻量界面）

## 示例内容

- 示例 1：老城门照片（城市地标，城市展厅 · 老城展区）
- 示例 2：旧车票与站牌（交通记忆，城市展厅 · 交通展区）
- 示例 3：老街店铺招牌（街巷生活，城市展厅 · 街巷展区）
- 示例 4：河畔老桥模型（城市风景，城市展厅 · 河畔展区）

## 构建

- 包名：`com.benbenda.citymemorygallery`
- 基于 PICO Spatial SDK 多窗口工程改造，保留预打包空间场景 bundle 与轻量界面。
- GitHub Actions：推送后自动构建 Debug APK，并运行模拟器预览截图（见 `.github/workflows/`）。
- 本地：用 Android Studio 打开工程，或运行 `./gradlew :app:assembleDebug`。

## 隐私说明

AI 功能为可选：API Key 仅由使用者在设备上现场输入、只放内存，不写入仓库、不落盘；无 Key 或无网时，手动打卡照常完成全部流程。

## 截图与材料

- 图标：`docs/assets/icon.png`
- 海报：`docs/assets/poster.png`
- 界面截图（材料图）：`docs/assets/screenshot-1.png`、`docs/assets/screenshot-2.png`
- 提交材料草稿：`docs/submission.md`（待作者确认后再提交，未自动提交）


## 最终完美版（V1.0.1 备用分支 perfect/final-v1）

![Poster](docs/assets/poster.jpg)

- 完成进度条与百分比、2560x1440 海报/截图、1024x1024 图标（docs/assets/）。
- 预打包 bundle（约 11 MB），无编辑器依赖，克隆即可构建；CI 构建前校验 bundle 且确认无 editor-asset。
- 方案与重交记录见 [docs/PERFECT_PLAN.md](docs/PERFECT_PLAN.md)。
