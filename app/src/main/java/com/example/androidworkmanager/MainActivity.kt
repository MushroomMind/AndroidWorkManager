package com.example.androidworkmanager

import android.Manifest
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import androidx.work.WorkManager
import androidx.work.OneTimeWorkRequestBuilder
import java.util.concurrent.TimeUnit
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : AppCompatActivity() {

    private lateinit var requestPermissionLauncher: ActivityResultLauncher<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                startChain()
            } else {
                Toast.makeText(this, "Tребуется разрешение на отправку уведомлений", Toast.LENGTH_SHORT).show()
            }
        }

        WorkerNotify.createChannel(getSystemService(NOTIFICATION_SERVICE) as NotificationManager)

        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {
            checkNotificationPermission()
        }
    }

    private fun checkNotificationPermission() {
        when {
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED -> {
                startChain()
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    private fun startChain() {
        val  workerA = OneTimeWorkRequestBuilder<WorkerA>()
            .setInitialDelay(2, TimeUnit.SECONDS)
            .build()
        val  workerB = OneTimeWorkRequestBuilder<WorkerB>()
            .setInitialDelay(3, TimeUnit.SECONDS)
            .build()
        val  workerC = OneTimeWorkRequestBuilder<WorkerC>()
            .setInitialDelay(2, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this)
            .beginWith(workerA)
            .then(workerB)
            .then(workerC)
            .enqueue()
    }
}