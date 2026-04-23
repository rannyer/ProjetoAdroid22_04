package com.example.projetoadroid22_04.feature.reminder.domain.usecase

import com.example.projetoadroid22_04.feature.reminder.data.ReminderNotificationSender
import com.example.projetoadroid22_04.feature.reminder.domain.model.ReminderNotificationData

class SendReminderNotificationUseCase (
    private val sender: ReminderNotificationSender
){
    operator fun invoke(data: ReminderNotificationData){
        sender.send(data)
    }
}