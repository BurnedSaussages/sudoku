package com.example.sudoku

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sudoku.databinding.ActivityMainBinding
import com.example.sudoku.databinding.ActivityTopScoreBinding
import kotlin.random.Random

class TopScoreActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTopScoreBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTopScoreBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rootLayout.setBackgroundResource(BackgroundManager.backgroundResource)
        binding.btnBack.setOnClickListener{
            finish()
            overridePendingTransition(0, 0)
        }
    }
}
