package com.example.sudoku

class SudokuBoard(val boxRows: Int, val boxCols: Int) {
    val size = boxRows * boxCols
    val board = Array(size) { CharArray(size) }

    fun setCell(row: Int, col: Int, value: Char): Boolean {
        if (isValidMove(row,col,value)) {
            board[row][col] = value
            return true
        }
        return false
    }

    fun isValidMove(row: Int, col: Int, value: Char): Boolean {
        for (c in 0 until size) {
            if (board[row][c] == value) return false
        }
        for (r in 0 until size) {
            if (board[r][col] == value) return false
        }
        val startRow = (row / boxRows) * boxRows
        val startCol = (col / boxCols) * boxCols
        for (r in startRow until startRow + boxRows) {
            for (c in startCol until startCol + boxCols) {
                if (board[r][c] == value) return false
            }
        }
        return true
    }

    fun fillBoard() {
    }
}
