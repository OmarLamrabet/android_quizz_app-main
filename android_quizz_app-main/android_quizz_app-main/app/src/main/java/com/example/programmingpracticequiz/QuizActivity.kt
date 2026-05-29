package com.example.programmingpracticequiz

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.programmingpracticequiz.data.QuizData
import com.example.programmingpracticequiz.model.Question
import com.example.programmingpracticequiz.utils.QuizLogicHelper

/**
 * Main quiz screen.
 * It loads questions, handles answer checking, updates the score,
 * and prepares review data for the result screen.
 */
class QuizActivity : AppCompatActivity() {

    private lateinit var textQuestionNumber: TextView
    private lateinit var textProgress: TextView
    private lateinit var textQuestion: TextView
    private lateinit var progressBarQuiz: android.widget.ProgressBar
    private lateinit var radioGroupOptions: RadioGroup
    private lateinit var radioOption1: RadioButton
    private lateinit var radioOption2: RadioButton
    private lateinit var radioOption3: RadioButton
    private lateinit var radioOption4: RadioButton
    private lateinit var textFeedback: TextView
    private lateinit var buttonNext: Button

    private lateinit var questionList: List<Question>
    private lateinit var questionSourceIndices: List<Int>
    private lateinit var currentShuffledOptions: List<String>
    private var currentCorrectAnswerText: String = ""
    private var currentQuestionIndex = 0
    private var score = 0
    private var answerChecked = false
    private val wrongQuestionIndices = arrayListOf<Int>()
    private val reviewQuestions = arrayListOf<String>()
    private val reviewSelectedAnswers = arrayListOf<String>()
    private val reviewCorrectAnswers = arrayListOf<String>()
    private val reviewResults = arrayListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.quizRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textQuestionNumber = findViewById(R.id.textQuestionNumber)
        textProgress = findViewById(R.id.textProgress)
        textQuestion = findViewById(R.id.textQuestion)
        progressBarQuiz = findViewById(R.id.progressBarQuiz)
        radioGroupOptions = findViewById(R.id.radioGroupOptions)
        radioOption1 = findViewById(R.id.radioOption1)
        radioOption2 = findViewById(R.id.radioOption2)
        radioOption3 = findViewById(R.id.radioOption3)
        radioOption4 = findViewById(R.id.radioOption4)
        textFeedback = findViewById(R.id.textFeedback)
        buttonNext = findViewById(R.id.buttonNext)

        // Open either the full quiz or only the previously wrong questions.
        val retryIndices = intent.getIntegerArrayListExtra(EXTRA_RETRY_QUESTION_INDICES)
        val allQuestions = QuizData.getQuestions()
        if (retryIndices.isNullOrEmpty()) {
            val selectedCategory = intent.getStringExtra(EXTRA_CATEGORY) ?: QuizData.CATEGORY_MIXED
            val indexedQuestions = allQuestions.withIndex().filter { indexedValue ->
                selectedCategory == QuizData.CATEGORY_MIXED ||
                    indexedValue.value.category == selectedCategory
            }.shuffled()
            questionList = indexedQuestions.map { it.value }
            questionSourceIndices = indexedQuestions.map { it.index }
        } else {
            val retryQuestions = retryIndices.map { index -> index to allQuestions[index] }.shuffled()
            questionList = retryQuestions.map { it.second }
            questionSourceIndices = retryQuestions.map { it.first }
        }

        showQuestion()

