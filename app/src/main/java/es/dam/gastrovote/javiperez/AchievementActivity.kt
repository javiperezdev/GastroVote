package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import es.dam.gastrovote.javiperez.ui.achievement.AchievementScreen
import es.dam.gastrovote.javiperez.ui.achievement.AchievementViewModel
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

class AchievementActivity : ComponentActivity() {
    private val viewModel: AchievementViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                AchievementScreen(
                    onGoBack = { finish() },
                    viewModel = viewModel
                )
            }
        }
    }
}
