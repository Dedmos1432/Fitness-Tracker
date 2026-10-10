package ru.dedmos.fitnesstracker.presentation

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.maplibre.android.geometry.LatLng
import ru.dedmos.fitnesstracker.data.ActivityService
import ru.dedmos.fitnesstracker.data.TrackManager
import ru.dedmos.fitnesstracker.domain.UseCases.AddActivityUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.presentation.States.DoActivity
import ru.dedmos.fitnesstracker.presentation.States.Initial
import ru.dedmos.fitnesstracker.utils.DateFormatter
import javax.inject.Inject
import kotlin.math.abs


@HiltViewModel
class MapScreenViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val addActivity: AddActivityUseCase,
    private val getCurrentUser: GetCurrentUserUseCase
) : ViewModel() {
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    private val _state = MutableStateFlow<States>(Initial())
    val state = _state.asStateFlow()
    private var timerJob: Job? = null

    lateinit var user : User


    init {

        viewModelScope.launch {
            getCurrentUser().collect{
                if (it != null) {
                    user = it
                    Log.d("user", "${user.login} - ${user.id}")

                }
            }
        }


        TrackManager.trackFlow
            .onEach { point ->
                _state.update { prevState ->
                    if (prevState is DoActivity) {
                        val newPoint = LatLng(
                            point.latitude,
                            point.longitude
                        )
                        val segmentDistance = if (prevState.path.isNotEmpty()) {
                            prevState.path.last().distanceTo(newPoint)
                        } else {
                            0.0
                        }
                        val newDistance = prevState.distance + segmentDistance / 1000.0

                        val newPath = prevState.path.toMutableList().apply {
                            add(newPoint)
                        }
                        prevState.copy(
                            path = newPath,
                            distance = newDistance
                        )
                    } else {
                        prevState
                    }
                }
            }
            .launchIn(viewModelScope)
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
                        if(prevState is Initial){
                            prevState.copy(currentLocation = LatLng(location.latitude,location.longitude))
                        }else{
                            prevState
                        }


                    }
                }
            }

    }


    fun processCommands(command: MapCommands){
        when(command){
            MapCommands.Finish -> {
                if(_state.value is DoActivity){
                    stopTimer()
                    val intent = ActivityService.newIntent(context).apply {
                        putExtra(ActivityService.IS_TRACKING, false)
                    }
                    context.stopService(intent)
                    viewModelScope.launch {
                        val endTime = DateFormatter.formatCurrentDate(System.currentTimeMillis())
                        addActivity(
                            distant = (_state.value as DoActivity).distance,
                            timer = (_state.value as DoActivity).time,
                            start = DateFormatter.formatCurrentDate((_state.value as DoActivity).startTime),
                            finish = endTime,
                            createdAt = System.currentTimeMillis(),
                            type = (_state.value as DoActivity).type,
                            comments = "",
                            userId = user.id
                        )

                    }

                }


            }
            MapCommands.StartActivity -> {
                val currentState = _state.value

                if (currentState is Initial) {

                    val intent = ActivityService.newIntent(context).apply {
                        putExtra(
                            ActivityService.IS_TRACKING,
                            true
                        )
                    }
                    ContextCompat.startForegroundService(
                        context,
                        intent
                    )

                    _state.value = DoActivity(
                        path = mutableListOf(),
                        startPoint = currentState.currentLocation,
                        type = currentState.type,
                        startTime = System.currentTimeMillis()
                    )
                    startTimer()
                }


            }

            is MapCommands.SetCords -> {
                _state.update {prevState->
                    if(prevState is Initial){
                        prevState.copy(currentLocation = LatLng(command.lat,command.long)).also {
                            Log.d("cords","${prevState.currentLocation.longitude} - ${prevState.currentLocation.latitude}")
                        }
                    }else{
                        prevState
                    }

                }

            }

            MapCommands.GetCurrentPosition -> {
                getCurrPosition()

            }

            is MapCommands.SelectActivityType ->{
                _state.update {prevState->
                    if(prevState is Initial){
                        prevState.copy(type = command.type)
                    }
                    else{
                        prevState
                    }
                }
            }

        }

    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                _state.update { state ->
                    if (state is DoActivity) {
                        val elapsedSeconds = (System.currentTimeMillis() - state.startTime) / 1000L
                        Log.d("timer","${elapsedSeconds}")
                        state.copy(time = elapsedSeconds)
                    } else {
                        state
                    }
                }
                delay(1000L)
            }
        }
    }
    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }
}

sealed interface MapCommands{
    data object StartActivity: MapCommands

    data class  SetCords(val lat: Double, val long: Double) : MapCommands
    data object Finish: MapCommands

    data object GetCurrentPosition: MapCommands

    data class SelectActivityType(val type: ActivityType): MapCommands

}


sealed interface States{

    data class Initial(
        val currentLocation: LatLng = LatLng(0.0,0.0),
        val type: ActivityType = ActivityType.BICYCLE
    ) : States

    data class DoActivity(
        val path: MutableList<LatLng> = mutableListOf(),
        val time: Long = 0L,
        val startPoint: LatLng,
        val startTime: Long,
        val type: ActivityType = ActivityType.BICYCLE,
        val distance: Double = 0.0
    ) : States

    data object Finish: States
}

