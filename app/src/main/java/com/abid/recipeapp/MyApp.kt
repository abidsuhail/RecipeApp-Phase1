package com.abid.recipeapp

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.cloudinary.android.MediaManager
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import com.google.firebase.firestore.MemoryCacheSettings
import com.google.firebase.firestore.MemoryEagerGcSettings
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import javax.inject.Inject


@HiltAndroidApp
class MyApp : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory


    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        disableFirebaseCache()
        val config: MutableMap<String?, String?> = HashMap()
        config["cloud_name"] = "dyatmlxim" // from Cloudinary dashboard
        MediaManager.init(this, config)
    }

    private fun disableFirebaseCache() {
        val settings = FirebaseFirestoreSettings.Builder()
            .setLocalCacheSettings(
                MemoryCacheSettings.newBuilder()
                    .setGcSettings(MemoryEagerGcSettings.newBuilder().build())
                    .build()
            )
            .build()

        FirebaseFirestore.getInstance().firestoreSettings = settings
    }
}