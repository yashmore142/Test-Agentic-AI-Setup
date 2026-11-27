package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsSelected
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
class AppSelectionControlsTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `given switch row when label clicked then switch toggles`() {
        val changes = mutableListOf<Boolean>()
        composeRule.setContent {
            TestAgenticAISteupTheme {
                var checked by remember { mutableStateOf(false) }
                AppSwitch(
                    checked = checked,
                    onCheckedChange = {
                        changes += it
                        checked = it
                    },
                    label = LABEL,
                )
            }
        }

        composeRule.onNodeWithText(LABEL).assertIsOff().performClick()

        composeRule.onNodeWithText(LABEL).assertIsOn()
        assertThat(changes).containsExactly(true)
    }

    @Test
    fun `given checked checkbox row when label clicked then checkbox unchecks`() {
        val changes = mutableListOf<Boolean>()
        composeRule.setContent {
            TestAgenticAISteupTheme {
                var checked by remember { mutableStateOf(true) }
                AppCheckbox(
                    checked = checked,
                    onCheckedChange = {
                        changes += it
                        checked = it
                    },
                    label = LABEL,
                )
            }
        }

        composeRule.onNodeWithText(LABEL).assertIsOn().performClick()

        composeRule.onNodeWithText(LABEL).assertIsOff()
        assertThat(changes).containsExactly(false)
    }

    @Test
    fun `given disabled switch row when clicked then callback does not fire`() {
        val changes = mutableListOf<Boolean>()
        composeRule.setContent {
            TestAgenticAISteupTheme {
                AppSwitch(checked = false, onCheckedChange = { changes += it }, label = LABEL, enabled = false)
            }
        }

        composeRule.onNodeWithText(LABEL).performClick()

        assertThat(changes).isEmpty()
    }

    @Test
    fun `given radio row when clicked then onClick fires and row is selected`() {
        composeRule.setContent {
            TestAgenticAISteupTheme {
                var selected by remember { mutableStateOf(false) }
                AppRadioButton(selected = selected, onClick = { selected = true }, label = LABEL)
            }
        }

        composeRule.onNodeWithText(LABEL).performClick()

        composeRule.onNodeWithText(LABEL).assertIsSelected()
    }

    private companion object {
        const val LABEL = "Notifications"
    }
}
