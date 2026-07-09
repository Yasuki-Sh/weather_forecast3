package com.example.weather_forecast3

import com.example.weather_forecast3.ui.WeatherMapper
import org.junit.Test

class WeatherMapperTest {
    @Test
    fun testFormatDate() {
        // JSONで帰ってくる日付情報をフォーマットするテスト
        val date = "2026-07-01T00:00+09:00"
        val formattedDate = WeatherMapper.formatDate(date)
        assert(formattedDate == "7/1")
    }

    @Test
    fun testGetWeatherIconUrl() {
        // WeatherCodeからアイコンURLを取得、削除されたコードが置き換えられるかをテストする
        val code = "103"
        val iconUrl = WeatherMapper.getWeatherIconUrl(code)
        assert(iconUrl == "https://www.jma.go.jp/bosai/forecast/img/102.svg")
    }
}