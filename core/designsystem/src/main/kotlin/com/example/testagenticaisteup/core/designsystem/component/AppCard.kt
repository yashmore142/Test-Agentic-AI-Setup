package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

enum class AppCardVariant { Filled, Elevated, Outlined }

/**
 * Card container. When [onClick] is non-null the whole card is clickable (Material applies `Role.Button`
 * and merges child semantics).
 *
 * @param contentPadding padding around [content]; defaults to `AppTheme.spacing.lg`.
 */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    variant: AppCardVariant = AppCardVariant.Filled,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(AppTheme.spacing.lg),
    content: @Composable ColumnScope.() -> Unit,
) {
    val inner: @Composable ColumnScope.() -> Unit = {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
    val elevated = CardDefaults.elevatedCardElevation(defaultElevation = AppTheme.elevation.low)
    when (variant) {
        AppCardVariant.Filled -> {
            if (onClick != null) {
                Card(onClick = onClick, modifier = modifier, content = inner)
            } else {
                Card(modifier = modifier, content = inner)
            }
        }

        AppCardVariant.Elevated -> {
            if (onClick != null) {
                ElevatedCard(onClick = onClick, modifier = modifier, elevation = elevated, content = inner)
            } else {
                ElevatedCard(modifier = modifier, elevation = elevated, content = inner)
            }
        }

        AppCardVariant.Outlined -> {
            if (onClick != null) {
                OutlinedCard(onClick = onClick, modifier = modifier, content = inner)
            } else {
                OutlinedCard(modifier = modifier, content = inner)
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun AppCardPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        ) {
            AppCardVariant.entries.forEach { variant ->
                AppCard(modifier = Modifier.fillMaxWidth(), variant = variant, onClick = {}) {
                    Text(text = "${variant.name} card", style = MaterialTheme.typography.titleMedium)
                    Text(text = "Supporting text", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
