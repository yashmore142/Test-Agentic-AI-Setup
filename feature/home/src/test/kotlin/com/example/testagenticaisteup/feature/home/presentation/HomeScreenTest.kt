package com.example.testagenticaisteup.feature.home.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import com.example.testagenticaisteup.core.ui.UiText
import com.example.testagenticaisteup.feature.home.testArticle
import com.google.common.truth.Truth.assertThat
import kotlinx.collections.immutable.persistentListOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class HomeScreenTest {
    @get:Rule val composeRule = createComposeRule()

    private val actions = mutableListOf<HomeUiAction>()

    private fun setContent(state: HomeUiState) =
        composeRule.setContent {
            TestAgenticAISteupTheme(dynamicColor = false) {
                HomeScreen(uiState = state, onAction = { actions += it })
            }
        }

    @Test
    fun `given articles when rendered then titles are shown`() {
        setContent(
            HomeUiState(
                articles = persistentListOf(testArticle("1", title = "First"), testArticle("2", title = "Second")),
            ),
        )

        composeRule.onNodeWithText("Home").assertIsDisplayed()
        composeRule.onNodeWithText("First").assertIsDisplayed()
        composeRule.onNodeWithText("Second").assertIsDisplayed()
    }

    @Test
    fun `given error when retry clicked then Retry action sent`() {
        setContent(HomeUiState(errorMessage = UiText.DynamicString("Offline")))

        composeRule.onNodeWithText("Offline").assertIsDisplayed()
        composeRule.onNodeWithText("Retry").performClick()

        assertThat(actions).containsExactly(HomeUiAction.Retry)
    }

    @Test
    fun `given no articles and not loading when rendered then empty state shown`() {
        setContent(HomeUiState())

        composeRule.onNodeWithText("No articles yet").assertIsDisplayed()
    }
}
