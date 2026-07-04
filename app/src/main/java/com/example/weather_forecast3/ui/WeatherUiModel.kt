package com.example.weather_forecast3.ui

data class WeatherUiModel (
    val prefecture: String,
    val area: String,
    val date: List<String>,
    val weather: List<String>,
    val pops: List<String>?,
    val weathers: List<String>?
)