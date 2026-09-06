package ru.dedmos.fitnesstracker.presentation.ActivityInfoScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.UseCases.AddActivityUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.GetActivityUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.SetCommetUseCase


@HiltViewModel(assistedFactory = ActivityInfoViewModel.Factory::class)
class ActivityInfoViewModel @AssistedInject constructor(
    private val getActivity: GetActivityUseCase,
    private val setCommet: SetCommetUseCase,

    @Assisted("activityId") private val activityId: Int
) : ViewModel() {
    private val _state = MutableStateFlow(State())
    val state = _state.asStateFlow()


    init{
        viewModelScope.launch {
            val activity = getActivity(activityId)
            _state.update {
                it.copy(
                    activity = activity,
                    comment = activity.comments
                )
            }
        }
    }


    fun inputComment(comments: String){
        _state.update {
            it.copy(comment= comments)
        }
    }
    fun back(onComplete: () -> Unit){
        viewModelScope.launch {
            val activity = _state.value.activity
            activity?.let {
                setCommet(_state.value.comment,activity.id)
            }

            onComplete()
        }
    }


    @AssistedFactory
    interface Factory{
        fun create(@Assisted("activityId") activityId: Int): ActivityInfoViewModel
    }
}





data class State(
    val activity: Activity? = null,
    val comment: String = ""
)