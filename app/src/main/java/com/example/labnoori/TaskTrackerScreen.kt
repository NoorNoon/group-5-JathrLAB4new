// CSC 402 - Lab 2: State List & Task Tracker
package com.example.labnoori

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

data class TeamTask(
    val id: Int,
    val title: String,
    val owner: String,
    val isDone: Boolean = false
)

@Composable
fun TaskTrackerScreen(modifier: Modifier = Modifier) {
    val tasks = remember {
        mutableStateListOf(
            TeamTask(1, "Research", "Noor", true),
            TeamTask(2, "UI Design", "Sara", true),
            TeamTask(3, "Development", "Lara"),
            TeamTask(4, "Testing", "Haya")
        )
    }

    val done = tasks.count { it.isDone }
    val open = tasks.count { !it.isDone }
    val total = tasks.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFF102A43),
                    RoundedCornerShape(12.dp)
                )
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SummaryItem("Done", done)
            SummaryItem("Open", open)
            SummaryItem("Total", total)
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tasks, key = { it.id }) { task ->
                TaskRow(
                    task = task,
                    onToggle = {
                        val index = tasks.indexOfFirst {
                            it.id == task.id
                        }
                        if (index != -1) {
                            tasks[index] = task.copy(
                                isDone = !task.isDone
                            )
                        }
                    }
                )
            }
        }

        Button(
            onClick = {
                val nextId =
                    (tasks.maxOfOrNull { it.id } ?: 0) + 1

                tasks.add(
                    TeamTask(
                        id = nextId,
                        title = "New task",
                        owner = "Noor"
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add task")
        }
    }
}

@Composable
fun SummaryItem(label: String, count: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = count.toString(),
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = label,
            color = Color.White
        )
    }
}

@Composable
fun TaskRow(task: TeamTask, onToggle: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onToggle() }
            )

            Column {
                Text(
                    text = task.title,
                    color = if (task.isDone)
                        Color.Gray
                    else
                        MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (task.isDone)
                        TextDecoration.LineThrough
                    else
                        TextDecoration.None
                )
                Text(
                    text = task.owner,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
