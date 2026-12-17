package es.dam.gastrovote.javiperez.data

import android.content.Context
import es.dam.gastrovote.javiperez.data.local.GastroDatabase
import es.dam.gastrovote.javiperez.domain.model.Review

class ReviewRepository(context: Context) {
    private val dao = GastroDatabase.getInstance(context).reviewDao()

    suspend fun insertReview(review: Review) = dao.insertReview(review)
    suspend fun getReviewedBars() = dao.getReviewedBars()
}