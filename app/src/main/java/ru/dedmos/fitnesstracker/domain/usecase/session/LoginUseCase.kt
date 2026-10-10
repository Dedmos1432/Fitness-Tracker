package ru.dedmos.fitnesstracker.domain.usecase.session

import ru.dedmos.fitnesstracker.domain.SessionRepository
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

sealed interface LoginResult {
    data class Success(val user: User) : LoginResult
    data object InvalidCredentials : LoginResult
}

class LoginUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke(login: String, password: String): LoginResult {
        val user = userRepository.getUserByLogin(login)
            ?: return LoginResult.InvalidCredentials

        if (user.password != password) return LoginResult.InvalidCredentials

        sessionRepository.login(login)
        return LoginResult.Success(user)
    }
}
