package es.dam.gastrovote.javiperez.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.data.AchievementRepository
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.ReviewRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class HomeUiState(
    val reviewedBarsCount: Int = 0,
    val totalBars: Int = 0
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val barRepository = BarRepository(application)
    private val reviewRepository = ReviewRepository(application)
    private val achievementRepository = AchievementRepository(application)
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()


    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            barRepository.loadBars(getApplication())
            achievementRepository.checkAchievements()
            val reviewed = reviewRepository.getReviewedBars().size
            val total = barRepository.getBarsCount()
            _uiState.update {
                it.copy(
                    reviewedBarsCount = reviewed,
                    totalBars = total
                )
            }
        }
    }
}