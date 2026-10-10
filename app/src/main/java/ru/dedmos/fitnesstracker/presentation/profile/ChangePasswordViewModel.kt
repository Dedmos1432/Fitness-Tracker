package ru.dedmos.fitnesstracker.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.UseCases.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.SetPasswordUseCase
import javax.inject.Inject


@HiltViewModel
class ChangePasswordViewModel @Inject constructor(
    private val setPassword : SetPasswordUseCase,
    private val getCurrentUser: GetCurrentUserUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(PasswordState())
    val state = _state.asStateFlow()



    fun processCommand(command: PasswordCommands){
        when(command) {
            is PasswordCommands.InputNewPassword ->{
                _state.update {
                    it.copy(newPassword = command.password)
                }
            }
            is PasswordCommands.RepeatPassword -> {
                _state.update {
                    it.copy(repeatPassword = command.repeatPassword)
                }
            }
            is PasswordCommands.Save ->{
                viewModelScope.launch {

                    val user = getCurrentUser().first() ?: return@launch
                    if(!user.password.equals(_state.value.oldPassword) ||
                        !_state.value.newPassword.equals(_state.value.repeatPassword)){
                        return@launch

                    }else{
                        setPassword(_state.value.newPassword, user.id ?: 0)
                        command.apply()
                    }


                }
            }

            is PasswordCommands.InputOldPassword -> {
                _state.update {prevState->
                    prevState.copy(oldPassword = command.password)
                }
            }


        }
    }
}
data class PasswordState(
    val oldPassword: String = "",
    val newPassword: String = "",
    val repeatPassword: String = ""
)
sealed interface PasswordCommands{
    data class  InputNewPassword(val password: String) : PasswordCommands
    data class  InputOldPassword(val password: String) : PasswordCommands
    data class RepeatPassword(val repeatPassword: String): PasswordCommands
    data class Save(val  apply: ()-> Unit) : PasswordCommands

}
sealed interface Events{



}