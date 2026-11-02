package com.example.labnoori

data class PlannerUiState(
    val studentName: String = "Student",
    val tasks: List<StudyTask> = emptyList()
)
