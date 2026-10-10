package ru.dedmos.fitnesstracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import dagger.hilt.android.AndroidEntryPoint
import ru.dedmos.fitnesstracker.presentation.navigation.NavGraph
import ru.dedmos.fitnesstracker.presentation.ui.theme.FitnessTrackerTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessTrackerTheme(darkTheme = isSystemInDarkTheme()) {
                NavGraph()
            }
        }
    }
}