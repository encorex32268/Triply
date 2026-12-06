package com.lihan.triply.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.DuskCinemaCanvas
import com.lihan.triply.core.designsystem.theme.TriplyTheme

/**
 * Applies the Dusk Cinema vertical photo dissolve scrim transitioning smoothly into [canvasColor].
 */
fun Modifier.photoDissolveScrim(canvasColor: Color): Modifier = background(
    brush = Brush.verticalGradient(
        0.0f to DuskCinemaCanvas.copy(alpha = 0.28f),
        0.38f to DuskCinemaCanvas.copy(alpha = 0.10f),
        0.78f to DuskCinemaCanvas.copy(alpha = 0.78f),
        1.0f to canvasColor,
    ),
)

/**
 * Frosted glass capsule badge used for tags and feature highlights.
 */
@Composable
fun TriplyGlassPill(
    text: String,
    modifier: Modifier = Modifier,
    leadingIcon: Painter? = null,
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = TriplyTheme.colors.glassFill,
        contentColor = TriplyTheme.colors.inkPrimary,
        border = BorderStroke(1.dp, TriplyTheme.colors.hairline),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = TriplyTheme.spacing.md,
                vertical = 6.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            if (leadingIcon != null) {
                Icon(
                    painter = leadingIcon,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * Standard elevated surface card with hairline border.
 */
@Composable
fun TriplyCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, TriplyTheme.colors.hairline),
    ) {
        Column(
            modifier = Modifier.padding(TriplyTheme.spacing.xl),
            content = content,
        )
    }
}

@Preview(name = "GlassPill - Dark")
@Composable
private fun TriplyGlassPillDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyGlassPill(
                text = "AI 智慧排程與自由手排",
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "GlassPill - Light with Icon")
@Composable
private fun TriplyGlassPillLightIconPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyGlassPill(
                text = "AI 初稿",
                leadingIcon = TriplyIcons.Sparkles,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview(name = "GlassPill - Font Scale 2x")
@Composable
private fun TriplyGlassPillLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            Surface(color = TriplyTheme.colors.canvas) {
                TriplyGlassPill(
                    text = "AI 智慧排程與自由手排超長標籤測試",
                    leadingIcon = TriplyIcons.Sparkles,
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
    }
}

@Preview(name = "Card - Dark")
@Composable
private fun TriplyCardDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyCard(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                Text(text = "京都 4 天", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "10 月 14 日出發，含 12 個景點",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TriplyTheme.colors.inkSecondary,
                )
            }
        }
    }
}

@Preview(name = "Card - Light")
@Composable
private fun TriplyCardLightPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyCard(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                Text(text = "京都 4 天", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "10 月 14 日出發，含 12 個景點",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TriplyTheme.colors.inkSecondary,
                )
            }
        }
    }
}

@Preview(name = "PhotoDissolveScrim - Dark")
@Composable
private fun PhotoDissolveScrimDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(Color(0xFF28354A))
                .photoDissolveScrim(TriplyTheme.colors.canvas)
                .padding(16.dp),
            contentAlignment = Alignment.BottomStart,
        ) {
            Text(
                text = "無縫溶入畫布底色",
                style = MaterialTheme.typography.titleLarge,
                color = TriplyTheme.colors.inkPrimary,
            )
        }
    }
}
