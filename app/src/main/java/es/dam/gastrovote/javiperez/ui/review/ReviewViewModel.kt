package es.dam.gastrovote.javiperez.ui.review

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.data.AchievementRepository
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.ReviewRepository
import es.dam.gastrovote.javiperez.domain.calculatePrice
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.Review
import es.dam.gastrovote.javiperez.domain.model.TapaSize
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ReviewUiState(
    val bar: Bar? = null,
    val finalPrice: Double = -1.0,
    val liked: Boolean = false,
    val isStudent: Boolean = false,
    val selectedSize: TapaSize = TapaSize.TAPA,
    val rating: Int = 0,
    val qualityPrice: Float = 5f,
    val vegetarian: Boolean = false,
    val glutenFree: Boolean = false,
    val spicy: Boolean = false,
    val comment: String = "",
    val showClearDialog: Boolean = false,
    val showDiscardDialog: Boolean = false,
    val reviewSaved: Boolean = false,
    val newAchievements: List<Achievement> = emptyList()
) {
    val hasUnsavedData: Boolean
        get() = rating != 0 || comment.isNotBlank() || liked || isStudent ||
                qualityPrice != 5f || selectedSize != TapaSize.TAPA ||
                vegetarian || glutenFree || spicy
}

class ReviewViewModel(application: Application) : AndroidViewModel(application) {
    private val barRepository = BarRepository(application)
    private val reviewRepository = ReviewRepository(application)
    private val achievementRepository = AchievementRepository(application)
    private val _uiState = MutableStateFlow(ReviewUiState())
    val uiState: StateFlow<ReviewUiState> = _uiState.asStateFlow()

    fun loadBar(barId: Int) {
        viewModelScope.launch {
            barRepository.getBarById(barId).collect { barWithReview ->
                _uiState.update { it.copy(bar = barWithReview?.bar) }
            }
        }
    }

    fun loadReview(reviewId: Int) {
        viewModelScope.launch {
            val review = reviewRepository.getReviewById(reviewId) ?: return@launch
            _uiState.update {
                it.copy(
                    finalPrice = review.finalPrice,
                    liked = review.liked,
                    selectedSize = review.size,
                    rating = review.rating,
                    qualityPrice = review.qualityPrice,
                    vegetarian = review.vegetarian,
                    glutenFree = review.glutenFree,
                    spicy = review.spicy,
                    comment = review.comment
                )
            }
        }
    }

    fun saveReview(review: Review) {
        viewModelScope.launch {
            if (review.id == 0) {
                reviewRepository.insertReview(review)
            } else {
                reviewRepository.updateReview(review)
            }
            val unlocked = achievementRepository.checkAchievements()
            _uiState.update { it.copy(reviewSaved = true, newAchievements = unlocked) }
        }
    }

    fun dismissAchievement() {
        _uiState.update { it.copy(newAchievements = it.newAchievements.drop(1)) }
    }

    fun onSizeChange(size: TapaSize) {
        _uiState.update { it.copy(selectedSize = size) }
    }

    fun onRatingChange(rating: Int) {
        _uiState.update { it.copy(rating = rating) }
    }

    fun onQualityPriceChange(qualityPrice: Float) {
        _uiState.update { it.copy(qualityPrice = qualityPrice) }
    }

    fun onVegetarianChange(vegetarian: Boolean) {
        _uiState.update { it.copy(vegetarian = vegetarian) }
    }

    fun onGlutenFreeChange(glutenFree: Boolean) {
        _uiState.update { it.copy(glutenFree = glutenFree) }
    }

    fun onSpicyChange(spicy: Boolean) {
        _uiState.update { it.copy(spicy = spicy) }
    }

    fun onCommentChange(comment: String) {
        _uiState.update { it.copy(comment = comment.take(200)) }
    }

    fun onLikedChange(liked: Boolean) {
        _uiState.update { it.copy(liked = liked) }
    }

    fun onStudentChange(checked: Boolean) {
        _uiState.update {
            it.copy(
                isStudent = checked,
                finalPrice = -1.0
            )
        }
    }

    fun calculateFinalPrice(): Double {
        val bar = _uiState.value.bar ?: return -1.0
        val result = calculatePrice(
            basePrice = bar.tapa.price,
            isStudent = _uiState.value.isStudent,
            tapaSize = _uiState.value.selectedSize
        )
        _uiState.update { it.copy(finalPrice = result) }
        return result
    }

    fun showClearDialog(show: Boolean) {
        _uiState.update { it.copy(showClearDialog = show) }
    }

    fun showDiscardDialog(show: Boolean) {
        _uiState.update { it.copy(showDiscardDialog = show) }
    }

    fun clearForm() {
        _uiState.update {
            it.copy(
                finalPrice = -1.0,
                liked = false,
                isStudent = false,
                selectedSize = TapaSize.TAPA,
                rating = 0,
                qualityPrice = 5f,
                vegetarian = false,
                glutenFree = false,
                spicy = false,
                comment = "",
                showClearDialog = false
            )
        }
    }
}
