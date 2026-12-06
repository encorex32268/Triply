package com.lihan.triply.feature.trips.presentation.create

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
import com.lihan.triply.core.designsystem.components.TriplyCard
import com.lihan.triply.core.designsystem.components.TriplyGlassButton
import com.lihan.triply.core.designsystem.components.TriplyGlassPill
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import org.jetbrains.compose.resources.stringResource
import triply.feature.trips.presentation.generated.resources.Res
import triply.feature.trips.presentation.generated.resources.trips_placeholder_ai_desc
import triply.feature.trips.presentation.generated.resources.trips_placeholder_ai_title
import triply.feature.trips.presentation.generated.resources.trips_placeholder_back_cta
import triply.feature.trips.presentation.generated.resources.trips_placeholder_badge
import triply.feature.trips.presentation.generated.resources.trips_placeholder_manual_desc
import triply.feature.trips.presentation.generated.resources.trips_placeholder_manual_title

@Composable
fun AiPlannerPlaceholderScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TripPlannerPlaceholderContent(
        icon = TriplyIcons.Sparkles,
        title = stringResource(Res.string.trips_placeholder_ai_title),
        description = stringResource(Res.string.trips_placeholder_ai_desc),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}

@Composable
fun ManualPlannerPlaceholderScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TripPlannerPlaceholderContent(
        icon = TriplyIcons.Compass,
        title = stringResource(Res.string.trips_placeholder_manual_title),
        description = stringResource(Res.string.trips_placeholder_manual_desc),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}

@Composable
private fun TripPlannerPlaceholderContent(
    icon: Painter,
    title: String,
    description: String,
    onNavigateBack: () -> Unit,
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
                .padding(horizontal = TriplyTheme.spacing.xxl)
                .padding(bottom = TriplyTheme.spacing.xxl),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = TriplyTheme.spacing.sm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TriplyBackButton(onClick = onNavigateBack)
            }

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.xl))

            TriplyCard(modifier = Modifier.fillMaxWidth()) {
                Column(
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
                            modifier = Modifier.size(28.dp),
                        )
                        TriplyGlassPill(
                            text = stringResource(Res.string.trips_placeholder_badge),
                        )
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = TriplyTheme.colors.inkPrimary,
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TriplyTheme.colors.inkSecondary,
                    )
                    Spacer(modifier = Modifier.height(TriplyTheme.spacing.sm))
                    TriplyGlassButton(
                        text = stringResource(Res.string.trips_placeholder_back_cta),
                        onClick = onNavigateBack,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Preview(name = "AiPlannerPlaceholder - Dark")
@Composable
private fun AiPlannerPlaceholderDarkPreview() {
    TriplyTheme(darkTheme = true) {
        AiPlannerPlaceholderScreen(onNavigateBack = {})
    }
}

@Preview(name = "ManualPlannerPlaceholder - Light")
@Composable
private fun ManualPlannerPlaceholderLightPreview() {
    TriplyTheme(darkTheme = false) {
        ManualPlannerPlaceholderScreen(onNavigateBack = {})
    }
}
