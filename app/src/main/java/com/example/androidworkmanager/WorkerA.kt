package com.example.androidworkmanager

import androidx.work.Worker
import androidx.work.WorkerParameters
import android.content.Context
import java.io.File
import kotlin.random.Random
import android.os.Handler
import android.widget.Toast
import android.os.Looper

class WorkerA(val context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {

        val filename = "numbers.txt"
        try {

            val numbers = IntArray(10) { Random.nextInt(1, 101) }

            File.createTempFile(filename, null, context.cacheDir)

            context.openFileOutput(filename, Context.MODE_PRIVATE).use {
                it.write(numbers.joinToString(",").toByteArray())
            }

            Handler(Looper.getMainLooper()).postDelayed({
                Toast.makeText(applicationContext, "Данные сгенерированы", Toast.LENGTH_SHORT)
                    .show()
            }, 2000)

            return Result.success()
        }catch (e: Exception){
            return Result.failure()
        }
    }
}