package com.example.oblig2.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig2.R
import com.example.oblig2.model.ExerciseLogItem
import com.example.oblig2.model.ExerciseProgram
import com.example.oblig2.ui.components.DateSelector
import com.example.oblig2.ui.components.ProgramDropdown
import com.example.oblig2.ui.components.SaveSessionDialog
import com.example.oblig2.ui.components.SessionControlButtons
import com.example.oblig2.ui.components.TimeDisplay
import com.example.oblig2.utils.formatTime
import java.util.Date
import kotlinx.coroutines.delay

@Composable
fun ExerciseScreen(
    exercisePrograms: List<ExerciseProgram>,
    onSessionSaved: (ExerciseLogItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedDate by remember { mutableStateOf(Date()) }
    var selectedProgram by remember { mutableStateOf<ExerciseProgram?>(exercisePrograms.firstOrNull()) }
    var startTime by remember { mutableLongStateOf(0L) }
    var stopTime by remember { mutableLongStateOf(0L) }
    var elapsedTime by remember { mutableLongStateOf(0L) }
    var isRunning by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning, startTime) {
        while (isRunning) {
            elapsedTime = System.currentTimeMillis() - startTime
            delay(1000)
        }
    }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.exercise_screen_title),
            style = MaterialTheme.typography.headlineSmall
        )

        DateSelector(
            selectedDate = selectedDate,
            onDateSelected = { selectedDate = it },
            enabled = !isRunning
        )

        TimeDisplay(
            formattedTime = formatTime(elapsedTime)
        )

        ProgramDropdown(
            programs = exercisePrograms,
            selectedProgram = selectedProgram,
            onProgramSelected = { selectedProgram = it },
            enabled = !isRunning
        )

        SessionControlButtons(
            isRunning = isRunning,
            onStartClick = {
                startTime = System.currentTimeMillis()
                elapsedTime = 0L
                isRunning = true
            },
            onStopClick = {
                stopTime = System.currentTimeMillis()
                elapsedTime = stopTime - startTime
                isRunning = false
                showDialog = true
            }
        )

        Text(
            text = stringResource(R.string.exercises_in_program),
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(selectedProgram?.exercises ?: emptyList()) { exercise ->
                var expanded by remember { mutableStateOf(false) }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = !expanded }
                            .padding(12.dp)
                    ) {
                        Text(
                            text = exercise.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = exercise.description,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        if (expanded) {
                            Spacer(modifier = Modifier.height(8.dp))
                            exercise.sets.forEachIndexed { index, set ->
                                Text(
                                    text = stringResource(
                                        R.string.set_item,
                                        index + 1,
                                        set.value,
                                        set.valueType,
                                        set.weight
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDialog && selectedProgram != null) {
        SaveSessionDialog(
            onSave = {
                onSessionSaved(
                    ExerciseLogItem(
                        programName = selectedProgram!!.name,
                        exerciseType = selectedProgram!!.type,
                        date = selectedDate,
                        duration = elapsedTime
                    )
                )
                showDialog = false
            },
            onDismiss = {
                showDialog = false
            }
        )
    }
}