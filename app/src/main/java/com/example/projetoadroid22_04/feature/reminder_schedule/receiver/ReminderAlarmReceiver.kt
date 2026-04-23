package com.example.projetoadroid22_04.feature.reminder_schedule.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.projetoadroid22_04.feature.reminder.data.ReminderNotificationSender
import com.example.projetoadroid22_04.feature.reminder.domain.model.ReminderNotificationData

class ReminderAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val sender = ReminderNotificationSender(context)

        sender.send(
            ReminderNotificationData(
                notificationId = 123,
                title = "Lembrete com alarm",
                message = "SUBIR CODIGO PRO GIT"
            )
        )
    }
}