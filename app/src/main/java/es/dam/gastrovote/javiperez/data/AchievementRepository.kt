package es.dam.gastrovote.javiperez.data

import android.content.Context
import es.dam.gastrovote.javiperez.R
import androidx.room.withTransaction
import es.dam.gastrovote.javiperez.data.local.GastroDatabase
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.domain.unlockedAchievementIds
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class AchievementRepository(context: Context) {
    private val appContext = context.applicationContext
    private val database = GastroDatabase.getInstance(appContext)
    private val dao = database.achievementDao()
    private val reviewDao = database.reviewDao()
    private val barDao = database.barDao()

    suspend fun loadAchievements() {
        database.withTransaction {
            if (dao.countAchievements() == 0) {
                dao.insertAchievement(
                    listOf(
                        achievement(1, R.string.achievement_1_name, R.string.achievement_1_description),
                        achievement(2, R.string.achievement_2_name, R.string.achievement_2_description),
                        achievement(3, R.string.achievement_3_name, R.string.achievement_3_description),
                        achievement(4, R.string.achievement_4_name, R.string.achievement_4_description)
                    )
                )
            }
        }
    }

    private fun achievement(id: Int, name: Int, description: Int) = Achievement(
        id = id,
        name = appContext.getString(name),
        description = appContext.getString(description),
        unlocked = false
    )

    suspend fun checkAchievements(): List<Achievement> {
        loadAchievements()
        val distinctBars = reviewDao.countReviewedBars()
        val favourites = barDao.countFavouriteBars()
        val totalBars = barDao.countBars()

        val metIds = unlockedAchievementIds(distinctBars, favourites, totalBars).toSet()
        val newlyUnlocked = dao.getAchievements().first().filter {
            it.id in metIds && !it.unlocked
        }
        val now = System.currentTimeMillis()

        newlyUnlocked.forEach { dao.unlockAchievement(it.id, now) }
        return newlyUnlocked.map { it.copy(unlocked = true, date = now) }
    }

    fun getAchievements(): Flow<List<Achievement>> = dao.getAchievements()

}