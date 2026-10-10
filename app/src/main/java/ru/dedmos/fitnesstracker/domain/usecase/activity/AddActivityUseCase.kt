package ru.dedmos.fitnesstracker.domain.usecase.activity

import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class AddActivityUseCase @Inject constructor(
    private val activityRepository: ActivityRepository
) {
    suspend operator fun invoke(activity: Activity) = activityRepository.addActivity(activity)
}
