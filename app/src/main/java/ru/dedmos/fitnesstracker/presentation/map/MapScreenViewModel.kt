package ru.dedmos.fitnesstracker.presentation.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.maplibre.android.geometry.LatLng
import ru.dedmos.fitnesstracker.data.location.TrackManager
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.domain.TrackPoint
import ru.dedmos.fitnesstracker.domain.location.ActivityTracker
import ru.dedmos.fitnesstracker.domain.usecase.activity.AddActivityUseCase
import ru.dedmos.fitnesstracker.domain.usecase.user.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.utils.DateFormatter
import javax.inject.Inject

@HiltViewModel
class MapScreenViewModel @Inject constructor(
    private val addActivity: AddActivityUseCase,
    getCurrentUser: GetCurrentUserUseCase,
    private val trackManager: TrackManager,
    private val activityTracker: ActivityTracker
) : ViewModel() {

    private val _state = MutableStateFlow<MapScreenState>(MapScreenState.Initial())
    val state: StateFlow<MapScreenState> = _state.asStateFlow()

    /** Текущий пользователь как состояние, а не `lateinit var` — экран не упадёт до загрузки. */
    private val currentUser = getCurrentUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), null)

    private var timerJob: Job? = null

    init {
        trackManager.trackPoints
            .onEach(::onTrackPoint)
            .launchIn(viewModelScope)
    }

    fun processCommand(command: MapCommand) {
        when (command) {
            MapCommand.StartActivity -> startActivity()
            MapCommand.Finish -> finishActivity()
            MapCommand.GetCurrentPosition -> viewModelScope.launch {
                activityTracker.currentPosition()?.let { point ->
                    onCurrentPosition(LatLng(point.latitude, point.longitude))
                }
            }

            is MapCommand.SelectActivityType -> updateInitialState { it.copy(type = command.type) }
            is MapCommand.SetCoordinates -> updateInitialState {
                it.copy(currentLocation = LatLng(command.lat, command.long))
            }
        }
    }

    private fun startActivity() {
        val current = _state.value
        if (current !is MapScreenState.Initial) return

        activityTracker.startTracking()
        _state.value = MapScreenState.DoActivity(
            startPoint = current.currentLocation,
            type = current.type,
            startTime = System.currentTimeMillis()
        )
        startTimer()
    }

    private fun finishActivity() {
        val current = _state.value
        if (current !is MapScreenState.DoActivity) return

        stopTimer()
        activityTracker.stopTracking()

        viewModelScope.launch {
            val userId = currentUser.filterNotNull().first().id
            addActivity(
                current.toActivity(
                    userId = userId,
                    finishTime = DateFormatter.formatCurrentDate(System.currentTimeMillis())
                )
            )
        }
    }

    private fun onTrackPoint(point: TrackPoint) {
        _state.update { previous ->
            if (previous !is MapScreenState.DoActivity) return@update previous

            val newPoint = LatLng(point.latitude, point.longitude)
            val segmentMeters = previous.path.lastOrNull()?.distanceTo(newPoint) ?: 0.0

            previous.copy(
                path = previous.path + newPoint,
                distance = previous.distance + segmentMeters / METERS_IN_KILOMETER
            )
        }
    }

    private fun onCurrentPosition(latLng: LatLng) {
        updateInitialState { it.copy(currentLocation = latLng) }
    }

    private inline fun updateInitialState(
        transform: (MapScreenState.Initial) -> MapScreenState.Initial
    ) {
        _state.update { previous ->
            if (previous is MapScreenState.Initial) transform(previous) else previous
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                _state.update { current ->
                    if (current is MapScreenState.DoActivity) {
                        current.copy(time = (System.currentTimeMillis() - current.startTime) / 1000L)
                    } else {
                        current
                    }
                }
                delay(TIMER_TICK_MS)
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    private companion object {
        const val STOP_TIMEOUT_MS = 5_000L
        const val TIMER_TICK_MS = 1_000L
        const val METERS_IN_KILOMETER = 1000.0
    }
}
