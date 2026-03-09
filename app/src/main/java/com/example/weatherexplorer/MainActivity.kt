package com.example.weatherexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.example.weatherexplorer.ui.theme.WeatherExplorerTheme
import com.example.weatherexplorer.navigation.NavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherExplorerTheme {
                NavGraph()
            }
        }
    }
}


