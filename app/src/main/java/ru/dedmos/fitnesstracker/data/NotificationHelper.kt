package ru.dedmos.fitnesstracker.data

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.getSystemService
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import ru.dedmos.fitnesstracker.R

class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {

     private val notificationManager = context.getSystemService<NotificationManager>()
    fun createNotificationChannel(){

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "New activity",
                NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager?.createNotificationChannel(channel)
        }


    }


    fun createNotification() : Notification {
        return NotificationCompat.Builder(context,CHANNEL_ID)
            .setContentTitle("Движуха")
            .setContentText("Движуха началась")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .build()
    }



    companion object{
        private const val CHANNEL_ID ="new_activity"
         const val NOTIFICATION_ID = 1
    }
}