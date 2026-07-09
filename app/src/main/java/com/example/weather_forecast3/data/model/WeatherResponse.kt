package com.example.weather_forecast3.data.model

import com.google.gson.annotations.SerializedName

data class WeeklyForecastResponse(
    @SerializedName("publishingOffice") val publishingOffice: String,
    @SerializedName("reportDatatime") val reportDatatime: String,
    @SerializedName("timeSeries") val timeSeries: List<TimeSeries>
)

data class TimeSeries(
    @SerializedName("timeDefines") val timeDefines: List<String>,
    @SerializedName("areas") val areas: List<Areas>
)

data class Areas(
    @SerializedName("area") val area: Area,
    @SerializedName("weatherCodes") val weatherCodes: List<String>,
    @SerializedName("weathers") val weathers: List<String>? = null,
    @SerializedName("pops") val pops: List<String>? = null,
    @SerializedName("tempsMin") val tempsMin: List<String>? = null,
    @SerializedName("tempsMax") val tempsMax: List<String>? = null
)

data class Area(
    @SerializedName("name") val name: String,
    @SerializedName("code") val code: String
)