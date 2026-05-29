# Programming Practice Quiz Wireframes

This file contains simple text wireframes for the current implemented screens in the Android app.

## 1. Home Screen

```text
+--------------------------------------------------+
|               Programming Practice Quiz          |
|                                                  |
|   Test your basic programming knowledge with     |
|   10 simple multiple choice questions.           |
|                                                  |
|              [ High Score: 0 ]                   |
|                                                  |
|   Choose a category                              |
|   ( ) HTML                                       |
|   ( ) Java                                       |
|   ( ) Kotlin                                     |
|   ( ) Mixed                                      |
|                                                  |
|              [ Start Quiz ]                      |
+--------------------------------------------------+
```

Explanation:  
The Home screen introduces the app, shows the saved high score, allows the user to choose a quiz category, and provides a Start Quiz button to begin the selected quiz.

## 2. Quiz Screen

```text
+--------------------------------------------------+
| Question 3 of 10                            3/10 |
| [===========------ Progress Bar -----------]     |
|                                                  |
|   Which keyword is used to create a function     |
|   in Kotlin?                                     |
|                                                  |
|   ( ) function                                   |
|   ( ) fun                                        |
|   ( ) define                                     |
|   ( ) method                                     |
|                                                  |
|   [ Feedback message appears here after submit ] |
|                                                  |
|              [ Submit / Next ]                   |
+--------------------------------------------------+
```

Explanation:  
The Quiz screen shows one question at a time. It includes the question number, progress label, progress bar, four radio button options, a feedback area, and a button that changes from Submit to Next after the answer is checked.

## 3. Result Screen

```text
+--------------------------------------------------+
|                  Quiz Result                     |
|                                                  |
|                Your Score: 7/10                  |
|                                                  |
|        Good job! You have a strong understanding.|
|                                                  |
|                High Score: 8                     |
|                                                  |
|              [ Restart Quiz ]                    |
|              [ Review Answers ]                  |
|           [ Retry Wrong Questions ]              |
|                [ Go Home ]                       |
+--------------------------------------------------+
```

Explanation:  
The Result screen presents the final quiz score, a motivational message based on performance, the saved high score, and action buttons to restart the quiz, review answers, retry wrong questions, or return to the Home screen. If there are no wrong answers, the retry button is shown in a disabled state in the implemented app.

## 4. Review Answers Screen

```text
+--------------------------------------------------+
|                 Review Answers                   |
|                                                  |
|  +--------------------------------------------+  |
|  | Question 1                                 |  |
|  | What does HTML stand for?                  |  |
|  | Your answer: Hyper Transfer Markup ...     |  |
|  | Correct answer: Hyper Text Markup ...      |  |
|  | Result: Wrong                              |  |
|  +--------------------------------------------+  |
|                                                  |
|  +--------------------------------------------+  |
|  | Question 2                                 |  |
|  | Which symbol is used to end statements?    |  |
|  | Your answer: ;                             |  |
|  | Correct answer: ;                          |  |
|  | Result: Correct                            |  |
|  +--------------------------------------------+  |
|                                                  |
|              (Scrollable list continues)         |
+--------------------------------------------------+
```

Explanation:  
The Review Answers screen displays each answered question in a vertical scrollable layout. For every question, the screen shows the question text, the selected answer, the correct answer, and whether the user was correct or wrong.
