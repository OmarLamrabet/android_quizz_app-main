package com.example.programmingpracticequiz.utils

/**
 * Small helper functions for quiz logic that are easy to test with local unit tests.
 */
object QuizLogicHelper {

    data class AnswerCheckResult(
        val isCorrect: Boolean,
        val updatedScore: Int,
        val updatedWrongQuestionIndices: List<Int>
    )

    /**
     * Checks the selected answer and returns the updated score and wrong-question list.
     */
    fun checkAnswer(
        currentScore: Int,
        selectedAnswerText: String,
        correctAnswerText: String,
        originalQuestionIndex: Int,
        currentWrongQuestionIndices: List<Int>
    ): AnswerCheckResult {
        val isCorrect = selectedAnswerText == correctAnswerText

        return if (isCorrect) {
            AnswerCheckResult(
                isCorrect = true,
                updatedScore = currentScore + 1,
                updatedWrongQuestionIndices = currentWrongQuestionIndices
            )
        } else {
            val updatedWrongIndices = currentWrongQuestionIndices.toMutableList()

            // Add the question only once, even if this helper is called again.
            if (!updatedWrongIndices.contains(originalQuestionIndex)) {
                updatedWrongIndices.add(originalQuestionIndex)
            }

            AnswerCheckResult(
                isCorrect = false,
                updatedScore = currentScore,
                updatedWrongQuestionIndices = updatedWrongIndices
            )
        }
    }

    /**
     * Returns the list of wrong-question indices to retry later.
     */
    fun buildRetryQuestionIndices(wrongQuestionIndices: List<Int>): List<Int> {
        return wrongQuestionIndices.distinct()
    }
}
