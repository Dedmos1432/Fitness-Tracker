package ru.dedmos.fitnesstracker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import ru.dedmos.fitnesstracker.data.UserRepositoryImpl
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.UseCases.GetActivityUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.GetAllActivityUseCase
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val getAllActivity: GetAllActivityUseCase,

) : ViewModel()
{
    data class MainScreenState(
         val activities: List<Activity> = listOf()
    )


    private val _state = MutableStateFlow(MainScreenState())
    val state = _state.asStateFlow()

    init {

        getAllActivity(1)
            .onEach {activities ->
                _state.update {
                    it.copy(activities = activities)
                }
            }
            .launchIn(viewModelScope)
    }


}