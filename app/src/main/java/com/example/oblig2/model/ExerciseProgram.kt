package com.example.oblig2.model

data class ExerciseProgram(
    val name: String,
    val type: ExerciseType,
    val exercises: List<Exercise> = emptyList(),
    val completed: Boolean = false,
)