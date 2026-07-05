package com.example.weather_forecast3.ui

data class WeatherUiModel (
    val prefecture: String,
    val area: String,
    val forecast: List<DailyForecast>
)