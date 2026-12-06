package com.lihan.triply.feature.auth.presentation.intro

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import com.lihan.triply.core.designsystem.components.TriplyGlassPill
import com.lihan.triply.core.designsystem.components.TriplyPrimaryButton
import com.lihan.triply.core.designsystem.components.TriplyTextButton
import com.lihan.triply.core.designsystem.components.photoDissolveScrim
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import triply.feature.auth.presentation.generated.resources.Res
import triply.feature.auth.presentation.generated.resources.app_brand_name
import triply.feature.auth.presentation.generated.resources.intro_action_login
import triply.feature.auth.presentation.generated.resources.intro_already_have_account
import triply.feature.auth.presentation.generated.resources.intro_badge
import triply.feature.auth.presentation.generated.resources.intro_cta_get_started
import triply.feature.auth.presentation.generated.resources.intro_hero
import triply.feature.auth.presentation.generated.resources.intro_subtitle
import triply.feature.auth.presentation.generated.resources.intro_title

@Composable
fun IntroScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(TriplyTheme.colors.canvas),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.68f)
                .align(Alignment.TopCenter),
        ) {
            Image(
                painter = painterResource(Res.drawable.intro_hero),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .photoDissolveScrim(TriplyTheme.colors.canvas),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(
                    horizontal = TriplyTheme.spacing.formHorizontal,
                    vertical = TriplyTheme.spacing.xxl,
                ),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = stringResource(Res.string.app_brand_name),
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFFF7F5F0),
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.md),
            ) {
                TriplyGlassPill(
                    text = stringResource(Res.string.intro_badge),
                    leadingIcon = TriplyIcons.Sparkles,
                )

                Text(
                    text = stringResource(Res.string.intro_title),
                    style = MaterialTheme.typography.displayLarge,
                    color = TriplyTheme.colors.inkPrimary,
                )

                Text(
                    text = stringResource(Res.string.intro_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TriplyTheme.colors.inkSecondary,
                )

                Spacer(modifier = Modifier.height(TriplyTheme.spacing.xs))

                TriplyPrimaryButton(
                    text = stringResource(Res.string.intro_cta_get_started),
                    onClick = onNavigateToRegister,
                    modifier = Modifier.fillMaxWidth(),
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(Res.string.intro_already_have_account),
                        style = MaterialTheme.typography.labelMedium,
                        color = TriplyTheme.colors.inkSecondary,
                    )
                    TriplyTextButton(
                        text = stringResource(Res.string.intro_action_login),
                        onClick = onNavigateToLogin,
                        emphasized = true,
                    )
                }
            }
        }
    }
}

@Preview(name = "IntroScreen - Dark")
@Composable
private fun IntroScreenDarkPreview() {
    TriplyTheme(darkTheme = true) {
        IntroScreen(
            onNavigateToRegister = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(name = "IntroScreen - Light")
@Composable
private fun IntroScreenLightPreview() {
    TriplyTheme(darkTheme = false) {
        IntroScreen(
            onNavigateToRegister = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(name = "IntroScreen - Font Scale 2x")
@Composable
private fun IntroScreenLargeFontPreview() {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density = density.density, fontScale = 2f),
    ) {
        TriplyTheme(darkTheme = true) {
            IntroScreen(
                onNavigateToRegister = {},
                onNavigateToLogin = {},
            )
        }
    }
}
