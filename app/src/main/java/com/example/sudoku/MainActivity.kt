package com.example.sudoku

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sudoku.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvTitle.setShadowLayer(4f, 0f, 0f, android.graphics.Color.BLACK)

        BackgroundManager.updateBackground()
        binding.rootLayout.setBackgroundResource(BackgroundManager.backgroundResource)

        binding.btnSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        binding.btnTopScore.setOnClickListener {
            val intent = Intent(this, TopScoreActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        binding.btnContinue.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        binding.btnNewGame.setOnClickListener {
            val intent = Intent(this, GameSetupActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }
}
