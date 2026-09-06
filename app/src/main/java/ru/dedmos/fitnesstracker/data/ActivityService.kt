package ru.dedmos.fitnesstracker.data

import android.annotation.SuppressLint
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.os.Looper
import android.util.Log
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import ru.dedmos.fitnesstracker.domain.TrackPoint
import javax.inject.Inject
@AndroidEntryPoint
class ActivityService : Service() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private lateinit var locationCallback: LocationCallback
    @Inject
    lateinit var notificationHelper: NotificationHelper

    private val scope = CoroutineScope(Dispatchers.Default)
    private val locationRequest =
        LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            1000L
        )
            .setMinUpdateIntervalMillis(500L)
            .setWaitForAccurateLocation(true)
            .build()

    private fun stopTracking() {
        fusedLocationClient.removeLocationUpdates(locationCallback)
        stopSelf()
    }


    @SuppressLint("ForegroundServiceType")
    override fun onCreate() {
        super.onCreate()
        notificationHelper.createNotificationChannel()
        startForeground(NotificationHelper.NOTIFICATION_ID, notificationHelper.createNotification())

        fusedLocationClient =
            LocationServices.getFusedLocationProviderClient(this)
        createLocationCallback()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val isTracking = intent?.getBooleanExtra(IS_TRACKING, false) ?: false

        if (isTracking) {
            startTracking()
        } else {
            stopTracking()
        }
        return START_STICKY
    }

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
    @SuppressLint("MissingPermission")
    private fun startTracking() {

        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            Looper.getMainLooper()
        )
    }

    private fun createLocationCallback() {

        locationCallback =
            object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    scope.launch {
                        result.lastLocation?.let { location->
                            val point = TrackPoint(
                                latitude = location.latitude,
                                longitude = location.longitude,
                                timestamp = location.time,
                                accuracy = location.accuracy,
                                speed = location.speed
                            )

                            Log.d(
                                "GPS",
                                "$point"
                            )
                            TrackManager.emitPoint(point)
                        }
                    }


                }
            }
    }

    companion object{
        fun newIntent(context: Context): Intent{
            return Intent(context, ActivityService::class.java)
        }


        const val IS_TRACKING = "is_traking";
    }


}