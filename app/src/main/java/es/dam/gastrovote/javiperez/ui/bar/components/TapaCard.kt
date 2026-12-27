package es.dam.gastrovote.javiperez.ui.bar.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.domain.model.Tapa
import es.dam.gastrovote.javiperez.ui.components.GastroCard
import es.dam.gastrovote.javiperez.ui.review.components.StarRow
import kotlin.math.roundToInt

@Composable
internal fun TapaCard(rating: Double?, tapa: Tapa, isFavourite: Boolean, onFavouriteChange: () -> Unit) {
    val locale = LocalConfiguration.current.locales[0]
    val tapaPrice = "%.2f".format(locale, tapa.price)

    GastroCard {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = tapa.tapaName,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                IconButton(onClick = onFavouriteChange) {
                    Image(
                        painter = painterResource(
                            if (isFavourite) R.drawable.favourite else R.drawable.not_favourite
                        ),
                        contentDescription = stringResource(R.string.favourite),
                        modifier = Modifier.size(26.dp),
                        colorFilter = if (isFavourite) {
                            null
                        } else {
                            ColorFilter.tint(MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    )
                }
            }

            Text(
                text = tapa.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(R.string.price_format, tapaPrice),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    if (rating == null) {
                        Text(
                            text = stringResource(R.string.not_rated),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    else {
                        StarRow(
                            rating = rating.roundToInt(),
                            starSize = 18.sp
                        )
                        Text(
                            text = stringResource(
                                R.string.average_rating,
                                "%.1f".format(locale, rating)
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
