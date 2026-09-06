package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow
import ru.dedmos.fitnesstracker.presentation.ActivityType

interface ActivityRepository {

    fun  getAllActivity(): Flow<List<Activity>>

    suspend fun getActivity(id : Int) : Activity

    suspend fun addActivity(distant: Double,
                            timer: Long,
                            start: String,
                            finish: String,
                            createdAt: Long,
                            type: ActivityType,
                            comments: String = "")

    suspend fun setComments(comments: String, id: Int)
}