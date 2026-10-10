package ru.dedmos.fitnesstracker.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.usecase.session.LoginResult
import ru.dedmos.fitnesstracker.domain.usecase.session.LoginUseCase
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val login: LoginUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun processCommand(command: LoginCommand) {
        when (command) {
            is LoginCommand.InputLogin -> _state.update {
                it.copy(login = command.login, isCredentialsCorrect = true)
            }

            is LoginCommand.InputPassword -> _state.update {
                it.copy(password = command.password, isCredentialsCorrect = true)
            }

            is LoginCommand.Submit -> submit(command.onSuccess)
        }
    }

    private fun submit(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val current = _state.value
            when (login(current.login, current.password)) {
                is LoginResult.Success -> onSuccess()
                LoginResult.InvalidCredentials -> _state.update {
                    it.copy(isCredentialsCorrect = false)
                }
            }
        }
    }
}

sealed interface LoginCommand {
    data class InputLogin(val login: String) : LoginCommand
    data class InputPassword(val password: String) : LoginCommand
    data class Submit(val onSuccess: () -> Unit) : LoginCommand
}

data class LoginState(
    val login: String = "",
    val password: String = "",
    val isCredentialsCorrect: Boolean = true
)
