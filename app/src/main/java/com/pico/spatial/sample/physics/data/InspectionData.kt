/*
 * Copyright 2025 - 2026 PICO. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.pico.spatial.sample.physics.data

/**
 * 参观数据模型：内容照搬 FUTURE MAKERS 演示版 v2
 * ((002)城市记忆展厅-demo.html)，一字不改口径。
 *
 * 记忆发现 id 为 1..12，与演示版 AI 提示词的编号一致；示例场景的预置勾选在
 * 演示版里是 0-based 下标，这里已换算成 id（下标 + 1）。
 * 专属观展任务的 id 为 101 起，按展品类型分段编号。
 */

/** 记忆温度：演示版 v2 的「高 / 中 / 低」。 */
enum class RiskLevel(val label: String) {
    HIGH("高"),
    MEDIUM("中"),
    LOW("低"),
}

/** 12 项记忆发现清单中的一项（或一项专属观展任务）。 */
data class HazardItem(
    val id: Int,
    val name: String,
    val risk: RiskLevel,
)

/** 一台待参观展品（对应演示版 v2 的一个示例场景）。 */
data class InspectionDevice(
    val id: Int,
    val name: String,
    val deviceType: String,
    val location: String,
    val presetChecks: List<Int>,
)

object InspectionCatalog {
    /** 6 类展品：演示版 v2 展品类型下拉框，一字不改。 */
    val DEVICE_TYPES: List<String> =
        listOf(
            "展品",
            "展品",
            "展品",
            "展品桥架 / 进线柜",
            "记录补偿柜",
            "其他",
        )

    /** 12 项记忆发现清单：演示版 v2 的 ITEMS 数组，一字不改。 */
    val HAZARDS: List<HazardItem> =
        listOf(
            HazardItem(1, "找到展品的年代", RiskLevel.HIGH),
            HazardItem(2, "读懂展品说明牌", RiskLevel.HIGH),
            HazardItem(3, "发现一处老地名", RiskLevel.HIGH),
            HazardItem(4, "对比今昔街景", RiskLevel.MEDIUM),
            HazardItem(5, "记录一位讲述者", RiskLevel.MEDIUM),
            HazardItem(6, "找到交通变迁线索", RiskLevel.MEDIUM),
            HazardItem(7, "观察建筑细节", RiskLevel.MEDIUM),
            HazardItem(8, "收集一句城市谚语", RiskLevel.HIGH),
            HazardItem(9, "标记最想回访的地点", RiskLevel.MEDIUM),
            HazardItem(10, "完成展区打卡", RiskLevel.MEDIUM),
            HazardItem(11, "写下自己的城市记忆", RiskLevel.HIGH),
            HazardItem(12, "与同行者分享故事", RiskLevel.LOW),
        )

    /**
     * 专属观展任务：演示版 v2 的 EXTRA 表，按展品类型取。
     * key 为展品类型；「其他」无专属观展任务。
     */
    val EXTRA_CHECKS: Map<String, List<HazardItem>> =
        mapOf(
            "城市地标" to
            listOf(
                    HazardItem(101, "找到城门的匾额", RiskLevel.HIGH),
                    HazardItem(102, "观察城墙砖石", RiskLevel.MEDIUM),
                    HazardItem(103, "说出城门的方向", RiskLevel.MEDIUM),
                ),
            "交通记忆" to
            listOf(
                    HazardItem(111, "带电显示异常", RiskLevel.HIGH),
                    HazardItem(112, "记录刀闸位置异常", RiskLevel.HIGH),
                    HazardItem(113, "操作机构卡涩", RiskLevel.MEDIUM),
                ),
            "街巷生活" to
            listOf(
                    HazardItem(121, "读出旧车票的站名", RiskLevel.HIGH),
                    HazardItem(122, "找到票价信息", RiskLevel.MEDIUM),
                    HazardItem(123, "对比今天的线路", RiskLevel.MEDIUM),
                ),
            "城市风景" to
            listOf(
                    HazardItem(131, "认出老招牌的字号", RiskLevel.MEDIUM),
                    HazardItem(132, "找到店铺的年代", RiskLevel.MEDIUM),
                    HazardItem(133, "想象当年的街景", RiskLevel.HIGH),
                ),
            "记录补偿柜" to
                listOf(
                    HazardItem(141, "数一数桥拱", RiskLevel.MEDIUM),
                    HazardItem(142, "找到桥边老树", RiskLevel.MEDIUM),
                    HazardItem(143, "说出河流的名字", RiskLevel.HIGH),
                ),
        )

