package com.hydration.workmanager

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class LogWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        // Le message à afficher dans les logs
        Log.d("WorkManager", "Bonjour depuis WorkManager ! 👋")

        // Retourner un résultat de succès
        return Result.success()
    }
}
