package es.dam.gastrovote.javiperez.ui.bar

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.Intent.ACTION_SEND
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.IntentCompat
import androidx.core.net.toUri
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.ReviewActivity
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.domain.model.Bar
import es.dam.gastrovote.javiperez.domain.model.TapaSize
import es.dam.gastrovote.javiperez.ui.asString
import es.dam.gastrovote.javiperez.ui.components.GastroButton
import es.dam.gastrovote.javiperez.ui.components.GastroScaffold
import es.dam.gastrovote.javiperez.ui.components.SectionTitle
import es.dam.gastrovote.javiperez.ui.components.SummaryLine
import es.dam.gastrovote.javiperez.ui.mapRatingToComment
import es.dam.gastrovote.javiperez.ui.review.components.TapaCard
import es.dam.gastrovote.javiperez.utils.ConnectionType
import es.dam.gastrovote.javiperez.utils.showNotification

@Composable
internal fun BarScreen(
    modifier: Modifier = Modifier,
    barId: Int,
    onGoBack: () -> Unit,
    connectionType: ConnectionType
) {
    GastroScaffold(
        modifier = modifier,
        scrollable = true,
        showBanner = false,
        topBarHasBackArrow = true,
        activityName = stringResource(R.string.screen_bar),
        onGoBack = onGoBack
    ) {
        val bar = null as Bar // TODO: get the bar from the database
        val locale = LocalConfiguration.current.locales[0] // Get the first country selected in the device
        val context = LocalContext.current
        val preferences = remember { UserPreferences(context) }
        val shareTapa = stringResource(R.string.share_tapa, bar.tapa.tapaName, bar.name)
        var tapaSize by rememberSaveable(bar.id) { mutableStateOf<TapaSize?>(null) }
        var tapaRating by rememberSaveable(bar.id) { mutableIntStateOf(-1) }
        var finalPrice by rememberSaveable(bar.id) { mutableDoubleStateOf(-1.0) }
        var isFavourite by rememberSaveable(bar.id) {
            mutableStateOf(bar.id in preferences.favouriteBars)
        }

        val launcher = rememberLauncherForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK) {
                tapaRating = result.data?.getIntExtra("tapaRating", -1) ?: -1
                tapaSize = result.data?.let {
                    IntentCompat.getSerializableExtra(it, "tapaSize", TapaSize::class.java)
                }
                finalPrice = result.data?.getDoubleExtra("finalPrice", -1.0) ?: -1.0
                val alreadyReviewed = bar.id in preferences.reviewedBars
                preferences.reviewedBars = preferences.reviewedBars + bar.id
                if (!alreadyReviewed && preferences.notificationsEnabled) {
                    notifyReview(context, bar.id, preferences.reviewedBars.size, 0) // Change this with a real value when data is passed from the db (is the bars size)
                }
            }
        }

        TapaCard(
            tapa = bar.tapa,
            isFavourite = isFavourite,
            onFavouriteChange = {
                isFavourite = !isFavourite
                preferences.favouriteBars = if (isFavourite) {
                    preferences.favouriteBars + bar.id
                } else {
                    preferences.favouriteBars - bar.id
                }
            },
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            SummaryLine("${bar.address} - ${bar.phone}")
            SummaryLine(
                stringResource(
                    when (connectionType) {
                        ConnectionType.WIFI -> R.string.wifi_connected
                        ConnectionType.MOBILE -> R.string.mobile_data_connected
                        ConnectionType.NONE -> R.string.bar_web_offline
                    }
                )
            )


            Column {
                Row(
                    modifier = modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GastroButton(
                        modifier = Modifier.weight(0.5f),
                        buttonContent = stringResource(R.string.bar_call),
                        color = MaterialTheme.colorScheme.primary,
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL)
                            intent.data = "tel:${bar.phone}".toUri()
                            if (intent.resolveActivity(context.packageManager) != null) {
                                context.startActivity(intent)
                            }
                        }
                    )
                    GastroButton(
                        modifier = Modifier.weight(0.5f),
                        buttonContent = stringResource(R.string.bar_web),
                        color = MaterialTheme.colorScheme.primary,
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW)
                            intent.data = bar.web.toUri()
                            if (intent.resolveActivity(context.packageManager) != null) {
                                context.startActivity(intent)
                            }
                        },
                        enabled = connectionType != ConnectionType.NONE
                    )
                }

                Row(
                    modifier = modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GastroButton(
                        modifier = Modifier.weight(0.5f),
                        buttonContent = stringResource(R.string.bar_location),
                        color = MaterialTheme.colorScheme.primary,
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW)
                            intent.data = "geo:0,0?q=${bar.address}".toUri()
                            if (intent.resolveActivity(context.packageManager) != null) {
                                context.startActivity(intent)
                            }
                        }
                    )
                    GastroButton(
                        modifier = Modifier.weight(0.5f),
                        buttonContent = stringResource(R.string.bar_share),
                        color = MaterialTheme.colorScheme.primary,
                        onClick = {
                            val intent = Intent().apply {
                                action = ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, shareTapa)
                                type = "text/plain"
                            }

                            if (intent.resolveActivity(context.packageManager) != null) {
                                context.startActivity(Intent.createChooser(intent, null))
                            }
                        }
                    )
                }
            }

            SectionTitle(text = stringResource(R.string.your_review))

            if (tapaRating != -1 && tapaSize != null && finalPrice != -1.0) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // !! is used when we now the values aren't null (this case is a good example)
                    SummaryLine("${stringResource(R.string.size)}: ${tapaSize!!.asString()}")
                    SummaryLine(
                        "${stringResource(R.string.rating)}: " +
                                stringResource(
                                    R.string.rating_with_comment,
                                    tapaRating,
                                    stringResource(mapRatingToComment(tapaRating))
                                )
                    )
                    SummaryLine(
                        "${stringResource(R.string.summary_final_price)} ${
                            stringResource(
                                R.string.price_format,
                                "%.2f".format(locale, finalPrice)
                            )
                        }"
                    )
                }
            }

            GastroButton(
                modifier = Modifier.fillMaxWidth(),
                buttonContent = stringResource(R.string.write_review),
                color = MaterialTheme.colorScheme.secondary,
                onClick = {
                    val intent = Intent(context, ReviewActivity::class.java)
                    intent.putExtra("BAR_ID", barId)
                    launcher.launch(intent)
                }
            )
        }
    }
}

@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
private fun notifyReview(context: Context, barId: Int, reviewed: Int, total: Int) {
    if (reviewed == total) {
        showNotification(
            context,
            context.getString(R.string.notification_route_completed),
            "",
            barId
        )
    } else {
        showNotification(
            context,
            context.getString(R.string.review_pulbished),
            context.getString(R.string.notification_review_progress, reviewed, total),
            barId
        )
    }
}