package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

private val DefaultAvatarSize = 40.dp
private val LargeAvatarThreshold = 48.dp
private const val MAX_INITIALS = 2

/**
 * Circular avatar. Shows [imageUrl] when available, otherwise (and while loading / on error) the initials
 * of [name]. Announced to accessibility services as [name].
 */
@Composable
fun AppAvatar(
    imageUrl: String?,
    name: String,
    modifier: Modifier = Modifier,
    size: Dp = DefaultAvatarSize,
) {
    val initials = remember(name) { initialsOf(name) }
    val fallback: @Composable () -> Unit = { AvatarInitials(initials = initials, size = size) }
    Box(
        modifier =
            modifier
                .size(size)
                .clip(CircleShape)
                .semantics(mergeDescendants = true) { contentDescription = name },
        contentAlignment = Alignment.Center,
    ) {
        if (imageUrl.isNullOrBlank()) {
            fallback()
        } else {
            AppAsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                placeholder = fallback,
                error = fallback,
            )
        }
    }
}

@Composable
private fun AvatarInitials(initials: String, size: Dp, modifier: Modifier = Modifier) {
    Box(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initials,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            style =
                if (size >= LargeAvatarThreshold) {
                    MaterialTheme.typography.titleLarge
                } else {
                    MaterialTheme.typography.labelLarge
                },
            maxLines = 1,
        )
    }
}

internal fun initialsOf(name: String): String =
    name.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .take(MAX_INITIALS)
        .joinToString(separator = "") { it.first().uppercase() }

@PreviewLightDark
@Composable
private fun AppAvatarPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            AppAvatar(imageUrl = null, name = "Jane Doe")
            AppAvatar(imageUrl = null, name = "alex", size = 56.dp)
            AppAvatar(imageUrl = "https://example.com/avatar.png", name = "Sam Lee")
        }
    }
