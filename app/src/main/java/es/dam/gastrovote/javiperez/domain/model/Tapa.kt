package es.dam.gastrovote.javiperez.domain.model

data class Tapa (
    val tapaId: Int,
    val tapaName: String,
    val description: String,
    val price: Double,
    val rating: Int,
    val size: TapaSize = TapaSize.TAPA,
)

enum class TapaSize {
    TAPA,
    HALF_PORTION,
    PORTION
}