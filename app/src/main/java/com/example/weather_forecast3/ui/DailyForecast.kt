package com.example.weather_forecast3.ui

// RecyclerViewで表示するための日毎の情報をまとめるクラス
data class DailyForecast(
    val prefecture: String,
    val date: String,
    val weather: String,
    val pops: String,
    val weatherInfo: String,
    val tempMin: String,
    val tempMax: String
)