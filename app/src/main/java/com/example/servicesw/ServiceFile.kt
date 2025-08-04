package com.example.servicesw

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import android.widget.Toast

class ServiceFile : Service() {
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate() {
        super.onCreate()
        Log.d("Service", "Service Created!!")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("Service", "Service started!!")

        Thread {
            for (i in 1..10) {
                Log.d("Service", "Service count:: $i")

                handler.post {
                    Toast.makeText(this, "Count ::$i", Toast.LENGTH_LONG).show()
                }

                Thread.sleep(1000)
            }
        }.start()

        return START_STICKY // START_NOT_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Service", "Service Destroy!!")
    }

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }
}