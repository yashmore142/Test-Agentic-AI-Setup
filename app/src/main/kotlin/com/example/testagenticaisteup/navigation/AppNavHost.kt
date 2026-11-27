package com.example.testagenticaisteup.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.navOptions
import com.example.testagenticaisteup.auth.AuthRoute
import com.example.testagenticaisteup.auth.authPlaceholderScreen
import com.example.testagenticaisteup.feature.home.navigation.homeScreen
import com.example.testagenticaisteup.feature.home.navigation.navigateToHome
import com.example.testagenticaisteup.ui.TestAgenticAISteupAppState

/** Single NavHost. Each feature contributes its screens through a `NavGraphBuilder` extension. */
@Composable
fun AppNavHost(
    appState: TestAgenticAISteupAppState,
    startDestination: Any,
    modifier: Modifier = Modifier,
) {
    val navController = appState.navController
    NavHost(navController = navController, startDestination = startDestination, modifier = modifier) {
        authPlaceholderScreen(
            onContinue = {
                navController.navigateToHome(navOptions { popUpTo<AuthRoute> { inclusive = true } })
            },
        )
        homeScreen()
    }
}
