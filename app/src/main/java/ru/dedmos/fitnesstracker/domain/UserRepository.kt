package ru.dedmos.fitnesstracker.domain

interface UserRepository {
    suspend fun addUser(user: User)
    suspend fun getUserById(id: Int): User
    suspend fun getUserByLogin(login: String) : User
    suspend fun getUsersLogins(): List<String>
    suspend fun findUser(login: String): User
}