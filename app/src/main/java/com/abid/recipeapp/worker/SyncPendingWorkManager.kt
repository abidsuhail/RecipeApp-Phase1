package com.abid.recipeapp.worker

import androidx.work.Constraints
import androidx.work.CoroutineWorker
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
        enqueueWork<SyncPendingRecipesWork>(SyncPendingRecipesWork.getMyWorkId(recipeId))
    }

    fun enqueueFavUpload(recipeId: String) {
        enqueueWork<SyncPendingFavsWork>(SyncPendingFavsWork.getMyWorkId(recipeId))
    }

    private inline fun <reified T : CoroutineWorker> enqueueWork(workId: String) {
        val request = OneTimeWorkRequestBuilder<T>()
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .build()
        workManager.enqueueUniqueWork(workId, ExistingWorkPolicy.KEEP, request)
        workManager.getWorkInfoByIdLiveData(request.id).observeForever {
            Timber.e("${T::class.java} recipe work status = ${it?.state?.name}")
        }
    }

    private inline fun <reified T : CoroutineWorker> cancelWork(workId: String) {
        workManager.cancelUniqueWork(workId)
    }

    fun cancelRecipeWork(recipeId: String) {
        cancelWork<SyncPendingRecipesWork>(SyncPendingRecipesWork.getMyWorkId(recipeId))
    }

    fun cancelFavWork(recipeId: String) {
        cancelWork<SyncPendingFavsWork>(SyncPendingFavsWork.getMyWorkId(recipeId))
    }
}