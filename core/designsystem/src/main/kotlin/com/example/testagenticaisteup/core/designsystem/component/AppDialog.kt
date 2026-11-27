package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/**
 * Confirmation dialog wrapping M3 [AlertDialog]. The dismiss button is shown only when [dismissText]
 * is non-null. Use [isDestructive] for irreversible actions (confirm rendered in the error color).
 */
@Composable
fun AppDialog(
    title: String,
    text: String,
    confirmText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    dismissText: String? = null,
    icon: ImageVector? = null,
    isDestructive: Boolean = false,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            AppButton(
                text = confirmText,
                onClick = onConfirm,
                variant = if (isDestructive) AppButtonVariant.Destructive else AppButtonVariant.Text,
            )
        },
        modifier = modifier,
        dismissButton =
            dismissText?.let {
                { AppButton(text = it, onClick = onDismiss, variant = AppButtonVariant.Text) }
            },
        icon = icon?.let { { Icon(it, contentDescription = null) } },
        title = { Text(title) },
        text = { Text(text) },
    )
}

@PreviewLightDark
@PreviewFontScale
@Composable
private fun AppDialogPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        AppDialog(
            title = "Delete item?",
            text = "This action cannot be undone.",
            confirmText = "Delete",
            onConfirm = {},
            onDismiss = {},
            dismissText = "Cancel",
            icon = AppIcons.Info,
            isDestructive = true,
        )
    }
