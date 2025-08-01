package com.example.servicesw

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class ServiceFile : Service(){
    override fun onCreate() {
        super.onCreate()
        Log.d("Service", "Service Created!!")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("Service", "Service started!!")

        Thread{
            for (i in 1..10){
                Log.d("Service", "Service count:: $i")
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