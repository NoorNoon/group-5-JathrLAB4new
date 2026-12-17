// CSC 402 - Lab 5 & Lecture 5: Navigation Compose Routes
package com.example.labnoori.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
data class CourseRating(val code: String)

@Serializable
object CampusNews

@Serializable
object PlannerHome

@Serializable
data class TaskDetail(val id: Int)
