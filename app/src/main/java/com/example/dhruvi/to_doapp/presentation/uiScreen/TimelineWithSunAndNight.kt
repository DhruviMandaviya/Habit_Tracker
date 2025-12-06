package com.example.dhruvi.to_doapp.presentation.uiScreen

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Start
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dhruvi.to_doapp.data.Frequency
import com.example.dhruvi.to_doapp.domain.Task
import com.example.dhruvi.to_doapp.presentation.TaskViewModel
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun getScreenHeightDp(): Int {
    val configuration = LocalConfiguration.current
    return configuration.screenHeightDp - 250.dp.value.toInt()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineWithSunAndNight(tasks: List<Task>,
                            taskViewModel: TaskViewModel,
                            navController: NavController
) {
    val sortedTasks = tasks.sortedBy {
        LocalTime.parse(it.start, DateTimeFormatter.ofPattern("HH:mm"))
    }
    var showAddSheet by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )


    LazyColumn(
        modifier = Modifier
            .height(getScreenHeightDp().dp)
            .padding(20.dp)
    ) {
        // 🌅 Sun rise header
        item {
            TimelineHeader(icon = "☀️", label = "Sun Rises")
        }
        // Dashed vertical line + tasks overlay
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(getScreenHeightDp().dp - 100.dp)
            ) {
                AddTaskButton(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 20.dp),
                    onClick = { showAddSheet = true }
                )

                // Vertical dashed line
                Canvas(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(3.dp)
                        .padding(start = 70.dp)
                ) {
                    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                    drawLine(
                        color = Color.Gray,
                        start = Offset(x = size.width, y = 0f),
                        end = Offset(x = size.width, y = size.height),
                        strokeWidth = 5f,
                        pathEffect = pathEffect
                    )
                }

                // Tasks list overlay
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    sortedTasks.forEach { task ->
                        TaskView(task,taskViewModel)
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }

        // 🌙 Night falls header
        item {
            TimelineHeader(icon = "🌙", label = "Night Falls")
        }
    }

    if (showAddSheet)
        ModalBottomSheet(
            sheetState = sheetState,
            onDismissRequest = {
                scope.launch {
                    sheetState.hide()
                    showAddSheet = false
                } }
        ) {

            AddTaskSheetContent(
                onSave = { task ->
                    taskViewModel.addTask(task)
                    showAddSheet = false
                },
                onCancel = { showAddSheet = false }
            )
        }
}

@Composable
fun TimelineHeader(icon: String, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 55.dp)
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .background(color = Color.Gray.copy(alpha = 0.6f), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text=icon, fontSize = 18.sp)
        }
        Spacer(Modifier.width(8.dp))
        Text(label, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun TaskView(task: Task, taskViewModel: TaskViewModel) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                taskViewModel.toggleTaskDone(task)
            }
    ) {
        Text(text= task.start,
            color = Color.Gray,
            fontSize = 16.sp,
            )
        Spacer(modifier = Modifier.width(16.dp))
        Box(
            modifier = Modifier
                .size(30.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape)
                .fillMaxSize()
        ){
            Icon(
                imageVector = Icons.Default.Start,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(18.dp)
                    .align(Alignment.Center)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = task.title,
                color = Color.White,
                fontSize = 16.sp,
                textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
            )
            Text(
                text = "${task.start} – ${task.end}",
                color = Color.Gray,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        if (task.isCompleted) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                    .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                    .border(3.dp, color = MaterialTheme.colorScheme.background, CircleShape)
                    .fillMaxSize()
                    .clickable {
                        taskViewModel.toggleTaskDone(task)
                    }
            ){
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(20.dp)
                        .align(Alignment.Center)
                )
            }
        }
        else
        {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                    .border(3.dp, color = MaterialTheme.colorScheme.background, CircleShape)
                    .fillMaxSize()
            )
        }
    }
}

@Composable
fun AddTaskButton(
    onClick:() -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick ,
        modifier = modifier
            .padding(10.dp)
            .width(180.dp)
            .height(48.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add Task",
            tint = Color.White
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = "Add New Task",
            color = Color.White,
            fontSize = 15.sp
        )
    }
}


