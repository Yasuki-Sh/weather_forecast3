package com.example.weather_forecast3.ui

import com.example.weather_forecast3.data.model.WeeklyForecastResponse

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val forecasts: List<WeeklyForecastResponse>) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}