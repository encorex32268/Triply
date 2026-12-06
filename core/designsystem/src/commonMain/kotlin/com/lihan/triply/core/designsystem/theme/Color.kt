package com.lihan.triply.core.designsystem.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Dusk Cinema (Dark Theme)
internal val DuskCinemaCanvas = Color(0xFF0A0B0E)
internal val DuskCinemaSurface = Color(0xFF14161B)
internal val DuskCinemaElevated = Color(0xFF1C1F26)
internal val DuskCinemaInkPrimary = Color(0xFFF7F5F0)
internal val DuskCinemaInkSecondary = Color(0xFF9CA3AF)
internal val DuskCinemaInkMuted = Color(0xFF6B7280)
internal val DuskCinemaCtaBg = Color(0xFFF7F5F0)
internal val DuskCinemaCtaInk = Color(0xFF0A0B0E)
internal val DuskCinemaGlassFill = Color.White.copy(alpha = 0.06f)
internal val DuskCinemaGlassStrong = Color.White.copy(alpha = 0.12f)
internal val DuskCinemaHairline = Color.White.copy(alpha = 0.12f)
internal val DuskCinemaSuccess = Color(0xFF34D399)
internal val DuskCinemaDanger = Color(0xFFFB7185)
internal val DuskCinemaWarning = Color(0xFFFBBF24)
internal val DuskCinemaInfo = Color(0xFF60A5FA)

// Morning Mist (Light Theme)
internal val MorningMistCanvas = Color(0xFFF7F6F3)
internal val MorningMistSurface = Color(0xFFFFFFFF)
internal val MorningMistElevated = Color(0xFFEFECE6)
internal val MorningMistInkPrimary = Color(0xFF0A0B0E)
internal val MorningMistInkSecondary = Color(0xFF52555E)
internal val MorningMistInkMuted = Color(0xFF7C808B)
internal val MorningMistCtaBg = Color(0xFF0A0B0E)
internal val MorningMistCtaInk = Color(0xFFF7F5F0)
internal val MorningMistGlassFill = Color(0xFF0A0B0E).copy(alpha = 0.04f)
internal val MorningMistGlassStrong = Color(0xFF0A0B0E).copy(alpha = 0.08f)
internal val MorningMistHairline = Color(0xFF0A0B0E).copy(alpha = 0.10f)
internal val MorningMistSuccess = Color(0xFF15803D)
internal val MorningMistDanger = Color(0xFFE11D48)
internal val MorningMistWarning = Color(0xFFB45309)
internal val MorningMistInfo = Color(0xFF2563EB)

/**
 * Extended Triply color tokens beyond Material 3 ColorScheme slots.
 */
@Immutable
data class TriplyExtendedColors(
    val canvas: Color,
    val surface: Color,
    val elevated: Color,
    val inkPrimary: Color,
    val inkSecondary: Color,
    val inkMuted: Color,
    val ctaBg: Color,
    val ctaInk: Color,
    val glassFill: Color,
    val glassStrong: Color,
    val hairline: Color,
    val success: Color,
    val successContainer: Color,
    val danger: Color,
    val dangerContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val info: Color,
    val infoContainer: Color,
)

internal val DarkTriplyExtendedColors = TriplyExtendedColors(
    canvas = DuskCinemaCanvas,
    surface = DuskCinemaSurface,
    elevated = DuskCinemaElevated,
    inkPrimary = DuskCinemaInkPrimary,
    inkSecondary = DuskCinemaInkSecondary,
    inkMuted = DuskCinemaInkMuted,
    ctaBg = DuskCinemaCtaBg,
    ctaInk = DuskCinemaCtaInk,
    glassFill = DuskCinemaGlassFill,
    glassStrong = DuskCinemaGlassStrong,
    hairline = DuskCinemaHairline,
    success = DuskCinemaSuccess,
    successContainer = DuskCinemaSuccess.copy(alpha = 0.14f),
    danger = DuskCinemaDanger,
    dangerContainer = DuskCinemaDanger.copy(alpha = 0.14f),
    warning = DuskCinemaWarning,
    warningContainer = DuskCinemaWarning.copy(alpha = 0.14f),
    info = DuskCinemaInfo,
    infoContainer = DuskCinemaInfo.copy(alpha = 0.14f),
)

internal val LightTriplyExtendedColors = TriplyExtendedColors(
    canvas = MorningMistCanvas,
    surface = MorningMistSurface,
    elevated = MorningMistElevated,
    inkPrimary = MorningMistInkPrimary,
    inkSecondary = MorningMistInkSecondary,
    inkMuted = MorningMistInkMuted,
    ctaBg = MorningMistCtaBg,
    ctaInk = MorningMistCtaInk,
    glassFill = MorningMistGlassFill,
    glassStrong = MorningMistGlassStrong,
    hairline = MorningMistHairline,
    success = MorningMistSuccess,
    successContainer = MorningMistSuccess.copy(alpha = 0.12f),
    danger = MorningMistDanger,
    dangerContainer = MorningMistDanger.copy(alpha = 0.12f),
    warning = MorningMistWarning,
    warningContainer = MorningMistWarning.copy(alpha = 0.12f),
    info = MorningMistInfo,
    infoContainer = MorningMistInfo.copy(alpha = 0.12f),
)

internal val LocalTriplyColors = staticCompositionLocalOf { DarkTriplyExtendedColors }

internal val TriplyDarkColorScheme = darkColorScheme(
    primary = DuskCinemaCtaBg,
    onPrimary = DuskCinemaCtaInk,
    secondary = DuskCinemaInkSecondary,
    onSecondary = DuskCinemaCanvas,
    background = DuskCinemaCanvas,
    onBackground = DuskCinemaInkPrimary,
    surface = DuskCinemaSurface,
    onSurface = DuskCinemaInkPrimary,
    surfaceVariant = DuskCinemaElevated,
    onSurfaceVariant = DuskCinemaInkSecondary,
    surfaceContainer = DuskCinemaSurface,
    surfaceContainerHigh = DuskCinemaElevated,
    outline = DuskCinemaHairline,
    outlineVariant = DuskCinemaHairline,
    error = DuskCinemaDanger,
    onError = DuskCinemaCtaInk,
    errorContainer = DuskCinemaDanger.copy(alpha = 0.14f),
    onErrorContainer = DuskCinemaDanger,
)

internal val TriplyLightColorScheme = lightColorScheme(
    primary = MorningMistCtaBg,
    onPrimary = MorningMistCtaInk,
    secondary = MorningMistInkSecondary,
    onSecondary = MorningMistCanvas,
    background = MorningMistCanvas,
    onBackground = MorningMistInkPrimary,
    surface = MorningMistSurface,
    onSurface = MorningMistInkPrimary,
    surfaceVariant = MorningMistElevated,
    onSurfaceVariant = MorningMistInkSecondary,
    surfaceContainer = MorningMistSurface,
    surfaceContainerHigh = MorningMistElevated,
    outline = MorningMistHairline,
    outlineVariant = MorningMistHairline,
    error = MorningMistDanger,
    onError = MorningMistCtaInk,
    errorContainer = MorningMistDanger.copy(alpha = 0.12f),
    onErrorContainer = MorningMistDanger,
)
