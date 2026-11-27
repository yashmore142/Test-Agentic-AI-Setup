package com.example.testagenticaisteup.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.testagenticaisteup.R
import com.example.testagenticaisteup.core.designsystem.component.AppButton
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import kotlinx.serialization.Serializable

/** Placeholder until `feature:auth` exists. Shown when logged out and after `SessionEvent.Expired`. */
@Serializable
data object AuthRoute

fun NavController.navigateToAuth(navOptions: NavOptions? = null) = navigate(AuthRoute, navOptions)

fun NavGraphBuilder.authPlaceholderScreen(onContinue: () -> Unit) {
    composable<AuthRoute> { AuthPlaceholderScreen(onContinue = onContinue) }
}

@Composable
internal fun AuthPlaceholderScreen(onContinue: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(AppTheme.spacing.xl),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.lg, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = stringResource(R.string.auth_placeholder_title), style = MaterialTheme.typography.headlineSmall)
        Text(
            text = stringResource(R.string.auth_placeholder_message),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
        )
        AppButton(text = stringResource(R.string.auth_placeholder_continue), onClick = onContinue)
    }
}

@PreviewLightDark
@Composable
private fun AuthPlaceholderScreenPreview() =
    TestAgenticAISteupTheme {
        AuthPlaceholderScreen(onContinue = {})
    }
