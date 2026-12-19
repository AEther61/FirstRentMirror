package com.example.firstrentmirror.data.sample

import com.example.firstrentmirror.data.model.AnalysisReport
import com.example.firstrentmirror.data.model.RiskFinding
import com.example.firstrentmirror.data.model.RiskLevel

/**
 * 演示数据。
 *
 * 这些条款是虚构的，仅用于展示“原文 -> 风险 -> 解释 -> 要问什么”的结构；
 * 不代表真实法律意见。接入 OCR / 规则引擎后，由真实分析结果替换。
 */
object SampleData {

    val sampleReport = AnalysisReport(
        id = "sample-report",
        createdAt = "示例",
        sourceLabel = "虚构租房合同（演示）",
        isDemo = true,
        findings = listOf(
            RiskFinding(
                id = "deposit",
                title = "提前退租不退押金",
                level = RiskLevel.HIGH,
                clauseText = "乙方提前退租的，押金不予退还。",
                whatItSays = "这句话的意思是：你如果提前搬走，房东可以扣掉全部押金。",
                possibleConsequence = "如果中途换工作、实习结束或房屋出问题，你可能损失一个月甚至更多房租。",
                questionToAsk = "如果我提前 30 天书面通知，押金能不能只扣一部分？剩余部分何时退？",
            ),
            RiskFinding(
                id = "landlord-sale",
                title = "房东卖房可提前收房",
                level = RiskLevel.HIGH,
                clauseText = "甲方因出售房屋的，可提前 30 日通知乙方收回房屋，乙方应无条件搬离。",
                whatItSays = "房东因为卖房，可以提前 30 天通知你搬走，而且你必须无条件搬离。",
                possibleConsequence = "可能在你还没找到新房时被迫搬家，搬家成本和时间压力都由你承担。",
                questionToAsk = "如果房东卖房，能否给我至少 60 天缓冲？剩余租金和押金怎么退？",
            ),
            RiskFinding(
                id = "auto-renew",
                title = "到期未通知就自动续租",
                level = RiskLevel.MEDIUM,
                clauseText = "租期届满前未提出不续租的，视为自动续租一年。",
                whatItSays = "如果没有提前说“不续租”，合同会自动再延长一年。",
                possibleConsequence = "你可能在本想搬家时突然被合同绑住，继续交一年房租。",
                questionToAsk = "续租是否需要双方书面确认？如果不想续租，提前多少天通知？",
            ),
            RiskFinding(
                id = "repair",
                title = "所有维修都由租客负责",
                level = RiskLevel.MEDIUM,
                clauseText = "房屋内设施损坏均由乙方负责维修。",
                whatItSays = "不管是不是你弄坏的，维修都可能要你出钱。",
                possibleConsequence = "热水器、空调、水管自然老化造成的维修费用，可能也算到你头上。",
                questionToAsk = "自然老化、非人为损坏是否由房东负责？主体结构和家电自然损坏能否写清楚？",
            ),
            RiskFinding(
                id = "sublease",
                title = "禁止转租",
                level = RiskLevel.MEDIUM,
                clauseText = "乙方不得转租，否则甲方有权解除合同。",
                whatItSays = "合同不允许你把房子转租给别人，否则房东可以解除合同。",
                possibleConsequence = "如果实习结束、换城市或想找室友接租，可能无法转租，损失押金或剩余租金。",
                questionToAsk = "如果提前找好接租人，能否经房东书面同意后转租？",
            ),
            RiskFinding(
                id = "utilities",
                title = "水电费按固定金额收取",
                level = RiskLevel.LOW,
                clauseText = "水电费按每月 200 元固定收取，不按表计量。",
                whatItSays = "每月固定交 200 元水电费，用多用少都一样。",
                possibleConsequence = "如果你用得少，可能多交；如果你用得多，房东可能后来再加价。",
                questionToAsk = "能否提供水电表读数并按实际用量结算？固定费用包含哪些项目？",
            ),
        ),
    )
}
