package com.example.projetoadroid22_04.feature.reminder.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Button
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import com.example.projetoadroid22_04.feature.reminder.data.ReminderNotificationSender
import com.example.projetoadroid22_04.feature.reminder.domain.model.ReminderNotificationData
import com.example.projetoadroid22_04.feature.reminder.domain.usecase.SendReminderNotificationUseCase
import kotlin.contracts.contract

@Composable
fun ReminterNotificationButton(){
    val context = LocalContext.current

    val sendReminderNotification = {
        val sender = ReminderNotificationSender(context)
        val useCase = SendReminderNotificationUseCase(sender)

        useCase(
            ReminderNotificationData(
                notificationId = 200,
                title = "LEMBRETE IMPORTANTE",
                message = "Nao esqueca de revisar o conteudo da aula de hoje"
            )
        )

    }
    val permissionLauncer = rememberLauncherForActivityResult(
        contract  = ActivityResultContracts.RequestPermission()
    ) {
            isGranted ->
        if(isGranted){
            sendReminderNotification()
        }else{
            Toast.makeText(
                context, "Permissao negada",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
    Button(
        onClick = {
            if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ){
                if(ActivityCompat.checkSelfPermission(
                    context, Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                    ){
                    sendReminderNotification()
                }else{
                    permissionLauncer.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }else{
                sendReminderNotification()
            }
        }
    ){
        Text("Enviar Lembrete")
    }
}
