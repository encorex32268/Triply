package com.lihan.triply.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Root theme for Triply supporting Dusk Cinema (dark) and Morning Mist (light).
 */
@Composable
fun TriplyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val extendedColors = if (darkTheme) DarkTriplyExtendedColors else LightTriplyExtendedColors
    val colorScheme = if (darkTheme) TriplyDarkColorScheme else TriplyLightColorScheme
    val typography = rememberTriplyTypography()

    CompositionLocalProvider(
        LocalTriplyColors provides extendedColors,
        LocalTriplySpacing provides TriplySpacing(),
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = TriplyShapes,
            content = content,
        )
    }
}

/**
 * Accessor for extended Triply theme tokens beyond MaterialTheme.
 */
object TriplyTheme {
    val colors: TriplyExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalTriplyColors.current

    val spacing: TriplySpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalTriplySpacing.current
}
