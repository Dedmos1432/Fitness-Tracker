package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.presentation.ActivityType

interface ActivityRepository {

    fun  getAllActivity(userId: Int): Flow<List<Activity>>

    suspend fun getActivity(id : Int) : Activity

    suspend fun addActivity(
                            userId: Int,
                            distant: Double,
                            timer: Long,
                            start: String,
                            finish: String,
                            createdAt: Long,
                            type: ActivityType,
                            comments: String = "")

    suspend fun setComments(comments: String, id: Int)


    suspend fun logout()
    fun getCurrentUser() : Flow<User?>
    suspend fun addUser(user: User)
    suspend fun getUserById(id: Int): User
    suspend fun getUserByLogin(login: String) : User?

    suspend fun login(
        login: String,
        password: String
    )
    suspend fun setLogin(login: String, id: Int)
    suspend fun setNickname(name: String,id: Int)
    suspend fun getAllLogins(): List<String>
    suspend fun setPassword(password: String, id: Int)
}