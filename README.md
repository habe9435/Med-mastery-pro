# Med Mastery Pro

Med Mastery Pro is a native Android clinical study app built for **USMLE Step 3**, **ERMP 2027**, **NEET-PG**, **INI-CET**, and **FMGE** preparation. It combines offline-first medical notebooks, third-order clinical vignettes, a Socratic AI tutor, lecture transcript cleanup, and automated Anki flashcard generation.

## Features

- **Multi-Track Study System:** Supports 5 exam tracks and 10 clinical subject tracks.
- **Knowledge Hub:** Local medical notes with bookmarking and structured reference content.
- **Vignette Engine:** Five-phase third-order clinical vignette generation with attempt tracking.
- **Socratic AI Tutor:** Streaming responses with optional search grounding.
- **Transcript Cleanup:** Turns raw lecture transcripts into structured medical study notes.
- **Anki Studio:** Generates Cloze and HTML vignette flashcards ready for Anki review.
- **Offline-First Storage:** Local persistence for notes, vignettes, attempts, cards, and chat history via Room.
- **Security:** Firebase AI Logic and Firebase App Check integration.

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose & Material 3
- **Architecture:** Android ViewModel, StateFlow, Navigation Compose
- **Local Database:** Room with KSP
- **AI & Backend:** Firebase AI Logic (Gemini) & Firebase App Check
- **Build System:** Gradle Kotlin DSL (Gradle 9.3.1)
- **Testing:** JUnit, Robolectric, Espresso

## Project Structure

```text
app/
  src/
    main/
      java/com/example/
        MainActivity.kt          App entry point and navigation
        AppCheckHelper.kt        Firebase App Check initialization
        data/
          ai/                    Gemini models and response schemas
          local/                 Room entities, DAOs, database, and seed data
          model/                 Exam, subject, and confidence models
        ui/
          MedMasteryViewModel.kt Application state and study operations
          screens/               Jetpack Compose study screens
          theme/                 Material 3 theme, colors, and typography
      res/                       Android resources, fonts, and app icons
    test/                        JVM unit tests
    androidTest/                 Instrumentation tests
gradle/
  libs.versions.toml             Centralized dependency versions
  wrapper/                       Gradle wrapper files
build.gradle.kts                 Top-level Gradle configuration
settings.gradle.kts              Project module settings
.env.example                     Firebase and App Check configuration template
```

## Requirements

- **Android Studio** (or GitHub Actions / Gradle CLI) with JDK 17+
- **Android SDK:** Compile SDK 36, Min SDK 24 (Android 7.0+)
- **Firebase Project:** Configured for Firebase AI Logic and App Check

## Getting Started

1. **Clone the repository:**

   ```bash
   git clone https://github.com/habe9435/Med-mastery-pro.git
   cd Med-mastery-pro
   ```

2. **Build the debug APK:**

   ```bash
   ./gradlew assembleDebug
   ```

3. **Install on an Android device:**

   ```bash
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

## Firebase & Signing Configuration

- **App Check:** Debug builds initialize `DebugAppCheckProviderFactory`; release builds use reCAPTCHA App Check and require a `recaptcha_site_key` string resource.
- **API Keys:** Uses Firebase AI Logic rather than a hardcoded client-side Gemini API key.
- **Release Signing (Optional):** Configure the following environment variables when building signed release artifacts:

  ```text
  KEYSTORE_PATH
  STORE_PASSWORD
  KEY_ALIAS
  KEY_PASSWORD
  ```

## Running Tests

- **Local unit tests:**

  ```bash
  ./gradlew testDebugUnitTest
  ```

- **Connected instrumentation tests:**

  ```bash
  ./gradlew connectedDebugAndroidTest
  ```

## Medical Disclaimer

This application is an educational study aid and does not replace professional medical judgment, official examination guidance, or primary clinical resources. AI-generated explanations, vignettes, and flashcards may contain inaccuracies and should be independently verified.
