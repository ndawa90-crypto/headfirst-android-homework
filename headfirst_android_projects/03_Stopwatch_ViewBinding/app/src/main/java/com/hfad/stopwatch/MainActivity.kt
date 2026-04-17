package com.hfad.stopwatch

import android.os.Bundle
import android.os.SystemClock
import androidx.appcompat.app.AppCompatActivity
import com.hfad.stopwatch.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var running = false
    private var pauseOffset: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.startButton.setOnClickListener {
            if (!running) {
                binding.chronometer.base = SystemClock.elapsedRealtime() - pauseOffset
                binding.chronometer.start()
                running = true
            }
        }

        binding.pauseButton.setOnClickListener {
            if (running) {
                binding.chronometer.stop()
                pauseOffset = SystemClock.elapsedRealtime() - binding.chronometer.base
                running = false
            }
        }

        binding.resetButton.setOnClickListener {
            binding.chronometer.base = SystemClock.elapsedRealtime()
            pauseOffset = 0L
            if (!running) binding.chronometer.text = "00:00"
        }
    }
}
