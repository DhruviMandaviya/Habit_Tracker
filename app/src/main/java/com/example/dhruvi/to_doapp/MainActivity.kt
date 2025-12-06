package com.example.dhruvi.to_doapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.dhruvi.to_doapp.presentation.TaskViewModel
import com.example.dhruvi.to_doapp.presentation.uiScreen.MainScreen
import com.example.dhruvi.to_doapp.presentation.uiScreen.TaskScreen
import com.example.dhruvi.to_doapp.ui.theme.taskAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            taskAppTheme(darkTheme = true, dynamicColor = false) {
                MainScreen()
            }
        }
    }
}
