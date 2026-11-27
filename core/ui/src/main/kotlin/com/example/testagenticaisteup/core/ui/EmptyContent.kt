package com.example.testagenticaisteup.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.component.AppButton
import com.example.testagenticaisteup.core.designsystem.component.AppButtonVariant
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/** Empty state with optional [message] and [action] slot (e.g. an `AppButton`). */
@Composable
fun EmptyContent(
    title: String,
    message: String?,
    modifier: Modifier = Modifier,
    icon: ImageVector = AppIcons.Inbox,
    action: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier.padding(AppTheme.spacing.xl),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(AppTheme.spacing.xxxl),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { heading() },
        )
        if (message != null) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
        action?.invoke()
    }
}

@PreviewLightDark
@PreviewFontScale
@Composable
private fun EmptyContentPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        EmptyContent(
            title = "No messages yet",
            message = "When someone writes to you, it shows up here.",
            modifier = Modifier.fillMaxSize(),
            action = { AppButton(text = "Start a chat", onClick = {}, variant = AppButtonVariant.Secondary) },
        )
    }
