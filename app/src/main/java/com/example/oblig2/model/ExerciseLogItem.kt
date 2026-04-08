package com.example.oblig2.model

import java.util.Date

data class ExerciseLogItem(
    val programName: String,
    val exerciseType: ExerciseType,
    val date: Date,
    val duration: Long,
)