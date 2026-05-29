package com.example.programmingpracticequiz.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * Handles simple local app storage using SharedPreferences.
 * Here we use it only for saving and reading the high score.
 */
class PrefManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // Saves the highest score reached by the user.
    fun saveHighScore(score: Int) {
        sharedPreferences.edit().putInt(KEY_HIGH_SCORE, score).apply()
    }

    // Reads the saved high score. Returns 0 if no score has been saved yet.
    fun getHighScore(): Int {
        return sharedPreferences.getInt(KEY_HIGH_SCORE, 0)
    }

    companion object {
        private const val PREF_NAME = "programming_practice_quiz_prefs"
        private const val KEY_HIGH_SCORE = "high_score"
    }
}
