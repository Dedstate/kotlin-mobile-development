# Kotlin Mobile Development

Android coursework using Kotlin and Jetpack Compose.

## Module 2

| Application | Exercises | Topics |
| --- | --- | --- |
| [Part 1](module2/part1/) | 1–5 | Basic composables and layouts |
| [Part 2](module2/part2/) | 6–9 | Image, Row, Column, state and UI tests |

Open the repository root in Android Studio and select the desired application. Each part has its own application ID.

```bash
./gradlew :module2:part1:assembleDebug :module2:part2:assembleDebug
./gradlew :module2:part2:connectedDebugAndroidTest
```

Instrumented tests require a connected device or emulator.
