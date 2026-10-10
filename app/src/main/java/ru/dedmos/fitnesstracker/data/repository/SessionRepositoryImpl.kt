package ru.dedmos.fitnesstracker.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.domain.SessionRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : SessionRepository {

    override val currentLogin: Flow<String?> =
        dataStore.data.map { it[LOGIN_KEY] }

    override suspend fun login(login: String) {
        dataStore.edit { it[LOGIN_KEY] = login }
    }

    override suspend fun logout() {
        dataStore.edit { it.remove(LOGIN_KEY) }
    }

    private companion object {
        val LOGIN_KEY = stringPreferencesKey("login")
    }
}
