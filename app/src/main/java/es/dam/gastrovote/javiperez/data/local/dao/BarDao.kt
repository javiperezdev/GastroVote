package es.dam.gastrovote.javiperez.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.BarWithReviews
import kotlinx.coroutines.flow.Flow

@Dao
interface BarDao {
    @Query("SELECT * FROM Bar")
    fun getBars(): Flow<List<Bar>>

    @Query("SELECT * FROM BAR WHERE favourite = 1")
    fun getFavouriteBars(): Flow<List<Bar>>

    @Transaction
    @Query("SELECT * FROM Bar WHERE id = :id")
    fun getBarById(id: Int): Flow<BarWithReviews?>

    @Insert
    suspend fun insertBars(bars: List<Bar>)

    @Query("SELECT COUNT(DISTINCT(id)) FROM Bar")
    suspend fun countBars(): Int

    @Query("SELECT COUNT(*) FROM Bar WHERE favourite = 1")
    suspend fun countFavouriteBars(): Int

    @Query("UPDATE Bar SET favourite = :isFavourite WHERE id = :id")
    suspend fun updateFavourite(id: Int, isFavourite: Boolean)

    @Transaction
    @Query("SELECT * FROM Bar")
    fun getBarsWithReviews(): Flow<List<BarWithReviews>>
}
