package com.example.programmingpracticequiz.model

/**
 * Represents one quiz question with 4 answer options.
 *
 * `correctAnswerIndex` uses zero-based indexing:
 * 0 = first option, 1 = second option, 2 = third option, 3 = fourth option
 *
 * `category` is used to group questions on the Home screen.
 */
data class Question(
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val category: String
)
