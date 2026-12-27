package es.dam.gastrovote.javiperez.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import es.dam.gastrovote.javiperez.R
import es.dam.gastrovote.javiperez.data.BarRepository
import es.dam.gastrovote.javiperez.data.ReviewRepository
import es.dam.gastrovote.javiperez.data.local.UserPreferences
import es.dam.gastrovote.javiperez.utils.showNotification
import java.util.concurrent.TimeUnit

class WorkerReminder(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val preferences = UserPreferences(applicationContext)
        if (!preferences.notificationsEnabled) return Result.success()

        val barRepository = BarRepository(applicationContext)
        barRepository.loadBars(applicationContext)
        val missing = barRepository.getBarsCount() - ReviewRepository(applicationContext).countReviewedBars()
        if (missing <= 0) return Result.success()

        showNotification(
            applicationContext,
            applicationContext.getString(R.string.app_name),
            applicationContext.getString(R.string.notification_daily_reminder, missing),
            REMINDER_NOTIFICATION_ID
        )
        return Result.success()
    }

    companion object {
        private const val UNIQUE_WORK_NAME = "daily_route_reminder"
        private const val REMINDER_NOTIFICATION_ID = 1001

        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<WorkerReminder>(1, TimeUnit.DAYS)
                .setConstraints(
                    Constraints.Builder()
                        .setRequiresBatteryNotLow(true)
                        .build()
                )
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }

        fun runNow(context: Context) {
            WorkManager.getInstance(context)
                .enqueue(OneTimeWorkRequestBuilder<WorkerReminder>().build())
        }
    }
}
