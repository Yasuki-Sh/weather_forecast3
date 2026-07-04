package com.example.weather_forecast3.ui

import java.time.LocalDate
import java.time.format.DateTimeFormatter

object WeatherMapper {
    fun formatDate(date: String): String {
        val localDate = LocalDate.parse(date, DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        val formatter = DateTimeFormatter.ofPattern("M/d")
        return localDate.format(formatter)
    }
    fun getWeatherIconUrl(code: String): String {
        return "https://www.jma.go.jp/bosai/forecast/img/$code.svg"
    }
}