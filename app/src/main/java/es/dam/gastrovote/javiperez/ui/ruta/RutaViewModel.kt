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
)
class RutaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BarRepository(application)
    private val reviewRepository = ReviewRepository(application)
    private val _uiState = MutableStateFlow(RutaUiState())
    val uiState: StateFlow<RutaUiState> = _uiState.asStateFlow()


    init {
        viewModelScope.launch {
            repository.loadBars(application)
            repository.getBars().collect { bars ->
                _uiState.update { it.copy(bars = bars) }
            }
        }

        refreshPreferences()
    }

    fun refreshPreferences() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    reviewedBars = reviewRepository.getReviewedBars()
                )
            }
        }
    }
}