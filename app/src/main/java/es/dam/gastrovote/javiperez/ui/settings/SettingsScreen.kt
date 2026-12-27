package es.dam.gastrovote.javiperez.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.ui.components.FieldLabel
import es.dam.gastrovote.javiperez.ui.components.GastroButton
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import es.dam.gastrovote.javiperez.ui.components.GastroSwitch
import es.dam.gastrovote.javiperez.ui.components.gastroOutlinedTextFieldColors

@Composable
internal fun SettingsScreen(
    username: String,
    notificationsEnabled: Boolean,
    onUsernameChange: (String) -> Unit,
    onNotificationsChange: (Boolean) -> Unit,
    onTestReminder: () -> Unit,
    onGoBack: () -> Unit = {}
) {
    GastroScaffold(
        showBanner = false,
        scrollable = true,
        topBarHasBackArrow = true,
        activityName = stringResource(R.string.screen_settings),
        onGoBack = onGoBack
    ) {
        OutlinedTextField(
            value = username,
            onValueChange = onUsernameChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(R.string.username)) },
            singleLine = true,
            colors = gastroOutlinedTextFieldColors()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FieldLabel(
                text = stringResource(
                    if (notificationsEnabled) R.string.turn_off_notifications
                    else R.string.turn_on_notifications
                ),
                modifier = Modifier.weight(1f)
            )
            GastroSwitch(
                checked = notificationsEnabled,
                onCheckedChange = onNotificationsChange
            )
        }

        GastroButton(
            buttonContent = stringResource(R.string.try_reminder),
            onClick = onTestReminder,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
