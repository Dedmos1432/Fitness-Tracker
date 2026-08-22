package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow

interface ActivityRepository {

    fun  getAllActivity(): Flow<List<Activity>>

    suspend fun getActivity(id : Int) : Activity

    suspend fun addActivity(activity: Activity)
}