package com.example.androidworkmanager

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import androidx.work.WorkManager
import androidx.work.OneTimeWorkRequestBuilder

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {

            val  workerA = OneTimeWorkRequestBuilder<WorkerA>().build()
            val  workerB = OneTimeWorkRequestBuilder<WorkerB>().build()
            val  workerC = OneTimeWorkRequestBuilder<WorkerC>().build()

            WorkManager.getInstance(this)
                .beginWith(workerA)
                .then(workerB)
                .then(workerC)
                .enqueue()
        }
    }
}