package es.dam.gastrovote.javiperez

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.app.ActivityCompat
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.ui.home.HomeScreen
import es.dam.gastrovote.javiperez.ui.home.HomeViewModel
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.getConnectionType
import es.dam.gastrovote.javiperez.utils.ConnectionType
import es.dam.gastrovote.javiperez.worker.WorkerReminder


class MainActivity : ComponentActivity() {
    private lateinit var preferences: UserPreferences
    private var username by mutableStateOf("")
    private var connectionType by mutableStateOf(ConnectionType.NONE)

    private val viewModel : HomeViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestNotificationPermission()
        preferences = UserPreferences(this)
        WorkerReminder.schedule(this)
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            GastroVoteTheme {
                HomeScreen(
                    username = username,
                    reviewedBarsCount = uiState.reviewedBarsCount,
                    totalBars = uiState.totalBars,
                    connectionType = connectionType
                )
            }
        }
    }
    override fun onResume() {
        super.onResume()
        connectionType = getConnectionType(this)
        username = preferences.username
        viewModel.loadData()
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
