package com.example.programmingpracticequiz

import com.example.programmingpracticequiz.utils.HighScoreHelper
import org.junit.Assert.assertEquals
import org.junit.Test

class HighScoreHelperTest {

    @Test
    fun getUpdatedHighScore_shouldReturnNewScoreWhenItIsHigher() {
        val updatedHighScore = HighScoreHelper.getUpdatedHighScore(
            savedHighScore = 5,
            newScore = 8
        )

        assertEquals(8, updatedHighScore)
    }

    @Test
    fun getUpdatedHighScore_shouldKeepSavedScoreWhenNewScoreIsLower() {
        val updatedHighScore = HighScoreHelper.getUpdatedHighScore(
            savedHighScore = 9,
            newScore = 6
        )

        assertEquals(9, updatedHighScore)
    }
}
