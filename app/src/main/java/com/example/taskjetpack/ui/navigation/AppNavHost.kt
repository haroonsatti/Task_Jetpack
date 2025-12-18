package com.example.taskjetpack.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskjetpack.ui.screens.DetailScreen
import com.example.taskjetpack.ui.screens.ListScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.List.route
    ) {

        composable(Screen.List.route) {
            ListScreen(navController)
        }

        composable(
            Screen.Detail.route,
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("body") { type = NavType.StringType }
            )
        ) {
            DetailScreen(
                title = it.arguments?.getString("title") ?: "",
                body = it.arguments?.getString("body") ?: ""
            )
        }
    }
}
