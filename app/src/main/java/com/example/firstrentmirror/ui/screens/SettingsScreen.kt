package com.example.firstrentmirror.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.firstrentmirror.ui.components.RentTopBar

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { RentTopBar(title = "设置与说明", onBack = onBack) },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                SettingCard(
                    title = "当前状态",
                    lines = listOf(
                        "版本：0.1.0-skeleton（工程骨架）",
                        "已实现：页面导航、PhotoPicker 选图、演示报告、内存历史、文本分享。",
                        "未接入：OCR、风险规则引擎、真实红框坐标、云端 LLM、SQLite/Room。",
                    ),
                )
            }
            item {
                SettingCard(
                    title = "隐私与数据",
                    lines = listOf(
                        "演示和仓库中只使用虚构合同。",
                        "接入云端识别后，上传前必须明确提示并征得同意。",
                        "不要在 Git、截图或公开演示中放入真实合同、身份证号、地址和 API key。",
                    ),
                )
            }
            item {
                SettingCard(
                    title = "免责声明",
                    lines = listOf(
                        "本工具只做风险提示，不构成法律意见，也不替代律师。",
                        "遇到大额押金、复杂条款或实际纠纷，请咨询专业人士。",
                    ),
                )
            }
            item {
                SettingCard(
                    title = "风险规则包（计划）",
                    lines = listOf(
                        "押金退还、提前退租、自动续租、维修责任、水电/物业费。",
                        "转租/二房东、房东提前收房、物品赔偿、争议解决。",
                        "MVP 先覆盖 6–10 类高频条款，不做“所有合同”。",
                    ),
                )
            }
            item {
                SettingCard(
                    title = "下一步开发",
                    lines = listOf(
                        "OCR 中文识别 + 坐标返回。",
                        "风险规则匹配 + 原文证据回链。",
                        "Compose 图片红框覆盖层。",
                        "LLM 解释（带引用、失败回退模板）。",
                        "SQLite/Room 持久化历史。",
                    ),
                )
            }
        }
    }
}

@Composable
private fun SettingCard(
    title: String,
    lines: List<String>,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
            )
            lines.forEach { line ->
                Text(
                    text = "· $line",
                    modifier = Modifier.padding(top = 6.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
