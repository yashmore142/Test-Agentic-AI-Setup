package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class AppTextFieldTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `given error when rendered then error text is visible and exposed as semantics error`() {
        composeRule.setContent {
            TestAgenticAISteupTheme {
                AppTextField(value = "bad@", onValueChange = {}, label = "Email", error = ERROR)
            }
        }

        composeRule.onNodeWithText(ERROR, useUnmergedTree = true).assertIsDisplayed()
        composeRule.onNode(SemanticsMatcher.expectValue(SemanticsProperties.Error, ERROR)).assertExists()
    }

    @Test
    fun `given no error when rendered then error text is absent`() {
        composeRule.setContent {
            TestAgenticAISteupTheme {
                AppTextField(value = "ok@example.com", onValueChange = {}, label = "Email")
            }
        }

        composeRule.onNodeWithText(ERROR, useUnmergedTree = true).assertDoesNotExist()
        composeRule.onNode(SemanticsMatcher.keyIsDefined(SemanticsProperties.Error)).assertDoesNotExist()
    }

    private companion object {
        const val ERROR = "Enter a valid email"
    }
}
