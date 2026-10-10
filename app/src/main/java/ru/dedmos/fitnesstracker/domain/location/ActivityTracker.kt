package ru.dedmos.fitnesstracker.domain.location

interface ActivityTracker {

    fun startTracking()

    fun stopTracking()

    suspend fun currentPosition(): GeoPoint?
}
