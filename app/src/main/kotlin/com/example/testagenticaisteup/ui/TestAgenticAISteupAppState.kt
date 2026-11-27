package com.example.testagenticaisteup.ui

import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import com.example.testagenticaisteup.auth.navigateToAuth
import com.example.testagenticaisteup.feature.home.navigation.navigateToHome
import com.example.testagenticaisteup.navigation.TopLevelDestination

@Composable
fun rememberTestAgenticAISteupAppState(
    navController: NavHostController = rememberNavController(),
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),
): TestAgenticAISteupAppState =
    remember(navController, windowAdaptiveInfo) {
        TestAgenticAISteupAppState(navController, windowAdaptiveInfo)
    }

/** UI-only app state: navigation, top-level destinations and window size. No business logic. */
@Stable
class TestAgenticAISteupAppState(
    val navController: NavHostController,
    val windowAdaptiveInfo: WindowAdaptiveInfo,
) {
    val topLevelDestinations: List<TopLevelDestination> = TopLevelDestination.entries

    /** The navigation suite is only useful with at least two top-level destinations. */
    val hasNavigationSuite: Boolean get() = topLevelDestinations.size > 1

    val currentDestination: NavDestination?
        @Composable get() {
            val entry by navController.currentBackStackEntryAsState()
            return entry?.destination
        }

    fun isSelected(destination: NavDestination?, topLevel: TopLevelDestination): Boolean =
        destination?.hierarchy?.any { it.hasRoute(topLevel.route) } == true

    fun navigateToTopLevelDestination(destination: TopLevelDestination) {
        val options =
            navOptions {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        when (destination) {
            TopLevelDestination.HOME -> navController.navigateToHome(options)
        }
    }

    /** Session expired / logged out: go to auth and drop the whole back stack. */
    fun navigateToAuthClearingBackStack() {
        navController.navigateToAuth(
            navOptions {
                popUpTo(navController.graph.id) { inclusive = true }
                launchSingleTop = true
            },
        )
    }
}
