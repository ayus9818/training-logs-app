package com.example.oblig2

import com.example.oblig2.utils.formatTime
import org.junit.Assert.assertEquals
import org.junit.Test

class TimeUtilsTest {

    @Test
    fun formatTime_returnsCorrectHoursMinutesSeconds() {
        val result = formatTime(3_726_000)
        assertEquals("01:02:06", result)
    }

    @Test
    fun formatTime_returnsZeroForZeroMilliseconds() {
        val result = formatTime(0)
        assertEquals("00:00:00", result)
    }
}