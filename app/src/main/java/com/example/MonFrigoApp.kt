package com.example

import android.app.Application
import com.example.data.local.AppDatabase
import com.example.notifications.ExpirationReminderReceiver
import com.example.notifications.SubscriptionNotificationHelper
import com.google.firebase.firestore.FirebaseFirestore

class MonFrigoApp : Application() {
    lateinit var localDatabase: AppDatabase
        private set

    lateinit var firestore: FirebaseFirestore
        private set

    override fun onCreate() {
        super.onCreate()
        localDatabase = AppDatabase.getInstance(this)
        firestore = FirebaseFirestore.getInstance(getString(R.string.firestore_database_id))
        ExpirationReminderReceiver.ensureChannel(this)
        SubscriptionNotificationHelper.ensureChannel(this)
    }
}
