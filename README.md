# Kotlin Mobile Development

Android coursework using Kotlin and Jetpack Compose.

## Modules

| Application | Exercises | Topics |
| --- | --- | --- |
| [Module 2 · Part 1](module2/part1/) | 1–5 | Basic composables and layouts |
| [Module 2 · Part 2](module2/part2/) | 6–9 | Image, Row, Column, state and UI tests |
| [Module 3 · Part 1](module3/part1/) | 1–2 | LazyColumn, Material 3 theme, typography and shapes |
| [Module 3 · Part 2](module3/part2/) | 3–6 | Activity lifecycle, ViewModel, navigation and adaptive UI |
| [Module 3 · Part 3](module3/part3/) | 7–8 | Clean Architecture, JSON-backed TodoList and tests |

All five parts are independent Android applications with distinct application IDs, sharing the root Gradle configuration.

## Run

Open the repository root in Android Studio, sync Gradle and choose the desired app module in the run configuration. If needed, create an Android App configuration for its Gradle module.

## Build and test

```bash
./gradlew assembleDebug
./gradlew :module3:part3:testDebugUnitTest
./gradlew :module3:part3:connectedDebugAndroidTest
./gradlew :module2:part2:connectedDebugAndroidTest
```

Instrumented tests require a connected Android device or emulator. The existing SDK and Gradle configuration is retained. Each Module 3 part has its own demonstration notes.
