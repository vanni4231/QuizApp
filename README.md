# Quiz App

## Overview
This is a Quiz App built using Kotlin and Jetpack Compose. It features a modern architecture with a clear separation of UI, state, and data layers. The app provides an engaging quiz experience with animations, gestures, and streak tracking.

## Features
- **Splash Screen**: Displays a loading indicator while preparing data.
- **Quiz Flow**:
  - Displays questions with four options.
  - Reveals the correct answer and user-selected answer upon selection.
  - Tracks consecutive correct answers with a streak badge.
  - Allows skipping questions.
- **Results Screen**:
  - Shows the number of correct answers, skipped questions, and the longest streak.
  - Option to restart the quiz.
- **Animations and Gestures**:
  - Smooth transitions between screens.
  - Swipe gestures for navigation.
- **Accessibility**:
  - Consistent design with material components.

## Architecture
The app follows the MVVM (Model-View-ViewModel) architecture:
- **Model**: Handles data parsing and storage.
- **ViewModel**: Manages state and business logic.
- **View**: Composables for UI representation.

## Setup Instructions
1. Clone the repository:
   ```
   git clone <repository-url>
   ```
2. Open the project in Android Studio.
3. Build and run the app on an emulator or physical device.

## Libraries Used
- **Jetpack Compose**: For building the UI.
- **Kotlin Serialization**: For parsing JSON data.
- **Material Components**: For consistent design.