        buttonNext.setOnClickListener {
            if (answerChecked) {
                moveToNextQuestion()
            } else {
                checkAnswer()
            }
        }
    }

    private fun showQuestion() {
        val currentQuestion = questionList[currentQuestionIndex]

        textQuestionNumber.text = getString(
            R.string.question_number_text,
            currentQuestionIndex + 1,
            questionList.size
        )
        textProgress.text = getString(
            R.string.quiz_progress_text,
            currentQuestionIndex + 1,
            questionList.size
        )
        progressBarQuiz.max = questionList.size
        progressBarQuiz.progress = currentQuestionIndex + 1
        textQuestion.text = currentQuestion.questionText

        // Shuffle the options for the current question each time the quiz starts.
        currentCorrectAnswerText = currentQuestion.options[currentQuestion.correctAnswerIndex]
        currentShuffledOptions = currentQuestion.options.shuffled()

        radioOption1.text = currentShuffledOptions[0]
        radioOption2.text = currentShuffledOptions[1]
        radioOption3.text = currentShuffledOptions[2]
        radioOption4.text = currentShuffledOptions[3]

        // Clear old selection when a new question is shown.
        radioGroupOptions.clearCheck()
        radioOption1.isEnabled = true
        radioOption2.isEnabled = true
        radioOption3.isEnabled = true
        radioOption4.isEnabled = true
        textFeedback.text = ""
        textFeedback.visibility = View.GONE
        textFeedback.setBackgroundResource(android.R.color.transparent)
        buttonNext.text = getString(R.string.submit)
        answerChecked = false
    }

    private fun checkAnswer() {
        val selectedRadioButtonId = radioGroupOptions.checkedRadioButtonId

        // Stop the user if no option is selected.
        if (selectedRadioButtonId == -1) {
            Toast.makeText(this, R.string.select_answer_message, Toast.LENGTH_SHORT).show()
            return
        }

        val selectedAnswerIndex = when (selectedRadioButtonId) {
            R.id.radioOption1 -> 0
            R.id.radioOption2 -> 1
            R.id.radioOption3 -> 2
            R.id.radioOption4 -> 3
            else -> -1
        }

        val selectedAnswerText = currentShuffledOptions[selectedAnswerIndex]
        val answerResult = QuizLogicHelper.checkAnswer(
            currentScore = score,
            selectedAnswerText = selectedAnswerText,
            correctAnswerText = currentCorrectAnswerText,
            originalQuestionIndex = getOriginalQuestionIndex(),
            currentWrongQuestionIndices = wrongQuestionIndices
        )
        val isCorrect = answerResult.isCorrect
        score = answerResult.updatedScore
        wrongQuestionIndices.clear()
        wrongQuestionIndices.addAll(answerResult.updatedWrongQuestionIndices)

        // Save review data so the user can inspect answers after finishing the quiz.
        reviewQuestions.add(questionList[currentQuestionIndex].questionText)
        reviewSelectedAnswers.add(selectedAnswerText)
        reviewCorrectAnswers.add(currentCorrectAnswerText)
        reviewResults.add(if (isCorrect) REVIEW_RESULT_CORRECT else REVIEW_RESULT_WRONG)

        // Compare the selected option text with the original correct answer text.
        // This keeps answer checking correct even after shuffling the options.
        if (isCorrect) {
            textFeedback.text = getString(R.string.correct_feedback)
            textFeedback.setTextColor(Color.parseColor("#2E7D32"))
            textFeedback.setBackgroundResource(R.drawable.bg_feedback_correct)
        } else {
            textFeedback.text = getString(R.string.wrong_feedback, currentCorrectAnswerText)
            textFeedback.setTextColor(Color.parseColor("#C62828"))
            textFeedback.setBackgroundResource(R.drawable.bg_feedback_wrong)
        }

        textFeedback.visibility = View.VISIBLE

        // Lock the options after the user answers this question.
        radioOption1.isEnabled = false
        radioOption2.isEnabled = false
        radioOption3.isEnabled = false
        radioOption4.isEnabled = false
        buttonNext.text = getString(R.string.next)
        answerChecked = true
    }

    private fun moveToNextQuestion() {
        currentQuestionIndex++

        if (currentQuestionIndex < questionList.size) {
            showQuestion()
        } else {
            // Open the result screen after the quiz is complete.
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(ResultActivity.EXTRA_SCORE, score)
            intent.putExtra(ResultActivity.EXTRA_TOTAL_QUESTIONS, questionList.size)
            intent.putIntegerArrayListExtra(
                ResultActivity.EXTRA_WRONG_QUESTION_INDICES,
                wrongQuestionIndices
            )
            intent.putStringArrayListExtra(ResultActivity.EXTRA_REVIEW_QUESTIONS, reviewQuestions)
            intent.putStringArrayListExtra(
                ResultActivity.EXTRA_REVIEW_SELECTED_ANSWERS,
                reviewSelectedAnswers
            )
            intent.putStringArrayListExtra(
                ResultActivity.EXTRA_REVIEW_CORRECT_ANSWERS,
                reviewCorrectAnswers
            )
            intent.putStringArrayListExtra(ResultActivity.EXTRA_REVIEW_RESULTS, reviewResults)
            startActivity(intent)
            finish()
        }
    }

    private fun getOriginalQuestionIndex(): Int {
        return questionSourceIndices[currentQuestionIndex]
    }

    companion object {
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_RETRY_QUESTION_INDICES = "extra_retry_question_indices"
        private const val REVIEW_RESULT_CORRECT = "Correct"
        private const val REVIEW_RESULT_WRONG = "Wrong"
    }
}
