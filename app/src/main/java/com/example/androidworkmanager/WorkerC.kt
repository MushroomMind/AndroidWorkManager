package com.example.androidworkmanager

import androidx.work.Worker
import androidx.work.WorkerParameters
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.widget.Toast

class WorkerC(val context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {

        val filename = "numbers.txt"
        try {
            val numbers = context.openFileInput(filename)
                .bufferedReader()
                .readLine()
                .split(",")
                .mapNotNull { it.toIntOrNull() }

            val average = numbers.average()

            Handler(Looper.getMainLooper()).postDelayed({
                Toast.makeText(applicationContext, "Среднее значение: $average", Toast.LENGTH_SHORT)
                    .show()
            }, 2000)

            return Result.success()
        }catch (e: Exception){
            return Result.failure()
        }
    }
}