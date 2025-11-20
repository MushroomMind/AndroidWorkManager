package com.example.androidworkmanager

import android.Manifest
import android.app.NotificationManager
import android.app.NotificationChannel
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.content.Context

object WorkerNotify {
    private const val CHANNEL_ID = "1"
    private const val CHANNEL_NAME = "MyWorkManagerChannel"
    private const val CHANNEL_DESCRIPTION_TEXT = "Channel for information about the work of AndroidWorkManager"
    private const val NOTIFY_TITLE = "My WorkManager notify"

    fun createChannel (notificationManager: NotificationManager) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Create the NotificationChannel.
            val mChannel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT)
            mChannel.description = CHANNEL_DESCRIPTION_TEXT
            notificationManager.createNotificationChannel(mChannel)
        }
    }

    fun sendNotify (text: String, notificationID: Int, context: Context) {
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(NOTIFY_TITLE)
            .setContentText(text)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setTimeoutAfter(10000)

        with(NotificationManagerCompat.from(context)) {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return@with
            }
            notify(notificationID, builder.build())
        }
    }
}