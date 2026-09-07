package ru.dedmos.fitnesstracker.domain.UseCases

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class GetAllActivityUseCase @Inject constructor(
    private val repo: ActivityRepository
)
{
    operator fun invoke(userId: Int) : Flow<List<Activity>>{
        return repo.getAllActivity(userId)
    }
}