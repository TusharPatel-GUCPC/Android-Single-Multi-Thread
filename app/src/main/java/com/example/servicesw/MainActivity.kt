package com.example.servicesw

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.servicesw.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /* multi-threading code  */
        binding.btnMultipleThread.setOnClickListener {
            Thread{
                for (i in 'A'..'G'){
                    handler.post {
                        binding.tvOutput1.text = "Output $i"
                    }
                    Thread.sleep(1000)
                }
            }.start()

            Thread{
                for (i in 1..7){
                    handler.post {
                        binding.tvOutput2.text = "Output $i"
                    }
                    Thread.sleep(1000)
                }
            }.start()
        }

        /* code for starting your service */
//        val service = Intent(this, ServiceFile::class.java)
//        startService(service)



    }


}