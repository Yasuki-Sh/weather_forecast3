package com.example.weather_forecast3.ui

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val forecast1: WeatherUiModel,
                       val forecast2: WeatherUiModel,
                       val forecast3: WeatherUiModel
    ) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}