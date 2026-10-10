package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class SetPasswordUseCase @Inject constructor(
    private val repository: ActivityRepository

) {
    suspend operator fun invoke(password: String, id: Int){
        repository.setPassword(password, id)

    }
}