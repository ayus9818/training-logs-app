package com.example.oblig2

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.oblig2.ui.theme.Oblig2Theme
import org.junit.Rule
import org.junit.Test

class ExerciseScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun clickingStart_disablesStart_and_enablesStop() {
        composeTestRule.setContent {
            Oblig2Theme {
                MyExerciseLogApp()
            }
        }

        composeTestRule.onNodeWithTag("exercise_nav_button").performClick()
        composeTestRule.onNodeWithTag("start_button").performClick()

        composeTestRule.onNodeWithTag("start_button").assertIsNotEnabled()
        composeTestRule.onNodeWithTag("stop_button").assertIsEnabled()
    }
}