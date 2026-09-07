package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val activityRepository: ActivityRepository
) {


    suspend operator fun invoke(user: User){
        activityRepository.addUser(user)
    }
}