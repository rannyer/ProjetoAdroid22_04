package com.example.projetoadroid22_04

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.text.Layout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.projetoadroid22_04.core.notification.NotificationChannelFactory
import com.example.projetoadroid22_04.feature.reminder.ui.ReminterNotificationButton
import com.example.projetoadroid22_04.feature.reminder_schedule.ui.ScheduleReminderButton
import com.example.projetoadroid22_04.ui.theme.ProjetoAdroid22_04Theme
import java.util.jar.Manifest

class MainActivity : ComponentActivity() {

    companion object {
        const val CHANEL_ID = "canal_mensagens"
        const val CHANEL_NAME = "Mensagens"
        const val CHANEL_DESCRIPTION =  "Canal para notificacoes de mensagem"
        const val NOTIFICAION_ID = 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetoAdroid22_04Theme {
                NotificationChannelFactory.createAll(this)
                NotificationScreen(
                    onNotifyClick = {
                        checkNotificationsPermissionAndSend()
                    }
                )
            }
        }
    }
    private fun checkNotificationsPermissionAndSend(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if(ActivityCompat.checkSelfPermission(
                this,
                    android.Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            ){
                showNotification()
            }else{
                Toast.makeText(
                    this,
                    "A permissao será pedida pela interface",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }else{
            showNotification()
        }
    }
    private fun createNotificatonChannel(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val chanel = NotificationChannel(
                CHANEL_ID,
                CHANEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = CHANEL_DESCRIPTION
            }

            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            notificationManager.createNotificationChannel(chanel)
        }
    }

    fun sendNoficationFromCompose(){
        showNotification()
    }

    private fun showNotification() {
        val intent = Intent(this, DetailActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, CHANEL_ID)
            .setSmallIcon(android.R.drawable.ic_notification_overlay)
            .setContentTitle("Nova notificacao")
            .setContentText("Toque apara abrir a tela de detalhes")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
            ){
            return
        }

        NotificationManagerCompat.from(this).notify(NOTIFICAION_ID, notification)
    }
}
@Composable
fun NotificationScreen(
    onNotifyClick: () -> Unit
){
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {
        isGranted ->
        val activity =  context as? MainActivity

        if (isGranted){
            activity?.sendNoficationFromCompose()
        }else{
            Toast.makeText(
                context,
                "Permissao para notificao negada",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Text(
                "Exemplo de notificao",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(Modifier.padding(12.dp))

            Button(
                onClick = {
                    if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
                        if(ActivityCompat.checkSelfPermission(
                                context,
                                android.Manifest.permission.POST_NOTIFICATIONS
                            ) == PackageManager.PERMISSION_GRANTED
                        ){
                            onNotifyClick()
                        }else{
                            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                        }
                    }else{
                        onNotifyClick()
                    }
                }
            ) {
                Text("Enviar Notificacao")
            }
            Spacer(modifier = Modifier.height(16.dp))
            ReminterNotificationButton()
            Spacer(modifier = Modifier.height(16.dp))
            ScheduleReminderButton()
        }
    }
}



