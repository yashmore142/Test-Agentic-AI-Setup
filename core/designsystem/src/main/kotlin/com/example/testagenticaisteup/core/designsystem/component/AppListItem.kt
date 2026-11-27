package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

private const val SUPPORTING_MAX_LINES = 2

/** List row wrapping M3 [ListItem]. Semantics are merged so the row is announced as a single element. */
@Composable
fun AppListItem(
    headline: String,
    modifier: Modifier = Modifier,
    supporting: String? = null,
    overline: String? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    val interaction =
        if (onClick != null) {
            Modifier.clickable(role = Role.Button, onClick = onClick)
        } else {
            Modifier.semantics(mergeDescendants = true) {}
        }
    ListItem(
        headlineContent = { Text(text = headline, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        modifier = modifier.then(interaction),
        overlineContent = overline?.let { { Text(it) } },
        supportingContent =
            supporting?.let {
                { Text(text = it, maxLines = SUPPORTING_MAX_LINES, overflow = TextOverflow.Ellipsis) }
            },
        leadingContent = leading,
        trailingContent = trailing,
    )
}

@PreviewLightDark
@PreviewFontScale
@Composable
private fun AppListItemPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column {
            AppListItem(headline = "Headline only")
            AppListItem(
                headline = "Jane Doe",
                supporting = "Last seen 5 minutes ago — a longer supporting line that may wrap onto two lines",
                overline = "Contact",
                leading = { AppAvatar(imageUrl = null, name = "Jane Doe") },
                trailing = { Icon(AppIcons.MoreVert, contentDescription = null) },
                onClick = {},
            )
        }
    }
