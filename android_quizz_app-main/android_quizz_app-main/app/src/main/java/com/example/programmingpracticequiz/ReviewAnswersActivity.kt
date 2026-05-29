package com.example.programmingpracticequiz

import android.os.Bundle
import android.util.TypedValue
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Review screen that shows the user's answers after finishing the quiz.
 * Each item displays the question, selected answer, correct answer, and result.
 */
class ReviewAnswersActivity : AppCompatActivity() {

    private lateinit var reviewContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_review_answers)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.reviewRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        reviewContainer = findViewById(R.id.reviewContainer)

        val questions =
            intent.getStringArrayListExtra(ResultActivity.EXTRA_REVIEW_QUESTIONS) ?: arrayListOf()
        val selectedAnswers =
            intent.getStringArrayListExtra(ResultActivity.EXTRA_REVIEW_SELECTED_ANSWERS)
                ?: arrayListOf()
        val correctAnswers =
            intent.getStringArrayListExtra(ResultActivity.EXTRA_REVIEW_CORRECT_ANSWERS)
                ?: arrayListOf()
        val results =
            intent.getStringArrayListExtra(ResultActivity.EXTRA_REVIEW_RESULTS) ?: arrayListOf()

        // Build one review item for each answered question.
        for (index in questions.indices) {
            addReviewItem(
                questionNumber = index + 1,
                questionText = questions[index],
                selectedAnswer = selectedAnswers.getOrElse(index) { "" },
                correctAnswer = correctAnswers.getOrElse(index) { "" },
                result = results.getOrElse(index) { "" }
            )
        }
    }

    private fun addReviewItem(
        questionNumber: Int,
        questionText: String,
        selectedAnswer: String,
        correctAnswer: String,
        result: String
    ) {
        val itemView = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = getDrawable(
                if (result == "Correct") R.drawable.bg_feedback_correct
                else R.drawable.bg_feedback_wrong
            )
        }

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = dp(16)
        }
        itemView.layoutParams = params

        itemView.addView(createLine(getString(R.string.review_question_number, questionNumber), true))
        itemView.addView(createLine(questionText, true))
        itemView.addView(createLine(getString(R.string.review_selected_answer, selectedAnswer), false))
        itemView.addView(createLine(getString(R.string.review_correct_answer, correctAnswer), false))
        itemView.addView(createLine(getString(R.string.review_result, result), true))

        reviewContainer.addView(itemView)
    }

    private fun createLine(text: String, bold: Boolean): TextView {
        return TextView(this).apply {
            this.text = text
            setTextSize(TypedValue.COMPLEX_UNIT_SP, if (bold) 16f else 15f)
            setTextColor(getColor(android.R.color.black))
            if (bold) {
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }
        }
    }

    private fun dp(value: Int): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics
        ).toInt()
    }
}
