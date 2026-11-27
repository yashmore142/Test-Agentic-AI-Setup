package com.example.testagenticaisteup.core.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.component.AppLoadingIndicator
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/** Centered loader. Pass `Modifier.fillMaxSize()` (plus scaffold padding) for a full-screen state. */
@Composable
fun LoadingContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        AppLoadingIndicator()
    }
}

@PreviewLightDark
@Composable
private fun LoadingContentPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        LoadingContent(Modifier.fillMaxSize())
    }
