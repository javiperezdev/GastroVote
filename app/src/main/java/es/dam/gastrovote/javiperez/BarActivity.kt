package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import es.dam.gastrovote.javiperez.ui.bar.BarScreen
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.getConnectionType
import es.dam.gastrovote.javiperez.utils.ConnectionType

class BarActivity : ComponentActivity() {
    private var connectionType by mutableStateOf(ConnectionType.NONE)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val barId = intent.getIntExtra("BAR_ID", 0)

            GastroVoteTheme() {
                BarScreen(
                    barId = barId,
                    onGoBack = { finish() },
                    connectionType = connectionType
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        connectionType = getConnectionType(this)
    }
}