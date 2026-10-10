package ru.dedmos.fitnesstracker.domain.location

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class GeoPoint(
    val latitude: Double,
    val longitude: Double
)

private const val EARTH_RADIUS_METERS = 6_371_000.0

fun GeoPoint.distanceTo(other: GeoPoint): Double {
    val dLat = Math.toRadians(other.latitude - latitude)
    val dLon = Math.toRadians(other.longitude - longitude)
    val lat1 = Math.toRadians(latitude)
    val lat2 = Math.toRadians(other.latitude)

    val a = sin(dLat / 2).let { it * it } +
        cos(lat1) * cos(lat2) * sin(dLon / 2).let { it * it }

    return 2 * EARTH_RADIUS_METERS * atan2(sqrt(a), sqrt(1 - a))
}
