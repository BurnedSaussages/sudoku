package com.example.sudoku

import android.graphics.Color

object themeManager {
    private val lightBackgrounds = listOf(
        R.drawable.light_1,
        R.drawable.light_2,
        R.drawable.light_3,
        R.drawable.light_4,
        R.drawable.light_5
    )
    private val darkBackgrounds = listOf(
        R.drawable.dark_1,
        R.drawable.dark_2,
        R.drawable.dark_3,
        R.drawable.dark_4,
        R.drawable.dark_5
    )

    var isDarkMode = false

    var backgroundResource: Int = R.drawable.light_1
        private set
    var boardBackground: Int = Color.BLACK
        private set
    var boardForeground: Int = Color.GREEN
        private set
    var highlights: Int = Color.rgb(128,128,0)
        private set
    var bad: Int = Color.rgb(128,0,0)
        private set


    fun updateBackground() {
        backgroundResource = if (isDarkMode) {
            darkBackgrounds.random()
        } else {
            lightBackgrounds.random()
        }
    }

    fun updateBoardBackground(color: Int) {
        boardBackground = color
    }

    fun updateBoardForeground(color: Int) {
        boardForeground = color
    }

    fun updateHighlights(color: Int) {
        highlights = color
    }

    fun updateBadColor(color: Int) {
        bad = color
    }
}
