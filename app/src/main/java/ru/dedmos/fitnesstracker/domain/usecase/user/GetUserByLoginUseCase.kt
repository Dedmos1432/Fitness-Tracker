package ru.dedmos.fitnesstracker.domain.usecase.user

import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

class GetUserByLoginUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(login: String): User? = userRepository.getUserByLogin(login)
}
