package com.example.oblig2

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.oblig2.ui.theme.Oblig2Theme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExerciseLogFlowTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun stopAndSave_addsSessionToLogScreen() {
        composeTestRule.setContent {
            Oblig2Theme {
                MyExerciseLogApp()
            }
        }

        composeTestRule.onNodeWithTag("exercise_nav_button").performClick()
        composeTestRule.onNodeWithTag("start_button").performClick()
        composeTestRule.onNodeWithTag("stop_button").performClick()
        composeTestRule.onNodeWithTag("save_session_button").performClick()
        composeTestRule.onNodeWithTag("log_nav_button").performClick()

        composeTestRule
            .onAllNodesWithText("Styrketrening fullkropp", substring = true)
            .assertCountEquals(2)
    }
}