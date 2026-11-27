package com.example.testagenticaisteup.feature.home.presentation

import com.example.testagenticaisteup.core.ui.UiText

internal sealed interface HomeUiEffect {
    /** Refresh failed while content is visible — keep the content, tell the user. */
    data class ShowSnackbar(val message: UiText) : HomeUiEffect
}
