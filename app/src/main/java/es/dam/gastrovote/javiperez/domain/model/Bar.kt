package es.dam.gastrovote.javiperez.domain.model

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Bar(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String,
    @Embedded
    val tapa: Tapa,
    val phone: String,
    val address: String,
    val web: String
)
