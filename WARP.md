# WARP.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

Project overview
- Android app (Gradle, Groovy DSL) with application module `app` and package `com.example.sms`.
- Compile SDK 34, min SDK 24, Java 17; AndroidX + Material components; viewBinding enabled.

Build and run
- Prefer the Gradle Wrapper if present: `./gradlew` (PowerShell: `./gradlew` or `gradlew.bat`); otherwise use a local Gradle install: `gradle`.
- Common tasks:
  - Build Debug APK:
    ```sh path=null start=null
    ./gradlew assembleDebug
    ```
  - Install on a connected device/emulator:
    ```sh path=null start=null
    ./gradlew installDebug
    ```
  - Clean builds:
    ```sh path=null start=null
    ./gradlew clean
    ```
- If the wrapper is missing, generate it with a local Gradle install:
  ```sh path=null start=null
  gradle wrapper
  ```

Lint and static analysis
- Android Lint (module + aggregated):
  ```sh path=null start=null
  ./gradlew :app:lint
  ```
- Reports: `app/build/reports/lint-results.html` (or variant-specific under `app/build/reports/lint-*`).

Testing
- This repo declares test dependencies but currently has no test sources (`app/src/test` or `app/src/androidTest`). Commands still provided for reference:
  - Run unit tests (Debug):
    ```sh path=null start=null
    ./gradlew testDebugUnitTest
    ```
  - Run a single unit test:
    ```sh path=null start=null
    ./gradlew testDebugUnitTest --tests "com.example.sms.<TestClassName>"
    ```
  - Run instrumentation tests on a running device/emulator:
    ```sh path=null start=null
    ./gradlew connectedDebugAndroidTest
    ```
  - Run a single instrumentation test class:
    ```sh path=null start=null
    ./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.example.sms.<TestClassName>
    ```

Code architecture (high level)
- Entry point and navigation
  - `app/src/main/AndroidManifest.xml` sets `.MainActivity` as launcher.
  - `MainActivity` presents three actions and navigates to feature screens via intents: `StudentManagementActivity`, `CourseManagementActivity`, `EnrollmentManagementActivity`.
- UI layer
  - Activities are simple controllers that set `R.layout.activity_*` layouts; viewBinding is enabled in Gradle but not yet leveraged in code.
  - Layouts under `app/src/main/res/layout/` define basic buttons and placeholders for future CRUD flows.
- Data layer
  - `dao/DatabaseHelper` (extends `SQLiteOpenHelper`) defines the entire relational schema:
    - Entities: `faculties`, `courses`, `students` with appropriate fields and indexes.
    - Junction tables: `student_faculty`, `course_faculty`, `course_student` enforce many-to-many relations with foreign keys (enabled in `onConfigure`).
    - `onUpgrade` drops and recreates tables (no migrations yet).
  - No DAOs/repositories are implemented yet beyond schema creation; future query/CRUD helpers are expected to build atop `DatabaseHelper`.
- Domain models
  - Plain Java objects in `model/` (`Student`, `Course`, `Faculty`) mirror table columns and are used as data carriers.
- Packages reserved for expansion
  - `adapter/` and `utils/` currently contain placeholders for future RecyclerView adapters and utilities (e.g., validation, CSV export, preferences).

Gradle configuration notes
- Root `build.gradle` pins Android Gradle Plugin to `com.android.tools.build:gradle:8.5.2` and registers a `clean` task.
- Module `app/build.gradle` applies `com.android.application`, sets Java 17 compatibility, enables `viewBinding`, and declares AndroidX/Material dependencies plus JUnit and AndroidX test libs.

Tips specific to this repo
- Target Java 17 is required (configure your JDK accordingly in Android tooling/Gradle).
- With viewBinding enabled, prefer binding classes over `findViewById` for future UI work.
