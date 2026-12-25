package es.dam.gastrovote.javiperez.ui.bar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.ui.achievement.components.AchievementUnlockedDialog
import es.dam.gastrovote.javiperez.utils.ConnectionType

@Composable
fun BarRoute(
    barId: Int,
    viewModel: BarViewModel,
    connectionType: ConnectionType,
    modifier: Modifier = Modifier,
    onGoBack: () -> Unit = {}
) {
    LaunchedEffect(barId) {
        viewModel.loadBar(barId)
    }

    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val barWithReview = uiState.barWithReview ?: return

    BarScreen(
        barWithReviews = barWithReview,
        uiState = uiState,
        connectionType = connectionType,
        onFavouriteChange = { viewModel.toggleFavourite(barWithReview.bar) },
        onReviewResult = { review ->
            viewModel.onReviewResult(review = review, context = context, barId = barWithReview.bar.id)
        },
        onGoBack = onGoBack,
        modifier = modifier
    )

    uiState.newAchievements.firstOrNull()?.let { achievement ->
        AchievementUnlockedDialog(
            achievement = achievement,
            onDismiss = viewModel::dismissAchievement
        )
    }
}
