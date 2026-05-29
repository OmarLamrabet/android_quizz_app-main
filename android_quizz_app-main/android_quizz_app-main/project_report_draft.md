# Programming Practice Quiz
## Project Report Draft

### Course
Mobile Software Engineering II

### Chosen Task
Task 2 - Quizzing App

## 1. Introduction
This project is an Android quiz application called **Programming Practice Quiz**. It was developed as part of Mobile Software Engineering II under Task 2 - Quizzing App. The purpose of the application is to help beginners practise basic programming knowledge through a simple mobile quiz experience.

The application was designed and implemented using **Kotlin** and **XML layouts** in Android Studio. It uses local data only and does not depend on any backend service or online database. The app focuses on a clear user interface, beginner-friendly code structure, and features that support learning, such as answer feedback, score calculation, answer review, and retrying incorrect questions.

## 2. Project Concept
The main idea behind this project is to create a lightweight educational quiz app for students and beginners who want to test their knowledge of programming concepts. The quiz contains multiple-choice questions and allows the user to choose a category before starting.

The available categories are:
- HTML
- Java
- Kotlin
- Mixed

The concept is not only to display questions and calculate a score, but also to support learning and revision. For this reason, the app provides:
- immediate correct or wrong feedback
- the correct answer when the user is wrong
- a saved high score
- a review answers screen after the quiz
- a retry wrong questions feature

These features make the application more useful for repeated practice.

## 3. Requirements and Objectives
The main requirement of the project was to build a beginner-friendly Android quiz app with multiple screens and local storage only.

### Functional requirements
- Home screen with app title, description, category selection, high score, and start button
- Quiz screen showing one question at a time
- Four answer options for each question
- Correct or wrong feedback after submission
- Score calculation
- Result screen
- High score saving using `SharedPreferences`
- Review answers functionality
- Retry wrong questions functionality
- Local question data without backend integration

### Non-functional requirements
- Simple and clean user interface
- Beginner-friendly Kotlin code with understandable structure
- Clear activity navigation
- Stable logic that compiles and runs in Android Studio
- Local unit tests for important quiz logic

### Objectives
- Apply Android development concepts using Kotlin and XML
- Practise multi-activity app design
- Use local storage with `SharedPreferences`
- Implement testable quiz logic
- Create a usable educational mobile application

## 4. Wireframes Overview
The wireframes for this project correspond to three main user-facing screens and one additional review screen.

### Home screen
The Home screen contains:
- app title
- short app description
- high score display
- category selection using radio buttons
- Start Quiz button

This screen acts as the entry point of the application and allows the user to choose a quiz category before starting.

### Quiz screen
The Quiz screen contains:
- question number and progress text
- progress bar
- current question text
- four radio button options
- feedback area
- Submit / Next button

The layout is designed so the user focuses on one question at a time.

### Result screen
The Result screen contains:
- final score
- motivational message
- saved high score
- Restart Quiz button
- Review Answers button
- Retry Wrong Questions button
- Go Home button

### Review Answers screen
The Review Answers screen shows:
- each question
- the user's selected answer
- the correct answer
- whether the answer was correct or wrong

Instead of using a more advanced RecyclerView implementation, a simple dynamic scrollable layout was used to keep the code beginner-friendly.

## 5. Software Design Overview
The application follows a simple Android activity-based structure.

### Activities
- `MainActivity` handles the Home screen
- `QuizActivity` manages quiz flow and answer handling
- `ResultActivity` displays final results and next actions
- `ReviewAnswersActivity` shows a review of all answered questions

### Data layer
- `Question.kt` defines the quiz question model
- `QuizData.kt` stores all local quiz questions and category filtering logic

### Utility layer
- `PrefManager.kt` handles reading and writing the high score using `SharedPreferences`
- `QuizLogicHelper.kt` contains testable helper functions for quiz answer logic
- `HighScoreHelper.kt` contains testable helper logic for high score comparison

### UI resources
The layouts are written in XML and use Material-compatible Android components. A few drawable resources are used for visual feedback and simple styling.

## 6. Implementation Details
The app was implemented with a focus on simplicity, readability, and correctness.

### Home screen implementation
The Home screen is implemented in `MainActivity.kt` with `activity_main.xml`. It displays the saved high score and lets the user select a category before launching the quiz. The selected category is passed to `QuizActivity` through an `Intent`.

### Quiz data
Questions are stored locally in `QuizData.kt` as a list of `Question` objects. Each question includes:
- question text
- four options
- correct answer index
- category

The app supports category filtering by returning only the questions that match the selected category, or all questions in Mixed mode.

### Quiz flow
`QuizActivity.kt` controls the quiz process:
- loads questions
- shuffles questions at the start
- shuffles options for each question
- displays one question at a time
- checks answers
- updates the score
- stores wrong question indices
- stores review data

