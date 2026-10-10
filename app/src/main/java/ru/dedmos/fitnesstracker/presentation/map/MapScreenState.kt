package ru.dedmos.fitnesstracker.presentation.map

import org.maplibre.android.geometry.LatLng
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.utils.DateFormatter

sealed interface MapScreenState {

    data class Initial(
        val currentLocation: LatLng = LatLng(0.0, 0.0),
        val type: ActivityType = ActivityType.BICYCLE
    ) : MapScreenState

    data class DoActivity(
        val path: List<LatLng> = emptyList(),
        val time: Long = 0L,
        val startPoint: LatLng,
        val startTime: Long,
        val type: ActivityType = ActivityType.BICYCLE,
        val distance: Double = 0.0
    ) : MapScreenState {
        fun toActivity(userId: Int, finishTime: String): Activity = Activity(
            userId = userId,
            id = 0,
            distant = distance,
            timer = time,
            start = DateFormatter.formatCurrentDate(startTime),
            finish = finishTime,
            createdAt = System.currentTimeMillis(),
            type = type
        )
    }
}

sealed interface MapCommand {
    data object StartActivity : MapCommand
    data object Finish : MapCommand
    data object GetCurrentPosition : MapCommand
    data class SetCoordinates(val lat: Double, val long: Double) : MapCommand
    data class SelectActivityType(val type: ActivityType) : MapCommand
}
