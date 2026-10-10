package ru.dedmos.fitnesstracker.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.usecase.session.LogoutUseCase
import ru.dedmos.fitnesstracker.domain.usecase.user.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.domain.usecase.user.UpdateProfileResult
import ru.dedmos.fitnesstracker.domain.usecase.user.UpdateProfileUseCase
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    getCurrentUser: GetCurrentUserUseCase,
    private val updateProfile: UpdateProfileUseCase,
    private val logout: LogoutUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getCurrentUser().collect { user ->
                if (user != null) {
                    _state.update {
                        it.copy(id = user.id, login = user.login, name = user.name)
                    }
                }
            }
        }
    }

    fun processCommand(command: ProfileCommand) {
        when (command) {
            is ProfileCommand.InputLogin -> _state.update {
                it.copy(login = command.login, isLoginTaken = false)
            }

            is ProfileCommand.InputName -> _state.update { it.copy(name = command.name) }

            is ProfileCommand.Save -> save(command.onSuccess)

            ProfileCommand.Logout -> viewModelScope.launch { logout() }
        }
    }

    private fun save(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val current = _state.value
            val result = updateProfile(current.id, current.login, current.name)
            when (result) {
                UpdateProfileResult.Success -> onSuccess()
                UpdateProfileResult.LoginTaken -> _state.update { it.copy(isLoginTaken = true) }
            }
        }
    }
}

sealed interface ProfileCommand {
    data class InputLogin(val login: String) : ProfileCommand
    data class InputName(val name: String) : ProfileCommand
    data class Save(val onSuccess: () -> Unit) : ProfileCommand
    data object Logout : ProfileCommand
}

data class ProfileState(
    val id: Int = 0,
    val login: String = "",
    val name: String = "",
    val isLoginTaken: Boolean = false
)
