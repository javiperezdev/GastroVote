package es.dam.gastrovote.javiperez.ui.achievement

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview
@Composable
internal fun AchievementPreview() {
    GastroVoteTheme {
        AchievementContent(
            onGoBack = {},
            achievements = listOf(
                Achievement(1, "Primer bocado", "Publica tu primera reseña.", true, System.currentTimeMillis()),
                Achievement(2, "Crítico gastronómico", "Reseña 3 bares distintos."),
                Achievement(3, "Corazón tapero", "Marca 3 bares como favoritos."),
                Achievement(4, "Ruta completada", "Reseña los 8 bares de la ruta.")
            ),
        )
    }
}