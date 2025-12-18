package com.example.taskjetpack.ui.navigation

sealed class Screen(val route: String) {
    object List : Screen("list")
    object Detail : Screen("detail/{title}/{body}") {
        fun createRoute(title: String, body: String) =
            "detail/$title/$body"
    }
}