package com.abid.recipeapp.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.abid.recipeapp.data.repository.RecipeRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import timber.log.Timber

@HiltWorker
class SyncPendingWork @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val repository: RecipeRepository
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        return try {
            repository.syncPendingFavs()
            repository.syncAllPendingRecipes()
            Result.success()
        } catch (e: Exception) {
            Timber.e("doWork => ${e.message}")
            Result.failure()
        }
    }
}
