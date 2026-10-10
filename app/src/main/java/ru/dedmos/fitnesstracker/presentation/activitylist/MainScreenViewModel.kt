package ru.dedmos.fitnesstracker.presentation.activitylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.usecase.activity.ObserveActivitiesUseCase
import ru.dedmos.fitnesstracker.domain.usecase.user.GetCurrentUserUseCase
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    observeActivities: ObserveActivitiesUseCase,
    getCurrentUser: GetCurrentUserUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MainScreenState())
    val state = _state.asStateFlow()

    init {
        getCurrentUser()
            .map { user -> user?.id }
            .distinctUntilChanged()
            .flatMapLatest { userId ->
                if (userId == null) flowOf(emptyList()) else observeActivities(userId)
            }
            .onEach { activities -> _state.update { it.copy(activities = activities) } }
            .launchIn(viewModelScope)
    }
}

data class MainScreenState(
    val activities: List<Activity> = emptyList()
)
