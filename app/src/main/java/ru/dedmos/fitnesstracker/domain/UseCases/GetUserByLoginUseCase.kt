package ru.dedmos.fitnesstracker.domain.UseCases

import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.domain.User
import javax.inject.Inject

class GetUserByLoginUseCase @Inject constructor(
    private val repository: ActivityRepository
){

    suspend operator fun invoke(login: String) : User?{
        return  repository.getUserByLogin(login)
    }



}