package es.dam.gastrovote.javiperez.ui.ruta

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview
@Composable
internal fun RutaPreview() {
    GastroVoteTheme {
        RutaScreen(
            bars = PreviewData.bars,
            onGoBack = {}
        )
    }
}