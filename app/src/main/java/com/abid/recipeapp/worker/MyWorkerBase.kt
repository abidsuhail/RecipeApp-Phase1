package com.abid.recipeapp.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

abstract class MyWorkerBase(
    ctx: Context,
    params: WorkerParameters
) : CoroutineWorker(ctx, params)