package ru.dedmos.fitnesstracker.data.location

import android.annotation.SuppressLint
import android.content.Context
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import ru.dedmos.fitnesstracker.domain.location.ActivityTracker
import ru.dedmos.fitnesstracker.domain.location.GeoPoint
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

@Singleton
class ActivityTrackerImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ActivityTracker {

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    override fun startTracking() {
        ContextCompat.startForegroundService(
            context,
            ActivityService.trackingIntent(context, isTracking = true)
        )
    }

    override fun stopTracking() {
        context.startService(ActivityService.trackingIntent(context, isTracking = false))
    }

    @SuppressLint("MissingPermission")
    override suspend fun currentPosition(): GeoPoint? = suspendCancellableCoroutine { continuation ->
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                if (continuation.isActive) {
                    continuation.resume(
                        location?.let { GeoPoint(it.latitude, it.longitude) }
                    )
                }
            }
            .addOnFailureListener {
                if (continuation.isActive) continuation.resume(null)
            }
    }
}
