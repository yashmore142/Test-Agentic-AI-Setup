package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import com.example.testagenticaisteup.core.designsystem.R
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class AppPasswordFieldTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `given hidden password when toggle clicked then content description switches to hide`() {
        lateinit var show: String
        lateinit var hide: String
        composeRule.setContent {
            show = stringResource(R.string.designsystem_show_password)
            hide = stringResource(R.string.designsystem_hide_password)
            TestAgenticAISteupTheme {
                AppPasswordField(value = "secret", onValueChange = {}, label = "Password")
            }
        }

        composeRule.onNodeWithContentDescription(hide).assertDoesNotExist()
        composeRule.onNodeWithContentDescription(show).performClick()

        composeRule.onNodeWithContentDescription(hide).assertExists()
        composeRule.onNodeWithContentDescription(show).assertDoesNotExist()
    }
}
