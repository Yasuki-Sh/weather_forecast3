package com.example.weather_forecast3.ui

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val dailyForecast: List<DailyForecast>) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}