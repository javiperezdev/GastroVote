package es.dam.gastrovote.javiperez.ui.achievement

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.dam.gastrovote.javiperez.data.AchievementRepository
import es.dam.gastrovote.javiperez.domain.model.Achievement
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AchievementViewModel(application: Application) : AndroidViewModel(application) {
    private val achievementRepository = AchievementRepository(application)

    val achievements: StateFlow<List<Achievement>> = achievementRepository.getAchievements()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        viewModelScope.launch {
            achievementRepository.checkAchievements()
        }
    }
}