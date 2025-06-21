package com.example.sudoku

object BackgroundManager {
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

    var isDarkMode = false // You can set this from Settings
    var backgroundResource: Int = R.drawable.light_1
        private set

    fun updateBackground() {
        backgroundResource = if (isDarkMode) {
            darkBackgrounds.random()
        } else {
            lightBackgrounds.random()
        }
    }
}
