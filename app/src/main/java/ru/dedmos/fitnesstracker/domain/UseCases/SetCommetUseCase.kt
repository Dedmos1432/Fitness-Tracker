package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class SetCommetUseCase @Inject constructor(
    private val repository: ActivityRepository
) {

    suspend operator fun invoke(comment: String, id: Int){
        repository.setComments(comment,id)

    }

}