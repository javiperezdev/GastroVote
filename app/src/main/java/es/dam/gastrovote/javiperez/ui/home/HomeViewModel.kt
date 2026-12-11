package es.dam.gastrovote.javiperez.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.data.BarRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class HomeUiState(
    val reviewedBarsCount: Int = 0
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BarRepository(application)
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()


    init {
        viewModelScope.launch {
            repository.loadBars(application)
            _uiState.update {  it.copy(reviewedBarsCount = repository.getBarsCount()) }
        }
    }
}