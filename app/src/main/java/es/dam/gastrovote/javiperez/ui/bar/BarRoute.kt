package es.dam.gastrovote.javiperez.ui.bar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.dam.gastrovote.javiperez.utils.ConnectionType

@Composable
fun BarRoute(
    barId: Int,
    viewModel: BarViewModel,
    connectionType: ConnectionType,
    modifier: Modifier = Modifier,
    onGoBack: () -> Unit = {}
) {
    LaunchedEffect(barId) {
        viewModel.loadBar(barId)
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val bar = uiState.bar ?: return

    BarScreen(
        bar = bar,
        uiState = uiState,
        connectionType = connectionType,
        onFavouriteChange = { viewModel.toggleFavourite(bar.id) },
        onReviewResult = { rating, size, price, context ->
            viewModel.onReviewResult(rating, size, price, context, bar.id)
        },
        onGoBack = onGoBack,
        modifier = modifier
    )
}
