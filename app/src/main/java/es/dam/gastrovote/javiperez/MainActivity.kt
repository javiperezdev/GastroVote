package es.dam.gastrovote.javiperez

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.app.ActivityCompat
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.ui.home.HomeScreen
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.getConnectionType
import es.dam.gastrovote.javiperez.utils.ConnectionType


class MainActivity : ComponentActivity() {
    private lateinit var preferences: UserPreferences
    private var username by mutableStateOf("")
    private var reviewedCount by mutableIntStateOf(0)
    private var connectionType by mutableStateOf(ConnectionType.NONE)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestNotificationPermission()
        preferences = UserPreferences(this)
        setContent {
            GastroVoteTheme {
                HomeScreen(
                    username = username,
                    reviewedCount = reviewedCount,
                    totalBars = 0, // TODO: get the bar from the database
                    connectionType = connectionType
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        connectionType = getConnectionType(this)
        username = preferences.username
        reviewedCount = preferences.reviewedBars.size
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1
            )
        }
    }
}
