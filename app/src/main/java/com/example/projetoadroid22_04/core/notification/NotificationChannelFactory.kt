package com.example.projetoadroid22_04.core.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.compose.ui.platform.LocalContext

object NotificationChannelFactory {
    fun createAll(context: Context){
        if(Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val simpleChannel = NotificationChannel(
            NotificationChannels.SIMPLE_CHANEL_ID,
            NotificationChannels.SIMPLE_CHANEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = NotificationChannels.SIMPLE_CHANEL_DESCRIPTION
        }

        val reminderChannel = NotificationChannel(
            NotificationChannels.REMINDER_CHANEL_ID,
            NotificationChannels.REMINDER_CHANEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = NotificationChannels.REMINDER_CHANEL_DESCRIPTION
        }

        manager.createNotificationChannel(simpleChannel)
        manager.createNotificationChannel(reminderChannel)
    }
}