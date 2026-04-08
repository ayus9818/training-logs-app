package com.example.oblig2.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.oblig2.R
import com.example.oblig2.model.ExerciseProgram

@Composable
fun ProgramDropdown(
    programs: List<ExerciseProgram>,
    selectedProgram: ExerciseProgram?,
    onProgramSelected: (ExerciseProgram) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxWidth()) {
        Button(
            onClick = { expanded = true },
            enabled = enabled,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = selectedProgram?.name ?: stringResource(R.string.choose_program)
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            programs.forEach { program ->
                DropdownMenuItem(
                    text = { Text(program.name) },
                    onClick = {
                        onProgramSelected(program)
                        expanded = false
                    }
                )
            }
        }
    }
}