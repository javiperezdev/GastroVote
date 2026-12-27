package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.ui.ruta.RutaScreen
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.ui.ruta.RutaViewModel

class RutaActivity : ComponentActivity() {

    private val viewModel: RutaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            GastroVoteTheme {
                RutaScreen(
                    bars = uiState.bars,
                    reviewedBars = uiState.reviewedBars,
                    reviewedBarsCount = uiState.reviewedBarsCount,
                    averageRatings = uiState.averageRatings,
                    onGoBack = { finish() },
                )
            }
        }
    }

    override fun onResume() {
        viewModel.refreshPreferences()
        super.onResume()
    }
}
