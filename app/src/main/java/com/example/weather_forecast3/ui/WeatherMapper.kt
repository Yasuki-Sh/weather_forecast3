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
        // 重複したアイコンが削除された模様。weatherCodeは削除されたもののままJSONに残っているため変換処理を挟んでいる
        // すべて変換しきれていないため、まだ一部のアイコンが正しく表示されない
        val weatherCode = when(code) {
            "103" -> "102"
            "105" -> "104"
            "107" -> "106"
            "108" -> "106"
            "111" -> "110"
            "113" -> "112"
            "114" -> "112"
            "116" -> "115"
            "117" -> "115"
            "119" -> "118"
            "121" -> "120"
            "123" -> "100"
            "124" -> "100"
            "126" -> "125"
            "127" -> "125"
            "128" -> "125"
            "130" -> "100"
            "131" -> "100"
            "132" -> "101"
            "203" -> "202"
            "211" -> "210"
            "213" -> "212"
            "214" -> "212"
            else -> code
        }
        return "https://www.jma.go.jp/bosai/forecast/img/$weatherCode.svg"
    }
}