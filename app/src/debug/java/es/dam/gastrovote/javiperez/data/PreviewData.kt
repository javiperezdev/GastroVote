package es.dam.gastrovote.javiperez.data

import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.BarWithReviews
import es.dam.gastrovote.javiperez.domain.model.Review
import es.dam.gastrovote.javiperez.domain.model.Tapa
import es.dam.gastrovote.javiperez.domain.model.TapaSize
import es.dam.gastrovote.javiperez.utils.ConnectionType

object PreviewData {
    val tapa = Tapa(
        tapaId = 1,
        tapaName = "Marinera murciana",
        description = "Rosquilla crujiente con ensaladilla rusa y una anchoa.",
        price = 3.50,
    )

    val bar = Bar(
        id = 1,
        name = "La Taberna del Puerto",
        tapa = tapa,
        phone = "+34 968 21 45 67",
        address = "Calle Mayor, 12, 30001 Murcia",
        web = "https://puertademurciarestaurante.es/"
    )

    val bars = listOf(bar, bar)

    val review = Review(
        id = 1,
        barId = 1,
        date = System.currentTimeMillis(),
        size = TapaSize.TAPA,
        finalPrice = 100.0,
        rating = 5,
        qualityPrice = 9f,
        comment = "Muy rico",
        liked = true
    )

    val barWithReviews = BarWithReviews(bar, listOf(review))

    val barsWithReviews = listOf(barWithReviews, barWithReviews, barWithReviews)

    val achievements = listOf(
        Achievement(1, "Primer bocado", "Publica tu primera reseña.", true, System.currentTimeMillis()),
        Achievement(2, "Crítico gastronómico", "Reseña 3 bares distintos."),
        Achievement(3, "Corazón tapero", "Marca 3 bares como favoritos."),
        Achievement(4, "Ruta completada", "Reseña los 8 bares de la ruta.")
    )

    const val username = "Lucía"
    const val reviewedBarsCount = 3
    const val totalBars = 8
    val connectionType = ConnectionType.WIFI
}
