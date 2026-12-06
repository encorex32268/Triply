package com.lihan.triply.feature.auth.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.lihan.triply.feature.auth.presentation.intro.IntroScreen
import com.lihan.triply.feature.auth.presentation.login.LoginRoot
import com.lihan.triply.feature.auth.presentation.register.RegisterRoot
import kotlinx.serialization.Serializable

@Serializable
data object AuthGraphRoute

@Serializable
data object IntroRoute

@Serializable
data object LoginRoute

@Serializable
data object RegisterRoute

fun NavGraphBuilder.authGraph(
    navController: NavController,
    onAuthSuccess: (String) -> Unit,
) {
    navigation<AuthGraphRoute>(startDestination = IntroRoute) {
        composable<IntroRoute> {
            IntroScreen(
                onNavigateToRegister = {
                    navController.navigate(RegisterRoute)
                },
                onNavigateToLogin = {
                    navController.navigate(LoginRoute)
                },
            )
        }
        composable<LoginRoute> {
            LoginRoot(
                onNavigateBack = { navController.navigateUp() },
                onNavigateToRegister = {
                    navController.navigate(RegisterRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
                onLoginSuccess = onAuthSuccess,
            )
        }
        composable<RegisterRoute> {
            RegisterRoot(
                onNavigateBack = { navController.navigateUp() },
                onNavigateToLogin = {
                    navController.navigate(LoginRoute) {
                        popUpTo<RegisterRoute> { inclusive = true }
                    }
                },
                onRegisterSuccess = onAuthSuccess,
            )
        }
    }
}