To keep answer checking correct even after shuffling options, the app compares the selected answer text with the original correct answer text.

### Feedback system
When the user taps `Submit`:
- the app checks whether the selected answer is correct
- a green feedback box is shown for correct answers
- a red feedback box is shown for wrong answers
- the correct answer is displayed for wrong submissions
- option changes are disabled
- the button text changes from `Submit` to `Next`

### Progress indication
The quiz screen includes:
- a question number label such as `Question 3 of 10`
- a progress label such as `3/10`
- a horizontal progress bar

This helps the user understand quiz progress clearly.

### Result and high score
`ResultActivity.kt` receives the final score and total question count from `QuizActivity`. It:
- displays the score
- shows a motivational message based on performance
- reads the stored high score
- updates the high score if the new score is higher
- offers options to restart, review answers, retry wrong questions, or go home

The high score is stored locally using `SharedPreferences`.

### Review answers
At the end of the quiz, the app stores:
- question text
- selected answer
- correct answer
- result status

This data is passed to `ReviewAnswersActivity`, which dynamically creates review items inside a scrollable layout.

### Retry wrong questions
If the user answers some questions incorrectly, the app stores their original indices. On the result screen, the user can tap `Retry Wrong Questions` to start a new quiz containing only those questions.

If there are no wrong answers, the retry button is disabled.

## 7. Testing
The project includes local unit tests in the correct test directory:

`app/src/test/java/com/example/programmingpracticequiz/`

### Current test coverage
The unit tests check:
- the quiz data contains 10 questions
- score increases for a correct answer
- wrong answer handling does not increase score
- wrong question indices are stored correctly
- duplicate wrong question indices are not repeated
- retry wrong question logic returns unique indices
- category filtering returns the correct category questions
- high score helper logic keeps or updates the high score correctly

### Testability approach
To make testing easier, small pure-Kotlin helpers were introduced:
- `QuizLogicHelper.kt`
- `HighScoreHelper.kt`

These helpers allow important logic to be tested without requiring Android UI components or device/emulator instrumentation.

### Build and verification
The project was verified through:
- Gradle build compilation
- local unit test execution

This supports the stability of the implementation.

## 8. Challenges and Solutions
Several practical challenges were encountered during the project.

### Challenge 1: Matching shuffled options with correct answers
When options were shuffled, using the original answer index alone was no longer reliable.

**Solution:**  
The app compares the selected answer text with the correct answer text instead of relying only on the original index.

### Challenge 2: Retrying only wrong questions
When questions were shuffled, it became important to keep track of the original question positions.

**Solution:**  
The app stores original question indices and uses them when building the retry quiz.

### Challenge 3: Making logic testable
Some quiz logic was originally tightly connected to the activity UI.

**Solution:**  
Logic was moved into small helper classes so it could be unit tested more easily.

### Challenge 4: Keeping the code beginner-friendly
It was important to avoid making the code too advanced while still supporting multiple features.

**Solution:**  
The structure was kept simple, comments were added where helpful, and a straightforward activity-based design was used.

## 9. Evaluation of the App
The final application meets the main objectives of the chosen task. It is a functional Android quiz app that supports:
- category-based quiz selection
- shuffled quiz experience
- answer feedback
- score calculation
- persistent high score
- review of answers
- retrying wrong questions

From a usability point of view, the app is easy to understand and appropriate for beginners. The navigation flow is clear, and the screens are organised in a way that makes the quiz experience smooth.

From a software engineering perspective, the application demonstrates:
- use of multiple activities
- separation of data and utility logic
- use of local storage
- simple testable design
- maintainable XML-based UI structure

## 10. Future Improvements
Although the application is complete for the current coursework scope, several improvements could be added in the future:

- add more quiz questions and categories
- add difficulty levels such as easy, medium, and hard
- use a RecyclerView for a more scalable review screen
- add a timer for each question
- add sound or animation feedback
- store quiz history
- add dark mode-specific UI refinements
- add more detailed analytics such as category-wise performance
- support importing questions from a local JSON file

## 11. Lessons Learned
This project provided practical experience in Android app development using Kotlin and XML. Key lessons learned include:

- how to organise a multi-activity Android app
- how to pass data between screens using `Intent` extras
- how to store small local data using `SharedPreferences`
- how to design quiz logic that remains correct after shuffling data
- how to improve code quality by extracting testable helper functions
- how to use local unit tests to verify important application logic
- how UI layout decisions affect usability and clarity

The project also showed the importance of balancing functionality, simplicity, and maintainability in mobile app design.

## 12. GitHub Repository Placeholder
GitHub repository link:  
`[Add your GitHub repository URL here]`
