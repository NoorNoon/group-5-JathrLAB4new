// CSC 402 - Lecture 9 & Self-Learn Module 1: Kotlin Coroutines & Flow (Fake Repository with delay & suspend)
package com.example.labnoori

import kotlinx.coroutines.delay

class FakeTaskRepository {

    private val tasks = mutableListOf(
        StudyTask(1, "Read Chapter 11", "Mobile Apps", false),
        StudyTask(2, "Lab 8 report", "Mobile Apps", false),
        StudyTask(3, "Revise SQL joins", "Databases", false)
    )

    suspend fun loadTodayTasks(): List<StudyTask> {
        delay(500L) // Coroutine suspension
        return tasks.toList()
    }

    suspend fun setDone(id: Int, done: Boolean) {
        delay(100L)
        tasks.find { it.id == id }?.let {
            val index = tasks.indexOf(it)
            tasks[index] = it.copy(isDone = done)
        }
    }

    suspend fun insert(task: StudyTask) {
        delay(100L)
        tasks.add(task)
    }

    suspend fun delete(task: StudyTask) {
        delay(100L)
        tasks.removeIf { it.id == task.id }
    }
}
