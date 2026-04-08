package com.example.oblig2.model

import androidx.annotation.DrawableRes

data class Exercise(
    val name: String,
    val description: String,
    @DrawableRes
    val imageResId: Int,
    val sets: MutableList<ExerciseSet> = mutableListOf(),
    val type: ExerciseType = ExerciseType.STRENGTH
)

