package ru.dedmos.fitnesstracker.presentation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.domain.UseCases.GetUserByLoginUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.RegisterUserUseCase
import ru.dedmos.fitnesstracker.domain.User
import javax.inject.Inject


@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val addUser: RegisterUserUseCase,
    private val getUserByLogin: GetUserByLoginUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(RegistrationState())
    val state = _state.asStateFlow()

    fun processCommands(command: RegistrationCommands){
        when(command){
            is RegistrationCommands.Continue -> {
                val state = _state.value

                if (state.password != state.repeatPassword) {
                    _state.update {
                        it.copy(equalsPassword = false)
                    }
                    return
                }
                viewModelScope.launch {
                    var user = getUserByLogin(_state.value.login)
                    if(user != null){
                        _state.update {
                            it.copy(errorLogin = true)
                        }
                    }else if(state.login.isBlank() || state.name.isBlank() || state.password.isBlank()
                        || state.male == null){
                        _state.update{
                            it.copy(emptyData = true)
                        }

                    }else{
                        user = User(
                                login = state.login.trim(),
                                name = state.name.trim(),
                                password = state.password.trim(),
                                male = state.male
                            )

                        addUser(user)
                        command.onSucces()
                    }

                }
            }
            is RegistrationCommands.InputLogin -> {
                _state.update {
                    it.copy(login = command.login, errorLogin = false)
                }
            }
            is RegistrationCommands.InputName -> {
                _state.update {
                    it.copy(name = command.name)
                }
            }
            is RegistrationCommands.InputPassword -> {
                _state.update {
                    it.copy(password = command.password, equalsPassword = true)
                }
            }
            is RegistrationCommands.InputRepeatPassword ->{
                _state.update {
                    it.copy(repeatPassword = command.password,equalsPassword = true)
                }
            }
            is RegistrationCommands.SelectMale -> {
                _state.update {
                    it.copy(male = command.male)
                }
            }
        }

    }











}



sealed interface RegistrationCommands{

    data class InputName(val name: String): RegistrationCommands
    data class InputLogin(val login: String): RegistrationCommands
    data class InputPassword(val password: String): RegistrationCommands
    data class InputRepeatPassword(val password: String): RegistrationCommands
    data class SelectMale(val male: Male): RegistrationCommands
    data class Continue(val onSucces : ()->Unit) : RegistrationCommands

}

data class RegistrationState(
    val login: String = "",
    val name: String = "",
    val password: String = "",
    val repeatPassword: String = "",
    val male: Male? = null,
    val equalsPassword: Boolean = true,
    val errorLogin: Boolean = false,
    val emptyData: Boolean = false
)