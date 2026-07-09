package com.example.weather_forecast3

import com.example.weather_forecast3.data.remote.RetrofitInstance
import kotlinx.coroutines.runBlocking
import org.junit.Test

class WeatherApiTest {
    @Test
    fun testGetForecastJson() = runBlocking {
        val response = RetrofitInstance.api.getWeeklyForecast("280000").let { response ->
            assert(response.isNotEmpty())
        }
    }
}