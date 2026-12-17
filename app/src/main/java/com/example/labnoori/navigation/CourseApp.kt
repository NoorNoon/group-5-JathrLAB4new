// CSC 402 - Lab 5 & Lecture 5: CourseApp NavHost Navigation
package com.example.labnoori.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.labnoori.ui.*

@Composable
fun CourseApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = modifier
    ) {
        composable<Home> {
            HomeRoute(
                onRateClick = {
                    navController.navigate(CourseRating("CSC 402"))
                },
                onNewsClick = {
                    navController.navigate(CampusNews)
                }
            )
        }

        composable<CourseRating> { backStackEntry: NavBackStackEntry ->
            val route = backStackEntry.toRoute<CourseRating>()
            CourseRatingRoute(
                code = route.code
            )
        }

        composable<CampusNews> {
            CampusNewsRoute(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
