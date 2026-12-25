package es.dam.gastrovote.javiperez.ui.myreview

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.data.AchievementRepository
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.ReviewRepository
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.domain.model.BarWithReviews
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MyReviewUiState(
    val barsWithReviews: List<BarWithReviews> = emptyList(),
    val newAchievements: List<Achievement> = emptyList()
)

class MyReviewViewModel(application: Application) : AndroidViewModel(application) {
    private val barRepository = BarRepository(application)
    private val reviewRepository = ReviewRepository(application)
    private val achievementRepository = AchievementRepository(application)
    private val _uiState = MutableStateFlow(MyReviewUiState())
    val uiState: StateFlow<MyReviewUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            barRepository.loadBars(application)
            barRepository.getBarsWithReviews().collect { barsWithReviews ->
                _uiState.update {
                    it.copy(barsWithReviews = barsWithReviews.filter { bar -> bar.reviews.isNotEmpty() })
                }
            }
        }
    }

    fun deleteReview(reviewId: Int) {
        viewModelScope.launch {
            reviewRepository.deleteReview(reviewId)
            val unlocked = achievementRepository.checkAchievements()
            _uiState.update { it.copy(newAchievements = unlocked) }
        }
    }

    fun dismissAchievement() {
        _uiState.update { it.copy(newAchievements = it.newAchievements.drop(1)) }
    }
}
