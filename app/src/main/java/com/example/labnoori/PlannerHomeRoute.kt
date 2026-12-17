package com.example.labnoori

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

private val PlannerUiStateSaver = listSaver<PlannerUiState, Any>(
    save = { state ->
        buildList<Any> {
            add(state.studentName)

            state.tasks.forEach { task ->
                add(task.id)
                add(task.title)
                add(task.course)
                add(task.isDone)
            }
        }
    },
    restore = { saved ->
        PlannerUiState(
            studentName = saved[0] as String,
            tasks = saved.drop(1).chunked(4).map { fields ->
                StudyTask(
                    id = fields[0] as Int,
                    title = fields[1] as String,
                    course = fields[2] as String,
                    isDone = fields[3] as Boolean
                )
            }
        )
    }
)

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var uiState by rememberSaveable(
        stateSaver = PlannerUiStateSaver
    ) {
        mutableStateOf(
            PlannerUiState(
                studentName = "Student",
                tasks = sampleTasks()
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = onTaskClick,
        onDoneChange = { id, checked ->
            uiState = uiState.copy(
                tasks = uiState.tasks.map { task ->
                    if (task.id == id) {
                        task.copy(isDone = checked)
                    } else {
                        task
                    }
                }
            )
        },
        modifier = modifier
    )
}
