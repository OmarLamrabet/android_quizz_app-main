package com.example.programmingpracticequiz.utils

/**
 * Small helper for deciding whether a new score should replace the saved high score.
 */
object HighScoreHelper {

    // Returns whichever value is higher: the saved score or the new score.
    fun getUpdatedHighScore(savedHighScore: Int, newScore: Int): Int {
        return if (newScore > savedHighScore) newScore else savedHighScore
    }
}
