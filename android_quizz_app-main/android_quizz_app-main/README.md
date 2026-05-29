# Programming Practice Quiz

Programming Practice Quiz is an Android quiz application developed in **Android Studio** using **Kotlin** and **XML layouts**. It was created for **Mobile Software Engineering II** as **Task 2 - Quizzing App**.

The app helps beginners practise programming concepts through category-based multiple-choice quizzes. It includes score calculation, correct/wrong feedback, high score storage, answer review, and retrying wrong questions.

## Course Context
- Course: Mobile Software Engineering II
- Task: Task 2 - Quizzing App
- Project type: University coursework project

## Key Features
- Home screen with category selection
- Categories: HTML, Java, Kotlin, Mixed
- One-question-at-a-time quiz flow
- Four answer options per question
- Correct/wrong feedback after submission
- Progress text and progress bar
- Score calculation
- High score storage using `SharedPreferences`
- Result screen with motivational message
- Review Answers screen
- Retry Wrong Questions feature
- Local unit tests for quiz and high score logic

## App Screens
- `MainActivity`: Home screen
- `QuizActivity`: Quiz screen
- `ResultActivity`: Result screen
- `ReviewAnswersActivity`: Review answers screen

## Technologies Used
- Kotlin
- XML layouts
- Android Studio
- Android SDK
- SharedPreferences
- JUnit for local unit tests

## Project Structure Overview
```text
app/src/main/java/com/example/programmingpracticequiz/
|- MainActivity.kt
|- QuizActivity.kt
|- ResultActivity.kt
|- ReviewAnswersActivity.kt
|- data/
|  \- QuizData.kt
|- model/
|  \- Question.kt
\- utils/
   |- PrefManager.kt
   |- QuizLogicHelper.kt
   \- HighScoreHelper.kt

app/src/main/res/
|- layout/
|- values/
\- drawable/

app/src/test/java/com/example/programmingpracticequiz/
|- QuizLogicTest.kt
|- HighScoreHelperTest.kt
\- ExampleUnitTest.kt
```

## Prerequisites
- Android Studio installed
- Android SDK installed through Android Studio
- An Android emulator or a physical Android device
- JDK available through Android Studio or local system setup

## Installation and Setup
1. Clone or download this repository.
2. Open Android Studio.
3. Click `Open` and select the project folder.
4. Wait for Gradle Sync to finish.
5. If prompted, allow Android Studio to install missing SDK components.

## How to Run the App
1. Open the project in Android Studio.
2. Select an emulator or connect an Android device.
3. Choose the `app` run configuration.
4. Click the green `Run` button.

## How to Run Unit Tests
1. In Android Studio, open:
   `app/src/test/java/com/example/programmingpracticequiz/`
2. Right-click `QuizLogicTest.kt` and choose `Run`.
3. Right-click `HighScoreHelperTest.kt` and choose `Run`.
4. To run all local unit tests, right-click the `test` folder and choose `Run Tests`.

## Screenshots

- Home screen
- Quiz screen
- Result screen
- Review Answers screen

<img width="384" height="827" alt="{A48A5D97-875A-4A51-8C3B-10F5BEB5F6A8}" src="https://github.com/user-attachments/assets/9cc58d6e-a573-4254-9d67-2aa96efec5a0" />

<img width="370" height="813" alt="{631ACD66-3071-4729-8BC6-EC0028C90A5B}" src="https://github.com/user-attachments/assets/ebafcfb3-19b1-4766-8b78-74483937cc27" />

<img width="376" height="813" alt="{53304015-E004-449D-957E-D43D79800655}" src="https://github.com/user-attachments/assets/b9796445-cdba-4fff-8bb0-80e887b5dfa9" />

<img width="373" height="816" alt="{A6BC70F9-350E-4B94-B446-FCFE35DE3551}" src="https://github.com/user-attachments/assets/8f9af383-fbe0-407b-a8a8-2ea83692777d" />


## Documentation Files
- `project_report_draft.md`
- `wireframes.md`
- `software_design.md`
- `INSTALLATION.md`
- `submission_checklist.md`


## Academic Note
This project was created as part of a university coursework submission for Mobile Software Engineering II. It is intended for academic demonstration and learning purposes.
