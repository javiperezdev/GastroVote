package es.dam.gastrovote.javiperez.ui.review

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.domain.model.Review
import es.dam.gastrovote.javiperez.ui.achievement.components.AchievementUnlockedDialog
import es.dam.gastrovote.javiperez.ui.mapRatingToComment
import kotlin.Int

@Composable
fun ReviewRoute(
    barId: Int,
    viewModel: ReviewViewModel,
    modifier: Modifier = Modifier,
    reviewId: Int = 0,
    onGoBack: () -> Unit = {}
) {
    LaunchedEffect(barId, reviewId) { // Only executes once and when barId or reviewId changes
        viewModel.loadBar(barId)
        if (reviewId != 0) viewModel.loadReview(reviewId)
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val bar = uiState.bar ?: return

    val activity = LocalActivity.current
    val tapa = bar.tapa
    val originalPrice = tapa.price

    BackHandler(enabled = uiState.hasUnsavedData) {
        viewModel.showDiscardDialog(true)
    }

    LaunchedEffect(uiState.reviewSaved, uiState.newAchievements) {
        if (uiState.reviewSaved && uiState.newAchievements.isEmpty()) {
            activity?.finish()
        }
    }

    val context = LocalContext.current

    val studentReminder = stringResource(R.string.student_card_reminder)
    val publishReview = stringResource(R.string.review_pulbished)
    val rateTapa = stringResource(R.string.rate_tapa)
    val formCleared = stringResource(R.string.form_cleared)

    ReviewScreen(
        bar = bar.name,
        tapa = tapa,
        originalPrice = originalPrice,
        liked = uiState.liked,
        isStudent = uiState.isStudent,
        finalPrice = uiState.finalPrice,
        selectedSize = uiState.selectedSize,
        onSizeChange = viewModel::onSizeChange,
        rating = uiState.rating,
        qualityPrice = uiState.qualityPrice,
        onQualityPriceChange = viewModel::onQualityPriceChange,
        vegetarian = uiState.vegetarian,
        onVegetarianChange = viewModel::onVegetarianChange,
        glutenFree = uiState.glutenFree,
        onGlutenFreeChange = viewModel::onGlutenFreeChange,
        spicy = uiState.spicy,
        onSpicyChange = viewModel::onSpicyChange,
        comment = uiState.comment,
        onCommentChange = viewModel::onCommentChange,
        onLikedChange = viewModel::onLikedChange,
        onStudentChange = { checked ->
            viewModel.onStudentChange(checked)
            if (checked) {
                showToast(text = studentReminder, context = context)
            }
        },
        onPublish = {
            if (uiState.rating == 0) {
                showToast(text = rateTapa, context = context)
            } else {
                val result = viewModel.calculateFinalPrice()

                val review = Review(
                    id = reviewId,
                    barId = barId,
                    size = uiState.selectedSize,
                    finalPrice = result,
                    rating = uiState.rating,
                    qualityPrice = uiState.qualityPrice,
                    vegetarian = uiState.vegetarian,
                    glutenFree = uiState.glutenFree,
                    spicy = uiState.spicy,
                    comment = uiState.comment,
                    liked = uiState.liked
                )



                val resultIntent = Intent().apply {
                    putExtra("review", review)
                }

                activity?.setResult(Activity.RESULT_OK, resultIntent)
                showToast(text = publishReview, context = context)
                viewModel.saveReview(review)
            }
        },
        showClearDialog = uiState.showClearDialog,
        onClearRequest = { viewModel.showClearDialog(true) },
        onClearConfirm = {
            viewModel.clearForm()
            showToast(text = formCleared, context = context)
        },
        onClearDismiss = { viewModel.showClearDialog(false) },
        onRatingChange = viewModel::onRatingChange,
        ratingComment = stringResource(mapRatingToComment(uiState.rating)),
        modifier = modifier,
        onGoBack = {
            if (uiState.hasUnsavedData) viewModel.showDiscardDialog(true) else onGoBack()
        }
    )

    uiState.newAchievements.firstOrNull()?.let { achievement ->
        AchievementUnlockedDialog(
            achievement = achievement,
            onDismiss = viewModel::dismissAchievement
        )
    }

    if (uiState.showDiscardDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.showDiscardDialog(false) },
            title = { Text(stringResource(R.string.discard_confirm_title)) },
            text = { Text(stringResource(R.string.discard_confirm_message)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.showDiscardDialog(false)
                    activity?.finish()
                }) {
                    Text(stringResource(R.string.discard_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.showDiscardDialog(false) }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

private fun showToast(text: String, context: Context) {
    Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
}
