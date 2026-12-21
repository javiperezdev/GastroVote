package es.dam.gastrovote.javiperez.ui.achievement

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import es.dam.gastrovote.javiperez.data.PreviewData
import es.dam.gastrovote.javiperez.ui.theme.GastroVoteTheme

@Preview
@Composable
internal fun AchievementPreview() {
    GastroVoteTheme {
        AchievementContent(
            onGoBack = {},
            achievements = PreviewData.achievements,
        )
    }
}