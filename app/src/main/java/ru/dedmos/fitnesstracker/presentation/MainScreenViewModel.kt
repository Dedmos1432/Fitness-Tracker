package ru.dedmos.fitnesstracker.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.UseCases.GetAllActivityUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.domain.User
import javax.inject.Inject


@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val getAllActivity: GetAllActivityUseCase,
    private val getCurrentUser: GetCurrentUserUseCase

) : ViewModel()
{
    data class MainScreenState(
         val activities: List<Activity> = listOf()
    )


    private val _state = MutableStateFlow(MainScreenState())
    val state = _state.asStateFlow()
    lateinit var user : User

    init {
        viewModelScope.launch {
            getCurrentUser().collect{
                if (it != null) {
                    user = it
                    Log.d("user", "${user.login} - ${user.id}")
                    getAllActivity(user.id)
                        .onEach {activities ->
                            _state.update {
                                it.copy(activities = activities)
                            }
                        }.collect()
                }
            }

        }


    }


}