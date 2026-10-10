package ru.dedmos.fitnesstracker.domain.usecase.user

import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(user: User): Boolean {
        if (userRepository.getUserByLogin(user.login) != null) return false
        userRepository.addUser(user)
        return true
    }
}
