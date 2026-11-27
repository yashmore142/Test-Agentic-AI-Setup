package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/** Modal bottom sheet. Show it conditionally from state; call [onDismiss] to update that state. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBottomSheet(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(),
    content: @Composable ColumnScope.() -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        modifier = modifier,
        sheetState = sheetState,
        content = content,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewLightDark
@Composable
private fun AppBottomSheetPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        AppBottomSheet(onDismiss = {}) {
            AppListItem(headline = "Share", leading = { Icon(AppIcons.Add, contentDescription = null) })
            AppListItem(
                headline = "Settings",
                modifier = Modifier.navigationBarsPadding(),
                leading = { Icon(AppIcons.Settings, contentDescription = null) },
            )
        }
    }
