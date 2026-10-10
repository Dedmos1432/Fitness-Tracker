package ru.dedmos.fitnesstracker.presentation.activityinfo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.usecase.activity.GetActivityUseCase
import ru.dedmos.fitnesstracker.domain.usecase.activity.SetCommentUseCase

@HiltViewModel(assistedFactory = ActivityInfoViewModel.Factory::class)
class ActivityInfoViewModel @AssistedInject constructor(
    private val getActivity: GetActivityUseCase,
    private val setComment: SetCommentUseCase,
    @Assisted private val activityId: Int
) : ViewModel() {

    private val _state = MutableStateFlow(ActivityInfoState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val activity = getActivity(activityId)
            _state.update { it.copy(activity = activity, comment = activity?.comments.orEmpty()) }
        }
    }

    fun onCommentChange(comment: String) = _state.update { it.copy(comment = comment) }

    fun saveComment(onComplete: () -> Unit) {
        viewModelScope.launch {
            setComment(_state.value.comment, activityId)
            onComplete()
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(activityId: Int): ActivityInfoViewModel
    }
}

data class ActivityInfoState(
    val activity: Activity? = null,
    val comment: String = ""
)