    /** 4 个示例场景：演示版 v2 的 SAMPLES 数组，预置勾选已换算成记忆发现 id。 */
    val DEVICES: List<InspectionDevice> =
        listOf(
            InspectionDevice(
                id = 1,
                name = "示例 1：老城门照片",
            deviceType = "城市地标",
            location = "城市展厅 · 老城展区",
                presetChecks = listOf(1, 5, 9),
            ),
            InspectionDevice(
                id = 2,
                name = "示例 2：旧车票与站牌",
            deviceType = "交通记忆",
            location = "城市展厅 · 交通展区",
                presetChecks = listOf(4, 9),
            ),
            InspectionDevice(
                id = 3,
                name = "示例 3：老街店铺招牌",
            deviceType = "街巷生活",
            location = "城市展厅 · 街巷展区",
                presetChecks = listOf(2, 6, 10),
            ),
            InspectionDevice(
                id = 4,
                name = "示例 4：河畔老桥模型",
            deviceType = "城市风景",
            location = "城市展厅 · 河畔展区",
                presetChecks = listOf(5),
            ),
        )

    /** 默认城市记录员：演示版 v2 的 inspector 默认值。 */
    const val DEFAULT_INSPECTOR: String = "城市记录员"

    /** 记录方式（第一阶段只有手动打卡；AI 讲解讲解识别接线是第二阶段）。 */
    const val RECOGNITION_MODE_MANUAL: String = "手动打卡"

    /** 记录方式（AI 讲解讲解识别成功后，演示版 v2 的 aiMode）。 */
    const val RECOGNITION_MODE_AI: String = "AI 讲解讲解识别 + 本人核对"

    /** 记录方式（AI 调用失败后，演示版 v2 的 aiMode）。 */
    const val RECOGNITION_MODE_AI_FAILED: String = "手动打卡（AI 未接通）"

    /**
     * 记忆发现建议：演示版 v2 的 genReport 规则。
     * 印象深刻建议回访并深入了解；中、初次相遇加入参观清单、记录留档。
     */
    fun adviceFor(risk: RiskLevel): String =
        when (risk) {
            RiskLevel.HIGH -> "建议回访并深入了解"
            RiskLevel.MEDIUM, RiskLevel.LOW -> "加入参观清单、记录留档"
        }

    /**
     * 总体结论：演示版 v2 的 genReport 规则。
     * 有印象深刻建议尽快回访；只有中初次相遇为一般记忆发现；无记忆发现为还没有记录记忆发现。
     */
    fun overallConclusion(highCount: Int, totalCount: Int): String =
        when {
            highCount > 0 -> "建议尽快回访"
            totalCount > 0 -> "一般记忆发现，建议深入了解"
            else -> "还没有记录记忆发现"
        }

    fun hazardById(id: Int): HazardItem? = HAZARDS.find { it.id == id }

    fun extraChecksFor(deviceType: String?): List<HazardItem> =
        if (deviceType == null) emptyList() else EXTRA_CHECKS[deviceType] ?: emptyList()

    /** 报告免责：演示版 v2 的报告末尾，一字不改。 */
    const val REPORT_DISCLAIMER: String =
        "本报告由城市记忆展厅辅助生成，仅记录个人参观与回忆；展品年代与史实请以展厅正式说明为准。"

    /** 页面免责：演示版 v2 页面底部的免责，一字不改。 */
    const val PAGE_DISCLAIMER: String =
        "本报告由城市记忆展厅辅助生成，仅记录个人参观与回忆；展品年代与史实请以展厅正式说明为准。"
}
