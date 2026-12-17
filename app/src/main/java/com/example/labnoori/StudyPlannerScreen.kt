// CSC 402 - Lab 6: Study Planner Application Screen & Route
package com.example.labnoori

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.labnoori.ui.theme.LabNooriTheme

@Composable
fun StudyPlannerRoute(
    viewModel: StudyPlannerViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    var draft by rememberSaveable { mutableStateOf("") }
    StudyPlannerScreen(
        uiState = viewModel.uiState,
        draft = draft,
        onDraftChange = { draft = it },
        onAddTask = {
            viewModel.addTask(draft)
            draft = ""
        },
        modifier = modifier
    )
}

@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "You have ${uiState.tasks.size} study tasks",
            style = MaterialTheme.typography.titleLarge
        )
        AddTaskRow(
            text = draft,
            onTextChange = onDraftChange,
            onAdd = onAddTask
        )
        uiState.tasks.forEach { task ->
            Text("• $task")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyPlannerScreenPreview() {
    LabNooriTheme {
        StudyPlannerScreen(
            uiState = StudyPlannerUiState(listOf("Read Ch. 2", "Finish Lab 6")),
            draft = "",
            onDraftChange = {},
            onAddTask = {}
        )
    }
}
