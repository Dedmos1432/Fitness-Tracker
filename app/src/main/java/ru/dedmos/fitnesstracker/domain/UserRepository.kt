package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun observeCurrentUser(): Flow<User?>

    suspend fun getUserById(id: Int): User?

    suspend fun getUserByLogin(login: String): User?

    suspend fun addUser(user: User)

    suspend fun updateLogin(login: String, userId: Int)

    suspend fun updateName(name: String, userId: Int)

    suspend fun updatePassword(password: String, userId: Int)
}
