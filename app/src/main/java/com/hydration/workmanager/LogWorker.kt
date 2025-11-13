package com.hydration.workmanager

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class LogWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        android.widget.Toast.makeText(
            applicationContext,
            "Bonjour depuis WorkManager 👋",
            android.widget.Toast.LENGTH_LONG
        ).show()

        Log.d("WorkManager", "Bonjour depuis WorkManager ! 👋")
        return Result.success()
    }

}
