package com.example.testagenticaisteup.feature.home.presentation

internal sealed interface HomeUiAction {
    data object Refresh : HomeUiAction

    data object Retry : HomeUiAction
}
