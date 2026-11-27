package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.testagenticaisteup.core.designsystem.R
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

enum class AppButtonVariant { Primary, Secondary, Outlined, Text, Destructive }

/** Visual size. The touch target is always at least 48 dp (Material enforces it for every size). */
enum class AppButtonSize(internal val minHeight: Dp, internal val iconSize: Dp) {
    Small(minHeight = 40.dp, iconSize = 16.dp),
    Medium(minHeight = 48.dp, iconSize = 18.dp),
    Large(minHeight = 56.dp, iconSize = 20.dp),
}

private val ProgressStrokeWidth = 2.dp

/**
 * App button. While [isLoading] the button is disabled and shows a progress indicator; the label stays
 * in the semantics tree (invisible) so the width doesn't jump and screen readers still announce it.
 */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Primary,
    size: AppButtonSize = AppButtonSize.Medium,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: ImageVector? = null,
) {
    val loadingDescription = stringResource(R.string.designsystem_loading)
    val isEnabled = enabled && !isLoading
    val buttonModifier =
        modifier
            .heightIn(min = size.minHeight)
            .semantics { if (isLoading) stateDescription = loadingDescription }
    val contentPadding = PaddingValues(horizontal = size.horizontalPadding(), vertical = AppTheme.spacing.sm)
    val textStyle = size.textStyle()

    val content: @Composable RowScope.() -> Unit = {
        Box(contentAlignment = Alignment.Center) {
            Row(
                modifier = Modifier.alpha(if (isLoading) 0f else 1f),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) {
                    Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(size.iconSize))
                    Spacer(Modifier.width(AppTheme.spacing.sm))
                }
                Text(
                    text = text,
                    style = textStyle,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(size.iconSize),
                    strokeWidth = ProgressStrokeWidth,
                    color = LocalContentColor.current,
                )
            }
        }
    }

    when (variant) {
        AppButtonVariant.Primary -> {
            Button(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = isEnabled,
                contentPadding = contentPadding,
                content = content,
            )
        }

        AppButtonVariant.Secondary -> {
            FilledTonalButton(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = isEnabled,
                contentPadding = contentPadding,
                content = content,
            )
        }

        AppButtonVariant.Outlined -> {
            OutlinedButton(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = isEnabled,
                contentPadding = contentPadding,
                content = content,
            )
        }

        AppButtonVariant.Text -> {
            TextButton(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = isEnabled,
                contentPadding = contentPadding,
                content = content,
            )
        }

        AppButtonVariant.Destructive -> {
            Button(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = isEnabled,
                contentPadding = contentPadding,
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                    ),
                content = content,
            )
        }
    }
}

@Composable
private fun AppButtonSize.horizontalPadding(): Dp =
    when (this) {
        AppButtonSize.Small -> AppTheme.spacing.md
        AppButtonSize.Medium -> AppTheme.spacing.xl
        AppButtonSize.Large -> AppTheme.spacing.xxl
    }

@Composable
private fun AppButtonSize.textStyle(): TextStyle =
    when (this) {
        AppButtonSize.Small -> MaterialTheme.typography.labelMedium
        AppButtonSize.Medium -> MaterialTheme.typography.labelLarge
        AppButtonSize.Large -> MaterialTheme.typography.titleMedium
    }

@PreviewLightDark
@Composable
private fun AppButtonVariantsPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            AppButtonVariant.entries.forEach { AppButton(text = it.name, onClick = {}, variant = it) }
            AppButton(text = "With icon", onClick = {}, leadingIcon = AppIcons.Add)
            AppButton(text = "Disabled", onClick = {}, enabled = false)
            AppButton(text = "Loading", onClick = {}, isLoading = true)
        }
    }

@PreviewLightDark
@PreviewFontScale
@Composable
private fun AppButtonSizesPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            AppButtonSize.entries.forEach { AppButton(text = "Size ${it.name}", onClick = {}, size = it) }
        }
    }
