package ru.dedmos.fitnesstracker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.UseCases.GetUserByLoginUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.LogInUseCase
import javax.inject.Inject


@HiltViewModel
class LoginViewModel @Inject constructor(
    private val getUserByLogin: GetUserByLoginUseCase,
    private val logInUser: LogInUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()
    fun processCommand(command: LoginCommands){
        when(command){
            is LoginCommands.Continue ->{
                viewModelScope.launch {
                    val user = getUserByLogin(_state.value.login)
                    if(user == null){
                        _state.update {
                            it.copy(correctData = false)
                        }
                    }else{
                        val password = _state.value.password
                        val login = _state.value.login
                        if(!user.password.equals(password)){
                            _state.update {
                                it.copy(correctData = false)
                            }
                        }else{
                            logInUser(login,password)
                            command.afterLogin()
                        }
                    }
                }

            }
            is LoginCommands.InputLogin ->{
                _state.update {
                    it.copy(login = command.login.trim(), correctData = true)
                }
            }
            is LoginCommands.InputPassword -> {
                _state.update {
                    it.copy(password = command.password.trim(),correctData = true)
                }
            }
        }

    }

}

sealed interface LoginCommands{
    data class InputLogin(val login: String) : LoginCommands
    data class InputPassword(val password: String) : LoginCommands
    data class Continue(val afterLogin : ()->Unit): LoginCommands
}
data class LoginState(
    val login: String = "",
    val password: String = "",
    val correctData: Boolean =true
)