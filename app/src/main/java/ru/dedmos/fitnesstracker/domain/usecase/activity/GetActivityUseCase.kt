package ru.dedmos.fitnesstracker.domain.usecase.activity

import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class GetActivityUseCase @Inject constructor(
    private val activityRepository: ActivityRepository
) {
    suspend operator fun invoke(id: Int): Activity? = activityRepository.getActivity(id)
}
