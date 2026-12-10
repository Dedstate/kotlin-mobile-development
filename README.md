# Kotlin Mobile Development

Практические задания модуля 2 на Kotlin и Jetpack Compose. Все задания находятся в ветке `main` в одном Gradle-проекте.

## Модули

| Android-модуль | Задания | Содержание |
| --- | --- | --- |
| [part1](part1/) | 1–5 | Hello, Preview, Text, Button, Box |
| [part2](part2/) | 6–9 | Image, Column, Row, WaterTracker, UI-тесты |

Каждый модуль — самостоятельное Android-приложение с собственной MainActivity, ресурсами и идентификатором приложения. Оба приложения можно установить на одно устройство одновременно.

## Запуск в Android Studio

1. Откройте корневую папку репозитория (ветка main).
2. Дождитесь Gradle Sync.
3. В списке конфигураций запуска выберите модуль `part1` или `part2`. Если конфигурация не создана автоматически, добавьте Android App через Run → Edit Configurations и выберите нужный модуль.
4. Выберите эмулятор или устройство и нажмите Run.

В `part1` задания 1–5 представлены на прокручиваемом экране; предпросмотры находятся в отдельных Kotlin-файлах. В `part2` задания 6–8 доступны во вкладках, а задание 9 — в androidTest.

## Команды Gradle

```bash
./gradlew :part1:assembleDebug :part2:assembleDebug
./gradlew :part1:installDebug :part2:installDebug
./gradlew :part2:connectedDebugAndroidTest
```

Установка и инструментальные тесты требуют подключённого устройства или эмулятора. Используется исходная конфигурация Android SDK и Gradle.

## История

Коммиты оформляются в стиле Conventional Commits. Ветки part1 и part2 сохранены для истории; переключаться на них больше не требуется.
