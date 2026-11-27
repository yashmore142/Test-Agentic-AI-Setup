package com.example.testagenticaisteup.core.ui

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import com.google.common.truth.Truth.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ErrorContentTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `given resource message when rendered then message shown and retry fires`() {
        var retries = 0
        lateinit var message: String
        lateinit var retry: String
        composeRule.setContent {
            message = stringResource(R.string.error_no_internet)
            retry = stringResource(R.string.ui_retry)
            TestAgenticAISteupTheme {
                ErrorContent(message = UiText.StringResource(R.string.error_no_internet), onRetry = { retries++ })
            }
        }

        composeRule.onNodeWithText(message).assertIsDisplayed()
        composeRule.onNodeWithText(retry).performClick()

        assertThat(retries).isEqualTo(1)
    }

    @Test
    fun `given null onRetry when rendered then retry button is hidden`() {
        lateinit var retry: String
        composeRule.setContent {
            retry = stringResource(R.string.ui_retry)
            TestAgenticAISteupTheme {
                ErrorContent(message = UiText.DynamicString("Boom"), onRetry = null)
            }
        }

        composeRule.onNodeWithText("Boom").assertIsDisplayed()
        composeRule.onNodeWithText(retry).assertDoesNotExist()
    }
}
