# DragonBox

DragonBox is an Android learning app for children that combines visual lessons with interactive activities. The app includes alphabet, number, shape, animal, bird, and vehicle learning modules, along with addition, subtraction, division, multiplication, shape matching, and surprise games.

## Tech Stack

- Java
- Android SDK
- AndroidX AppCompat
- AndroidX ConstraintLayout
- AndroidX ViewPager2
- Material Components
- Gradle 8.12
- Android Gradle Plugin 8.10.1

## Project Structure

```text
DragonBox/
|-- app/
|   `-- src/
|       |-- main/
|       |   |-- java/com/learn/dragonbox/       # Activities, fragments, and adapters
|       |   `-- res/                            # Layouts, images, fonts, themes, and strings
|       |-- test/                               # Local JVM unit tests
|       `-- androidTest/                        # Android instrumented tests
|-- build.gradle                                # Top-level Gradle plugin configuration
|-- settings.gradle                             # Project modules and dependency repositories
`-- gradlew.bat                                 # Windows Gradle wrapper
```

## Features

### Learn

- Alphabets
- Numbers
- Shapes
- Animals
- Birds
- Vehicles

### Play

- Addition
- Subtraction
- Division
- Multiplication
- Shape matching
- Surprise game

The app opens with an introduction, collects the player's name and age, and then presents a dashboard split into **Learn** and **Play** tabs.

## Prerequisites

- Android Studio with Android SDK support
- Android SDK Platform 33
- JDK 17
- An Android emulator or device running Android 8.0 (API 26) or newer

## Installation

1. Open the `DragonBox` folder in Android Studio.
2. Allow Android Studio to install the Gradle and Android SDK components it requests.
3. Sync the project with Gradle.
4. Start an emulator or connect an Android device.
5. Run the `app` configuration.

You can also build or run the app from the repository's project directory:

```bat
gradlew.bat assembleDebug
gradlew.bat installDebug
```

The debug APK is generated under:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Environment Variables

This project does not require environment variables or an `.env` file.

| Variable | Description | Example |
| --- | --- | --- |
| None | No environment variables are read by the Android app. | N/A |

## Available Gradle Tasks

Run tasks from the `DragonBox` directory.

| Task | Purpose |
| --- | --- |
| `gradlew.bat assembleDebug` | Build the debug APK |
| `gradlew.bat installDebug` | Build and install the debug APK on a connected device or emulator |
| `gradlew.bat test` | Run local JVM unit tests |
| `gradlew.bat connectedAndroidTest` | Run instrumented tests on a connected device or emulator |
| `gradlew.bat clean` | Remove generated build output |

## App Configuration

- Application ID: `com.learn.dragonbox`
- Minimum SDK: 26
- Target SDK: 33
- Compile SDK: 33
- Version: 1.0 (`versionCode 1`)

## Testing

Run the local unit tests with:

```bat
gradlew.bat test
```

Run the Android instrumented tests with a device or emulator connected:

```bat
gradlew.bat connectedAndroidTest
```

## Contributors

- Mohammed Askee
- Abdhur Rahman
- Sumaiya Risvi
