package com.example.oblig2.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.oblig2.R

@Composable
fun TimeDisplay(
    formattedTime: String,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier,
        text = stringResource(R.string.elapsed_time_value, formattedTime),
        style = MaterialTheme.typography.titleMedium
    )
}