package es.dam.gastrovote.javiperez.ui.bar

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.data.AchievementRepository
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.ReviewRepository
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.BarWithReviews
import es.dam.gastrovote.javiperez.domain.model.Review
import es.dam.gastrovote.javiperez.domain.model.TapaSize
import es.dam.gastrovote.javiperez.utils.showNotification
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BarUiState(
    val barWithReview: BarWithReviews? = null,
    val totalBarsCount: Int = 0,
    val tapaSize: TapaSize? = null,
    val tapaRating: Int = -1,
    val finalPrice: Double = -1.0,
    val isFavourite: Boolean = false,
    val barAverageRating: Double? = null,
    val newAchievements: List<Achievement> = emptyList()
)

class BarViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BarRepository(application)
    private val reviewRepository = ReviewRepository(application)
    private val achievementRepository = AchievementRepository(application)
    private val preferences = UserPreferences(application)

    private val _uiState = MutableStateFlow(BarUiState())
    val uiState: StateFlow<BarUiState> = _uiState.asStateFlow()


    fun loadBar(barId: Int) {
        viewModelScope.launch {
            val total = repository.getBarsCount()
            repository.getBarById(barId).collect { barWithReview ->
                _uiState.update { state ->
                    state.copy(
                        barWithReview = barWithReview,
                        totalBarsCount = total,
                        isFavourite = barWithReview?.bar?.favourite ?: false,
                    )
                }
            }
        }

        viewModelScope.launch {
            reviewRepository.getAverageRating(barId).collect { avgRating ->
                _uiState.update { it.copy(barAverageRating = avgRating)}
            }
        }
    }


    fun toggleFavourite(bar: Bar) {
        viewModelScope.launch {
            repository.updateFavourite(bar.id, !bar.favourite)
            val unlocked = achievementRepository.checkAchievements()
            _uiState.update { it.copy(newAchievements = unlocked) }
        }
    }

    fun dismissAchievement() {
        _uiState.update { it.copy(newAchievements = it.newAchievements.drop(1)) }
    }

    fun onReviewResult(review: Review, context: Context, barId: Int) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    tapaRating = review.rating,
                    tapaSize = review.size,
                    finalPrice = review.finalPrice
                )
            }

            if ((reviewRepository.countReviewsFromBar(review.barId) == 1) && preferences.notificationsEnabled) {
                val reviewedAfter = reviewRepository.countReviewedBars()
                notifyReview(context, barId, reviewedAfter, _uiState.value.totalBarsCount)
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun notifyReview(context: Context, barId: Int, reviewed: Int, total: Int) {
        if (reviewed == total) {
            showNotification(
                context,
                context.getString(R.string.notification_route_completed),
                "",
                barId
            )
        } else {
            showNotification(
                context,
                context.getString(R.string.review_pulbished),
                context.getString(R.string.notification_review_progress, reviewed, total),
                barId
            )
        }
    }
}
