package com.example.testagenticaisteup.feature.home.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import com.example.testagenticaisteup.feature.home.presentation.HomeRoute as HomeRouteScreen

/** Type-safe destination. (Aliased import: the stateful composable shares the `<Name>Route` naming.) */
@Serializable
data object HomeRoute

fun NavController.navigateToHome(navOptions: NavOptions? = null) = navigate(HomeRoute, navOptions)

fun NavGraphBuilder.homeScreen() {
    composable<HomeRoute> { HomeRouteScreen() }
}
