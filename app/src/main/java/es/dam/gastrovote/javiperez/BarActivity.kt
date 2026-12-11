package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import es.dam.gastrovote.javiperez.ui.bar.BarRoute
import es.dam.gastrovote.javiperez.ui.bar.BarViewModel
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.ConnectionType
import es.dam.gastrovote.javiperez.utils.getConnectionType

class BarActivity : ComponentActivity() {
    private var connectionType by mutableStateOf(ConnectionType.NONE)
    private val viewModel: BarViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val barId = intent.getIntExtra("BAR_ID", 0)

        setContent {
            GastroVoteTheme {
                BarRoute(
                    barId = barId,
                    viewModel = viewModel,
                    connectionType = connectionType,
                    onGoBack = { finish() }
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        connectionType = getConnectionType(this)
    }
}
