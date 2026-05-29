package com.example.programmingpracticequiz.data

import com.example.programmingpracticequiz.model.Question

/**
 * Provides quiz questions stored locally inside the app.
 * This keeps the project simple and avoids using any backend or database.
 */
object QuizData {

    const val CATEGORY_HTML = "HTML"
    const val CATEGORY_JAVA = "Java"
    const val CATEGORY_KOTLIN = "Kotlin"
    const val CATEGORY_MIXED = "Mixed"

    /**
     * Returns a fixed list of 10 beginner-friendly programming MCQs.
     * All questions are stored locally inside the app.
     */
    fun getQuestions(): List<Question> {
        return listOf(
            Question(
                questionText = "What does HTML stand for?",
                options = listOf(
                    "Hyper Text Markup Language",
                    "High Text Machine Language",
                    "Hyper Transfer Markup Language",
                    "Home Tool Markup Language"
                ),
                correctAnswerIndex = 0,
                category = CATEGORY_HTML
            ),
            Question(
                questionText = "Which symbol is used to end most statements in Java?",
                options = listOf(
                    ":",
                    ".",
                    ";",
                    ","
                ),
                correctAnswerIndex = 2,
                category = CATEGORY_JAVA
            ),
            Question(
                questionText = "Which data type is used to store whole numbers in Kotlin?",
                options = listOf(
                    "String",
                    "Boolean",
                    "Int",
                    "Double"
                ),
                correctAnswerIndex = 2,
                category = CATEGORY_KOTLIN
            ),
            Question(
                questionText = "Which keyword is used to create a function in Kotlin?",
                options = listOf(
                    "function",
                    "fun",
                    "define",
                    "method"
                ),
                correctAnswerIndex = 1,
                category = CATEGORY_KOTLIN
            ),
            Question(
                questionText = "Which loop is best when you know how many times to repeat a task?",
                options = listOf(
                    "for loop",
                    "while loop",
                    "do-while loop",
                    "if statement"
                ),
                correctAnswerIndex = 0,
                category = CATEGORY_JAVA
            ),
            Question(
                questionText = "What is the correct extension for a Kotlin file?",
                options = listOf(
                    ".java",
                    ".kt",
                    ".kotlin",
                    ".xml"
                ),
                correctAnswerIndex = 1,
                category = CATEGORY_KOTLIN
            ),
            Question(
                questionText = "Which operator is used for assignment in most programming languages?",
                options = listOf(
                    "==",
                    "=",
                    "!=",
                    "&&"
                ),
                correctAnswerIndex = 1,
                category = CATEGORY_JAVA
            ),
            Question(
                questionText = "What will `println(\"Hello\")` do in Kotlin?",
                options = listOf(
                    "Delete the text Hello",
                    "Store Hello in memory",
                    "Print Hello to the console",
                    "Create a new variable"
                ),
                correctAnswerIndex = 2,
                category = CATEGORY_KOTLIN
            ),
            Question(
                questionText = "Which of these is used to make decisions in code?",
                options = listOf(
                    "if",
                    "print",
                    "import",
                    "package"
                ),
                correctAnswerIndex = 0,
                category = CATEGORY_JAVA
            ),
            Question(
                questionText = "Which HTML tag is used to create a hyperlink?",
                options = listOf(
                    "<link>",
                    "<a>",
                    "<href>",
                    "<p>"
                ),
                correctAnswerIndex = 1,
                category = CATEGORY_HTML
            )
        )
    }

    /**
     * Returns questions for a selected category.
     * Mixed returns the full question set.
     */
    fun getQuestionsByCategory(category: String): List<Question> {
        return if (category == CATEGORY_MIXED) {
            getQuestions()
        } else {
            getQuestions().filter { it.category == category }
        }
    }
}
