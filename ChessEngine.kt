package com.example.chessai

data class ChessMove(
    val from: String,
    val to: String,
    val promotion: String? = null
)

class ChessEngine {

    private var currentPosition: String = ""

    fun setPosition(fen: String) {
        currentPosition = fen
    }

    fun getPosition(): String {
        return currentPosition
    }

    fun isPositionLoaded(): Boolean {
        return currentPosition.isNotBlank()
    }

    fun clearPosition() {
        currentPosition = ""
    }
}
