package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/** Action (assist) chip. Material enforces the 48 dp touch target. */
@Composable
fun AppChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
) {
    AssistChip(
        onClick = onClick,
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        leadingIcon =
            leadingIcon?.let {
                { Icon(it, contentDescription = null, modifier = Modifier.size(AssistChipDefaults.IconSize)) }
            },
    )
}

/** Selectable filter chip. Shows a check mark when [selected] and no [leadingIcon] is given. */
@Composable
fun AppFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val icon = leadingIcon ?: if (selected) AppIcons.Check else null
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        leadingIcon =
            icon?.let {
                { Icon(it, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) }
            },
    )
}

@PreviewLightDark
@Composable
private fun AppChipPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            AppChip(label = "Assist", onClick = {}, leadingIcon = AppIcons.Add)
            AppFilterChip(label = "Selected", selected = true, onClick = {})
            AppFilterChip(label = "Unselected", selected = false, onClick = {})
        }
    }
