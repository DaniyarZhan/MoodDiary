# MoodDiary — Личный дневник настроения

**Релиз v1.0**

## Установка
1. Скачайте [MoodDiary-v1.0-release.apk](app/release/MoodDiary-v1.0-release.apk).
2. Разрешите установку из неизвестных источников.
3. Установите APK.

## Функционал
- Регистрация/вход (Firebase Auth)
- Добавление, редактирование, удаление записей
- Теги (связь многие-ко-многим)
- Аналитика (среднее, распределение, количество)
- Настройки (музыка вкл/выкл)
- Экран «О проекте»

## Технологии
Kotlin, Jetpack Compose, Room, Firebase Auth, Coroutines/Flow.

## Тестирование
Юнит-тесты: `./gradlew testDebugUnitTest`
Инструментальные: `./gradlew connectedDebugAndroidTest`
