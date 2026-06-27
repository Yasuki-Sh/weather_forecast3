package com.example.weather_forecast3.domain

import com.example.weather_forecast3.data.model.WeeklyForecastResponse
import com.example.weather_forecast3.data.remote.RetrofitInstance

class WeatherRepository {
    suspend fun getWeeklyForecast(areaCode: String): Result<List<WeeklyForecastResponse>> {
        return try {
            val weatherList = RetrofitInstance.api.getWeeklyForecast(areaCode)
            Result.success(weatherList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}