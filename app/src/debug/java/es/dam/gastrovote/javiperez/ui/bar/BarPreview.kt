package es.dam.gastrovote.javiperez.ui.bar

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.ConnectionType

@Preview
@Composable
internal fun BarPreview() {
    val sampleBar = PreviewData.bar
    GastroVoteTheme {
        BarScreen(
            bar = sampleBar,
            uiState = BarUiState(bar = sampleBar),
            connectionType = ConnectionType.NONE,
            onFavouriteChange = {},
            onReviewResult = {},
            onGoBack = {}
        )
    }
}