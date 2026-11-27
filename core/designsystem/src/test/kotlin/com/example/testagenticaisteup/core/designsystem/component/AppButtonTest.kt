package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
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
class AppButtonTest {

    @get:Rule
    val composeRule = createComposeRule()

    private var clicks = 0

    private fun setButton(enabled: Boolean = true, isLoading: Boolean = false) {
        composeRule.setContent {
            TestAgenticAISteupTheme {
                AppButton(text = LABEL, onClick = { clicks++ }, enabled = enabled, isLoading = isLoading)
            }
        }
    }

    @Test
    fun `given enabled button when clicked then onClick fires`() {
        setButton()

        composeRule.onNodeWithText(LABEL).assertIsEnabled().performClick()

        assertThat(clicks).isEqualTo(1)
    }

    @Test
    fun `given disabled button when clicked then onClick does not fire`() {
        setButton(enabled = false)

        composeRule.onNodeWithText(LABEL).assertIsNotEnabled().performClick()

        assertThat(clicks).isEqualTo(0)
    }

    @Test
    fun `given loading button when clicked then onClick does not fire`() {
        setButton(isLoading = true)

        composeRule.onNodeWithText(LABEL).assertIsNotEnabled().performClick()

        assertThat(clicks).isEqualTo(0)
    }

    private companion object {
        const val LABEL = "Submit"
    }
}
