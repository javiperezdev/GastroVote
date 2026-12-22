package es.dam.gastrovote.javiperez.ui.myreview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview(showBackground = true)
@Composable
internal fun MyReviewScreenPreview() {
    GastroVoteTheme {
        MyReviewScreen(
            barsWithReviews = PreviewData.barsWithReviews,
            onDeleteReview = {},
            onEditReview = {}
        )
    }
}