package es.dam.gastrovote.javiperez.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import es.dam.gastrovote.javiperez.domain.model.Achievement
import kotlinx.coroutines.flow.Flow

@Dao
interface AchievementDao {
    @Insert
    suspend fun insertAchievement(achievements: List<Achievement>)

    @Query("SELECT * FROM Achievement")
    fun getAchievements(): Flow<List<Achievement>>

    @Query("SELECT COUNT(*) FROM Achievement")
    suspend fun countAchievements(): Int

    @Query("UPDATE Achievement SET unlocked = 1, date = :date WHERE id = :id")
    suspend fun unlockAchievement(id: Int, date: Long = System.currentTimeMillis())
}
