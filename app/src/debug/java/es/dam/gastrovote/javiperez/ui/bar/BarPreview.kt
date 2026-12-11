package es.dam.gastrovote.javiperez.ui.bar

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.Tapa
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.ConnectionType

@Preview
@Composable
internal fun BarPreview() {
    val sampleBar = Bar(
        id = 1,
        name = "La Taberna del Puerto",
        tapa = Tapa(
            tapaId = 1,
            tapaName = "Marinera murciana",
            description = "Rosquilla crujiente con ensaladilla rusa y una anchoa.",
            price = 3.50,
            rating = 4
        ),
        phone = "+34 968 21 45 67",
        address = "Calle Mayor, 12, 30001 Murcia",
        web = "https://puertademurciarestaurante.es/"
    )
    GastroVoteTheme {
        BarScreen(
            bar = sampleBar,
            uiState = BarUiState(bar = sampleBar),
            connectionType = ConnectionType.NONE,
            onFavouriteChange = {},
            onReviewResult = { _, _, _, _ -> },
            onGoBack = {}
        )
    }
}
