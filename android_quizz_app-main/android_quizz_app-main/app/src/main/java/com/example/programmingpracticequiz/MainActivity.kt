package com.example.programmingpracticequiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.programmingpracticequiz.data.QuizData
import com.example.programmingpracticequiz.utils.PrefManager

/**
 * Home screen of the app.
 * It shows the saved high score, lets the user choose a category,
 * and starts the quiz for the selected category.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var buttonStartQuiz: Button
    private lateinit var textHighScore: TextView
    private lateinit var radioGroupCategory: RadioGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        buttonStartQuiz = findViewById(R.id.buttonStartQuiz)
        textHighScore = findViewById(R.id.textHighScore)
        radioGroupCategory = findViewById(R.id.radioGroupCategory)

        // Show the saved high score on the Home screen.
        updateHighScoreText()

        // Open the quiz screen when the user taps Start Quiz.
        buttonStartQuiz.setOnClickListener {
            val selectedCategory = when (radioGroupCategory.checkedRadioButtonId) {
                R.id.radioHtml -> QuizData.CATEGORY_HTML
                R.id.radioJava -> QuizData.CATEGORY_JAVA
                R.id.radioKotlin -> QuizData.CATEGORY_KOTLIN
                else -> QuizData.CATEGORY_MIXED
            }

            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra(QuizActivity.EXTRA_CATEGORY, selectedCategory)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

        // Refresh the high score when returning from the Result screen.
        updateHighScoreText()
    }

    // Reads the stored high score and displays it on the Home screen.
    private fun updateHighScoreText() {
        val highScore = PrefManager(this).getHighScore()
        textHighScore.text = getString(R.string.high_score_text, highScore)
    }
}
