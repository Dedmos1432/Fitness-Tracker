package ru.dedmos.fitnesstracker.domain.usecase.user

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    operator fun invoke(): Flow<User?> = userRepository.observeCurrentUser()
}
