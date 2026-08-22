package ru.dedmos.fitnesstracker.presentation

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.maplibre.android.geometry.LatLng
import ru.dedmos.fitnesstracker.domain.UseCases.AddActivityUseCase
import javax.inject.Inject


@HiltViewModel
class MapScreenViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val addActivity: AddActivityUseCase
) : ViewModel() {



    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    private val _state = MutableStateFlow<State>(State())
    val state = _state.asStateFlow()


    init{


    }


    @SuppressLint("MissingPermission")
    private fun getCurrPosition(){
        fusedLocationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            null
        )
            .addOnSuccessListener {location->
                if(location!=null){
                    _state.update { prevState->
                            prevState.copy(
                                latitude = location.latitude,
                                longitude =location.longitude)

                    }
                }
            }

    }





    fun processCommands(command: MapCommands){

        when(command){
            MapCommands.Finish -> {

            }
            MapCommands.Pause -> {}
            MapCommands.StartActivity -> {}
            MapCommands.Back -> {

            }

            is MapCommands.SetCords -> {
                _state.update {prevState->
                    prevState.copy(latitude = command.lat, longitude = command.long)
                }

            }

            MapCommands.GetCurrentPosition -> {
                getCurrPosition()

            }
        }

    }
}


data class State(
    val latitude: Double= 0.0,
    val longitude: Double = 0.0
)


sealed interface MapCommands{
    data object StartActivity: MapCommands

    data class  SetCords(val lat: Double, val long: Double) : MapCommands
    data object Finish: MapCommands
    data object Pause: MapCommands

    data object GetCurrentPosition: MapCommands

    data object Back: MapCommands

}


sealed interface States{

    data class Initial(
        val currentLocation: LatLng? = null,
        val type: String = "велик") : States

    data class DoActivity(
        val path: List<Double>,
        val time: Long,
        val onPause: Boolean
    ) : States

    data object Finish: States
}

