package ru.dedmos.fitnesstracker.domain.UseCases

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.presentation.ActivityType
import javax.inject.Inject

class AddActivityUseCase  @Inject constructor(
    private val repo: ActivityRepository
)
{
    suspend operator fun invoke(distant: Double,
                                userId: Int,
                                timer: Long,
                                start: String,
                                finish: String,
                                createdAt: Long,
                                type: ActivityType,
                                comments: String = ""){
        repo.addActivity(
            distant = distant,
            timer = timer,
            start = start,
            finish = finish,
            createdAt = createdAt,
            type = type,
            comments = comments,
            userId = userId
        )
    }

}