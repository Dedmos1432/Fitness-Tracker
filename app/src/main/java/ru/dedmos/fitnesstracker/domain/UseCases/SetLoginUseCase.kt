package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class SetLoginUseCase @Inject constructor(
    private val repository: ActivityRepository
) {

    suspend operator fun invoke(login: String, id: Int){
        repository.setLogin(login,id)

    }
}