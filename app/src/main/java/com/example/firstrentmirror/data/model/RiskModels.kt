package com.example.firstrentmirror.data.model

/**
 * 当前阶段的风险模型。后续接入 OCR 后，RiskFinding 会增加：
 * - clauseId / 原文坐标
 * - ruleId / 规则版本
 * - 证据片段在图片中的 bounding box
 */
enum class RiskLevel(val label: String) {
    HIGH("高风险"),
    MEDIUM("中风险"),
    LOW("低风险"),
}

data class RiskFinding(
    val id: String,
    val title: String,
    val level: RiskLevel,
    val clauseText: String,
    val whatItSays: String,
    val possibleConsequence: String,
    val questionToAsk: String,
)

data class AnalysisReport(
    val id: String,
    val createdAt: String,
    val sourceLabel: String,
    val findings: List<RiskFinding>,
    val isDemo: Boolean = false,
) {
    val highCount: Int get() = findings.count { it.level == RiskLevel.HIGH }
    val mediumCount: Int get() = findings.count { it.level == RiskLevel.MEDIUM }
    val lowCount: Int get() = findings.count { it.level == RiskLevel.LOW }
}
