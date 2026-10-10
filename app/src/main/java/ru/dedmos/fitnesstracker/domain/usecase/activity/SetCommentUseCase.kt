package ru.dedmos.fitnesstracker.domain.usecase.activity

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class SetCommentUseCase @Inject constructor(
    private val activityRepository: ActivityRepository
) {
    suspend operator fun invoke(comment: String, activityId: Int) =
        activityRepository.setComment(comment, activityId)
}
