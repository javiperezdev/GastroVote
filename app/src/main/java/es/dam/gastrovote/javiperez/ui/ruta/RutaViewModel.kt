package es.dam.gastrovote.javiperez.ui.ruta

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.ReviewRepository
import es.dam.gastrovote.javiperez.domain.model.Bar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class RutaUiState(
    val bars: List<Bar> = emptyList(),
    val reviewedBars: List<Int> = emptyList(),
    val reviewedBarsCount: Int = 0,
    val averageRatings: Map<Int, Double> = emptyMap(),
)
class RutaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BarRepository(application)
    private val reviewRepository = ReviewRepository(application)
    private val _uiState = MutableStateFlow(RutaUiState())
    val uiState: StateFlow<RutaUiState> = _uiState.asStateFlow()


    init {
        viewModelScope.launch {
            repository.loadBars(application)
            repository.getBarsWithReviews().collect { barsWithReviews ->
                _uiState.update {
                    it.copy(
                        bars = barsWithReviews.map { barWithReviews -> barWithReviews.bar },
                        averageRatings = barsWithReviews.associate { barWithReviews ->
                            val reviews = barWithReviews.reviews
                            barWithReviews.bar.id to if (reviews.isEmpty()) {
                                0.0
                            } else {
                                reviews.map { review -> review.rating }.average()
                            }
                        }
                    )
                }
            }
        }

        refreshPreferences()
    }

    fun refreshPreferences() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    reviewedBars = reviewRepository.getReviewedBars(),
                    reviewedBarsCount = reviewRepository.countReviewedBars()
                )
            }
        }
    }
}