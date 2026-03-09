package com.example.weatherexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.ui.res.stringResource
import com.example.weatherexplorer.R
import com.example.weatherexplorer.viewmodel.WeatherViewModel

@Composable
fun MainScreen(
    navController: NavController,
    viewModel: WeatherViewModel = viewModel()
) {

    var city by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = stringResource(R.string.app_name),
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text(stringResource(R.string.enter_city)) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            viewModel.fetchWeather(city)
        }) {
            Text(stringResource(R.string.get_weather))
        }

        Spacer(modifier = Modifier.height(20.dp))

        viewModel.weather?.let { weather ->

            Text("City: ${weather.name}")
            Text("Temperature: ${weather.main.temp} °C")
            Text("Humidity: ${weather.main.humidity}%")
            Text("Condition: ${weather.weather[0].description}")
            Text("Wind: ${weather.wind.speed} m/s")
        }

        if (viewModel.error.isNotEmpty()) {
            Text(viewModel.error)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            navController.navigate("info")
        }) {
            Text(stringResource(R.string.info))
        }
    }
}