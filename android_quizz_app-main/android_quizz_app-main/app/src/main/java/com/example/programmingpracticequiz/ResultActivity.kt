package com.example.programmingpracticequiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.programmingpracticequiz.utils.HighScoreHelper
import com.example.programmingpracticequiz.utils.PrefManager

/**
 * Result screen shown after the quiz is completed.
 * It displays the final score, updates the high score,
 * and offers actions such as review and retry.
 */
class ResultActivity : AppCompatActivity() {

    private lateinit var textFinalScore: TextView
    private lateinit var textResultMessage: TextView
    private lateinit var textHighScore: TextView
    private lateinit var buttonRestartQuiz: Button
    private lateinit var buttonReviewAnswers: Button
    private lateinit var buttonRetryWrongQuestions: Button
    private lateinit var buttonGoHome: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.resultRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textFinalScore = findViewById(R.id.textFinalScore)
        textResultMessage = findViewById(R.id.textResultMessage)
        textHighScore = findViewById(R.id.textHighScore)
        buttonRestartQuiz = findViewById(R.id.buttonRestartQuiz)
        buttonReviewAnswers = findViewById(R.id.buttonReviewAnswers)
        buttonRetryWrongQuestions = findViewById(R.id.buttonRetryWrongQuestions)
        buttonGoHome = findViewById(R.id.buttonGoHome)

        // Read the score sent from the quiz screen.
        val finalScore = intent.getIntExtra(EXTRA_SCORE, 0)
        val totalQuestions = intent.getIntExtra(EXTRA_TOTAL_QUESTIONS, 10)
        val wrongQuestionIndices =
            intent.getIntegerArrayListExtra(EXTRA_WRONG_QUESTION_INDICES) ?: arrayListOf()
        val reviewQuestions =
            intent.getStringArrayListExtra(EXTRA_REVIEW_QUESTIONS) ?: arrayListOf()
        val reviewSelectedAnswers =
            intent.getStringArrayListExtra(EXTRA_REVIEW_SELECTED_ANSWERS) ?: arrayListOf()
        val reviewCorrectAnswers =
            intent.getStringArrayListExtra(EXTRA_REVIEW_CORRECT_ANSWERS) ?: arrayListOf()
        val reviewResults =
            intent.getStringArrayListExtra(EXTRA_REVIEW_RESULTS) ?: arrayListOf()

        val prefManager = PrefManager(this)
        val savedHighScore = prefManager.getHighScore()
        // Compare the saved high score with the current result.
        val highScore = HighScoreHelper.getUpdatedHighScore(savedHighScore, finalScore)
        if (highScore > savedHighScore) {
            prefManager.saveHighScore(finalScore)
        }

        textFinalScore.text = getString(R.string.final_score_text, finalScore, totalQuestions)
        textResultMessage.text = getResultMessage(finalScore, totalQuestions)
        textHighScore.text = getString(R.string.high_score_text, highScore)

        buttonRestartQuiz.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
            finish()
        }

        buttonReviewAnswers.setOnClickListener {
            val reviewIntent = Intent(this, ReviewAnswersActivity::class.java)
            reviewIntent.putStringArrayListExtra(EXTRA_REVIEW_QUESTIONS, reviewQuestions)
            reviewIntent.putStringArrayListExtra(
                EXTRA_REVIEW_SELECTED_ANSWERS,
                reviewSelectedAnswers
            )
            reviewIntent.putStringArrayListExtra(
                EXTRA_REVIEW_CORRECT_ANSWERS,
                reviewCorrectAnswers
            )
            reviewIntent.putStringArrayListExtra(EXTRA_REVIEW_RESULTS, reviewResults)
            startActivity(reviewIntent)
        }

        buttonRetryWrongQuestions.isEnabled = wrongQuestionIndices.isNotEmpty()
        buttonRetryWrongQuestions.alpha = if (wrongQuestionIndices.isNotEmpty()) 1f else 0.5f
        buttonRetryWrongQuestions.setOnClickListener {
            val retryIntent = Intent(this, QuizActivity::class.java)
            retryIntent.putIntegerArrayListExtra(
                QuizActivity.EXTRA_RETRY_QUESTION_INDICES,
                wrongQuestionIndices
            )
            startActivity(retryIntent)
            finish()
        }

        buttonGoHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    private fun getResultMessage(score: Int, totalQuestions: Int): String {
        return when {
            score == totalQuestions -> getString(R.string.result_message_excellent)
            score >= 7 -> getString(R.string.result_message_good_job)
            score >= 4 -> getString(R.string.result_message_keep_practicing)
            else -> getString(R.string.result_message_try_again)
        }
    }

    companion object {
        const val EXTRA_SCORE = "extra_score"
        const val EXTRA_TOTAL_QUESTIONS = "extra_total_questions"
        const val EXTRA_WRONG_QUESTION_INDICES = "extra_wrong_question_indices"
        const val EXTRA_REVIEW_QUESTIONS = "extra_review_questions"
        const val EXTRA_REVIEW_SELECTED_ANSWERS = "extra_review_selected_answers"
        const val EXTRA_REVIEW_CORRECT_ANSWERS = "extra_review_correct_answers"
        const val EXTRA_REVIEW_RESULTS = "extra_review_results"
    }
}
