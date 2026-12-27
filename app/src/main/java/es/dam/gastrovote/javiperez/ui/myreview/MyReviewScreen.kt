package es.dam.gastrovote.javiperez.ui.myreview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.BarWithReviews
import es.dam.gastrovote.javiperez.ui.asString
import es.dam.gastrovote.javiperez.ui.components.FieldLabel
import es.dam.gastrovote.javiperez.ui.components.GastroCard
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import es.dam.gastrovote.javiperez.ui.components.SectionTitle
import es.dam.gastrovote.javiperez.ui.components.SummaryLine
import es.dam.gastrovote.javiperez.ui.components.gastroOutlinedTextFieldColors
import es.dam.gastrovote.javiperez.ui.review.components.StarRow
import es.dam.gastrovote.javiperez.utils.millisToDateString

@Composable
internal fun MyReviewScreen(
    barsWithReviews: List<BarWithReviews>,
    onDeleteReview : (reviewId: Int) -> Unit,
    onEditReview : (reviewId: Int) -> Unit,
    onGoBack: () -> Unit = {}
) {
    var isMenuOpened by rememberSaveable { mutableStateOf(false) }
    var currentBar: Bar? by rememberSaveable { mutableStateOf(null) }
    var pendingDeleteId by rememberSaveable { mutableStateOf(0) }

    GastroScaffold(
        activityName = stringResource(R.string.screen_my_reviews),
        showBanner = false,
        topBarHasBackArrow = true,
        onGoBack = onGoBack
    ) {
        ExposedDropdownMenuBox(
            expanded = isMenuOpened,
            onExpandedChange = { isMenuOpened = !isMenuOpened },
        ) {

            OutlinedTextField(
                value = currentBar?.name ?: stringResource(R.string.all_bars),
                onValueChange = {},
                readOnly = true,
                label = { Text(stringResource(R.string.filter_by_bar)) },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = isMenuOpened)
                },
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth(),
                colors = gastroOutlinedTextFieldColors()
            )

            ExposedDropdownMenu(
                expanded = isMenuOpened,
                onDismissRequest = { isMenuOpened = false }
            ) {
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.all_bars)) },
                    onClick = {
                        currentBar = null
                        isMenuOpened = false
                    }
                )

                barsWithReviews.forEach { barWithReview ->
                    DropdownMenuItem(
                        text = { Text(barWithReview.bar.name) },
                        onClick = {
                            currentBar = barWithReview.bar
                            isMenuOpened = false
                        }
                    )
                }
            }
        }

        val filteredBars = if (currentBar != null) {
            barsWithReviews.filter { it.bar.id == currentBar!!.id }
        } else {
            barsWithReviews
        }

        val reviews = filteredBars
            .flatMap { barWithReview -> barWithReview.reviews.map { barWithReview.bar to it } }
            .sortedByDescending { it.second.date }

        LazyColumn {
            items(reviews) { (bar, review) ->
                GastroCard(modifier = Modifier.padding(4.dp)) {
                    var optionsExpanded by rememberSaveable { mutableStateOf(false)}

                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            SectionTitle(
                                text = bar.name,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { optionsExpanded = true }) {
                                Icon(
                                    painter = painterResource(R.drawable.three_dots),
                                    contentDescription = stringResource(R.string.more_options),
                                    modifier = Modifier.size(24.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }

                            Box {
                                DropdownMenu(
                                    expanded = optionsExpanded,
                                    onDismissRequest = { optionsExpanded = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.edit)) },
                                        leadingIcon = {
                                            Icon(
                                                painterResource(R.drawable.edit),
                                                stringResource(R.string.edit)
                                            )
                                        },
                                        onClick = { onEditReview(review.id) }
                                    )

                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.remove)) },
                                        leadingIcon = {
                                            Icon(
                                                painterResource(R.drawable.delete),
                                                stringResource(R.string.remove)
                                            )
                                        },
                                        onClick = { pendingDeleteId = review.id }
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SummaryLine(millisToDateString(review.date))
                            StarRow(review.rating, 12.sp)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            FieldLabel(
                                "${review.size.asString()} - ${
                                    stringResource(
                                        R.string.price_format,
                                        review.finalPrice
                                    )
                                }"
                            )
                        }

                        SummaryLine(review.comment)
                    }
                }
            }
        }
    }

    if (pendingDeleteId != 0) {
        AlertDialog(
            onDismissRequest = { pendingDeleteId = 0 },
            title = { Text(stringResource(R.string.delete_review_confirm_title)) },
            text = { Text(stringResource(R.string.delete_review_confirm_message)) },
            confirmButton = {
                TextButton(onClick = {
                    onDeleteReview(pendingDeleteId)
                    pendingDeleteId = 0
                }) {
                    Text(stringResource(R.string.remove))
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteId = 0 }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}


