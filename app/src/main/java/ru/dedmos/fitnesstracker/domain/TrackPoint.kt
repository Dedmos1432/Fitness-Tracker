package ru.dedmos.fitnesstracker.domain

data class TrackPoint(
    val latitude: Double,
    val longitude: Double,
    val timestamp: Long,
    val accuracy: Float,
    val speed: Float
)
