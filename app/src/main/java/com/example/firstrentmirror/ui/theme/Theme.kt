package com.example.firstrentmirror.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Teal,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = TealLight,
    onPrimaryContainer = TealDark,
    secondary = Amber,
    onSecondary = androidx.compose.ui.graphics.Color.White,
    secondaryContainer = AmberLight,
    onSecondaryContainer = AmberDark,
    background = Paper,
    onBackground = Ink,
    surface = androidx.compose.ui.graphics.Color.White,
    onSurface = Ink,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = Muted,
    error = Red,
    onError = androidx.compose.ui.graphics.Color.White,
    errorContainer = RedLight,
    onErrorContainer = RedDark,
)

private val DarkColorScheme = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF5EEAD4),
    onPrimary = androidx.compose.ui.graphics.Color(0xFF042F2E),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFF115E59),
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFFCCFBF1),
    secondary = androidx.compose.ui.graphics.Color(0xFFFBBF24),
    onSecondary = androidx.compose.ui.graphics.Color(0xFF451A03),
    background = DarkBackground,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMuted,
    error = androidx.compose.ui.graphics.Color(0xFFFCA5A5),
    onError = androidx.compose.ui.graphics.Color(0xFF7F1D1D),
)

@Composable
fun FirstRentTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // 品牌色优先；需要跟随系统动态取色时可打开 dynamicColor。
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
