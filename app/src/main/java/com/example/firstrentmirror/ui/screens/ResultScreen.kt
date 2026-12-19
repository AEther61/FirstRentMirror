package com.example.firstrentmirror.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.firstrentmirror.data.model.AnalysisReport
import com.example.firstrentmirror.data.model.RiskFinding
import com.example.firstrentmirror.data.model.RiskLevel
import com.example.firstrentmirror.ui.components.RentTopBar

@Composable
fun ResultScreen(
    report: AnalysisReport,
    onBack: () -> Unit,
    onSave: () -> Unit,
) {
    val context = LocalContext.current

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { RentTopBar(title = "体检报告", onBack = onBack) },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (report.isDemo) {
                item { DemoBanner() }
            }
            item { SummaryCard(report) }
            item { EvidencePlaceholderCard() }

            items(report.findings, key = { it.id }) { finding ->
                FindingCard(finding)
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onSave,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                    ) {
                        Text("保存到历史")
                    }
                    OutlinedButton(
                        onClick = { shareReport(context, report) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                    ) {
                        Text("分享报告")
                    }
                    TextButton(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("再查一份")
                    }
                }
            }

            item { DisclaimerCard() }
        }
    }
}

@Composable
private fun DemoBanner() {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(12.dp),
    ) {
        Text(
            text = "演示数据 · OCR / 风险规则 / LLM 尚未接入",
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
        )
    }
}

@Composable
private fun SummaryCard(report: AnalysisReport) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
        ),
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(
                text = "发现 ${report.findings.size} 个需要确认的条款",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "${report.sourceLabel} · ${report.createdAt}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RiskCountChip("高", report.highCount)
                RiskCountChip("中", report.mediumCount)
                RiskCountChip("低", report.lowCount)
            }
        }
    }
}

@Composable
private fun RiskCountChip(label: String, count: Int) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(50),
    ) {
        Text(
            text = "$label $count",
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun EvidencePlaceholderCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        shape = RoundedCornerShape(14.dp),
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(
                text = "红框证据",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "接入 OCR 后，每个风险会定位到合同原图上的具体句子，并在图片上画出红框；当前版本先用下方“原文”文本展示。",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun FindingCard(finding: RiskFinding) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                RiskBadge(finding.level)
                Text(
                    text = finding.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            Spacer(Modifier.height(10.dp))
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(10.dp),
            ) {
                Text(
                    text = "原文：“${finding.clauseText}”",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(Modifier.height(12.dp))
            InfoBlock("这条在说什么", finding.whatItSays)
            Spacer(Modifier.height(10.dp))
            InfoBlock("可能有什么后果", finding.possibleConsequence)
            Spacer(Modifier.height(10.dp))
            InfoBlock("签之前问房东", finding.questionToAsk)
        }
    }
}

@Composable
private fun RiskBadge(level: RiskLevel) {
    val container = when (level) {
        RiskLevel.HIGH -> MaterialTheme.colorScheme.errorContainer
        RiskLevel.MEDIUM -> MaterialTheme.colorScheme.secondaryContainer
        RiskLevel.LOW -> MaterialTheme.colorScheme.primaryContainer
    }
    val content = when (level) {
        RiskLevel.HIGH -> MaterialTheme.colorScheme.onErrorContainer
        RiskLevel.MEDIUM -> MaterialTheme.colorScheme.onSecondaryContainer
        RiskLevel.LOW -> MaterialTheme.colorScheme.onPrimaryContainer
    }
    Surface(color = container, shape = RoundedCornerShape(50)) {
        Text(
            text = level.label,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = content,
        )
    }
}

@Composable
private fun InfoBlock(label: String, text: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun DisclaimerCard() {
    Text(
        text = "本报告仅作风险提示，不构成法律意见。遇到大额押金、复杂条款或纠纷，请咨询专业人士。",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

private fun shareReport(context: Context, report: AnalysisReport) {
    val text = buildString {
        appendLine("首租避坑镜 · 合同体检报告")
        appendLine("${report.sourceLabel} · ${report.createdAt}")
        appendLine()
        report.findings.forEachIndexed { index, finding ->
            appendLine("${index + 1}. ${finding.title}（${finding.level.label}）")
            appendLine("原文：${finding.clauseText}")
            appendLine("解读：${finding.whatItSays}")
            appendLine("要问：${finding.questionToAsk}")
            appendLine()
        }
        appendLine("仅作风险提示，不构成法律意见。")
    }
    val send = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(send, "分享体检报告"))
}
