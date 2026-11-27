package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/**
 * Screen scaffold. Edge-to-edge: system-bar insets are consumed by the bars and passed to [content] as
 * [PaddingValues] — always apply them (e.g. `Modifier.padding(innerPadding)` or as `contentPadding`).
 */
@Composable
fun AppScaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    floatingActionButton: @Composable () -> Unit = {},
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = floatingActionButton,
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = contentWindowInsets,
        content = content,
    )
}

@PreviewLightDark
@Composable
private fun AppScaffoldPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        AppScaffold(
            topBar = { AppTopBar(title = "Screen title") },
            floatingActionButton = {
                FloatingActionButton(onClick = {}) { Icon(AppIcons.Add, contentDescription = "Add") }
            },
        ) { innerPadding ->
            Text(text = "Content", modifier = Modifier.padding(innerPadding).padding(AppTheme.spacing.lg))
        }
    }
