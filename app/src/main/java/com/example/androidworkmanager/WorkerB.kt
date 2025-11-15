package com.example.androidworkmanager

import androidx.work.Worker
import androidx.work.WorkerParameters
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import kotlin.collections.reduce

class WorkerB(val context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {

        val filename = "numbers.txt"
        try {
            val sortedNum = context.openFileInput(filename)
                .bufferedReader()
                .readLine()
                .split(",")
                .mapNotNull { it.toIntOrNull() }
                .filter { it % 2 != 0 }

            context.openFileOutput(filename, Context.MODE_PRIVATE).use {
                it.write(sortedNum.joinToString(",").toByteArray())
            }

            Handler(Looper.getMainLooper()).postDelayed({
                Toast.makeText(applicationContext, "Данные отфильтрованы", Toast.LENGTH_SHORT)
                    .show()
            }, 3000)

            return Result.success()
        }catch (e: Exception){
            return Result.failure()
        }
    }
}