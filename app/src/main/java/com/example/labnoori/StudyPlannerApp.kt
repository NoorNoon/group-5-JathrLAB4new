package com.example.labnoori

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.labnoori.navigation.PlannerHome
import com.example.labnoori.navigation.TaskDetail

@Composable
fun TaskDetailScreen(taskId: Int, onBackClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Task Detail (ID: $taskId)", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onBackClick) { Text("Back") }
    }
}

@Composable
fun StudyPlannerApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome,
        modifier = modifier
    ) {
        composable<PlannerHome> {
            PlannerHomeRoute(
                onTaskClick = { taskId ->
                    navController.navigate(TaskDetail(taskId))
                }
            )
        }
        composable<TaskDetail> { backStackEntry: androidx.navigation.NavBackStackEntry ->
            val detail = backStackEntry.toRoute<TaskDetail>()
            TaskDetailScreen(
                taskId = detail.id,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
