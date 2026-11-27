package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

enum class AppIconButtonVariant { Standard, Filled, Tonal, Outlined }

/**
 * Icon-only button. [contentDescription] is required (pass a `stringResource`) because the button has no
 * visible label. Material enforces the 48 dp minimum touch target.
 */
@Composable
fun AppIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppIconButtonVariant = AppIconButtonVariant.Standard,
    enabled: Boolean = true,
) {
    val iconContent: @Composable () -> Unit = { Icon(imageVector = icon, contentDescription = contentDescription) }
    when (variant) {
        AppIconButtonVariant.Standard -> {
            IconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }

        AppIconButtonVariant.Filled -> {
            FilledIconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }

        AppIconButtonVariant.Tonal -> {
            FilledTonalIconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }

        AppIconButtonVariant.Outlined -> {
            OutlinedIconButton(onClick = onClick, modifier = modifier, enabled = enabled, content = iconContent)
        }
    }
}

@PreviewLightDark
@Composable
private fun AppIconButtonPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            AppIconButtonVariant.entries.forEach {
                AppIconButton(icon = AppIcons.Favorite, contentDescription = it.name, onClick = {}, variant = it)
            }
        }
    }
