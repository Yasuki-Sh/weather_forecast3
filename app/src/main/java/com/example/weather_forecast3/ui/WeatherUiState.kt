package com.example.weather_forecast3.ui

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(
        val dailyForecast: List<DailyForecast>,
        val dailyForecast3: List<DailyForecast>,
        val dailyForecast4: List<DailyForecast>
    ) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}