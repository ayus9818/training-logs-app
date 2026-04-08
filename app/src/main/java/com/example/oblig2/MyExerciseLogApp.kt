package com.example.oblig2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.oblig2.data.DataSource
import com.example.oblig2.model.ExerciseLogItem
import com.example.oblig2.ui.AppScreen
import com.example.oblig2.ui.components.HeaderButtons
import com.example.oblig2.ui.screens.ExerciseLogScreen
import com.example.oblig2.ui.screens.ExerciseScreen
import com.example.oblig2.ui.screens.HomeScreen

@Composable
fun MyExerciseLogApp(
    modifier: Modifier = Modifier
) {
    var selectedScreen by remember { mutableStateOf(AppScreen.HOME) }
    val dataSource = remember { DataSource() }
    val trainingLog = remember {
        mutableStateListOf<ExerciseLogItem>().apply {
            addAll(dataSource.trainingLog)
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalDivider()

        HeaderButtons(
            modifier = Modifier.padding(8.dp),
            selectedScreen = selectedScreen,
            onScreenSelected = { selectedScreen = it }
        )

        HorizontalDivider()

        when (selectedScreen) {
            AppScreen.HOME -> HomeScreen(
                modifier = Modifier.fillMaxSize()
            )

            AppScreen.EXERCISE -> ExerciseScreen(
                modifier = Modifier.fillMaxSize(),
                exercisePrograms = dataSource.exercisePrograms,
                onSessionSaved = { newLogItem ->
                    trainingLog.add(0, newLogItem)
                    dataSource.trainingLog.add(0, newLogItem)
                }
            )

            AppScreen.LOG -> ExerciseLogScreen(
                modifier = Modifier.fillMaxSize(),
                trainingLog = trainingLog
            )
        }
    }
}