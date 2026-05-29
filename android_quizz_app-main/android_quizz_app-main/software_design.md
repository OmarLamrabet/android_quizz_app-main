# Software Design Overview

## Programming Practice Quiz

This document explains the main software design of the current Android quiz app implementation. The app is built using Kotlin and XML in Android Studio and follows a simple multi-activity structure. Its design focuses on clarity, maintainability, and beginner-friendly organization.

## 1. Overall Structure
The app is organized into the following main parts:

- UI activities for screen navigation and user interaction
- model classes for quiz data representation
- a local data source for questions
- helper classes for quiz logic and high score logic
- `SharedPreferences` support for saving the high score

The project uses local data only. No backend, cloud service, or online API is used.

### Simple Architecture and Navigation Diagram
```mermaid
flowchart TD
    A[MainActivity<br/>Home Screen]
    B[QuizActivity<br/>Quiz Screen]
    C[ResultActivity<br/>Result Screen]
    D[ReviewAnswersActivity<br/>Review Screen]

    E[Question<br/>Data Model]
    F[QuizData<br/>Local Question Source]
    G[PrefManager<br/>SharedPreferences]
    H[QuizLogicHelper<br/>Answer Logic]
    I[HighScoreHelper<br/>High Score Logic]

    A -->|Start Quiz with category| B
    B -->|Finish Quiz| C
    C -->|Review Answers| D
    C -->|Go Home| A
    C -->|Restart Quiz| B
    C -->|Retry Wrong Questions| B

    F --> E
    B --> F
    B --> H
    A --> G
    C --> G
    C --> I
```

This diagram shows the main app screens, the navigation flow between them, and the supporting data and helper components used by the current implementation.

## 2. MainActivity
`MainActivity` is the Home screen of the app.

### Responsibilities
- displays the app title and description
- shows the saved high score
- allows the user to choose a quiz category
- starts the quiz when the user taps the Start Quiz button

### Interaction with other components
- reads the high score using `PrefManager`
- sends the selected category to `QuizActivity` using an `Intent`

This activity acts as the entry point of the application and controls the first step in the user journey.

## 3. QuizActivity
`QuizActivity` contains the main quiz logic and quiz screen.

### Responsibilities
- loads questions for the selected category
- shuffles the order of questions
- shuffles answer options for each question
- shows one question at a time
- validates the selected answer
- updates the score
- stores wrong question indices
- stores answer review data
- sends result data to `ResultActivity`

### Quiz screen behavior
The activity shows:
- question number
- progress text and progress bar
- question text
- four radio button options
- answer feedback
- Submit / Next button

When the user taps `Submit`, the selected answer is checked. After that:
- correct/wrong feedback is shown
- the correct answer is shown if the user is wrong
- answer options are disabled
- the button text changes to `Next`

### Interaction with other components
- gets quiz questions from `QuizData`
- uses `QuizLogicHelper` to evaluate answers and update wrong-question tracking
- sends score, wrong questions, and review answer data to `ResultActivity`

`QuizActivity` is the central logic component of the app.

## 4. ResultActivity
`ResultActivity` displays the quiz result after the quiz is finished.

### Responsibilities
- receives the final score and quiz summary from `QuizActivity`
- shows the final score
- shows a motivational message based on performance
- reads and updates the high score
- provides buttons for next actions

### Result screen actions
The activity includes buttons for:
- Restart Quiz
- Review Answers
- Retry Wrong Questions
- Go Home

### Interaction with other components
- uses `PrefManager` to read and save the high score
- uses `HighScoreHelper` to compare the saved high score and current score
- opens `ReviewAnswersActivity` with review data
- opens `QuizActivity` again for retrying wrong questions
- opens `MainActivity` when returning home

This activity acts as the summary and decision screen after quiz completion.

## 5. ReviewAnswersActivity
`ReviewAnswersActivity` is present in the current app.

### Responsibilities
- receives review data from `ResultActivity`
- displays each question in a scrollable layout
- shows:
  - question text
  - selected answer
  - correct answer
  - result status

### Design approach
Instead of using a RecyclerView, this screen uses a simpler dynamic layout approach. Review items are created programmatically and added to a vertical container inside a scrollable view.

This design keeps the screen beginner-friendly while still supporting the required review functionality.

## 6. Data Model Classes
The app uses a simple model class:

### `Question`
This class represents one quiz question.

It stores:
- question text
- list of four options
- correct answer index
- category

This model is used throughout the quiz flow and by the local question provider.

## 7. Quiz Data Source
The question data source is implemented in `QuizData`.

### Responsibilities
- stores all quiz questions locally inside the app
- defines available categories:
  - HTML
  - Java
  - Kotlin
  - Mixed
- returns all questions
- filters questions by category when needed

Because all questions are stored locally in code, the app remains simple and works fully offline.

## 8. SharedPreferences and High Score Handling
The high score is handled using `SharedPreferences`.

### `PrefManager`
`PrefManager` is responsible for:
- saving the high score
- reading the saved high score

This class provides a simple interface between the activities and local persistent storage.

### `HighScoreHelper`
`HighScoreHelper` provides small testable logic for deciding whether a new quiz score should replace the saved high score.

This separation improves readability and makes the high score logic easier to test with unit tests.

## 9. Navigation Flow
The app navigation is activity-based and follows a clear sequence.

### Main flow
`MainActivity` -> `QuizActivity` -> `ResultActivity`

### Additional flows
- `ResultActivity` -> `MainActivity`
- `ResultActivity` -> `QuizActivity` for Restart Quiz
- `ResultActivity` -> `QuizActivity` for Retry Wrong Questions
- `ResultActivity` -> `ReviewAnswersActivity`

This structure keeps navigation simple and easy to understand.

## 10. How Quiz Data Is Loaded
When the user starts a quiz:

1. `MainActivity` sends the selected category to `QuizActivity`
2. `QuizActivity` requests all questions from `QuizData`
3. Questions are filtered by category unless the category is Mixed
4. The question list is shuffled
5. Each displayed question also has its options shuffled

If the user chooses `Retry Wrong Questions`, `QuizActivity` loads only the previously wrong question indices instead of starting with a full category quiz.

## 11. How Answers Are Evaluated
Answers are evaluated in `QuizActivity` with support from `QuizLogicHelper`.

### Process
1. The current correct answer text is stored before options are shuffled
2. The user selects one option
3. The selected answer text is compared with the stored correct answer text
4. `QuizLogicHelper` returns:
   - whether the answer is correct
   - the updated score
   - the updated wrong-question list

This design keeps answer checking accurate even when answer options appear in a different order each time.

## 12. Score and High Score Handling
### Score handling
- the score starts at zero when the quiz begins
- the score increases only when the selected answer is correct
- the final score is passed to `ResultActivity`

### High score handling
- `ResultActivity` reads the current saved high score from `PrefManager`
- `HighScoreHelper` compares the saved high score with the current quiz score
- if the current score is higher, the new value is saved
- the updated high score is displayed on the result screen and later on the home screen

This makes the high score persistent across app sessions.

## 13. Design Summary
The software design of Programming Practice Quiz is based on simple, clearly separated components:

- activities manage screens and navigation
- model and data classes manage question content
- helper classes manage testable logic
- `SharedPreferences` supports persistent high score storage

The design is suitable for an academic student project because it is functional, understandable, and easy to extend in the future.
