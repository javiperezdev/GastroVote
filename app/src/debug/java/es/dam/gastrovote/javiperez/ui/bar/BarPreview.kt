package es.dam.gastrovote.javiperez.ui.bar

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme
import es.dam.gastrovote.javiperez.utils.ConnectionType

@Preview
@Composable
internal fun BarPreview() {
    GastroVoteTheme {
        BarScreen(
            barWithReviews = PreviewData.barWithReviews,
            uiState = BarUiState(barWithReview = PreviewData.barWithReviews),
            connectionType = ConnectionType.NONE,
            onFavouriteChange = {},
            onReviewResult = {},
            onGoBack = {}
        )
    }
}