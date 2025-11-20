package com.example.androidworkmanager

import androidx.work.Worker
import androidx.work.WorkerParameters
import android.content.Context
import kotlin.random.Random
import android.util.Log

class WorkerA(val context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        try {
            val numbers = List(10) { Random.nextInt(1, 101) }

            CacheFile.create(context)
            CacheFile.write(numbers, context)

            WorkerNotify.sendNotify("Данные сгенерированы", 1, context)
            Log.d("WorkManger", "WorkerA finished!")

            return Result.success()
        }catch (e: Exception){
            return Result.failure()
        }
    }
}