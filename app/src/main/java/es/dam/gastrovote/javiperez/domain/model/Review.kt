package es.dam.gastrovote.javiperez.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.io.Serializable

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
    val size: TapaSize,
    val finalPrice: Double,
    val rating: Int,
    val qualityPrice: Float,
    val vegetarian: Boolean = false,
    val glutenFree: Boolean = false,
    val spicy: Boolean = false,
    val comment: String,
    val liked: Boolean,
) : Serializable
