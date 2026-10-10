package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class LogInUseCase @Inject constructor(
    private val activityRepository: ActivityRepository
) {

    suspend operator fun invoke(login: String, password: String) {
        activityRepository.login(login,password)
    }
}