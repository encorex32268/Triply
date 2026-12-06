package com.lihan.triply

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import com.lihan.triply.core.domain.session.SessionRepository
import com.lihan.triply.feature.auth.presentation.navigation.AuthGraphRoute
import com.lihan.triply.feature.auth.presentation.navigation.authGraph
import com.lihan.triply.feature.trips.presentation.navigation.TripsGraphRoute
import com.lihan.triply.feature.trips.presentation.navigation.tripsGraph
import org.koin.compose.koinInject

@Composable
fun App(
    sessionRepository: SessionRepository = koinInject(),
) {
    TriplyTheme {
        var startDestination by remember { mutableStateOf<Any?>(null) }

        LaunchedEffect(sessionRepository) {
            val activeSession = sessionRepository.getActiveSession()
            startDestination = if (activeSession != null) TripsGraphRoute else AuthGraphRoute
        }

        val resolvedStart = startDestination
        if (resolvedStart == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(TriplyTheme.colors.canvas),
            )
            return@TriplyTheme
        }

        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = resolvedStart,
        ) {
            authGraph(
                navController = navController,
                onAuthSuccess = {
                    navController.navigate(TripsGraphRoute) {
                        popUpTo<AuthGraphRoute> { inclusive = true }
                    }
                },
            )
            tripsGraph(
                navController = navController,
                onLoggedOut = {
                    navController.navigate(AuthGraphRoute) {
                        popUpTo<TripsGraphRoute> { inclusive = true }
                    }
                },
            )
        }
    }
}
