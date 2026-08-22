package ru.dedmos.fitnesstracker.domain.UseCases

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class AddActivityUseCase  @Inject constructor(
    private val repo: ActivityRepository
)
{
    suspend operator fun invoke(activity: Activity){
        repo.addActivity(activity)
    }

}