// CSC 402 - Lab 6: Study Planner Application ViewModel
package com.example.labnoori

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class StudyPlannerUiState(
    val tasks: List<String> = emptyList()
)

class StudyPlannerViewModel : ViewModel() {
    var uiState by mutableStateOf(StudyPlannerUiState())
        private set

    fun addTask(title: String) {
        if (title.isNotBlank()) {
            uiState = uiState.copy(tasks = uiState.tasks + title.trim())
        }
    }
}
