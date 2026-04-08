package com.example.oblig2.model

data class ExerciseSet(
    val value: Int,
    val valueType: String = "reps",
    val weight: Float
)