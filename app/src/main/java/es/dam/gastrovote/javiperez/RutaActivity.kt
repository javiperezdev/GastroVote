package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.ui.ruta.RutaScreen
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

class RutaActivity : ComponentActivity() {
    private lateinit var preferences: UserPreferences
    private var reviewedBars by mutableStateOf(emptySet<Int>())
    private var favouriteBars by mutableStateOf(emptySet<Int>())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        preferences = UserPreferences(this)
        setContent {
            val bars = BarRepository().bars
            GastroVoteTheme {
                RutaScreen(
                    bars = bars,
                    reviewedBars = reviewedBars,
                    favouriteBars = favouriteBars,
                    onGoBack = { finish() }
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        reviewedBars = preferences.reviewedBars
        favouriteBars = preferences.favouriteBars
    }
}
