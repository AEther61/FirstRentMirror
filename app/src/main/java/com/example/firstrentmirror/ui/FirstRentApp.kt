package com.example.firstrentmirror.ui

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.firstrentmirror.data.model.AnalysisReport
import com.example.firstrentmirror.data.sample.SampleData
import com.example.firstrentmirror.ui.screens.HistoryScreen
import com.example.firstrentmirror.ui.screens.HomeScreen
import com.example.firstrentmirror.ui.screens.ResultScreen
import com.example.firstrentmirror.ui.screens.ScanScreen
import com.example.firstrentmirror.ui.screens.SettingsScreen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private enum class AppScreen {
    HOME,
    SCAN,
    RESULT,
    HISTORY,
    SETTINGS,
}

@Composable
fun FirstRentApp() {
    var route by rememberSaveable { mutableStateOf(AppScreen.HOME.name) }
    val history = remember { mutableStateListOf<AnalysisReport>() }
    var currentReport by remember { mutableStateOf(SampleData.sampleReport) }
    val context = LocalContext.current

    val screen = runCatching { AppScreen.valueOf(route) }.getOrDefault(AppScreen.HOME)

    BackHandler(enabled = screen != AppScreen.HOME) {
        route = AppScreen.HOME.name
    }

    when (screen) {
        AppScreen.HOME -> HomeScreen(
            onStart = { route = AppScreen.SCAN.name },
            onSample = {
                currentReport = SampleData.sampleReport
                route = AppScreen.RESULT.name
            },
            onHistory = { route = AppScreen.HISTORY.name },
            onSettings = { route = AppScreen.SETTINGS.name },
        )

        AppScreen.SCAN -> ScanScreen(
            onBack = { route = AppScreen.HOME.name },
            onAnalyze = { uri ->
                currentReport = demoReportFrom(uri)
                route = AppScreen.RESULT.name
            },
        )

        AppScreen.RESULT -> ResultScreen(
            report = currentReport,
            onBack = { route = AppScreen.HOME.name },
            onSave = {
                if (history.none { it.id == currentReport.id }) {
                    history.add(currentReport)
                    Toast.makeText(context, "已保存到历史记录", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "这份报告已经保存过了", Toast.LENGTH_SHORT).show()
                }
            },
        )

        AppScreen.HISTORY -> HistoryScreen(
            history = history,
            onBack = { route = AppScreen.HOME.name },
            onOpen = { report ->
                currentReport = report
                route = AppScreen.RESULT.name
            },
        )

        AppScreen.SETTINGS -> SettingsScreen(
            onBack = { route = AppScreen.HOME.name },
        )
    }
}

/**
 * 当前没有 OCR / LLM，先用示例报告模拟分析结果；
 * 后续接入 ContractAnalyzer 后，用真实结果替换这里。
 */
private fun demoReportFrom(uri: Uri?): AnalysisReport {
    val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
    return SampleData.sampleReport.copy(
        id = "demo-${System.currentTimeMillis()}",
        createdAt = timestamp,
        sourceLabel = if (uri != null) "已选图片（演示分析）" else "演示合同",
        isDemo = true,
    )
}
