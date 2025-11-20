package com.example.androidworkmanager

import androidx.work.Worker
import androidx.work.WorkerParameters
import android.content.Context
import android.util.Log

class WorkerC(val context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        try {
            val numbers = CacheFile.read(context)
            val average = numbers.average()

            CacheFile.delete(context)

            WorkerNotify.sendNotify("Среднее значение: $average", 3, context)
            Log.d("WorkManger", "WorkerC finished!")

            return Result.success()
        }catch (e: Exception){
            return Result.failure()
        }
    }
}