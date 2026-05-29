# Installation and Run Guide

## 1. Prerequisites
Before opening the project, make sure you have:
- Android Studio installed
- Android SDK installed
- an Android emulator or a physical Android device
- internet connection for the first Gradle sync if dependencies need to be downloaded

## 2. Open the Project
1. Open Android Studio.
2. Click `Open`.
3. Select the `ProgrammingPracticeQuiz` project folder.
4. Wait for Android Studio to load the project.

## 3. Gradle Sync
1. Android Studio should start Gradle Sync automatically.
2. If it does not, click `Sync Project with Gradle Files`.
3. Wait until sync finishes successfully.

## 4. Run the App
1. Start an emulator or connect a physical Android device.
2. In the top toolbar, choose the `app` configuration.
3. Click the green `Run` button.
4. Wait for the app to install and open.

## 5. Run Unit Tests
1. Open the Project pane.
2. Go to:
   `app/src/test/java/com/example/programmingpracticequiz/`
3. Right-click `QuizLogicTest.kt` and choose `Run`.
4. Right-click `HighScoreHelperTest.kt` and choose `Run`.
5. To run all local unit tests together, right-click the `test` folder and choose `Run Tests`.

## 6. Troubleshooting Basics
### Gradle Sync fails
- Check your internet connection.
- Make sure Android Studio SDK components are installed.
- Try `File -> Sync Project with Gradle Files`.

### Emulator does not start
- Open `Device Manager` in Android Studio.
- Start an existing virtual device or create a new one.

### App does not run on device
- Make sure USB debugging is enabled on the phone.
- Accept the debugging prompt on the device.

### Tests do not run
- Confirm that test files are in:
  `app/src/test/java/...`
- Rebuild the project and run the tests again.
