package com.example.projetoadroid22_04.feature.reminder_schedule.data

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.icu.util.Calendar
import com.example.projetoadroid22_04.feature.reminder_schedule.receiver.ReminderAlarmReceiver
import kotlin.math.min

class ReminderAlarmaScheduler(
    private val context: Context
) {
    @SuppressLint("ScheduleExactAlarm")
    fun sheduleFor(hour:Int, minute:Int){
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(
            context,
            ReminderAlarmReceiver::class.java
        )

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            hour+minute,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val triggerAtiMillis = calculateNext(hour, minute)

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerAtiMillis,
            pendingIntent
        )
    }
    private fun calculateNext(hour: Int, minute: Int): Long{
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if(calendar.timeInMillis <= System.currentTimeMillis()){
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }
        return calendar.timeInMillis
    }






}