package com.example.projetoadroid22_04.feature.reminder_schedule.ui

import android.widget.Button
import android.widget.Toast
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.example.projetoadroid22_04.feature.reminder_schedule.data.ReminderAlarmaScheduler

@Composable
fun ScheduleReminderButton() {
    val context = LocalContext.current

    Button(
        onClick ={
            ReminderAlarmaScheduler(context).sheduleFor(8, 35)

            Toast.makeText(
                context,
                "Lembrete agendado",
                Toast.LENGTH_SHORT
            ).show()
        }
    ){
        Text("Agendar lembrete")
    }
}