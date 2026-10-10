package ru.dedmos.fitnesstracker.domain.usecase.activity

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class ObserveActivitiesUseCase @Inject constructor(
    private val activityRepository: ActivityRepository
) {
    operator fun invoke(userId: Int): Flow<List<Activity>> =
        activityRepository.observeActivities(userId)
}
