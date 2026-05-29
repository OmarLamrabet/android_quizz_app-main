package com.example.programmingpracticequiz

import com.example.programmingpracticequiz.data.QuizData
import com.example.programmingpracticequiz.utils.QuizLogicHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizLogicTest {

    @Test
    fun quizData_shouldContain10Questions() {
        val questions = QuizData.getQuestions()

        // The app is designed to use exactly 10 quiz questions.
        assertEquals(10, questions.size)
    }

    @Test
    fun checkAnswer_shouldIncreaseScoreForCorrectAnswer() {
        val result = QuizLogicHelper.checkAnswer(
            currentScore = 2,
            selectedAnswerText = "Int",
            correctAnswerText = "Int",
            originalQuestionIndex = 3,
            currentWrongQuestionIndices = emptyList()
        )

        assertTrue(result.isCorrect)
        assertEquals(3, result.updatedScore)
        assertTrue(result.updatedWrongQuestionIndices.isEmpty())
    }

    @Test
    fun checkAnswer_shouldKeepScoreAndStoreWrongQuestionForWrongAnswer() {
        val result = QuizLogicHelper.checkAnswer(
            currentScore = 2,
            selectedAnswerText = "String",
            correctAnswerText = "Int",
            originalQuestionIndex = 4,
            currentWrongQuestionIndices = emptyList()
        )

        assertFalse(result.isCorrect)
        assertEquals(2, result.updatedScore)
        assertEquals(listOf(4), result.updatedWrongQuestionIndices)
    }

    @Test
    fun buildRetryQuestionIndices_shouldKeepOnlyUniqueWrongQuestionIndices() {
        val retryIndices = QuizLogicHelper.buildRetryQuestionIndices(
            listOf(1, 4, 4, 7, 1)
        )

        assertEquals(listOf(1, 4, 7), retryIndices)
    }

    @Test
    fun checkAnswer_shouldNotAddSameWrongQuestionTwice() {
        val result = QuizLogicHelper.checkAnswer(
            currentScore = 0,
            selectedAnswerText = "Wrong",
            correctAnswerText = "Correct",
            originalQuestionIndex = 2,
            currentWrongQuestionIndices = listOf(2)
        )

        assertFalse(result.isCorrect)
        assertEquals(0, result.updatedScore)
        assertEquals(listOf(2), result.updatedWrongQuestionIndices)
    }

    @Test
    fun getQuestionsByCategory_shouldReturnOnlyHtmlQuestions() {
        val htmlQuestions = QuizData.getQuestionsByCategory(QuizData.CATEGORY_HTML)

        assertTrue(htmlQuestions.isNotEmpty())
        assertTrue(htmlQuestions.all { it.category == QuizData.CATEGORY_HTML })
    }
}
