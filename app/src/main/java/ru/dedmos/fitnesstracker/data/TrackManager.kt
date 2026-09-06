package ru.dedmos.fitnesstracker.data

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import ru.dedmos.fitnesstracker.domain.TrackPoint

object TrackManager {
    private val _trackFlow =
        MutableSharedFlow<TrackPoint>(
            replay = 0,
            extraBufferCapacity = 64
        )

    val trackFlow =
        _trackFlow.asSharedFlow()

    suspend fun emitPoint(point: TrackPoint) {
        _trackFlow.emit(point)
    }
}