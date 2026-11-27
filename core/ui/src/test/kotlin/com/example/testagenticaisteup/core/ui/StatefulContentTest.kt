package com.example.testagenticaisteup.core.ui

import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class StatefulContentTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun render(state: ContentState<String>) {
        composeRule.setContent {
            TestAgenticAISteupTheme {
                StatefulContent(
                    state = state,
                    onRetry = {},
                    loading = { Text(LOADING) },
                    error = { Text("$ERROR ${it.asString()}") },
                    empty = { Text(EMPTY) },
                    content = { Text("$CONTENT $it") },
                )
            }
        }
    }

    @Test
    fun `given Loading when rendered then loading slot shown`() {
        render(ContentState.Loading)
        composeRule.onNodeWithText(LOADING).assertIsDisplayed()
        composeRule.onNodeWithText(CONTENT, substring = true).assertDoesNotExist()
    }

    @Test
    fun `given Error when rendered then error slot shown with message`() {
        render(ContentState.Error(UiText.DynamicString("boom")))
        composeRule.onNodeWithText("$ERROR boom").assertIsDisplayed()
    }

    @Test
    fun `given Empty when rendered then empty slot shown`() {
        render(ContentState.Empty)
        composeRule.onNodeWithText(EMPTY).assertIsDisplayed()
    }

    @Test
    fun `given Success when rendered then content slot shown with data`() {
        render(ContentState.Success("data"))
        composeRule.onNodeWithText("$CONTENT data").assertIsDisplayed()
        composeRule.onNodeWithText(LOADING).assertDoesNotExist()
    }

    private companion object {
        const val LOADING = "loading-slot"
        const val ERROR = "error-slot"
        const val EMPTY = "empty-slot"
        const val CONTENT = "content-slot"
    }
}
