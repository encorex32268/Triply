package com.lihan.triply.core.designsystem.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import org.jetbrains.compose.resources.stringResource
import triply.core.designsystem.generated.resources.Res
import triply.core.designsystem.generated.resources.cd_loading
import triply.core.designsystem.generated.resources.cd_navigate_back

/**
 * Primary capsule CTA button (52dp minimum height) with press scale and loading state.
 */
@Composable
fun TriplyPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed && enabled && !isLoading) 0.98f else 1f)
    val loadingDescription = stringResource(Res.string.cd_loading)

    Button(
        onClick = { if (!isLoading) onClick() },
        modifier = modifier
            .heightIn(min = 52.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        enabled = enabled && !isLoading,
        shape = CircleShape,
        interactionSource = interactionSource,
        colors = ButtonDefaults.buttonColors(
            containerColor = TriplyTheme.colors.ctaBg,
            contentColor = TriplyTheme.colors.ctaInk,
            disabledContainerColor = TriplyTheme.colors.ctaBg.copy(alpha = 0.42f),
            disabledContentColor = TriplyTheme.colors.ctaInk.copy(alpha = 0.7f),
        ),
        contentPadding = PaddingValues(horizontal = TriplyTheme.spacing.xxl, vertical = 14.dp),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(20.dp)
                    .semantics { contentDescription = loadingDescription },
                strokeWidth = 2.dp,
                color = TriplyTheme.colors.ctaInk,
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * Secondary frosted-glass capsule button (46dp minimum height) with optional leading icon.
 */
@Composable
fun TriplyGlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: Painter? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed && enabled && !isLoading) 0.98f else 1f)
    val loadingDescription = stringResource(Res.string.cd_loading)

    OutlinedButton(
        onClick = { if (!isLoading) onClick() },
        modifier = modifier
            .heightIn(min = 46.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        enabled = enabled && !isLoading,
        shape = CircleShape,
        interactionSource = interactionSource,
        border = BorderStroke(
            width = 1.dp,
            color = if (enabled) TriplyTheme.colors.hairline else TriplyTheme.colors.hairline.copy(alpha = 0.5f),
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = TriplyTheme.colors.glassFill,
            contentColor = TriplyTheme.colors.inkPrimary,
            disabledContainerColor = TriplyTheme.colors.glassFill.copy(alpha = 0.42f),
            disabledContentColor = TriplyTheme.colors.inkPrimary.copy(alpha = 0.42f),
        ),
        contentPadding = PaddingValues(horizontal = TriplyTheme.spacing.xl, vertical = 12.dp),
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(18.dp)
                    .semantics { contentDescription = loadingDescription },
                strokeWidth = 2.dp,
                color = TriplyTheme.colors.inkPrimary,
            )
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.sm),
            ) {
                if (leadingIcon != null) {
                    Icon(
                        painter = leadingIcon,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

/**
 * Low-emphasis text action button (e.g. "Forgot password?" or inline auth switches).
 */
@Composable
fun TriplyTextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    emphasized: Boolean = false,
) {
    TextButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(
            contentColor = if (emphasized) TriplyTheme.colors.inkPrimary else TriplyTheme.colors.inkSecondary,
            disabledContentColor = TriplyTheme.colors.inkMuted,
        ),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Back navigation icon button preserving Material 3's 48dp minimum touch target.
 */
@Composable
fun TriplyBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
        colors = IconButtonDefaults.iconButtonColors(
            contentColor = TriplyTheme.colors.inkPrimary,
        ),
    ) {
        Icon(
            painter = TriplyIcons.ChevronLeft,
            contentDescription = contentDescription ?: stringResource(Res.string.cd_navigate_back),
        )
    }
}

@Preview(name = "PrimaryButton - Dark Default")
@Composable
private fun TriplyPrimaryButtonDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPrimaryButton(
                text = "開始使用",
                onClick = {},
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "PrimaryButton - Light Default")
@Composable
private fun TriplyPrimaryButtonLightPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPrimaryButton(
                text = "開始使用",
                onClick = {},
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "PrimaryButton - Loading")
@Composable
private fun TriplyPrimaryButtonLoadingPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPrimaryButton(
                text = "開始使用",
                onClick = {},
                isLoading = true,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "PrimaryButton - Disabled")
@Composable
private fun TriplyPrimaryButtonDisabledPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyPrimaryButton(
                text = "開始使用",
                onClick = {},
                enabled = false,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "PrimaryButton - Font Scale 2x")
@Composable
private fun TriplyPrimaryButtonLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            Surface(color = TriplyTheme.colors.canvas) {
                TriplyPrimaryButton(
                    text = "開始使用",
                    onClick = {},
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                )
            }
        }
    }
}

@Preview(name = "GlassButton - Dark with Icon")
@Composable
private fun TriplyGlassButtonDarkIconPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyGlassButton(
                text = "告訴 AI 你想去哪...",
                onClick = {},
                leadingIcon = TriplyIcons.Sparkles,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "GlassButton - Light Disabled")
@Composable
private fun TriplyGlassButtonLightDisabledPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyGlassButton(
                text = "手動建立行程",
                onClick = {},
                enabled = false,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "GlassButton - Loading")
@Composable
private fun TriplyGlassButtonLoadingPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyGlassButton(
                text = "手動建立行程",
                onClick = {},
                isLoading = true,
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "TextButton - Secondary & Emphasized")
@Composable
private fun TriplyTextButtonPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                TriplyTextButton(text = "忘記密碼？", onClick = {})
                TriplyTextButton(text = "登入", onClick = {}, emphasized = true)
            }
        }
    }
}

@Preview(name = "BackButton - Dark & Light")
@Composable
private fun TriplyBackButtonDarkPreview() {
    TriplyTheme(darkTheme = true) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyBackButton(onClick = {})
        }
    }
}

@Preview(name = "BackButton - Light")
@Composable
private fun TriplyBackButtonLightPreview() {
    TriplyTheme(darkTheme = false) {
        Surface(color = TriplyTheme.colors.canvas) {
            TriplyBackButton(onClick = {})
        }
    }
}
