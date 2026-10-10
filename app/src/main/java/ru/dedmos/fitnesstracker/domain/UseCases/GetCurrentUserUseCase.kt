package ru.dedmos.fitnesstracker.domain.UseCases

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.domain.User
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(

    private val activityRepository: ActivityRepository
) {
     operator fun invoke() : Flow<User?>{
         return  activityRepository.getCurrentUser()
    }
}