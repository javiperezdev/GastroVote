package es.dam.gastrovote.javiperez

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.ui.achievement.components.AchievementUnlockedDialog
import es.dam.gastrovote.javiperez.ui.myreview.MyReviewScreen
import es.dam.gastrovote.javiperez.ui.myreview.MyReviewViewModel
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

class MyReviewActivity : ComponentActivity() {
    private val viewModel: MyReviewViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            GastroVoteTheme {
                MyReviewScreen(
                    barsWithReviews = uiState.barsWithReviews,
                    onDeleteReview = viewModel::deleteReview,
                    onGoBack = { finish() },
                    onEditReview = { reviewId ->
                        val barId = uiState.barsWithReviews
                            .firstOrNull { barWithReviews ->
                                barWithReviews.reviews.any { it.id == reviewId }
                            }?.bar?.id
                        if (barId != null) {
                            startActivity(
                                Intent(this, ReviewActivity::class.java).apply {
                                    putExtra("BAR_ID", barId)
                                    putExtra("REVIEW_ID", reviewId)
                                }
                            )
                        }
                    }
                )

                uiState.newAchievements.firstOrNull()?.let { achievement ->
                    AchievementUnlockedDialog(
                        achievement = achievement,
                        onDismiss = viewModel::dismissAchievement
                    )
                }
            }
        }
    }
}
