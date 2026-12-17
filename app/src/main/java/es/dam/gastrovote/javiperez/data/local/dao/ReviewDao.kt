package es.dam.gastrovote.javiperez.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import es.dam.gastrovote.javiperez.domain.model.Review

@Dao
interface ReviewDao {
    @Insert
    suspend fun insertReview(review: Review)

    @Query("SELECT DISTINCT barId FROM Review")
    suspend fun getReviewedBars(): List<Int>

}