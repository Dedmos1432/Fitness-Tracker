package ru.dedmos.fitnesstracker.domain.usecase.user

import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

sealed interface ChangePasswordResult {
    data object Success : ChangePasswordResult
    data object WrongOldPassword : ChangePasswordResult
    data object PasswordsMismatch : ChangePasswordResult
}

class ChangePasswordUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(
        userId: Int,
        oldPassword: String,
        newPassword: String,
        repeatedPassword: String
    ): ChangePasswordResult {
        if (newPassword != repeatedPassword) return ChangePasswordResult.PasswordsMismatch

        val user = userRepository.getUserById(userId) ?: return ChangePasswordResult.WrongOldPassword
        if (user.password != oldPassword) return ChangePasswordResult.WrongOldPassword

        userRepository.updatePassword(newPassword, userId)
        return ChangePasswordResult.Success
    }
}
