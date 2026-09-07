package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.data.UserDbModel

interface UserRepository {


    suspend fun logout()
    fun getCurrentUser() : Flow<User?>
    suspend fun addUser(user: User)
    suspend fun getUserById(id: Int): User
    suspend fun getUserByLogin(login: String) : User?

    suspend fun login(
        login: String,
        password: String
    ): User?
}