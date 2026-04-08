package com.example.oblig2.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig2.R
import com.example.oblig2.ui.AppScreen

@Composable
fun HeaderButtons(
    selectedScreen: AppScreen,
    onScreenSelected: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = { onScreenSelected(AppScreen.HOME) },
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .testTag("home_nav_button")
        ) {
            Text(stringResource(R.string.home))
        }

        Button(
            onClick = { onScreenSelected(AppScreen.EXERCISE) },
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .testTag("exercise_nav_button")
        ) {
            Text(stringResource(R.string.start_session))
        }

        Button(
            onClick = { onScreenSelected(AppScreen.LOG) },
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .testTag("log_nav_button")
        ) {
            Text(stringResource(R.string.log))
        }
    }
}