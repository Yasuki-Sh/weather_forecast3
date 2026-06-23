package com.example.weather_forecast3.data.remote

import com.example.weather_forecast3.data.model.WeeklyForecastResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface WeatherApiService {
    @GET("bosai/forecast/data/forecast/{areaCode}.json")
    suspend fun getWeeklyForecast(
        @Path("areaCode") areaCode: String
    ): List<WeeklyForecastResponse>
}