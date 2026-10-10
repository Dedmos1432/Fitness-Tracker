package ru.dedmos.fitnesstracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.content.ContextCompat
import dagger.hilt.android.AndroidEntryPoint
import ru.dedmos.fitnesstracker.data.ActivityService
import ru.dedmos.fitnesstracker.data.DataStoreManager
import ru.dedmos.fitnesstracker.data.dataStore
import ru.dedmos.fitnesstracker.presentation.ActivityInfoScreen.InfoScreen
import ru.dedmos.fitnesstracker.presentation.LoginScreen
import ru.dedmos.fitnesstracker.presentation.MainScreen
import ru.dedmos.fitnesstracker.presentation.MapScreen
import ru.dedmos.fitnesstracker.presentation.RegistrationScreen
import ru.dedmos.fitnesstracker.presentation.StartScreen
import ru.dedmos.fitnesstracker.presentation.navigation.NavGraph
import ru.dedmos.fitnesstracker.presentation.ui.theme.FitnessTrackerTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessTrackerTheme {
                NavGraph()


            }
        }
    }
}
