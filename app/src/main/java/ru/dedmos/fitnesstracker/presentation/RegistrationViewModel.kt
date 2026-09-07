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
import ru.dedmos.fitnesstracker.domain.UseCases.RegisterUserUseCase
import ru.dedmos.fitnesstracker.domain.User
import javax.inject.Inject


@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val addUser: RegisterUserUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(RegistrationState())
    val state = _state.asStateFlow()

    fun processCommands(command: RegistrationCommands){
        when(command){
            RegistrationCommands.Continue -> {
                val state = _state.value

                if (state.password != state.repeatPassword) {
                    _state.update {
                        it.copy(equalsPassword = false)
                    }
                    return
                }

                _state.update {
                    it.copy(equalsPassword = true)
                }

                viewModelScope.launch {
                    val user = User(
                        login = state.login,
                        name = state.name,
                        password = state.password,
                        male = state.male
                    )

                    addUser(user)
                }
            }
            is RegistrationCommands.InputLogin -> {
                _state.update {
                    it.copy(login = command.login)
                }
            }
            is RegistrationCommands.InputName -> {
                _state.update {
                    it.copy(name = command.name)
                }
            }
            is RegistrationCommands.InputPassword -> {
                _state.update {
                    it.copy(password = command.password)
                }
            }
            is RegistrationCommands.InputRepeatPassword ->{
                _state.update {
                    it.copy(repeatPassword = command.password)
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
    data object Continue : RegistrationCommands

}

data class RegistrationState(
    val login: String = "",
    val name: String = "",
    val password: String = "",
    val repeatPassword: String = "",
    val male: Male = Male.MAN,
    val equalsPassword: Boolean = true
)