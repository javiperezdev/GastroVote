package es.dam.gastrovote.javiperez.ui.favourite

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview
@Composable
internal fun FavouritePreview() {
    GastroVoteTheme {
        FavouriteScreen(
            bars = PreviewData.bars.map { it.copy(favourite = true) },
            onGoBack = {},
        )
    }
}
