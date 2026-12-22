package es.dam.gastrovote.javiperez.data

import android.content.Context
import es.dam.gastrovote.javiperez.data.local.GastroDatabase
import es.dam.gastrovote.javiperez.domain.model.Review
import kotlinx.coroutines.flow.Flow

class ReviewRepository(context: Context) {
    private val dao = GastroDatabase.getInstance(context).reviewDao()

    suspend fun insertReview(review: Review) = dao.insertReview(review)
    suspend fun updateReview(review: Review) = dao.updateReview(review)
    suspend fun deleteReview(reviewId: Int) = dao.deleteReview(reviewId)
    suspend fun getReviewById(id: Int) = dao.getReviewById(id)
    fun getReviews(): Flow<List<Review>> = dao.getReviews()
    fun getReviewsByBar(barId: Int): Flow<List<Review>> = dao.getReviewsByBar(barId)
    fun getAverageRating(barId: Int): Flow<Int> = dao.getAverageRating(barId)
    suspend fun getReviewedBars() = dao.getReviewedBars()
    suspend fun countReviewedBars() = dao.countReviewedBars()
    suspend fun countReviewsFromBar(barId: Int) = dao.countReviewsFromBar(barId)
}
