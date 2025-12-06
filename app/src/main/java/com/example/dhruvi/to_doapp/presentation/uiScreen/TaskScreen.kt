package com.example.dhruvi.to_doapp.presentation.uiScreen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.dhruvi.to_doapp.presentation.TaskViewModel
import com.example.dhruvi.to_doapp.presentation.calender.WeeklyCalendarView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(navController: NavController)
{
    val taskViewModel: TaskViewModel = viewModel()
    val tasks by taskViewModel.tasks.collectAsState()

        Column(
            Modifier.fillMaxSize()
        ) {
            WeeklyCalendarView()
            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.primary)
            TimelineWithSunAndNight(tasks,taskViewModel,navController)
    }
}


