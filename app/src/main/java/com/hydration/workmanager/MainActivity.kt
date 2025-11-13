package com.hydration.workmanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Étape 1 : Créer une requête de travail (OneTimeWorkRequest)
        val logWorkRequest = OneTimeWorkRequestBuilder<LogWorker>().build()

        // Étape 2 : Planifier la tâche
        WorkManager.getInstance(this).enqueue(logWorkRequest)
    }
}
