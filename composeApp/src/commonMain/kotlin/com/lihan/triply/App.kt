package com.lihan.triply

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.lihan.triply.core.designsystem.theme.TriplyTheme
import com.lihan.triply.feature.auth.presentation.navigation.AuthGraphRoute
import com.lihan.triply.feature.auth.presentation.navigation.authGraph

@Composable
@Preview
fun App() {
    TriplyTheme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = AuthGraphRoute,
        ) {
            authGraph(
                navController = navController,
                onAuthSuccess = { email ->
                    navController.navigate(HomePlaceholderRoute(email = email)) {
                        popUpTo<AuthGraphRoute> { inclusive = true }
                    }
                },
            )
            composable<HomePlaceholderRoute> { backStackEntry ->
                val route: HomePlaceholderRoute = backStackEntry.toRoute()
                HomePlaceholderScreen(email = route.email)
            }
        }
    }
}
