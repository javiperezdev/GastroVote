package es.dam.gastrovote.javiperez.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.dam.gastrovote.javiperez.R

@Composable
internal fun TopBar(
    sectionTitle: String,
    hasBackArrow: Boolean,
    hasOptions: Boolean,
    onGoBack: () -> Unit,
    moreOptions: @Composable ColumnScope.(dismiss: () -> Unit) -> Unit = {}
) {
    var optionsExpanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (hasBackArrow) {
            IconButton(onClick = onGoBack) {
                Icon(
                    painter = painterResource(R.drawable.go_back),
                    contentDescription = stringResource(R.string.back),
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        SectionTitle(
            text = sectionTitle,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.onPrimary
        )

        if (hasOptions) {
            Box {
                IconButton(onClick = { optionsExpanded = true }) {
                    Icon(
                        painter = painterResource(R.drawable.three_dots),
                        contentDescription = stringResource(R.string.more_options),
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                DropdownMenu(
                    expanded = optionsExpanded,
                    onDismissRequest = { optionsExpanded = false }
                ) {
                    moreOptions { optionsExpanded = false }
                }
            }
        }
    }
}
