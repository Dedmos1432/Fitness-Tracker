package ru.dedmos.fitnesstracker.presentation.profile

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.UseCases.GetCurrentUserUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.GetUserByLoginUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.LogInUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.LogoutUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.SetLoginUseCase
import ru.dedmos.fitnesstracker.domain.UseCases.SetNicknameUseCase
import ru.dedmos.fitnesstracker.domain.User
import javax.inject.Inject


@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getCurrentUser: GetCurrentUserUseCase,
    private val setLogin: SetLoginUseCase,
    private val setNickname: SetNicknameUseCase,
    private val logout: LogoutUseCase,
    private val getUserByLogin: GetUserByLoginUseCase,
    private val logIn: LogInUseCase
) : ViewModel() {




    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()
    init {
        viewModelScope.launch {
            getCurrentUser().collect { user ->
                Log.d("curuser","${user?.login} - ${user?.name}")
                _state.value = ProfileState(
                    login = user?.login ?: "",
                    name = user?.name ?: "",
                    id = user?.id ?: 0,
                    password = user?.password ?: ""
                )
            }
        }
    }
    fun processCommand(command: ProfileCommands){
        when(command) {
            is ProfileCommands.InputLogin -> {
                _state.update {
                    it.copy(login =  command.login)
                }
            }
            is ProfileCommands.InputName ->{
                _state.update {
                    it.copy(name =  command.name)
                }
            }
            ProfileCommands.Logout -> {
                viewModelScope.launch {
                    logout()
                }
            }
            is ProfileCommands.Save -> {
                viewModelScope.launch {
                    val currentState = _state.value
                    val userInBase : User? = getUserByLogin(currentState.login)
                    if(userInBase == null || userInBase.id == currentState.id){
                        setNickname(
                            currentState.name,
                            currentState.id
                        )

                        setLogin(
                            currentState.login,
                            currentState.id
                        )

                        logIn(
                            currentState.login,
                            currentState.password
                        )

                        command.afterSave()

                    }else{
                        _state.update {
                            it.copy(error =  true)
                        }
                    }
                }

            }
        }
    }

}
sealed interface ProfileCommands{
    data class Save(val afterSave: ()->Unit): ProfileCommands
    data class InputLogin(val login : String) : ProfileCommands
    data class InputName(val name : String) : ProfileCommands
    data object Logout: ProfileCommands
}
data class ProfileState(
    val login: String = "",
    val name: String = "",
    val id: Int = 0,
    val error : Boolean? = null,
    val password: String = ""
)