package es.dam.gastrovote.javiperez.ui.ruta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import es.dam.gastrovote.javiperez.ui.components.RouteProgress
import es.dam.gastrovote.javiperez.ui.ruta.components.BarCard

@Composable
internal fun RutaScreen(
    bars: List<Bar>,
    modifier: Modifier = Modifier,
    reviewedBars: List<Int> = emptyList(),
    reviewedBarsCount: Int = reviewedBars.size,
    averageRatings: Map<Int, Double> = emptyMap(),
    onGoBack: () -> Unit,
) {
    GastroScaffold(
        modifier = modifier,
        showBanner = false,
        topBarHasBackArrow = true,
        activityName = stringResource(R.string.screen_ruta),
        onGoBack = onGoBack
    ) {
        RouteProgress(reviewedBars = reviewedBarsCount, totalBars = bars.size)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(bars) { bar ->
                BarCard(
                    bar = bar,
                    isFavourite = bar.favourite,
                    isReviewed = bar.id in reviewedBars,
                    averageRating = averageRatings[bar.id],
                )
            }
        }
    }
}
