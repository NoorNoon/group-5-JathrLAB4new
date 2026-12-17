// CSC 402 - Lecture 8 & 12: Today Screen & Focus Mode (Airplane Mode & Snackbar)
package com.example.labnoori

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun TodayRoute(viewModel: TodayViewModel = viewModel(), modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val isFocusMode = rememberAirplaneModeOn()
    AskNotificationPermission()

    TodayScreen(
        uiState = uiState,
        onTaskCheckedChange = { task, done ->
            viewModel.onTaskCheckedChange(task, done)
        },
        onAddTask = { title ->
            viewModel.onAddTask(title)
        },
        onRemindMe = {
            viewModel.onRemindMe(context)
        },
        onMessageShown = { viewModel.onMessageShown() },
        isFocusMode = isFocusMode,
        modifier = modifier
    )
}

@Composable
fun TaskRow(task: StudyTask, onCheckedChange: (StudyTask, Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { done -> onCheckedChange(task, done) }
        )
        Column {
            Text(task.title)
            Text(task.course, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun AddTaskRow(onAddTask: (String) -> Unit) {
    var newTitle by rememberSaveable { mutableStateOf("") }
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = newTitle,
            onValueChange = { newTitle = it },
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = {
            onAddTask(newTitle)
            newTitle = ""
        }) { Text("Add") }
    }
}

@Composable
fun TodayScreen(
    uiState: TodayUiState,
    onTaskCheckedChange: (StudyTask, Boolean) -> Unit,
    onAddTask: (String) -> Unit,
    onRemindMe: () -> Unit,
    onMessageShown: () -> Unit,
    isFocusMode: Boolean = false,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(uiState.message) {
        val message = uiState.message
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            onMessageShown()
        }
    }

    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Today", Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineMedium)
                TextButton(onClick = onRemindMe) { Text("Remind me") }
                TextButton(onClick = {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Tick a task when you finish it"
                        )
                    }
                }) { Text("Help") }
            }
            if (isFocusMode) {
                Card(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Text(
                        "Focus mode: airplane mode is on. No distractions!",
                        Modifier.padding(12.dp)
                    )
                }
            }
            AddTaskRow(onAddTask)
            when {
                uiState.isLoading -> CircularProgressIndicator()
                uiState.tasks.isEmpty() ->
                    Text("No tasks yet. Add your first one above.")
                else -> uiState.tasks.forEach { task ->
                    TaskRow(task, onTaskCheckedChange)
                }
            }
        }
    }
}
