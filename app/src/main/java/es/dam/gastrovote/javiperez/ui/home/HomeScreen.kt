package es.dam.gastrovote.javiperez.ui.home

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.RutaActivity
import es.dam.gastrovote.javiperez.SettingsActivity
import es.dam.gastrovote.javiperez.ui.components.GastroButton
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import es.dam.gastrovote.javiperez.ui.components.RouteProgress


@Composable
internal fun HomeScreen(
    username: String,
    reviewedCount: Int,
    totalBars: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val shareAppText = stringResource(R.string.share_app)
    val versionName = remember(context) {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty()
    }
    var showAboutDialog by remember { mutableStateOf(false) }

    GastroScaffold(
        modifier = modifier,
        scrollable = true,
        topBarHasOptions = true,
        activityName = stringResource(R.string.screen_home),
        moreOptions = { dismiss ->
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

        RouteProgress(reviewedBars = reviewedCount, totalBars = totalBars)


        Row(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Text(
                modifier = Modifier.padding(8.dp),
                text = stringResource(R.string.wifi_connected),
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