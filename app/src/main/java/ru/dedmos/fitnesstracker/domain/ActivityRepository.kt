package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow

interface ActivityRepository {

    fun observeActivities(userId: Int): Flow<List<Activity>>

    suspend fun getActivity(id: Int): Activity?

    suspend fun addActivity(activity: Activity)

    suspend fun setComment(comment: String, activityId: Int)
}
