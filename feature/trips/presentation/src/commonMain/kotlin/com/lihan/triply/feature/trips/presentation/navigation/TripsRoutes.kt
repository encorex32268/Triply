package com.lihan.triply.feature.trips.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.lihan.triply.feature.trips.presentation.create.AiPlannerPlaceholderScreen
import com.lihan.triply.feature.trips.presentation.create.CreateTripModeScreen
import com.lihan.triply.feature.trips.presentation.create.ManualPlannerPlaceholderScreen
import com.lihan.triply.feature.trips.presentation.list.TripListRoot
import kotlinx.serialization.Serializable

@Serializable
data object TripsGraphRoute

@Serializable
data object TripListRoute

@Serializable
data object CreateTripModeRoute

@Serializable
data object AiPlannerPlaceholderRoute

@Serializable
data object ManualPlannerPlaceholderRoute

fun NavGraphBuilder.tripsGraph(
    navController: NavController,
    onLoggedOut: () -> Unit,
) {
    navigation<TripsGraphRoute>(startDestination = TripListRoute) {
        composable<TripListRoute> {
            TripListRoot(
                onNewTripClick = {
                    navController.navigate(CreateTripModeRoute)
                },
                onLoggedOut = onLoggedOut,
            )
        }
        composable<CreateTripModeRoute> {
            CreateTripModeScreen(
                onNavigateBack = { navController.navigateUp() },
                onSelectAiPlanning = {
                    navController.navigate(AiPlannerPlaceholderRoute)
                },
                onSelectManualPlanning = {
                    navController.navigate(ManualPlannerPlaceholderRoute)
                },
            )
        }
        composable<AiPlannerPlaceholderRoute> {
            AiPlannerPlaceholderScreen(
                onNavigateBack = { navController.navigateUp() },
            )
        }
        composable<ManualPlannerPlaceholderRoute> {
            ManualPlannerPlaceholderScreen(
                onNavigateBack = { navController.navigateUp() },
            )
        }
    }
}
