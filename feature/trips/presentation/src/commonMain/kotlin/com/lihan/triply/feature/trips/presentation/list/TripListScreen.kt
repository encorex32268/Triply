package com.lihan.triply.feature.trips.presentation.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lihan.triply.core.designsystem.components.TriplyCard
import com.lihan.triply.core.designsystem.components.TriplyGlassPill
import com.lihan.triply.core.designsystem.icon.TriplyIcons
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import com.lihan.triply.core.presentation.ObserveAsEvents
import com.lihan.triply.feature.trips.domain.model.TripSource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import triply.feature.trips.presentation.generated.resources.Res
import triply.feature.trips.presentation.generated.resources.trips_card_meta_format
import triply.feature.trips.presentation.generated.resources.trips_cd_logout
import triply.feature.trips.presentation.generated.resources.trips_empty_subtitle
import triply.feature.trips.presentation.generated.resources.trips_empty_title
import triply.feature.trips.presentation.generated.resources.trips_fab_new_trip
import triply.feature.trips.presentation.generated.resources.trips_home_greeting
import triply.feature.trips.presentation.generated.resources.trips_home_section_title
import triply.feature.trips.presentation.generated.resources.trips_logout_dialog_cancel
import triply.feature.trips.presentation.generated.resources.trips_logout_dialog_confirm
import triply.feature.trips.presentation.generated.resources.trips_logout_dialog_message
import triply.feature.trips.presentation.generated.resources.trips_logout_dialog_title
import triply.feature.trips.presentation.generated.resources.trips_source_ai_draft
import triply.feature.trips.presentation.generated.resources.trips_source_manual

@Composable
fun TripListRoot(
    onNewTripClick: () -> Unit,
    onLoggedOut: () -> Unit,
    viewModel: TripListViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            TripListEvent.LoggedOut -> onLoggedOut()
        }
    }

    TripListScreen(
        state = state,
        onAction = viewModel::onAction,
        onNewTripClick = onNewTripClick,
    )
}

@Composable
fun TripListScreen(
    state: TripListState,
    onAction: (TripListAction) -> Unit,
    onNewTripClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = TriplyTheme.colors.canvas,
        contentWindowInsets = WindowInsets.safeDrawing,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNewTripClick,
                shape = CircleShape,
                containerColor = TriplyTheme.colors.ctaBg,
                contentColor = TriplyTheme.colors.ctaInk,
                icon = {
                    Icon(
                        painter = TriplyIcons.Plus,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
                text = {
                    Text(
                        text = stringResource(Res.string.trips_fab_new_trip),
                        style = MaterialTheme.typography.labelLarge,
                    )
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = TriplyTheme.spacing.xxl),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = TriplyTheme.spacing.sm),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = state.userEmail,
                    style = MaterialTheme.typography.labelMedium,
                    color = TriplyTheme.colors.inkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                IconButton(
                    onClick = { onAction(TripListAction.OnLogoutClick) },
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = TriplyTheme.colors.inkPrimary,
                    ),
                ) {
                    Icon(
                        painter = TriplyIcons.LogOut,
                        contentDescription = stringResource(Res.string.trips_cd_logout),
                    )
                }
            }

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.sm))

            Text(
                text = stringResource(Res.string.trips_home_greeting),
                style = MaterialTheme.typography.headlineMedium,
                color = TriplyTheme.colors.inkPrimary,
            )

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.lg))

            Text(
                text = stringResource(Res.string.trips_home_section_title),
                style = MaterialTheme.typography.labelMedium,
                color = TriplyTheme.colors.inkSecondary,
            )

            Spacer(modifier = Modifier.height(TriplyTheme.spacing.md))

            if (state.trips.isEmpty()) {
                EmptyTripsState(modifier = Modifier.fillMaxWidth())
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.md),
                    contentPadding = PaddingValues(bottom = 96.dp),
                ) {
                    items(
                        items = state.trips,
                        key = { it.id },
                    ) { trip ->
                        TripSummaryCard(trip = trip)
                    }
                }
            }
        }
    }

    if (state.showLogoutDialog) {
        LogoutConfirmationDialog(
            onDismiss = { onAction(TripListAction.OnDismissLogoutDialog) },
            onConfirm = { onAction(TripListAction.OnConfirmLogout) },
        )
    }
}

