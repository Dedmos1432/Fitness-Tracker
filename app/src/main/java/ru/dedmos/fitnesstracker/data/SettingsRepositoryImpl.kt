package ru.dedmos.fitnesstracker.data

import android.content.Context
import android.location.LocationManager
import androidx.core.location.LocationManagerCompat
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.domain.Settings
import ru.dedmos.fitnesstracker.domain.SettingsRepository
import javax.inject.Inject


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepositoryImpl @Inject constructor (
    @ApplicationContext private val context: Context

) : SettingsRepository {
    private val gpsKey = booleanPreferencesKey("gps")
    private val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager

    private val isLocationEnabled = LocationManagerCompat.isLocationEnabled(locationManager)

    override fun getSettings(): Flow<Settings> {
         return context.dataStore.data.map {
            val gps = it[gpsKey]?: Settings.GPS_ENABLED
            Settings(gps = gps)
        }

    }
    override suspend fun switchGps(enabled: Boolean) {
        context.dataStore.edit {
            it[gpsKey] = enabled
        }
    }
    override  fun getGps(): Boolean {
        return isLocationEnabled
    }
}