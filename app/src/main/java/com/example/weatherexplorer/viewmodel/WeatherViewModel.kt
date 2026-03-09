package com.example.weatherexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherexplorer.data.WeatherModel
import com.example.weatherexplorer.repository.WeatherRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.*

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    var weather by mutableStateOf<WeatherModel?>(null)
        private set

    var error by mutableStateOf("")
        private set

    fun fetchWeather(city: String) {

        viewModelScope.launch {
            try {
                weather = repository.getWeather(city)
                error = ""
            } catch (e: Exception) {
                error = "Failed to load weather"
            }
        }

    }
}