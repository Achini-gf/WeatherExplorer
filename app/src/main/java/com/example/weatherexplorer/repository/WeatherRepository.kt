package com.example.weatherexplorer.repository

import com.example.weatherexplorer.data.WeatherModel
import com.example.weatherexplorer.network.RetrofitInstance

class WeatherRepository {

    suspend fun getWeather(city: String): WeatherModel {
        return RetrofitInstance.api.getWeather(
            city,
            "b163b59444fa83b6f14b6d399d75a838"
        )
    }
}