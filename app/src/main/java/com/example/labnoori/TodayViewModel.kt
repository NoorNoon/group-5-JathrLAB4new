// CSC 402 - Lecture 8 & 9 & 12: Today ViewModel (Coroutines, StateFlow, WorkManager)
package com.example.labnoori

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodayViewModel : ViewModel() {
    private val repository = FakeTaskRepository()

    private val _uiState = MutableStateFlow(TodayUiState())
    val uiState: StateFlow<TodayUiState> =
        _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            val tasks = repository.loadTodayTasks()
            _uiState.update {
                it.copy(isLoading = false, tasks = tasks)
            }
        }
    }

    fun onTaskCheckedChange(task: StudyTask, done: Boolean) {
        viewModelScope.launch {
            repository.setDone(task.id, done)
            val updatedTasks = repository.loadTodayTasks()
            _uiState.update { state ->
                state.copy(
                    tasks = updatedTasks,
                    message = if (done) "Marked as done" else null
                )
            }
        }
    }

    fun onAddTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            val nextId = (_uiState.value.tasks.maxOfOrNull { it.id } ?: 0) + 1
            repository.insert(StudyTask(id = nextId, title = title, course = "General"))
            val updatedTasks = repository.loadTodayTasks()
            _uiState.update { state ->
                state.copy(
                    tasks = updatedTasks,
                    message = "Task added"
                )
            }
        }
    }

    fun onDeleteTask(task: StudyTask) {
        viewModelScope.launch {
            repository.delete(task)
            val updatedTasks = repository.loadTodayTasks()
            _uiState.update { state ->
                state.copy(
                    tasks = updatedTasks,
                    message = "Task deleted"
                )
            }
        }
    }

    fun onRemindMe(context: Context) {
        scheduleOneTimeReminder(context)
        _uiState.update { it.copy(message = "Reminder in 10 seconds. Close the app!") }
    }

    fun onMessageShown() {
        _uiState.update { it.copy(message = null) }
    }
}
