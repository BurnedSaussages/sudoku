package com.example.sudoku

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sudoku.databinding.ActivityGameBinding
import com.example.sudoku.databinding.ActivityGameSetupBinding
import com.example.sudoku.databinding.ActivityMainBinding
import kotlin.random.Random

class GameSetupActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameSetupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameSetupBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rootLayout.setBackgroundResource(BackgroundManager.backgroundResource)
        binding.btnBack.setOnClickListener{
            finish()
            overridePendingTransition(0, 0)
        }
    }
}
