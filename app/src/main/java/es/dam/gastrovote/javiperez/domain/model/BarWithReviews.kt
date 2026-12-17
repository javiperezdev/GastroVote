package es.dam.gastrovote.javiperez.domain.model

import androidx.room.Embedded
import androidx.room.Relation

data class BarWithReviews(
    @Embedded
    val bar: Bar,

    @Relation(
        parentColumn = "id",
        entityColumn = "barId"
    )
    val reviews: List<Review>
)