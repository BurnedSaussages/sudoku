package com.example.sudoku

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.widget.GridLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.sudoku.databinding.ActivityGameBinding
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.ShapeDrawable
import android.graphics.drawable.shapes.RectShape
import android.view.Gravity
import androidx.core.graphics.drawable.toDrawable

class GameActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameBinding
    private lateinit var cells: Array<Array<TextView?>>
    private var rows: Int = 0
    private var cols: Int = 0
    private var selectedValue: Int = 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set background from theme manager
        binding.rootLayout.setBackgroundResource(themeManager.backgroundResource)

        // Back button behavior
        binding.btnBack.setOnClickListener {
            finish()
            overridePendingTransition(0, 0)
        }

        // Get grid configuration from intent
        rows = intent.getIntExtra("rows", 3)
        cols = intent.getIntExtra("cols", 3)
        val size = rows * cols
        val difficulty = intent.getIntExtra("difficulty", 1)

        val sudokuBoard = SudokuBoard(rows, cols)
        cells = Array(size) { arrayOfNulls<TextView>(size) }
        binding.layout.background= themeManager.boardBackground.toDrawable()
        binding.layout.post {
            val gridSize = binding.layout.width
            val cellSize = gridSize / size


            binding.gridPanel.removeAllViews()
            binding.gridPanel.rowCount = size
            binding.gridPanel.columnCount = size

            for (row in 0 until size) {
                for (col in 0 until size) {
                    val cell = createCell(row, col, cellSize)
                    cells[row][col] = cell
                    binding.gridPanel.addView(cell)
                }
            }
        }
    }

    private fun createCell(row: Int, col: Int, cellSize: Int): TextView {
        return TextView(this).apply {
            layoutParams = GridLayout.LayoutParams().apply {
                width = cellSize
                height = cellSize
                rowSpec = GridLayout.spec(row)
                columnSpec = GridLayout.spec(col)
            }
            gravity = Gravity.CENTER
            textSize = 24f
            setTextColor(themeManager.boardForeground)
            val thick = 6
            val thin = 2
            val lineRow= if (row!=1) row-1 else row
            val lineCol= if (col!=1) col-1 else col
            val leftBorder = if (col == 0) thick else thin
            val topBorder = if (row == 0) thick else thin
            val rightBorder = if ((lineCol + 1) % cols == 0) thick else thin
            val bottomBorder = if ((lineRow + 1) % rows == 0) thick else thin

            background = createCellBackgroundWithBorders(
                themeManager.boardBackground,
                themeManager.boardForeground,
                leftBorder,
                topBorder,
                rightBorder,
                bottomBorder,
                cellSize
            )
        }
    }
    private fun createCellBackgroundWithBorders(
        bgColor: Int,
        borderColor: Int,
        leftBorder: Int,
        topBorder: Int,
        rightBorder: Int,
        bottomBorder: Int,
        cellSize: Int
    ): Drawable {
        val background = GradientDrawable().apply {
            setColor(bgColor)
            cornerRadius = 8f
        }

        // Create Drawables for borders
        fun createBorderDrawable(width: Int, height: Int): ShapeDrawable {
            return object : ShapeDrawable(RectShape()) {
                override fun draw(canvas: Canvas) {
                    val paint = paint
                    paint.color = borderColor
                    paint.style = Paint.Style.FILL
                    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)
                }
            }
        }

        val left = if (leftBorder > 0) createBorderDrawable(leftBorder, cellSize) else null
        val top = if (topBorder > 0) createBorderDrawable(cellSize, topBorder) else null
        val right = if (rightBorder > 0) createBorderDrawable(rightBorder, cellSize) else null
        val bottom = if (bottomBorder > 0) createBorderDrawable(cellSize, bottomBorder) else null


        val layers = mutableListOf<Drawable>()
        layers.add(background)
        left?.let { layers.add(it) }
        top?.let { layers.add(it) }
        right?.let { layers.add(it) }
        bottom?.let { layers.add(it) }

        val layerDrawable = LayerDrawable(layers.toTypedArray())

        // Position the borders on the sides
        var index = 1
        left?.let {
            layerDrawable.setLayerInset(index, 0, 0, cellSize  - leftBorder, 0)
            index++
        }
        top?.let {
            layerDrawable.setLayerInset(index, 0, 0, 0, cellSize  - topBorder)
            index++
        }
        right?.let {
            layerDrawable.setLayerInset(index, cellSize  - rightBorder, 0, 0, 0)
            index++
        }
        bottom?.let {
            layerDrawable.setLayerInset(index, 0, cellSize  - bottomBorder, 0, 0)
        }

        return layerDrawable
    }
    private fun createCellBackground(bgColor: Int, borderColor: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(bgColor)
            setStroke(2, borderColor)
            cornerRadius = 8f
        }
    }
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)

        val screenWidth = binding.layout.width

        val params = binding.layout.layoutParams
        params.height = screenWidth
        binding.layout.layoutParams = params
    }
}
