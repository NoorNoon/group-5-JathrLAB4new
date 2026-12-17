// CSC 402 - Lab 6: Study Planner Application Components (AddTaskRow)
package com.example.labnoori

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.labnoori.ui.theme.LabNooriTheme

@Composable
fun AddTaskRow(
    text: String,
    onTextChange: (String) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Button(onClick = onAdd) {
            Text("Add")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddTaskRowPreview() {
    LabNooriTheme {
        AddTaskRow(
            text = "Read Ch. 2",
            onTextChange = {},
            onAdd = {}
        )
    }
}
