package com.lihan.triply.feature.trips.presentation.create

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lihan.triply.core.designsystem.components.TriplyBackButton
import com.lihan.triply.core.designsystem.components.TriplyGlassPill
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import org.jetbrains.compose.resources.stringResource
import triply.feature.trips.presentation.generated.resources.Res
import triply.feature.trips.presentation.generated.resources.trips_create_mode_headline
import triply.feature.trips.presentation.generated.resources.trips_create_mode_subtitle
import triply.feature.trips.presentation.generated.resources.trips_create_mode_top_title
import triply.feature.trips.presentation.generated.resources.trips_mode_ai_badge
import triply.feature.trips.presentation.generated.resources.trips_mode_ai_desc
import triply.feature.trips.presentation.generated.resources.trips_mode_ai_title
import triply.feature.trips.presentation.generated.resources.trips_mode_manual_desc
import triply.feature.trips.presentation.generated.resources.trips_mode_manual_title

@Composable
fun CreateTripModeScreen(
    onNavigateBack: () -> Unit,
    onSelectAiPlanning: () -> Unit,
    onSelectManualPlanning: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = TriplyTheme.colors.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = TriplyTheme.spacing.xxl)
                .padding(bottom = TriplyTheme.spacing.xxl),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = TriplyTheme.spacing.sm),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.xs),
            ) {
                TriplyBackButton(onClick = onNavigateBack)
                Text(
                    text = stringResource(Res.string.trips_create_mode_top_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = TriplyTheme.colors.inkPrimary,
                )
            }

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.lg))

            Text(
                text = stringResource(Res.string.trips_create_mode_headline),
                style = MaterialTheme.typography.headlineLarge,
                color = TriplyTheme.colors.inkPrimary,
            )

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.sm))

            Text(
                text = stringResource(Res.string.trips_create_mode_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = TriplyTheme.colors.inkSecondary,
            )

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.xxl))

            PlanningModeOptionCard(
                icon = TriplyIcons.Sparkles,
                title = stringResource(Res.string.trips_mode_ai_title),
                description = stringResource(Res.string.trips_mode_ai_desc),
                badgeText = stringResource(Res.string.trips_mode_ai_badge),
                onClick = onSelectAiPlanning,
            )

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.lg))

            PlanningModeOptionCard(
                icon = TriplyIcons.Compass,
                title = stringResource(Res.string.trips_mode_manual_title),
                description = stringResource(Res.string.trips_mode_manual_desc),
                badgeText = null,
                onClick = onSelectManualPlanning,
            )
        }
    }
}

@Composable
private fun PlanningModeOptionCard(
    icon: Painter,
    title: String,
    description: String,
    badgeText: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, TriplyTheme.colors.hairline),
    ) {
        Column(
            modifier = Modifier.padding(TriplyTheme.spacing.xl),
            verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.md),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Icon(
                    painter = icon,
                    contentDescription = null,
                    tint = TriplyTheme.colors.inkPrimary,
                    modifier = Modifier.size(24.dp),
                )
                if (badgeText != null) {
                    TriplyGlassPill(text = badgeText)
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = TriplyTheme.colors.inkPrimary,
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = TriplyTheme.colors.inkSecondary,
            )
        }
    }
}

@Preview(name = "CreateTripMode - Dark")
@Composable
private fun CreateTripModeDarkPreview() {
    TriplyTheme(darkTheme = true) {
        CreateTripModeScreen(
            onNavigateBack = {},
            onSelectAiPlanning = {},
            onSelectManualPlanning = {},
        )
    }
}

@Preview(name = "CreateTripMode - Light")
@Composable
private fun CreateTripModeLightPreview() {
    TriplyTheme(darkTheme = false) {
        CreateTripModeScreen(
            onNavigateBack = {},
            onSelectAiPlanning = {},
            onSelectManualPlanning = {},
        )
    }
}
