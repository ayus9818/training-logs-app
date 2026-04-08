package com.example.oblig2.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.oblig2.R

@Composable
fun SessionControlButtons(
    isRunning: Boolean,
    onStartClick: () -> Unit,
    onStopClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = onStartClick,
            enabled = !isRunning,
            modifier = Modifier.testTag("start_button")
        ) {
            Text(stringResource(R.string.start))
        }

        Button(
            onClick = onStopClick,
            enabled = isRunning,
            modifier = Modifier.testTag("stop_button")
        ) {
            Text(stringResource(R.string.stop))
        }
    }
}