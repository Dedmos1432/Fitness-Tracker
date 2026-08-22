package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {


    fun getSettings(): Flow<Settings>


    suspend fun switchGps(enabled: Boolean)


     fun getGps(): Boolean
}