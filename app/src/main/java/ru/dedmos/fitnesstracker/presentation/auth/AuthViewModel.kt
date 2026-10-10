package ru.dedmos.fitnesstracker.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.dedmos.fitnesstracker.domain.SessionRepository
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    sessionRepository: SessionRepository
) : ViewModel() {

    val currentLogin: StateFlow<String?> = sessionRepository.currentLogin
        .map { it?.takeIf { login -> login.isNotBlank() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = null
        )
}
