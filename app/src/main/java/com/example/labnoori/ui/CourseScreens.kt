// CSC 402 - Lab 5 & Lecture 5: Course Screens & Intents (Implicit & Share)
package com.example.labnoori.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onRateClick: () -> Unit,
    onNewsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Course Feedback", style = MaterialTheme.typography.headlineMedium)

        Button(onClick = onRateClick) {
            Text("Rate CSC 402")
        }

        Button(onClick = onNewsClick) {
            Text("Campus news")
        }
    }
}

@Composable
fun HomeRoute(
    onRateClick: () -> Unit,
    onNewsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    HomeScreen(
        onRateClick = onRateClick,
        onNewsClick = onNewsClick,
        modifier = modifier
    )
}

@Composable
fun CourseRatingRoute(code: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Rate Course: $code", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = {}) { Text("Submit Rating") }
    }
}

@Composable
fun CampusNewsRoute(onBackClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Campus News", style = MaterialTheme.typography.headlineMedium)
        Text("Latest news about university events and announcements.")
        Button(onClick = onBackClick) { Text("Back") }
    }
}
