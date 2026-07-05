# Calculator App

A simple Android calculator application built with Java and AndroidX. The app opens directly to a calculator interface where users can enter numbers, use basic arithmetic operators, delete input, and evaluate expressions.

## Features

- Basic arithmetic operations: addition, subtraction, multiplication, and division
- Numeric keypad input
- Delete button to remove the last character
- Result display for evaluated expressions
- Built as a modern Android app using Gradle

## Project Details

- Package name: com.example.calculator2023_3_60_057
- Minimum SDK: 27
- Target SDK: 36
- Language: Java
- Build tool: Gradle with Kotlin DSL

## Getting Started

### Prerequisites

- Android Studio
- JDK 11 or newer
- An Android emulator or physical device

### Build and Run

1. Open the project in Android Studio.
2. Let Gradle sync the project.
3. Select a device or emulator.
4. Click Run.

### Command Line

From the project root, you can also run:

```bash
./gradlew assembleDebug
```

## Project Structure

- app/src/main/java/ - Main application code
  - MainActivity.java - Launches the calculator screen
  - CalculatorFrontViewActivity.java - Calculator UI logic and expression evaluation
- app/src/main/res/ - Layouts, strings, drawables, and other Android resources
- app/build.gradle.kts - App module configuration
- build.gradle.kts - Project-level Gradle configuration

## Notes

The app currently supports basic single-operation calculations and is intended as a simple educational Android project.
