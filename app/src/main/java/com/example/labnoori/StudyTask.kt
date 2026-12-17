// CSC 402 - Lecture 10: Room Database Entity & Data Model
package com.example.labnoori

data class StudyTask(
    val id: Int = 0,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)
