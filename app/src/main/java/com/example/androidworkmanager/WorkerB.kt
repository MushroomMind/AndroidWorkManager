package com.example.androidworkmanager

import androidx.work.Worker
import androidx.work.WorkerParameters
import android.content.Context
import android.util.Log

class WorkerB(val context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        try {
            val sortedNum = CacheFile.read(context).filter { it % 2 == 0 }

            CacheFile.write(sortedNum ,context)

            WorkerNotify.sendNotify("Данные отфильтрованы", 2, context)
            Log.d("WorkManger", "WorkerB finished!")

            return Result.success()
        }catch (e: Exception){
            return Result.failure()
        }
    }
}