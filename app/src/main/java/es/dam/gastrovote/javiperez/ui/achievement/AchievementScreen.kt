package es.dam.gastrovote.javiperez.ui.achievement

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.domain.model.Achievement
import es.dam.gastrovote.javiperez.ui.achievement.components.AchievementBadge
import es.dam.gastrovote.javiperez.ui.components.GastroCard
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import java.text.DateFormat
import java.util.Date

@Composable
internal fun AchievementScreen(
    onGoBack: () -> Unit,
    viewModel: AchievementViewModel,
    modifier: Modifier = Modifier
) {
    val achievements by viewModel.achievements.collectAsState(initial = emptyList())
    AchievementContent(achievements = achievements, onGoBack = onGoBack, modifier = modifier)
}

@Composable
internal fun AchievementContent(
    achievements: List<Achievement>,
    onGoBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    GastroScaffold(
        activityName = stringResource(R.string.screen_achievements),
        modifier = modifier,
        showBanner = false,
        scrollable = false,
        topBarHasBackArrow = true,
        onGoBack = onGoBack,
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(achievements, key = { it.id }) { achievement ->
                GastroCard(modifier = Modifier.height(210.dp)) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        AchievementBadge(
                            achievementId = achievement.id,
                            unlocked = achievement.unlocked
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = achievement.name,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = if (achievement.unlocked) {
                                    MaterialTheme.colorScheme.onSurface
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                            Text(
                                text = achievement.description,
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = if (achievement.unlocked && achievement.date > 0) {
                                remember(achievement.date) {
                                    DateFormat.getDateInstance(DateFormat.SHORT)
                                        .format(Date(achievement.date))
                                }
                            } else {
                                stringResource(R.string.achievement_pending)
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (achievement.unlocked) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (achievement.unlocked) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline
                            }
                        )
                    }
                }
            }
        }
    }
}
