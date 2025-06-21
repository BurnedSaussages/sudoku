package com.example.sudoku

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sudoku.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val backgrounds = listOf(
        R.drawable.light_1,
         R.drawable.light_2,
         R.drawable.light_3,
         R.drawable.light_4,
         R.drawable.light_5
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        binding.tvTitle.setShadowLayer(4f, 0f, 0f, android.graphics.Color.BLACK)

        background()

        binding.btnSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        binding.btnTopScore.setOnClickListener {
            val intent = Intent(this, TopScoreActivity::class.java)
            startActivity(intent)
        }

        binding.btnContinue.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            startActivity(intent)
        }

        binding.btnNewGame.setOnClickListener {
            val intent = Intent(this, GameSetupActivity::class.java)
            startActivity(intent)
        }
    }

    private fun background() {
        val randomIndex = Random.nextInt(backgrounds.size)
        binding.rootLayout.setBackgroundResource(backgrounds[randomIndex])
    }
}
