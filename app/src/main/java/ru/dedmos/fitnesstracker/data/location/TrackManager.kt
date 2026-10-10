package ru.dedmos.fitnesstracker.data.location

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import ru.dedmos.fitnesstracker.domain.TrackPoint
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class TrackManager @Inject constructor() {

    private val _trackPoints = MutableSharedFlow<TrackPoint>(
        replay = 0,
        extraBufferCapacity = 64
    )

    val trackPoints: SharedFlow<TrackPoint> = _trackPoints.asSharedFlow()

    fun emitPoint(point: TrackPoint) {
        _trackPoints.tryEmit(point)
    }
}
