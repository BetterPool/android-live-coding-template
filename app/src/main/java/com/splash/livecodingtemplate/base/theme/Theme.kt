package com.splash.livecodingtemplate.base.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ColorScheme = lightColorScheme(
    primary = Blue2,
    onPrimary = Grey7,
    secondary = Grey1,
    onSecondary = Grey7,
    background = Grey1,
    onBackground = Grey7,
    surface = White,
    onSurface = Grey7,
    onSurfaceVariant = Grey4
)

@Composable
fun LiveCodingTemplateTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = Typography,
        content = content
    )
}
