package com.lihan.triply.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import triply.core.designsystem.generated.resources.Res
import triply.core.designsystem.generated.resources.plus_jakarta_sans_bold
import triply.core.designsystem.generated.resources.plus_jakarta_sans_medium
import triply.core.designsystem.generated.resources.plus_jakarta_sans_regular
import triply.core.designsystem.generated.resources.plus_jakarta_sans_semibold

@Composable
internal fun rememberTriplyFontFamily(): FontFamily {
    val regular = Font(Res.font.plus_jakarta_sans_regular, FontWeight.Normal)
    val medium = Font(Res.font.plus_jakarta_sans_medium, FontWeight.Medium)
    val semiBold = Font(Res.font.plus_jakarta_sans_semibold, FontWeight.SemiBold)
    val bold = Font(Res.font.plus_jakarta_sans_bold, FontWeight.Bold)
    return remember(regular, medium, semiBold, bold) {
        FontFamily(regular, medium, semiBold, bold)
    }
}

@Composable
internal fun rememberTriplyTypography(): Typography {
    val fontFamily = rememberTriplyFontFamily()
    return remember(fontFamily) {
        Typography(
            // Display / Hero (31sp / 700 / LH 1.24 / LS -0.02em)
            displayLarge = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 31.sp,
                lineHeight = 38.sp,
                letterSpacing = (-0.62).sp,
            ),
            // Headline / Screen (27sp / 700 / LH 1.26 / LS -0.02em)
            headlineLarge = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 27.sp,
                lineHeight = 34.sp,
                letterSpacing = (-0.54).sp,
            ),
            // Title / Home (25sp / 700 / LH 1.28 / LS -0.02em)
            headlineMedium = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                lineHeight = 32.sp,
                letterSpacing = (-0.50).sp,
            ),
            // Card Title (22sp / 700 / LH 1.30 / LS -0.015em)
            titleLarge = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                letterSpacing = (-0.33).sp,
            ),
            // Wordmark / Nav (19sp / 700 / LH 1.20 / LS 0.01em)
            titleMedium = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                lineHeight = 23.sp,
                letterSpacing = 0.19.sp,
            ),
            // Body / Input (15sp / 500 / LH 1.50 / LS 0)
            bodyLarge = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                letterSpacing = 0.sp,
            ),
            // Body / Secondary (14.5sp / 400 / LH 1.60 / LS 0)
            bodyMedium = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 14.5.sp,
                lineHeight = 23.sp,
                letterSpacing = 0.sp,
            ),
            // Body / CTA (15sp / 600 / LH 1.50 / LS 0)
            labelLarge = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                letterSpacing = 0.sp,
            ),
            // Label / Field (13sp / 500 / LH 1.40 / LS 0)
            labelMedium = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                letterSpacing = 0.sp,
            ),
            // Caption / Micro (12sp / 500 / LH 1.35 / LS 0.01em)
            labelSmall = TextStyle(
                fontFamily = fontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.12.sp,
            ),
        )
    }
}
