package es.dam.gastrovote.javiperez.ui.review

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 1800
)
@Composable
private fun ReviewScreenPreview() {
    val tapa = PreviewData.tapa
    GastroVoteTheme(darkTheme = false) {
        ReviewScreen(
            bar = PreviewData.bar.name,
            tapa = tapa,
            originalPrice = tapa.price,
            liked = false,
            isStudent = false,
            finalPrice = -1.0,
            selectedSize = tapa.size,
            onSizeChange = {},
            rating = 0,
            qualityPrice = 5f,
            onQualityPriceChange = {},
            vegetarian = false,
            onVegetarianChange = {},
            glutenFree = false,
            onGlutenFreeChange = {},
            spicy = false,
            onSpicyChange = {},
            comment = "",
            onCommentChange = {},
            onLikedChange = {},
            onStudentChange = {},
            onPublish = {},
            showClearDialog = false,
            onClearRequest = {},
            onClearConfirm = {},
            onClearDismiss = {},
            onRatingChange = {},
            ratingComment = "",
        )
    }
}