package com.example.dhruvi.to_doapp.presentation.coreComponate

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dhruvi.to_doapp.presentation.uiScreen.AddTaskSheetContent


@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WheelTimePicker(
    initialHour: Int?,
    initialMinute: Int?,
    onDismiss: () -> Unit,
    onTimeSelected: (Int, Int) -> Unit
) {
    val hours = (0..23).toList()
    val minutes = (0..59).toList()


    var selectedHour by remember { mutableIntStateOf(initialHour?:0) }
    var selectedMinute by remember { mutableIntStateOf(initialMinute?:0) }

    ModalBottomSheet(onDismissRequest = { onDismiss() }) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Select Time", style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                // Hour wheel
                PickerWheel(
                    items = hours.map { it.toString().padStart(2, '0') },
                    selectedItem = selectedHour.toString().padStart(2, '0'),
                    onItemSelected = { selectedHour = it.toInt() }
                )

                // Minute wheel
                PickerWheel(
                    items = minutes.map { it.toString().padStart(2, '0') },
                    selectedItem = selectedMinute.toString().padStart(2, '0'),
                    onItemSelected = { selectedMinute = it.toInt() }
                )
            }

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    onTimeSelected(selectedHour, selectedMinute)
                    onDismiss()
                }
            ) {
                Text("Confirm")
            }
        }
    }
}

@Composable
fun <T> PickerWheel(
    items: List<T>,
    selectedItem: T,
    onItemSelected: (T) -> Unit
) {
    LazyColumn(
        modifier = Modifier.height(120.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(items) { item ->
            Text(
                text = item.toString(),
                modifier = Modifier
                    .padding(8.dp)
                    .clickable { onItemSelected(item) },
                style = if (item == selectedItem)
                    MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                else
                    MaterialTheme.typography.titleMedium.copy(color = Color.Gray)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ExamplePreview() {
    var showTimePicker by remember { mutableStateOf(true) }
    var duration by remember { mutableStateOf("15m") }

    WheelTimePicker(
        initialHour = 1,
        initialMinute = 15,
        onDismiss = { showTimePicker = false },
        onTimeSelected = { hour, minute ->
            duration = "%02d:%02d".format(hour, minute)
        }
    )

//    if (showTimePicker) {
//        WheelTimePicker(
//            onTimeSelected = { hour, minute, ->
//                "%02d:%02d".format(hour, minute)
//                showTimePicker = false
//            },
//            onDismiss = {
//                showTimePicker = false
//            },
//            initialHour = 1,
//            initialMinute = 15,
//        )
//    }
}


