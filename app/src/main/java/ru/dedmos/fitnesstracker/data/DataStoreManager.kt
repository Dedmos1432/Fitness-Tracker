package ru.dedmos.fitnesstracker.data

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStoreManager @Inject constructor(
    @ApplicationContext private val context: Context
) {

    private val dataStore = context.dataStore

    val login: Flow<String?> =
        dataStore.data.map { preferences ->
            preferences[LOGIN_KEY]
        }

    val password: Flow<String?> =
        dataStore.data.map { preferences ->
            preferences[PASSWORD_KEY]
        }


    companion object{
        val LOGIN_KEY = stringPreferencesKey("login")

        val PASSWORD_KEY = stringPreferencesKey("password")
    }
}