package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.R
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

private const val DEFAULT_MAX_BADGE_COUNT = 99

/**
 * Notification badge. With [count] null it renders a small dot; otherwise the number, capped at
 * "[maxCount]+". Use inside M3 `BadgedBox` and describe the count in the anchor's semantics.
 */
@Composable
fun AppBadge(
    modifier: Modifier = Modifier,
    count: Int? = null,
    maxCount: Int = DEFAULT_MAX_BADGE_COUNT,
) {
    if (count == null) {
        Badge(modifier = modifier)
    } else {
        Badge(modifier = modifier) {
            Text(
                text =
                    if (count > maxCount) {
                        stringResource(R.string.designsystem_badge_overflow, maxCount)
                    } else {
                        count.toString()
                    },
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun AppBadgePreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xl)) {
            BadgedBox(badge = { AppBadge() }) { Icon(AppIcons.Notifications, contentDescription = null) }
            BadgedBox(badge = { AppBadge(count = 7) }) { Icon(AppIcons.Notifications, contentDescription = null) }
            BadgedBox(badge = { AppBadge(count = 250) }) { Icon(AppIcons.Notifications, contentDescription = null) }
        }
    }
