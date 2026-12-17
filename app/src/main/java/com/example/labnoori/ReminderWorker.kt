package com.example.labnoori

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

class ReminderWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : Worker(appContext, workerParams) {

    override fun doWork(): androidx.work.ListenableWorker.Result {
        val count = 2 // fake unfinished count
        showReminder(applicationContext, count)
        return androidx.work.ListenableWorker.Result.success()
    }
}

fun scheduleDailyReminder(context: Context) {
    val workRequest = PeriodicWorkRequestBuilder<ReminderWorker>(
        1, TimeUnit.DAYS
    ).build()

    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        "daily_reminder",
        ExistingPeriodicWorkPolicy.KEEP,
        workRequest
    )
}

fun scheduleOneTimeReminder(context: Context) {
    val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
        .setInitialDelay(10, TimeUnit.SECONDS)
        .build()

    WorkManager.getInstance(context).enqueue(workRequest)
}
