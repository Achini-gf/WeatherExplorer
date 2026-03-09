package com.example.weatherexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.res.stringResource
import com.example.weatherexplorer.R

@Composable
fun InfoScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Weather Explorer",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Android Course Project")

        Text("Created using Kotlin + Jetpack Compose")

        Text("Oulu University of Applied Sciences")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            navController.navigate("main")
        }) {
            Text(stringResource(R.string.back))
        }

    }
}