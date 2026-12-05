# WeekPlanner

## Description

WeekPlanner is an Android application for planning tasks by day of the week. The user picks a day, sees its tasks, adds, edits, completes and deletes them. A day's plan can be saved as JSON and exported to a file.

The app is built with Kotlin and Jetpack Compose as a solo project (Weeks 12-14).

## Group Member

- Turgunbay Meiirbek

## Main Features

- List of 7 weekdays with the current day highlighted
- Task screen for the selected day
- Add, edit, delete and mark tasks as done
- Tasks are stored locally and survive app restarts
- Save a day's plan as JSON and view saved plans
- Export a saved plan to a file
- Productivity tips loaded from a REST API
- Pomodoro timer
- Light and dark theme, saved between launches

## Tech Stack

- Kotlin, Coroutines, Flow, StateFlow
- Jetpack Compose, Material 3
- Navigation Compose
- MVVM architecture
- Room
- DataStore
- Retrofit, kotlinx.serialization
- Storage Access Framework
## Screenshots

### Days screen

![Days screen](app/src/main/res/drawable/daysscreen.png)

### Tasks screen

![Tasks screen](app/src/main/res/drawable/taskscreen.png)

### Saved plans screen

![Saved plans screen](app/src/main/res/drawable/savedscreen.png)

### Tips screen

![Tips screen](app/src/main/res/drawable/tipsscreen.png)

### Timer screen

![Timer screen](app/src/main/res/drawable/timerscreen.png)

## Architecture

The app follows the **MVVM (Model-View-ViewModel)** pattern.

- **Model (`data/`)**: `Task` entity, Room database and DAO, and repositories for tasks, saved plans, settings and tips.
- **ViewModel (`viewmodel/`)**: handles user actions and exposes UI state to the screens.
- **View (`ui/`)**: composable screens and reusable components that display state and send events to the ViewModels.

Repositories are created in `AppContainer`.

### State Management

UI state is held in ViewModels using **StateFlow** and collected in composables with `collectAsState()`. When the state changes, the UI is recomposed automatically.

### Data Storage

- **Room**: tasks
- **DataStore**: theme setting
- **Internal storage**: saved plans as JSON files
- **Storage Access Framework**: export to a location chosen by the user

## Navigation

Navigation is implemented with **Navigation Compose**.

- `DaysScreen`: all 7 days of the week
- `TasksScreen`: tasks of the selected day
- `SavedPlansScreen`: saved plans and export
- `TipsScreen`: productivity tips
- `PomodoroScreen`: timer

The selected day is passed to `TasksScreen` as a navigation argument. The user returns with the Back button.

## Project Structure

```
WeekPlanner/
├── MainActivity.kt
├── AppContainer.kt
├── WeekPlannerApp.kt
├── data/
├── viewmodel/
└── ui/
    ├── screens/
    ├── components/
    └── theme/
```

## How to Run

1. Clone the repository.
2. Open it in Android Studio.
3. Wait for Gradle to finish syncing.
4. Run the app on an emulator or an Android device.

## Limitations

- No notifications or reminders.
- Tips require an internet connection.
- Saving a plan again overwrites the previous file for that day.

## AI Assistance

Claude was used for code review, and it wrote the code of the saved plans feature.