package com.example.dhruvi.to_doapp.data


sealed class Screen(val route: String, val label: String) {
    object Habits: Screen("habits", "Habits")
    object Progress: Screen("progress", "Progress")
    object Tasks: Screen("tasks", "Tasks")
    object Settings: Screen("settings", "Settings")
    object Profile: Screen("profile", "Profile")
}
