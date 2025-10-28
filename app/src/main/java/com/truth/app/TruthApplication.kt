package com.truth.app

import android.app.Application

class TruthApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Create the notification channel for high-priority alerts
        NotificationHelper.createNotificationChannel(this)
    }
}
