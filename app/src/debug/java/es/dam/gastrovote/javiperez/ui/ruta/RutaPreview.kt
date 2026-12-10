package es.dam.gastrovote.javiperez.ui.ruta

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview
@Composable
internal fun BarPreview() {
    GastroVoteTheme {
        val bars = null as List<Bar> // Change this with a real value when data is passed from the db
            RutaScreen(
                bars = bars,
                onGoBack = {}
            )
    }
}