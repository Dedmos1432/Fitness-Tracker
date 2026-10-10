package ru.dedmos.fitnesstracker.domain.usecase.user

import ru.dedmos.fitnesstracker.domain.SessionRepository
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

sealed interface UpdateProfileResult {
    data object Success : UpdateProfileResult
    data object LoginTaken : UpdateProfileResult
}

class UpdateProfileUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke(
        userId: Int,
        login: String,
        name: String
    ): UpdateProfileResult {
        val loginOwner = userRepository.getUserByLogin(login)
        if (loginOwner != null && loginOwner.id != userId) return UpdateProfileResult.LoginTaken

        userRepository.updateLogin(login, userId)
        userRepository.updateName(name, userId)
        sessionRepository.login(login)
        return UpdateProfileResult.Success
    }
}
