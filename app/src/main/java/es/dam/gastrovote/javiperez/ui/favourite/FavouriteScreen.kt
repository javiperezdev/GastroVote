package es.dam.gastrovote.javiperez.ui.favourite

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
import es.dam.gastrovote.javiperez.ui.ruta.components.BarCard

@Composable
internal fun FavouriteScreen(
    bars: List<Bar>,
    onGoBack: () -> Unit
) {

    GastroScaffold(
        showBanner = false,
        activityName = stringResource(R.string.screen_favourite),
        onGoBack = onGoBack,
        topBarHasBackArrow = true
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(bars) { bar ->
                BarCard(
                    bar = bar,
                    isFavourite = false,
                    isReviewed = false
                )
            }
        }
    }
}
