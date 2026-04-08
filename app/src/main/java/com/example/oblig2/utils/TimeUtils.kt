package com.example.oblig2.utils

fun formatTime(time: Long): String {
    val hours = (time / 3_600_000).toInt()
    val minutes = ((time % 3_600_000) / 60_000).toInt()
    val seconds = ((time % 60_000) / 1_000).toInt()
    return String.format("%02d:%02d:%02d", hours, minutes, seconds)
}