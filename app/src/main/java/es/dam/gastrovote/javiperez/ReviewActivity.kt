package es.dam.gastrovote.javiperez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import es.dam.gastrovote.javiperez.ui.review.ReviewRoute
import es.dam.gastrovote.javiperez.ui.review.ReviewViewModel
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

class ReviewActivity : ComponentActivity() {
    private val viewModel: ReviewViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val barId = intent.getIntExtra("BAR_ID", 0)
        val reviewId = intent.getIntExtra("REVIEW_ID", 0)

        setContent {
            GastroVoteTheme {
                ReviewRoute(
                    barId = barId,
                    viewModel = viewModel,
                    reviewId = reviewId,
                    onGoBack = { finish() }
                )
            }
        }
    }
}
