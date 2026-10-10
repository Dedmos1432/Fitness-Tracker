package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class SetNicknameUseCase @Inject constructor(
    private val repository: ActivityRepository
) {
    suspend operator fun  invoke(name: String, id:Int){
        repository.setNickname(name,id)
    }
}