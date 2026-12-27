package es.dam.gastrovote.javiperez


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.ui.settings.SettingsScreen
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.worker.WorkerReminder

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val preferences = UserPreferences(this)
        setContent {
            var username by remember { mutableStateOf(preferences.username) }
            var notificationsEnabled by remember { mutableStateOf(preferences.notificationsEnabled) }
            GastroVoteTheme {
                SettingsScreen(
                    username = username,
                    notificationsEnabled = notificationsEnabled,
                    onUsernameChange = {
                        username = it
                        preferences.username = it
                    },
                    onNotificationsChange = {
                        notificationsEnabled = it
                        preferences.notificationsEnabled = it
                    },
                    onTestReminder = { WorkerReminder.runNow(this) },
                    onGoBack = { finish() }
                )
            }
        }
    }
}
