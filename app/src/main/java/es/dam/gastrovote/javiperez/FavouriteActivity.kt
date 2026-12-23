package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.ui.favourite.FavouriteScreen
import es.dam.gastrovote.javiperez.ui.favourite.FavouriteViewModel
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

class FavouriteActivity : ComponentActivity() {
    private val viewModel: FavouriteViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val bars by viewModel.favouriteBars.collectAsStateWithLifecycle()

            GastroVoteTheme {
                FavouriteScreen(
                    bars = bars,
                    onGoBack = { this.finish() }
                )
            }
        }
    }
}
