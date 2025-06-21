package com.example.sudoku

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sudoku.databinding.ActivityGameBinding
import com.example.sudoku.databinding.ActivityGameSetupBinding
import com.example.sudoku.databinding.ActivityMainBinding
import kotlin.random.Random

class GameSetupActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameSetupBinding
    private val backgrounds = listOf(R.drawable.light_1)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameSetupBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rootLayout.setBackgroundResource(backgrounds.random())
    }
}
