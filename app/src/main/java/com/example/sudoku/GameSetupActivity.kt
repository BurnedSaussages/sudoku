package com.example.sudoku

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.MotionEvent
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.gridlayout.widget.GridLayout
import com.example.sudoku.databinding.ActivityGameSetupBinding
import kotlin.math.max
import kotlin.math.min

class GameSetupActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameSetupBinding

    private val numRows = 5
    private val numCols = 5

    private lateinit var cells: Array<Array<TextView?>>

    private var selectedDifficulty = 1 // 1 to 3 stars

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameSetupBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.rootLayout.setBackgroundResource(themeManager.backgroundResource)

        cells = Array(numRows) { arrayOfNulls(numCols) }

        setupGrid()
        setupStarRating()
        setupPlayButton()
        setupBackButton()
        setupGridTouch()

        binding.btnPlay.isEnabled = false // Disable play initially
        updateAllCellsBackground(themeManager.boardBackground)
    }

    private fun setupGrid() {
        binding.gridPanel.columnCount = numCols
        binding.gridPanel.rowCount = numRows

        for (row in 0 until numRows) {
            for (col in 0 until numCols) {
                val cell = createCell(row, col)
                cells[row][col] = cell
                binding.gridPanel.addView(cell)
            }
        }
    }

    private fun createCell(row: Int, col: Int): TextView {
        return TextView(this).apply {
            layoutParams = GridLayout.LayoutParams().apply {
                width = 120
                height = 120
                rowSpec = GridLayout.spec(row)
                columnSpec = GridLayout.spec(col)
            }
            gravity = android.view.Gravity.CENTER
            textSize = 24f
            setTextColor(themeManager.boardForeground)
            background = createCellBackground(themeManager.boardBackground, themeManager.boardForeground)
            // We no longer use onClick on individual cells for selection,
            // selection is handled by drag on the gridPanel.
        }
    }

    private fun createCellBackground(bgColor: Int, borderColor: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(bgColor)
            setStroke(2, borderColor)
            cornerRadius = 8f
        }
    }

    private fun updateAllCellsBackground(color: Int) {
        for (row in 0 until numRows) {
            for (col in 0 until numCols) {
                cells[row][col]?.background = createCellBackground(color, themeManager.boardForeground)
            }
        }
    }

    private fun setupStarRating() {
        val stars = listOf(binding.star1, binding.star2, binding.star3)

        fun updateStars(selected: Int) {
            selectedDifficulty = selected
            for (i in stars.indices) {
                stars[i].setImageResource(
                    if (i < selected) R.drawable.ic_star_filled else R.drawable.ic_star_outline
                )
            }
        }

        updateStars(selectedDifficulty)

        stars.forEachIndexed { index, star ->
            star.setOnClickListener {
                updateStars(index + 1)
            }
        }
    }

    private fun setupPlayButton() {
        binding.btnPlay.setOnClickListener {
            // Find max selected rectangle coordinates based on highlighted cells

            var maxRow = -1
            var maxCol = -1

            for (row in 0 until numRows) {
                for (col in 0 until numCols) {
                    val cell = cells[row][col] ?: continue
                    val bgDrawable = cell.background
                    if (bgDrawable is GradientDrawable) {
                        val color = bgDrawable.color?.defaultColor ?: themeManager.boardBackground
                        if (color == themeManager.highlights) {
                            if (row > maxRow) maxRow = row
                            if (col > maxCol) maxCol = col
                        }
                    }
                }
            }

            if (maxRow < 0 || maxCol < 0) {
                Toast.makeText(this, "Please select a grid size by dragging on the grid.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedRows = maxRow + 1
            val selectedCols = maxCol + 1

            Toast.makeText(
                this,
                "Generating Sudoku board ${selectedRows}x${selectedCols} with difficulty $selectedDifficulty stars",
                Toast.LENGTH_SHORT
            ).show()

            val intent = Intent(this, GameActivity::class.java).apply {
                putExtra("difficulty", selectedDifficulty)
                putExtra("rows", selectedRows)
                putExtra("cols", selectedCols)
            }
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener {
            finish()
            overridePendingTransition(0, 0)
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupGridTouch() {
        binding.gridPanel.setOnTouchListener { _, motionEvent ->
            val action = motionEvent.actionMasked

            val x = motionEvent.x
            val y = motionEvent.y

            val cellWidth = binding.gridPanel.width / numCols.toFloat()
            val cellHeight = binding.gridPanel.height / numRows.toFloat()

            val col = (x / cellWidth).toInt().coerceIn(0, numCols - 1)
            val row = (y / cellHeight).toInt().coerceIn(0, numRows - 1)

            when (action) {
                MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                    // Always start from top-left (0,0)
                    highlightDragRectangle(0, 0, row, col)
                    true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    highlightDragRectangle(0, 0, row, col)
                    true
                }
                else -> false
            }
        }
    }


    private fun highlightDragRectangle(r1: Int, c1: Int, r2: Int, c2: Int) {
        val startRow = min(r1, r2)
        val endRow = max(r1, r2)
        val startCol = min(c1, c2)
        val endCol = max(c1, c2)

        val width = endCol - startCol + 1
        val height = endRow - startRow + 1

        var validSelection = width >= 2 && height >= 2
        if (width == 5 && height == 5) {validSelection = false}

        for (row in 0 until numRows) {
            for (col in 0 until numCols) {
                val cell = cells[row][col] ?: continue
                if (row in startRow..endRow && col in startCol..endCol) {
                    val bgColor = if (validSelection) themeManager.highlights else themeManager.bad
                    cell.background = createCellBackground(bgColor, themeManager.boardForeground)
                } else {
                    cell.background = createCellBackground(themeManager.boardBackground, themeManager.boardForeground)
                }
            }
        }

        binding.btnPlay.isEnabled = validSelection
    }
}
