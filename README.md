# Kotlin Mobile Development

A collection of Android coursework exercises using Kotlin and Jetpack Compose. Module 2 covers basic composables, layout, state, and UI testing in a single Gradle project.

## Samples

| Module | Exercises | Topics |
| --- | --- | --- |
| [part1](part1/) | 1–5 | Hello, Preview, Text, Button, Box |
| [part2](part2/) | 6–9 | Image, Column, Row, WaterTracker, UI tests |

Each module is a standalone Android application with its own activity, resources, and application ID. Both can be installed on the same device.

## Run in Android Studio

Open the repository root, allow Gradle to sync, and select the `part1` or `part2` run configuration. If needed, create an Android App configuration for the module. Choose an emulator or connected device and run the app.

Part 1 presents exercises 1–5 on a scrollable screen. Part 2 presents exercises 6–8 in tabs; exercise 9 is implemented in the instrumented test source set.

## Build and test

```bash
./gradlew :part1:assembleDebug :part2:assembleDebug
./gradlew :part1:installDebug :part2:installDebug
./gradlew :part2:connectedDebugAndroidTest
```

Installation and instrumented tests require a connected Android device or emulator. The original Android SDK and Gradle configuration is retained.

All exercises are available on `main`. The original part branches are retained for history.
