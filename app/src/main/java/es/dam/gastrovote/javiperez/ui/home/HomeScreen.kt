package es.dam.gastrovote.javiperez.ui.home

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.AchievementActivity
import es.dam.gastrovote.javiperez.FavouriteActivity
import es.dam.gastrovote.javiperez.MyReviewActivity
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.RutaActivity
import es.dam.gastrovote.javiperez.SettingsActivity
import es.dam.gastrovote.javiperez.ui.components.GastroButton
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import es.dam.gastrovote.javiperez.ui.components.RouteProgress
import es.dam.gastrovote.javiperez.utils.ConnectionType

@Composable
internal fun HomeScreen(
    username: String,
    reviewedBarsCount: Int,
    totalBars: Int,
    connectionType: ConnectionType,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val shareAppText = stringResource(R.string.share_app)
    val versionName = remember(context) {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty()
    }
    var showAboutDialog by rememberSaveable { mutableStateOf(false) }
    var connectionIcon by rememberSaveable { mutableIntStateOf(R.drawable.no_wifi) }
    var connectionText by rememberSaveable { mutableIntStateOf(R.string.no_connection) }

    when (connectionType) {
        ConnectionType.WIFI -> {
            connectionIcon = R.drawable.wifi
            connectionText = R.string.wifi_connected
        }

        ConnectionType.MOBILE -> {
            connectionIcon = R.drawable.mobile_data
            connectionText = R.string.mobile_data_connected
        }

        ConnectionType.NONE -> {
            connectionIcon = R.drawable.no_wifi
            connectionText = R.string.no_connection
        }
    }

    GastroScaffold(
        modifier = modifier,
        scrollable = true,
        topBarHasOptions = true,
        activityName = stringResource(R.string.screen_home),
        moreOptions = { dismiss ->
            DropdownMenuItem(
                text = { Text(stringResource(R.string.screen_my_reviews)) },
                onClick = {
                    dismiss()
                    context.startActivity(Intent(context, MyReviewActivity::class.java))
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.screen_favourite)) },
                onClick = {
                    dismiss()
                    context.startActivity(Intent(context, FavouriteActivity::class.java))
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.screen_achievements)) },
                onClick = {
                    dismiss()
                    context.startActivity(Intent(context, AchievementActivity::class.java))
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.screen_settings)) },
                onClick = {
                    dismiss()
                    context.startActivity(Intent(context, SettingsActivity::class.java))
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_about)) },
                onClick = {
                    dismiss()
                    showAboutDialog = true
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_share_app)) },
                onClick = {
                    dismiss()
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, shareAppText)
                    }
                    context.startActivity(Intent.createChooser(shareIntent, null))
                }
            )
        }
    ) {
        Text(
            text = if (username.isBlank()) {
                stringResource(R.string.home_greeting_anonymous)
            } else {
                stringResource(R.string.home_greeting, username)
            },
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        RouteProgress(reviewedBars = reviewedBarsCount, totalBars = totalBars)


        Row(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(16.dp)
                ).
                padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                modifier = Modifier.size(16.dp),
                painter = painterResource(connectionIcon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer
            )

            Text(
                text = stringResource(connectionText),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        GastroButton(
            onClick = {
                val intent = Intent(
                    context,
                    RutaActivity::class.java
                )
                context.startActivity(intent)
            },
            buttonContent = stringResource(R.string.see_route),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth()
        )
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text(stringResource(R.string.about_title)) },
            text = {
                Text(
                    stringResource(
                        R.string.about_message,
                        versionName,
                        stringResource(R.string.app_author)
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text(stringResource(R.string.close))
                }
            }
        )
    }
}