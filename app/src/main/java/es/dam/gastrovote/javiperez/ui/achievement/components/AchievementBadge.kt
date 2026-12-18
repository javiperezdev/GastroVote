package es.dam.gastrovote.javiperez.ui.achievement.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.R

@Composable
internal fun AchievementBadge(
    achievementId: Int,
    unlocked: Boolean,
    modifier: Modifier = Modifier
) {
    val icon = when (achievementId) {
        1 -> R.drawable.ic_achievement_first_review
        2 -> R.drawable.ic_achievement_critic
        3 -> R.drawable.ic_achievement_favourite
        4 -> R.drawable.ic_achievement_route
        else -> R.drawable.ic_achievement_first_review
    }

    Box(
        modifier = modifier
            .size(56.dp)
            .background(
                color = if (unlocked) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surfaceVariant,
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = if (unlocked) MaterialTheme.colorScheme.onPrimary
            else MaterialTheme.colorScheme.outline,
            modifier = Modifier.size(28.dp)
        )
    }
}
