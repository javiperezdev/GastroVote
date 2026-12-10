package es.dam.gastrovote.javiperez.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import es.dam.gastrovote.javiperez.domain.model.Bar
import kotlinx.coroutines.flow.Flow
@Dao
interface BarDao {
    @Query("SELECT * FROM Bar")
    fun getBars(): Flow<List<Bar>>

    @Insert
    suspend fun insertBars(bars: List<Bar>)

    @Query("SELECT COUNT(*) FROM Bar")
    suspend fun countBars(): Int
}
