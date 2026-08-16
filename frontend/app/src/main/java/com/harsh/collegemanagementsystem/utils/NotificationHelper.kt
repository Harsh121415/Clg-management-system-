package com.harsh.collegemanagementsystem.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

fun showNotification(context: Context, title: String, message: String) {

    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    val channelId = "college_channel"

    val channel = NotificationChannel(
        channelId,
        "College Notifications",
        NotificationManager.IMPORTANCE_HIGH
    )

    manager.createNotificationChannel(channel)

    val notification = NotificationCompat.Builder(context, channelId)
        .setContentTitle(title)
        .setContentText(message)
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .build()

    manager.notify(1, notification)
}
