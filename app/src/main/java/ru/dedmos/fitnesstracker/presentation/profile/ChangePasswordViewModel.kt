package ru.dedmos.fitnesstracker.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.usecase.user.ChangePasswordResult
import ru.dedmos.fitnesstracker.domain.usecase.user.ChangePasswordUseCase
import ru.dedmos.fitnesstracker.domain.usecase.user.GetCurrentUserUseCase
import javax.inject.Inject

@HiltViewModel
class ChangePasswordViewModel @Inject constructor(
    private val changePassword: ChangePasswordUseCase,
    private val getCurrentUser: GetCurrentUserUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ChangePasswordState())
    val state = _state.asStateFlow()

    fun processCommand(command: ChangePasswordCommand) {
        when (command) {
            is ChangePasswordCommand.InputOldPassword -> _state.update {
                it.copy(oldPassword = command.password, error = null)
            }

            is ChangePasswordCommand.InputNewPassword -> _state.update {
                it.copy(newPassword = command.password, error = null)
            }

            is ChangePasswordCommand.InputRepeatedPassword -> _state.update {
                it.copy(repeatedPassword = command.password, error = null)
            }

            is ChangePasswordCommand.Save -> save(command.onSuccess)
        }
    }

    private fun save(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val userId = getCurrentUser().first()?.id ?: return@launch
            val current = _state.value

            when (changePassword(userId, current.oldPassword, current.newPassword, current.repeatedPassword)) {
                ChangePasswordResult.Success -> onSuccess()
                ChangePasswordResult.WrongOldPassword ->
                    _state.update { it.copy(error = ChangePasswordError.WrongOldPassword) }

                ChangePasswordResult.PasswordsMismatch ->
                    _state.update { it.copy(error = ChangePasswordError.PasswordsMismatch) }
            }
        }
    }
}

sealed interface ChangePasswordCommand {
    data class InputOldPassword(val password: String) : ChangePasswordCommand
    data class InputNewPassword(val password: String) : ChangePasswordCommand
    data class InputRepeatedPassword(val password: String) : ChangePasswordCommand
    data class Save(val onSuccess: () -> Unit) : ChangePasswordCommand
}

enum class ChangePasswordError { WrongOldPassword, PasswordsMismatch }

data class ChangePasswordState(
    val oldPassword: String = "",
    val newPassword: String = "",
    val repeatedPassword: String = "",
    val error: ChangePasswordError? = null
)
