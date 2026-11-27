package com.example.testagenticaisteup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import com.example.testagenticaisteup.core.model.ThemeMode
import com.example.testagenticaisteup.ui.TestAgenticAISteupApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: MainActivityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        // Keep the splash until the session (and theme) are known, so we never flash the wrong start screen.
        splashScreen.setKeepOnScreenCondition { viewModel.uiState.value is MainActivityUiState.Loading }
        enableEdgeToEdge()

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val state = uiState as? MainActivityUiState.Success
            if (state != null) {
                TestAgenticAISteupTheme(darkTheme = state.themeMode.isDark()) {
                    TestAgenticAISteupApp(
                        isLoggedIn = state.isLoggedIn,
                        sessionEvents = viewModel.sessionEvents,
                    )
                }
            }
        }
    }
}

@Composable
private fun ThemeMode.isDark(): Boolean =
    when (this) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
