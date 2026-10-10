package ru.dedmos.fitnesstracker.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.usecase.session.LoginUseCase
import ru.dedmos.fitnesstracker.domain.usecase.user.RegisterUserUseCase
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val registerUser: RegisterUserUseCase,
    private val login: LoginUseCase

) : ViewModel() {

    private val _state = MutableStateFlow(RegistrationState())
    val state = _state.asStateFlow()

    fun processCommand(command: RegistrationCommand) {
        when (command) {
            is RegistrationCommand.InputLogin -> _state.update {
                it.copy(login = command.login, isLoginTaken = false)
            }

            is RegistrationCommand.InputName -> _state.update { it.copy(name = command.name) }

            is RegistrationCommand.InputPassword -> _state.update {
                it.copy(password = command.password, passwordsMatch = true)
            }

            is RegistrationCommand.InputRepeatedPassword -> _state.update {
                it.copy(repeatedPassword = command.password, passwordsMatch = true)
            }

            is RegistrationCommand.SelectGender -> _state.update { it.copy(male = command.male) }

            is RegistrationCommand.Submit -> submit(command.onSuccess)
        }
    }

    private fun submit(onSuccess: () -> Unit) {
        val current = _state.value

        if (current.password != current.repeatedPassword) {
            _state.update { it.copy(passwordsMatch = false) }
            return
        }
        if (!current.isFilled) {
            _state.update { it.copy(hasEmptyFields = true) }
            return
        }

        viewModelScope.launch {
            val registered = registerUser(
                User(
                    login = current.login.trim(),
                    name = current.name.trim(),
                    password = current.password.trim(),
                    male = requireNotNull(current.male)
                )
            )
            if (registered){
                onSuccess()
                login(current.login,current.password)
            } else _state.update { it.copy(isLoginTaken = true) }
        }
    }
}

sealed interface RegistrationCommand {
    data class InputLogin(val login: String) : RegistrationCommand
    data class InputName(val name: String) : RegistrationCommand
    data class InputPassword(val password: String) : RegistrationCommand
    data class InputRepeatedPassword(val password: String) : RegistrationCommand
    data class SelectGender(val male: Male) : RegistrationCommand
    data class Submit(val onSuccess: () -> Unit) : RegistrationCommand
}

data class RegistrationState(
    val login: String = "",
    val name: String = "",
    val password: String = "",
    val repeatedPassword: String = "",
    val male: Male? = null,
    val passwordsMatch: Boolean = true,
    val isLoginTaken: Boolean = false,
    val hasEmptyFields: Boolean = false
) {
    val isFilled: Boolean
        get() = login.isNotBlank() && name.isNotBlank() && password.isNotBlank() && male != null
}
