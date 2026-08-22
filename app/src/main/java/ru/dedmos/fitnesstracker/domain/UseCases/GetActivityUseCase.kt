package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class GetActivityUseCase @Inject constructor(
    private val repo: ActivityRepository
)
{
    suspend operator fun invoke(id: Int): Activity{
        return repo.getActivity(id)
    }
}