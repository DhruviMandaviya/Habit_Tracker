package com.example.dhruvi.to_doapp.presentation.uiScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlignVerticalBottom
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dhruvi.to_doapp.data.Screen
import com.example.dhruvi.to_doapp.presentation.TaskViewModel

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    val bottomNavItems = listOf(
        Pair(Screen.Habits, Icons.Default.Event),
        Pair(Screen.Progress, Icons.Default.AlignVerticalBottom),
        Pair(Screen.Tasks, Icons.Default.Check),
        Pair(Screen.Settings, Icons.Default.Settings),
        Pair(Screen.Profile, Icons.Default.Person)
    )

    // decide when to show bottom bar
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val bottomBarRoutes = bottomNavItems.map { it.first.route }
    val shouldShowBottomBar = currentRoute in bottomBarRoutes

    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar) {
                NavigationBar {
                    bottomNavItems.forEachIndexed { index, pair ->
                        val (screen, icon) = pair
                        NavigationBarItem(
                            selected = currentRoute == screen.route,
                            onClick = {
                                // navigate while saving state
                                navController.navigate(screen.route) {
                                    launchSingleTop = true
                                    restoreState = true
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                }
                            },
                            icon = { Icon(imageVector = icon, contentDescription = screen.label) },
                            label = { Text(screen.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            AppNavHost(navController = navController)
        }
    }
}


@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Tasks.route) {

        composable(Screen.Habits.route) { /* compose habits UI */ Text("Habits") }

        composable(Screen.Progress.route) { /* compose progress UI */ Text("Progress") }

        composable(Screen.Tasks.route) {
            TaskScreen(
                navController = navController
            )
        }
        composable(Screen.Settings.route) { Text("Settings") }
        composable(Screen.Profile.route) { Text("Profile") }
    }
}

