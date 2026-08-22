package ru.dedmos.fitnesstracker.data

import android.annotation.SuppressLint
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import javax.inject.Inject

class ActivityService @Inject constructor(
    private val notificationHelper: NotificationHelper

) : Service() {


    @SuppressLint("ForegroundServiceType")
    override fun onCreate() {
        super.onCreate()
        notificationHelper.createNotificationChannel()
        startForeground(NotificationHelper.NOTIFICATION_ID, notificationHelper.createNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {


        return START_STICKY
    }

    override fun onBind(p0: Intent?): IBinder? {
        TODO("Not yet implemented")
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    companion object{
        fun newIntent(context: Context): Intent{
            return Intent(context, ActivityService::class.java)


        }
    }


}