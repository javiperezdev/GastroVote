package es.dam.gastrovote.javiperez.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Bar::class,
            parentColumns = ["id"],
            childColumns = ["barId"]
        )
    ]
)
data class Review(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val barId: Int,
    val date: Long = System.currentTimeMillis(),
    val size: Int,
    val finalPrice: Double,
    val rating: Int,
    val qualityPrice: Float,
    val tags: List<String> = emptyList(),
    val comment: String,
    val liked: Boolean,
)
