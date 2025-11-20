package com.example.androidworkmanager

import java.io.File
import android.content.Context

object CacheFile {
    private const val FILE_NAME = "numbers.txt"

    fun create (context: Context) {
        File.createTempFile(FILE_NAME, null, context.cacheDir)
    }

    fun read (context: Context): List<Int> {
        val data = context.openFileInput(FILE_NAME)
            .bufferedReader()
            .readLine()
            .split(",")
            .mapNotNull { it.toIntOrNull() }
        return data
    }

    fun write (data: List<Int>, context: Context) {
        context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE).use {
            it.write(data.joinToString(",").toByteArray())
        }
    }

    fun delete (context: Context) {
        context.deleteFile(FILE_NAME)
    }
}