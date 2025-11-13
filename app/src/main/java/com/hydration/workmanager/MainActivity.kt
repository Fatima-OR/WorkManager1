package com.hydration.workmanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.work.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ✅ Définir les contraintes (facultatif)
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED) // Nécessite Internet
            .setRequiresBatteryNotLow(true) // Batterie pas faible
            .build()

        // ✅ Créer la requête pour LogWorker
        val logWorkRequest = OneTimeWorkRequestBuilder<LogWorker>()
            .setConstraints(constraints)
            .build()

        // ✅ Lancer la tâche avec WorkManager
        WorkManager.getInstance(this).enqueue(logWorkRequest)
    }
}
