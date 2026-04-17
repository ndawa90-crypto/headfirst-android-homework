package com.hfad.guessinggame

import androidx.lifecycle.ViewModel

class GameViewModel : ViewModel() {

    private val words = listOf("ANDROID", "KOTLIN", "FRAGMENT", "NAVIGATION")
    private var secretWord = words.random()

    var secretWordDisplay = "_".repeat(secretWord.length)
        private set

    var incorrectGuesses = ""
        private set

    var livesLeft = 8
        private set

    fun makeGuess(letter: String) {
        if (letter.isBlank() || livesLeft <= 0 || isWon()) return
        val guess = letter.uppercase().first()
        if (secretWord.contains(guess)) {
            val builder = StringBuilder(secretWordDisplay)
            for (i in secretWord.indices) {
                if (secretWord[i] == guess) builder[i] = guess
            }
            secretWordDisplay = builder.toString()
        } else if (!incorrectGuesses.contains(guess)) {
            incorrectGuesses += "$guess "
            livesLeft--
        }
    }

    fun isWon(): Boolean = secretWord == secretWordDisplay
    fun isLost(): Boolean = livesLeft <= 0

    fun getResult(): String = if (isWon()) "You won!" else "You lost! Word: $secretWord"
}
