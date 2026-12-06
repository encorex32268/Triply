package com.lihan.triply.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 4dp-grid spacing scale for Triply.
 */
@Immutable
data class TriplySpacing(
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 20.dp,
    val xxl: Dp = 24.dp,
    val formHorizontal: Dp = 28.dp,
    val section: Dp = 32.dp,
    val safeTopReserve: Dp = 48.dp,
)

internal val LocalTriplySpacing = staticCompositionLocalOf { TriplySpacing() }
