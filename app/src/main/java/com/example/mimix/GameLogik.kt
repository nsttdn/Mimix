package com.example.mimix1

class GameLogic(private val emojiList: List<Int>) {
    private val _sequence = mutableListOf<Int>()
    val sequence: List<Int> get() = _sequence.toList()

    var score = 0
        private set

    var level = 1
        private set

    init {
        nextLevel()
    }

    fun nextLevel() {
        _sequence.clear()
        repeat(level) {
            _sequence.add(emojiList.random())
        }
    }

    fun checkUserInput(userInput: List<Int>): Boolean {
        if (userInput.size > sequence.size) return false
        return userInput.zip(sequence).all { (input, correct) -> input == correct }
    }

    fun isLevelCompleted(userInput: List<Int>): Boolean {
        return userInput.size == sequence.size && checkUserInput(userInput)
    }

    fun onLevelCompleted() {
        score += level * 10
        level++
        nextLevel()
    }
}