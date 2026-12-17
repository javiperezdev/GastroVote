package es.dam.gastrovote.javiperez.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Achievement (
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String,
    val unlocked: Boolean = false,
    val date: Long = 0 // When the achievement it's unlocked date is setted
)