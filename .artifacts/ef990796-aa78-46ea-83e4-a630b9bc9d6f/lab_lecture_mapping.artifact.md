# CSC 402 — Lab & Lecture Components Mapping in `labnoori`

This document provides a complete mapping of all implemented labs, assignments, and lectures in the `labnoori` project, categorized by their respective exercise/lecture names.

---

## 1. Lab 1 — Introduction & String Resources
- **Files**:
  - `[Lab1Screen.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/Lab1Screen.kt)`
  - `[strings.xml](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/res/values/strings.xml)` (`welcome_message`, `student_name`)
  - `[build.gradle.kts](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/build.gradle.kts)` (`versionName = "1.1"`)
- **Key Concepts**: `stringResource()`, basic composables, Gradle versioning.

---

## 2. Lab 2 — State List & Task Tracker
- **Files**:
  - `[TaskTrackerScreen.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/TaskTrackerScreen.kt)`
- **Key Concepts**: `TeamTask` data class, `remember { mutableStateListOf(...) }`, dynamic counters (Done, Open, Total), `LazyColumn`, stateless `TaskRow`, checkbox toggling.

---

## 3. Lab 3 — Material 3 Profile Screen
- **Files**:
  - `[ProfileScreen.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/ProfileScreen.kt)`
- **Key Concepts**: Material 3 `Scaffold`, `TopAppBar`, `FloatingActionButton`, `StudentCard`, sample student data, correct `innerPadding` handling.

---

## 4. Lab 4 — Attendance Screen & State
- **Files**:
  - `[AttendanceScreen.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/AttendanceScreen.kt)`
- **Key Concepts**: `AttendanceUiState`, stateless `AttendanceScreen`, state hoisting in `AttendanceRoute`, `.copy(...)`, previews.

---

## 5. Lab 5 — Intents & Navigation Compose
- **Files**:
  - `[Routes.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/navigation/Routes.kt)` (`@Serializable` objects and data classes)
  - `[CourseScreens.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/ui/CourseScreens.kt)` (implicit intents for browser & dialer, share sheet `ACTION_SEND`)
  - `[CourseApp.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/navigation/CourseApp.kt)` (`NavHost`, `rememberNavController()`, `toRoute()`, `popBackStack()`)
- **Key Concepts**: Type-safe Navigation Compose, implicit intents, `ActivityNotFoundException`, `Toast`, share chooser.

---

## 6. Study Planner — Part 4 (State Saving & Task Detail)
- **Files**:
  - `[StudyTask.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/StudyTask.kt)`
  - `[PlannerUiState.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/PlannerUiState.kt)`
  - `[TaskItem.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/TaskItem.kt)`
  - `[PlannerHomeScreen.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/PlannerHomeScreen.kt)`
  - `[PlannerHomeRoute.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/PlannerHomeRoute.kt)` (`rememberSaveable` with `listSaver`)
  - `[StudyPlannerApp.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/StudyPlannerApp.kt)` (`TaskDetailScreen`, `StudyPlannerApp`)
- **Key Concepts**: Surviving configuration changes/rotation with `rememberSaveable` + `listSaver`, stateless list rendering, task detail navigation.

---

## 7. Lecture 8 & Lecture 12 — ViewModel, Focus Mode & WorkManager
- **Files**:
  - `[TodayUiState.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/TodayUiState.kt)`
  - `[FakeTaskRepository.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/FakeTaskRepository.kt)`
  - `[TodayViewModel.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/TodayViewModel.kt)`
  - `[TodayScreen.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/TodayScreen.kt)` (`TodayRoute`, `TaskRow`, `AddTaskRow`, `TodayScreen`)
  - `[AirplaneMode.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/AirplaneMode.kt)` (`BroadcastReceiver`, `rememberAirplaneModeOn`)
  - `[NotificationHelper.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/NotificationHelper.kt)` (`createReminderChannel`, `showReminder`)
  - `[NotificationPermission.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/NotificationPermission.kt)` (`AskNotificationPermission`)
  - `[ReminderWorker.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/ReminderWorker.kt)` (`ReminderWorker`, `scheduleDailyReminder`, `scheduleOneTimeReminder`)
- **Key Concepts**: `ViewModel`, `MutableStateFlow`, `collectAsStateWithLifecycle()`, `BroadcastReceiver` for airplane mode (Focus Mode card), `WorkManager` background workers, notifications, runtime permissions (`POST_NOTIFICATIONS`).

---

## 8. Navigation & Runner (`MainActivity.kt`)
- **Files**:
  - `[MainActivity.kt](file:///C:/Users/noori/AndroidStudioProjects/labnoori/app/src/main/java/com/example/labnoori/MainActivity.kt)`
- **Key Concepts**: Tabbed temporary screen selector allowing seamless switching between **Lab 1**, **Lab 2**, **Lab 3**, **Lab 4**, **Lab 5**, **Study Planner**, and **Lecture 8/12** without breaking any previous code.
