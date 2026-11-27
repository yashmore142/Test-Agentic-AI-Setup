package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

private val MinRowHeight = 48.dp

/** Switch with label. The whole row is toggleable (`Role.Switch`); the switch itself is not focusable. */
@Composable
fun AppSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    SelectionRow(
        label = label,
        enabled = enabled,
        modifier =
            modifier.toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange,
            ),
        labelFirst = true,
    ) {
        Switch(checked = checked, onCheckedChange = null, enabled = enabled)
    }
}

/** Checkbox with label. The whole row is toggleable (`Role.Checkbox`). */
@Composable
fun AppCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    SelectionRow(
        label = label,
        enabled = enabled,
        modifier =
            modifier.toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Checkbox,
                onValueChange = onCheckedChange,
            ),
        labelFirst = false,
    ) {
        Checkbox(checked = checked, onCheckedChange = null, enabled = enabled)
    }
}

/**
 * Radio button with label. The whole row is selectable (`Role.RadioButton`). Wrap a group in a parent
 * with `Modifier.selectableGroup()`.
 */
@Composable
fun AppRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    SelectionRow(
        label = label,
        enabled = enabled,
        modifier =
            modifier.selectable(
                selected = selected,
                enabled = enabled,
                role = Role.RadioButton,
                onClick = onClick,
            ),
        labelFirst = false,
    ) {
        RadioButton(selected = selected, onClick = null, enabled = enabled)
    }
}

@Composable
private fun SelectionRow(
    label: String,
    enabled: Boolean,
    labelFirst: Boolean,
    modifier: Modifier = Modifier,
    control: @Composable () -> Unit,
) {
    Row(
        modifier =
            modifier
                .heightIn(min = MinRowHeight)
                .padding(horizontal = AppTheme.spacing.lg, vertical = AppTheme.spacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        // The control slot is emitted exactly once so its internal state survives (compose:content-slot-reused).
        if (labelFirst) SelectionLabel(label, enabled)
        control()
        if (!labelFirst) SelectionLabel(label, enabled)
    }
}

@Composable
private fun RowScope.SelectionLabel(label: String, enabled: Boolean) {
    Text(
        text = label,
        modifier = Modifier.weight(1f),
        style = MaterialTheme.typography.bodyLarge,
        color =
            if (enabled) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = DISABLED_CONTENT_ALPHA)
            },
    )
}

private const val DISABLED_CONTENT_ALPHA = 0.38f

@PreviewLightDark
@PreviewFontScale
@Composable
private fun AppSelectionControlsPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column {
            AppSwitch(checked = true, onCheckedChange = {}, label = "Notifications")
            AppSwitch(checked = false, onCheckedChange = {}, label = "Disabled switch", enabled = false)
            AppCheckbox(checked = true, onCheckedChange = {}, label = "Accept terms")
            AppCheckbox(checked = false, onCheckedChange = {}, label = "Subscribe")
            AppRadioButton(selected = true, onClick = {}, label = "Option A")
            AppRadioButton(selected = false, onClick = {}, label = "Option B")
        }
    }
