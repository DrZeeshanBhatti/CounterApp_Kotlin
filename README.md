# CounterApp_Kotlin

Developed by Dr. Zeeshan Bhatti

## Overview
`CounterApp_Kotlin` (package: `com.drzeeshan.counterapp_kotlin`) is an Android Studio Kotlin counter application demonstrating View Binding with an XML layout inside a project configured with both Jetpack Compose and View Binding enabled.

## Learning Objectives
- Writing an Android `Activity` in Kotlin (`ComponentActivity`).
- Enabling and using **View Binding** (`ActivityMainBinding`) for type-safe view access.
- Updating UI state on button clicks (`btnIncrement`, `btnReset`) and showing a `Toast` message.
- Configuring Gradle Kotlin DSL with Kotlin, Compose, and View Binding build features.

## Technologies Used
- **Language:** Kotlin (2.0.21, JVM target 11)
- **UI & Layouts:** XML with View Binding (`ActivityMainBinding`), plus generated Jetpack Compose / Material 3 theme scaffolding
- **AndroidX Libraries:** `core-ktx` (1.17.0), `lifecycle-runtime-ktx` (2.9.4), `activity-compose` (1.11.0), `compose-bom` (2024.09.00), `material3`, `cardview` (1.0.0)
- **Design:** Material Components (`com.google.android.material:material:1.9.0`) & Material 3 (Compose theme files)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso, Compose UI Test

## Project Features
- **Increment Counter (`btnIncrement`):** Increments `count` by 1 and updates `binding.tvCount.text`.
- **Reset Counter (`btnReset`):** Resets `count` to `0`, updates `binding.tvCount.text`, and displays a `Toast` (`"Count reset to 0"`).
- **Note:** `MainActivity.onCreate()` calls `setContent { ... }` (default Compose greeting scaffold) and then calls `setContentView(binding.root)`, so the XML View Binding layout is what renders at runtime.

## Project Structure
```text
CounterApp_Kotlin/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/drzeeshan/counterapp_kotlin/
│       │   ├── MainActivity.kt
│       │   └── ui/theme/
│       │       ├── Color.kt
│       │       ├── Theme.kt
│       │       └── Type.kt
│       └── res/
│           ├── layout/activity_main.xml
│           └── values/strings.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 and Kotlin 2.0.21 (exact version Not specified in project files)
- **JDK:** Java 11 (`sourceCompatibility` / `targetCompatibility` / `jvmTarget` = `11`)
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `CounterApp_Kotlin` folder.
4. Wait for Gradle Sync to finish.
5. Run on an emulator or physical Android device (API 24+).

## Educational Purpose
This project is an educational example for teaching Kotlin-based Android development, View Binding, and basic interactive state updates.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
