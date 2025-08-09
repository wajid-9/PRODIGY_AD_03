package com.example.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var timerText: TextView
    private lateinit var startButton: Button
    private lateinit var pauseButton: Button
    private lateinit var resetButton: Button

    private var handler = Handler(Looper.getMainLooper())
    private var startTime = 0L
    private var timeInMillis = 0L
    private var isRunning = false

    private val updateTimerRunnable: Runnable = object : Runnable {
        override fun run() {
            val millis = System.currentTimeMillis() - startTime
            val updatedTime = timeInMillis + millis

            val minutes = (updatedTime / 1000) / 60
            val seconds = (updatedTime / 1000) % 60
            val milliseconds = (updatedTime % 1000)

            timerText.text = String.format("%02d:%02d:%03d", minutes, seconds, milliseconds)
            handler.postDelayed(this, 10) // update every 10ms
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        timerText = findViewById(R.id.timerText)
        startButton = findViewById(R.id.startButton)
        pauseButton = findViewById(R.id.pauseButton)
        resetButton = findViewById(R.id.resetButton)

        startButton.setOnClickListener {
            if (!isRunning) {
                startTime = System.currentTimeMillis()
                handler.post(updateTimerRunnable)
                isRunning = true
            }
        }

        pauseButton.setOnClickListener {
            if (isRunning) {
                timeInMillis += System.currentTimeMillis() - startTime
                handler.removeCallbacks(updateTimerRunnable)
                isRunning = false
            }
        }

        resetButton.setOnClickListener {
            handler.removeCallbacks(updateTimerRunnable)
            isRunning = false
            startTime = 0L
            timeInMillis = 0L
            timerText.text = "00:00:000"
        }
    }
}
