package com.example.chessai

class StockfishEngine {

    private var isRunning = false

    fun start(): Boolean {
        isRunning = true
        return true
    }

    fun stop() {
        isRunning = false
    }

    fun isActive(): Boolean {
        return isRunning
    }

    fun analyze(fen: String): String {
        if (!isRunning) {
            return "Движок не запущен"
        }

        if (fen.isBlank()) {
            return "Позиция не определена"
        }

        return "Позиция получена. Подключение Stockfish ещё не настроено."
    }
}
