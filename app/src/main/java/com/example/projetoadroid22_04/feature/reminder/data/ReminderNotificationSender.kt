package com.example.projetoadroid22_04.feature.reminder.data

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.projetoadroid22_04.DetailActivity
import com.example.projetoadroid22_04.core.notification.NotificationChannels
import com.example.projetoadroid22_04.feature.reminder.domain.model.ReminderNotificationData


class ReminderNotificationSender(
    private val context: Context
) {
    fun send(data: ReminderNotificationData){
        val intent = Intent(context, DetailActivity::class.java).apply {
            putExtra("origin", "reminder_notification")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            data.notificationId,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(
            context, NotificationChannels.REMINDER_CHANEL_ID
        )
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle(data.title)
            .setContentText(data.message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            )!= PackageManager.PERMISSION_GRANTED
        ){
            return
        }
        NotificationManagerCompat.from(context)
            .notify(data.notificationId, notification)




    }
}