@Composable
private fun TripSummaryCard(
    trip: TripUi,
    modifier: Modifier = Modifier,
) {
    val isAi = trip.source == TripSource.AI_DRAFT
    TriplyCard(modifier = modifier.fillMaxWidth()) {
        TriplyGlassPill(
            text = stringResource(
                if (isAi) Res.string.trips_source_ai_draft else Res.string.trips_source_manual,
            ),
            leadingIcon = if (isAi) TriplyIcons.Sparkles else TriplyIcons.Compass,
        )
        Spacer(modifier = Modifier.height(TriplyTheme.spacing.md))
        Text(
            text = trip.title,
            style = MaterialTheme.typography.titleLarge,
            color = TriplyTheme.colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(TriplyTheme.spacing.xs))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.xs),
        ) {
            Icon(
                painter = TriplyIcons.Calendar,
                contentDescription = null,
                tint = TriplyTheme.colors.inkSecondary,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = stringResource(
                    Res.string.trips_card_meta_format,
                    trip.departureDateLabel,
                    trip.stopsCount,
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = TriplyTheme.colors.inkSecondary,
            )
        }
    }
}

@Composable
private fun EmptyTripsState(
    modifier: Modifier = Modifier,
) {
    TriplyCard(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(TriplyTheme.spacing.sm),
        ) {
            Icon(
                painter = TriplyIcons.Plane,
                contentDescription = null,
                tint = TriplyTheme.colors.inkSecondary,
                modifier = Modifier.size(28.dp),
            )
            Text(
                text = stringResource(Res.string.trips_empty_title),
                style = MaterialTheme.typography.titleMedium,
                color = TriplyTheme.colors.inkPrimary,
            )
            Text(
                text = stringResource(Res.string.trips_empty_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = TriplyTheme.colors.inkSecondary,
            )
        }
    }
}

@Composable
private fun LogoutConfirmationDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = TriplyTheme.colors.surface,
        titleContentColor = TriplyTheme.colors.inkPrimary,
        textContentColor = TriplyTheme.colors.inkSecondary,
        title = {
            Text(
                text = stringResource(Res.string.trips_logout_dialog_title),
                style = MaterialTheme.typography.titleLarge,
            )
        },
        text = {
            Text(
                text = stringResource(Res.string.trips_logout_dialog_message),
                style = MaterialTheme.typography.bodyMedium,
            )
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = stringResource(Res.string.trips_logout_dialog_cancel),
                    color = TriplyTheme.colors.inkSecondary,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(
                    text = stringResource(Res.string.trips_logout_dialog_confirm),
                    color = TriplyTheme.colors.danger,
                )
            }
        },
    )
}

private val previewSampleTrips = listOf(
    TripUi(
        id = "trip-kyoto-4d",
        title = "京都 4 天",
        destination = "京都",
        departureDateLabel = "10 月 14 日出發",
        daysCount = 4,
        stopsCount = 12,
        source = TripSource.AI_DRAFT,
    ),
    TripUi(
        id = "trip-tokyo-3d",
        title = "東京週末漫步 3 天",
        destination = "東京",
        departureDateLabel = "11 月 2 日出發",
        daysCount = 3,
        stopsCount = 8,
        source = TripSource.MANUAL,
    ),
)

@Preview(name = "TripList - Dark Populated")
@Composable
private fun TripListDarkPreview() {
    TriplyTheme(darkTheme = true) {
        TripListScreen(
            state = TripListState(
                userEmail = "traveler@triply.app",
                trips = previewSampleTrips,
            ),
            onAction = {},
            onNewTripClick = {},
        )
    }
}

@Preview(name = "TripList - Light Populated")
@Composable
private fun TripListLightPreview() {
    TriplyTheme(darkTheme = false) {
        TripListScreen(
            state = TripListState(
                userEmail = "traveler@triply.app",
                trips = previewSampleTrips,
            ),
            onAction = {},
            onNewTripClick = {},
        )
    }
}

@Preview(name = "TripList - Empty State")
@Composable
private fun TripListEmptyPreview() {
    TriplyTheme(darkTheme = true) {
        TripListScreen(
            state = TripListState(
                userEmail = "traveler@triply.app",
                trips = emptyList(),
            ),
            onAction = {},
            onNewTripClick = {},
        )
    }
}

@Preview(name = "TripList - Logout Dialog")
@Composable
private fun TripListLogoutDialogPreview() {
    TriplyTheme(darkTheme = true) {
        TripListScreen(
            state = TripListState(
                userEmail = "traveler@triply.app",
                trips = previewSampleTrips,
                showLogoutDialog = true,
            ),
            onAction = {},
            onNewTripClick = {},
        )
    }
}
