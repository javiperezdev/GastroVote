package es.dam.gastrovote.javiperez.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import es.dam.gastrovote.javiperez.domain.model.Review
import kotlinx.coroutines.flow.Flow

@Dao
interface ReviewDao {
    @Insert
    suspend fun insertReview(review: Review)

    @Update
    suspend fun updateReview(review: Review)

    @Delete
    suspend fun deleteReview(review: Review)

    @Query("SELECT * FROM Review WHERE id = :id")
    suspend fun getReviewById(id: Int): Review?

    @Query("SELECT * FROM Review ORDER BY date DESC")
    fun getReviews(): Flow<List<Review>>

    @Query("SELECT * FROM Review WHERE barId = :barId ORDER BY date DESC")
    fun getReviewsByBar(barId: Int): Flow<List<Review>>

    @Query("SELECT AVG(rating) FROM Review WHERE barId = :barId")
    suspend fun getAverageRating(barId: Int): Double?

    @Query("SELECT DISTINCT barId FROM Review")
    suspend fun getReviewedBars(): List<Int>

    @Query("SELECT COUNT(DISTINCT barId) FROM Review")
    suspend fun countReviewedBars(): Int
    @Query("SELECT COUNT(*) FROM Review WHERE barId = :barId")
    suspend fun countReviewsFromBar(barId: Int): Int
}
