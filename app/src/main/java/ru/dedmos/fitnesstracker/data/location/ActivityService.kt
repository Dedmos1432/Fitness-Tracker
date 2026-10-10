package ru.dedmos.fitnesstracker.data.location

import android.annotation.SuppressLint
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.Looper
import androidx.core.app.ServiceCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.AndroidEntryPoint
import ru.dedmos.fitnesstracker.domain.TrackPoint
import javax.inject.Inject

@AndroidEntryPoint
class ActivityService : Service() {

    @Inject
    lateinit var trackManager: TrackManager

    @Inject
    lateinit var notificationHelper: NotificationHelper

    private val fusedLocationClient: FusedLocationProviderClient by lazy {
        LocationServices.getFusedLocationProviderClient(this)
    }

    private val locationRequest: LocationRequest =
        LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, LOCATION_INTERVAL_MS)
            .setMinUpdateIntervalMillis(LOCATION_MIN_INTERVAL_MS)
            .setWaitForAccurateLocation(true)
            .build()

    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            result.lastLocation?.let { location ->
                trackManager.emitPoint(
                    TrackPoint(
                        latitude = location.latitude,
                        longitude = location.longitude,
                        timestamp = location.time,
                        accuracy = location.accuracy,
                        speed = location.speed
                    )
                )
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        notificationHelper.createNotificationChannel()
        ServiceCompat.startForeground(
            this,
            NotificationHelper.NOTIFICATION_ID,
            notificationHelper.createNotification(),
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
            } else {
                0
            }
        )
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.getBooleanExtra(EXTRA_IS_TRACKING, false) == true) {
            startTracking()
        } else {
            stopTracking()
        }
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        fusedLocationClient.removeLocationUpdates(locationCallback)
        super.onDestroy()
    }

    @SuppressLint("MissingPermission")
    private fun startTracking() {
        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            Looper.getMainLooper()
        )
    }

    private fun stopTracking() {
        fusedLocationClient.removeLocationUpdates(locationCallback)
        stopSelf()
    }

    companion object {
        private const val LOCATION_INTERVAL_MS = 1000L
        private const val LOCATION_MIN_INTERVAL_MS = 500L
        private const val EXTRA_IS_TRACKING = "is_tracking"

        fun trackingIntent(context: Context, isTracking: Boolean): Intent =
            Intent(context, ActivityService::class.java)
                .putExtra(EXTRA_IS_TRACKING, isTracking)
    }
}
