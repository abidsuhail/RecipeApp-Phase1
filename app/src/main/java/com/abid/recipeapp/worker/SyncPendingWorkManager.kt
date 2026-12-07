package com.abid.recipeapp.worker

import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncPendingWorkManager @Inject constructor(
    private val workManager: WorkManager,
) {
    fun enqueueRecipeUpload(recipeId: String) {
        val request = OneTimeWorkRequestBuilder<SyncPendingWork>()
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .build()
        workManager.enqueueUniqueWork("upload_recipe_${recipeId}", ExistingWorkPolicy.KEEP, request)
        workManager.getWorkInfoByIdLiveData(request.id).observeForever {
            Timber.e("work status = ${it?.state?.name}")
        }
    }

    fun cancelRecipeWork(recipeId: String) {
        workManager.cancelUniqueWork("upload_recipe_${recipeId}")
    }
}