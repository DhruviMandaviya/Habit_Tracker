package com.example.dhruvi.to_doapp.presentation.uiScreen

import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dhruvi.to_doapp.data.Frequency
import com.example.dhruvi.to_doapp.domain.Task
import com.example.dhruvi.to_doapp.presentation.coreComponate.WheelTimePicker
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import kotlin.random.Random


@Composable
fun AddTaskSheetContent(
    onSave: (Task) -> Unit,
    onCancel: () -> Unit
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()
    val verticalScrollState = rememberScrollState()
    var selectedReminderTime by remember { mutableStateOf("") }

    var frequency by remember { mutableStateOf("Once") }
    var duration by remember { mutableStateOf("15m") }

    var startTime by remember { mutableStateOf(LocalTime.of(13, 0)) }
    var durationMinutes by remember { mutableStateOf(15L) }
    var endTime by remember { mutableStateOf(startTime.plusMinutes(durationMinutes)) }

    var showTimePicker by remember { mutableStateOf(false) }
    var description by remember { mutableStateOf("") }

    val frequencyOptions = listOf("Once", "Daily", "Weekly", "Monthly")
    var durationOptions by remember {
        mutableStateOf(
            listOf("1m", "15m", "30m", "45m", "1h", "2h")
        )
    }

    // Preselection for wheel
    val currentHour = duration.substringBefore(":", "00").toIntOrNull()
    val currentMinute = duration.substringAfter(":", "00").toIntOrNull()


    fun parseDuration(duration: String): Long {
        return when {
            duration.endsWith("m") -> duration.dropLast(1).toLong()
            duration.endsWith("h") -> duration.dropLast(1).toLong() * 60
            else -> 15
        }
    }

    // When duration updates
    fun onDurationChange(newDuration: String) {
        duration = newDuration
        durationMinutes = parseDuration(newDuration)
        endTime = startTime.plusMinutes(durationMinutes)
    }

    // When start time updates
    fun onStartTimeChange(newStart: LocalTime) {
        startTime = newStart
        endTime = startTime.plusMinutes(durationMinutes)
    }

    if (showTimePicker) {
        WheelTimePicker(
            initialHour = currentHour,
            initialMinute = currentMinute,
            onDismiss = { showTimePicker = false },
            onTimeSelected = { hour, minute ->
                val newDuration = "%02d:%02d".format(hour, minute)
                duration = newDuration
                durationMinutes = parseDuration(newDuration)
                endTime = startTime.plusMinutes(durationMinutes)
                // Add only if not already in the list
                if (!durationOptions.contains(newDuration)) {
                    durationOptions = durationOptions.plus(newDuration).sorted() + newDuration
                }
            }
        )
    }


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(verticalScrollState)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            IconButton(
                modifier = Modifier
                    .clip(CircleShape)
                    .border(1.dp, color = Color.White, CircleShape),
                onClick = {
                    onCancel()
                })
            {
                Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
            }

            Text(
                "New Task",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            IconButton(
                modifier = Modifier
                    .clip(CircleShape)
                    .border(1.dp, color = Color.White, CircleShape),
                onClick = {
                    if (title.isBlank()) {
                        Toast.makeText(
                            context,
                            "Please enter a title",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@IconButton
                    }

                    // You can add more rules if needed
                    if (endTime.isBefore(startTime)) {
                        Toast.makeText(
                            context,
                            "End time cannot be before start time",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@IconButton
                    }

                    // Create your Task object
                    val task = Task(
                        title = title,
                        often = Frequency.valueOf(frequency),
                        duration = duration,
                        start = startTime.toString(),
                        end = endTime.toString(),
                        description = description,
                        reminderTime = selectedReminderTime,
                        isCompleted = false,
                        id = Random.nextInt(1, 1000000)
                    )
                    Toast.makeText(
                        context,
                        "Task added successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                    onSave(task)  // Save the task
                })
            {
                Icon(Icons.Default.Check, contentDescription = "Close", tint = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color(0xFFFFD97B), RoundedCornerShape(6.dp))
                    .clip(RoundedCornerShape(16.dp))
            )
            {
                Icon(
                    imageVector = Icons.Default.Add,
                    tint = Color.Black,
                    contentDescription = "Add Icon",
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(12.dp))
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("Name") },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedPlaceholderColor = Color.White.copy(0.4f),
                    unfocusedPlaceholderColor = Color.White.copy(0.4f),
                    disabledTextColor = Color.White,
                    disabledBorderColor = Color.Transparent,
                    disabledPlaceholderColor = Color.White.copy(0.2f),
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent)
            )

        }

        Spacer(modifier = Modifier.width(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(6.dp))
        )
        {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "How Often?",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(8.dp)
                    )
                    Text(
                        "Staring from Today",
                        color = Color(0xFF57D6E7),
                        fontWeight = FontWeight.Medium,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(8.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    frequencyOptions.forEach { option ->
                        FrequencyChip(
                            label = option,
                            selected = (frequency == option),
                            onClick = { frequency = option }
                        )
                    }
                }
            }
        }


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary,
                    RoundedCornerShape(6.dp))
        ){
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )
            {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                )
                {
                    Text("How Long?",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(8.dp))


                    Text("More...",
                        color = Color(0xFF57D6E7),
                        fontWeight = FontWeight.Medium,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable {
                                showTimePicker = true
                            }
                    )
                }


                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.horizontalScroll(scrollState)
                ) {
                    durationOptions.forEach { option ->
                        FrequencyChip(
                            label = option,
                            selected = (duration == option),
                            onClick = {
                                onDurationChange(option)
                            }
                        )
                    }
                }
            }
        }


        Spacer(Modifier.height(4.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(6.dp))
        )
        {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )
            {
                Text(
                    "When?",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(8.dp)
                )
                Spacer(Modifier.height(2.dp))

                TimeSelector(
                    label = "Start",
                    time = startTime,
                    onTimeChange = { newTime ->
                        onStartTimeChange(newTime)    // ← automatically updates endTime
                    },
                    onMinus = { onStartTimeChange(startTime.minusMinutes(5)) },
                    onPlus = { onStartTimeChange(startTime.plusMinutes(5)) },
                    isButton=true
                )

                Spacer(Modifier.height(16.dp))

                TimeSelector(
                    label = "End",
                    time = endTime,
                    onTimeChange = {},
                    onMinus = {},
                    onPlus = {},
                    isButton = false
                )

            }

        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(6.dp))
        )
        {
            Column(
                    modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    )
            {
                Text("Reminders?",
                    style = MaterialTheme.typography.titleMedium
                    ,color = Color.Gray,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(8.dp)
                )
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                )
                {
                    Text(
                        selectedReminderTime.format(DateTimeFormatter.ofPattern("hh:mm a")),
                        style = MaterialTheme.typography.titleMedium
                        ,color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                    OutlinedButton(
                        modifier = Modifier.padding(4.dp),
                        onClick = {
                            val calendar = Calendar.getInstance()
                            val hour = calendar.get(Calendar.HOUR_OF_DAY)
                            val minute = calendar.get(Calendar.MINUTE)

                            val timePicker = TimePickerDialog(
                                context,
                                { _, selectedHour, selectedMinute ->
                                    selectedReminderTime = "$selectedHour:$selectedMinute"
                                    Toast.makeText(
                                        context,
                                        "Time set: $selectedReminderTime",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                hour,
                                minute,
                                true // 24-hour format, set false for AM/PM
                            )
                            timePicker.show()
                        }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
                        Spacer(Modifier.width(4.dp))
                        Text("Add Reminder", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                }

            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(6.dp))

        )
        {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )
            {
                Text("Any Notes?",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(8.dp)
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = { Text("Add notes, links or numbers...") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.White.copy(0.4f),
                        unfocusedPlaceholderColor = Color.White.copy(0.4f),
                        disabledTextColor = Color.White,
                        disabledBorderColor = Color.Transparent,
                        disabledPlaceholderColor = Color.White.copy(0.2f),
                        focusedContainerColor = Color.White.copy(0.2f),
                        unfocusedContainerColor = Color.White.copy(0.2f),
                        disabledContainerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                )

            }
        }

//        if (showTimePicker) {
//            WheelTimePicker(
//                onTimeSelected = { hour, minute,  ->
//                        "%02d:%02d".format(hour, minute)
//                    showTimePicker = false
//                },
//                onDismiss = {
//                    showTimePicker = false
//                },
//                initialHour = currentHour,
//                initialMinute = currentMinute,
//            )
//        }
    }
}
@Composable
fun FrequencyChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,


) {
    Surface(
        color = if (selected) Color(0xFF57D6E7) else Color(0xFF2D2D2D),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(1.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = if (selected) Color.Black else Color.White
        )
    }
}

@Composable
fun TimePickerButton(
    onTimeSelected: (LocalTime) -> Unit
) {
    val context = LocalContext.current

    val
            timePickerDialog = TimePickerDialog(
        context,
        { _, hour, minute ->
            onTimeSelected(LocalTime.of(hour, minute))
        },
        12,
        0,
        true
    )
    Text(
        text="Edit",
        style = MaterialTheme.typography.titleMedium,
        color = Color(0xFF57D6E7),
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
            .clickable(onClick = {
                timePickerDialog.show()
            })
    )
}


@Composable
fun TimeSelector(
    label: String,
    time: LocalTime,
    onTimeChange: (LocalTime) -> Unit,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
    isButton: Boolean,
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color = Color.Gray.copy(alpha = 0.2f))
    )
    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            )
            {
                Text(
                    text=label,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(0.7f),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
                )
                if(isButton)
                {
                    TimePickerButton(
                        onTimeSelected = { selected ->
                            onTimeChange(selected)   // ← update startTime in parent
                        }
                    )
                }

            }

            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = time.format(DateTimeFormatter.ofPattern("hh:mm a")),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF57D6E7),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                )

                if(isButton)
                {
                    IconButton(
                        modifier = Modifier
                            .size(width = 60.dp, height = 35.dp)
                            .align(Alignment.CenterVertically),
                        onClick = onMinus
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(vertical = 5.dp, horizontal = 5.dp)
                                .border(1.dp, Color.White.copy(0.7f), RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "- 5m <",
                                color = Color.White.copy(0.7f),
                                fontSize = 14.sp
                            )
                        }
                    }


                    IconButton(
                        modifier = Modifier
                            .size(width = 60.dp, height = 35.dp)
                            .align(Alignment.CenterVertically),
                        onClick = onPlus
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(vertical = 5.dp, horizontal = 5.dp)
                                .border(1.dp, Color.White.copy(0.7f), RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "< 5m +",
                                color = Color.White.copy(0.7f),
                                fontSize = 14.sp
                            )
                        }
                    }

                }
            }
        }
    }
}




@Preview(showBackground = true)
@Composable
fun ExamplePreview() {
    AddTaskSheetContent(onSave = {}, onCancel = {})
}
