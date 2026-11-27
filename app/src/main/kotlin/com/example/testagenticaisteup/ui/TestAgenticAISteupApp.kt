package com.example.testagenticaisteup.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.testagenticaisteup.auth.AuthRoute
import com.example.testagenticaisteup.core.security.session.SessionEvent
import com.example.testagenticaisteup.core.ui.ObserveAsEvents
import com.example.testagenticaisteup.feature.home.navigation.HomeRoute
import com.example.testagenticaisteup.navigation.AppNavHost
import kotlinx.coroutines.flow.Flow

@Composable
fun TestAgenticAISteupApp(
    isLoggedIn: Boolean,
    sessionEvents: Flow<SessionEvent>,
    modifier: Modifier = Modifier,
    appState: TestAgenticAISteupAppState = rememberTestAgenticAISteupAppState(),
) {
    // Chosen once: later login/logout changes navigate explicitly instead of swapping the graph's start.
    val startDestination: Any = remember { if (isLoggedIn) HomeRoute else AuthRoute }

    ObserveAsEvents(sessionEvents) { event ->
        when (event) {
            SessionEvent.Expired -> appState.navigateToAuthClearingBackStack()
        }
    }

    if (appState.hasNavigationSuite) {
        val currentDestination = appState.currentDestination
        NavigationSuiteScaffold(
            modifier = modifier,
            navigationSuiteItems = {
                appState.topLevelDestinations.forEach { destination ->
                    item(
                        selected = appState.isSelected(currentDestination, destination),
                        onClick = { appState.navigateToTopLevelDestination(destination) },
                        icon = { Icon(imageVector = destination.icon, contentDescription = null) },
                        label = { Text(stringResource(destination.labelRes)) },
                    )
                }
            },
        ) {
            AppNavHost(appState = appState, startDestination = startDestination)
        }
    } else {
        AppNavHost(appState = appState, startDestination = startDestination, modifier = modifier)
    }
}
