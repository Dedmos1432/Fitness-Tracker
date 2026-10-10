package ru.dedmos.fitnesstracker.domain

import kotlinx.coroutines.flow.Flow

interface SessionRepository {

    val currentLogin: Flow<String?>

    suspend fun login(login: String)

    suspend fun logout()
}
