package com.example.labnoori

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

fun sampleTasks(): List<StudyTask> = listOf(
    StudyTask(1, "Complete Lab 7", "CSC 402"),
    StudyTask(2, "Review navigation", "CSC 402"),
    StudyTask(3, "Solve practice questions", "Mathematics"),
    StudyTask(4, "Prepare project outline", "Project"),
    StudyTask(5, "Read chapter 4", "Statistics")
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val total = uiState.tasks.size
    val done = uiState.tasks.count { it.isDone }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Hello, ${uiState.studentName}",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(text = "$done of $total done")

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = uiState.tasks,
                key = { it.id }
            ) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlannerHomeScreenPreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                studentName = "Student",
                tasks = sampleTasks()
            ),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}
