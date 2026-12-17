package com.example.labnoori

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.labnoori.navigation.CourseApp
import com.example.labnoori.ui.theme.LabNooriTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createReminderChannel(this)
        scheduleDailyReminder(this)
        enableEdgeToEdge()

        setContent {
            LabNooriTheme {
                var selectedTab by remember { mutableStateOf(0) }
                val tabs = listOf("Lab 1", "Lab 2", "Lab 3", "Lab 4", "Lab 5", "Lab 6", "Study Planner", "Lecture 8/12")

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        Column {
                            TopAppBar(
                                title = { Text("CSC 402 - Lab Exercises") }
                            )
                            PrimaryTabRow(selectedTabIndex = selectedTab) {
                                tabs.forEachIndexed { index, title ->
                                    Tab(
                                        selected = selectedTab == index,
                                        onClick = { selectedTab = index },
                                        text = { Text(text = title) }
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (selectedTab) {
                            0 -> Lab1Screen(modifier = Modifier.fillMaxSize())
                            1 -> TaskTrackerScreen(modifier = Modifier.fillMaxSize())
                            2 -> ProfileScreen(modifier = Modifier.fillMaxSize())
                            3 -> AttendanceRoute(modifier = Modifier.fillMaxSize())
                            4 -> CourseApp(modifier = Modifier.fillMaxSize())
                            5 -> StudyPlannerRoute(modifier = Modifier.fillMaxSize())
                            6 -> StudyPlannerApp(modifier = Modifier.fillMaxSize())
                            7 -> TodayRoute(modifier = Modifier.fillMaxSize())
                        }
                    }
                }
            }
        }
    }
}
