package com.example.weather_forecast3.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather_forecast3.domain.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun fetchForecast(areaCode: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            repository.getWeeklyForecast(areaCode).fold(
                onSuccess = { response ->
                    val timeDefines = response[1].timeSeries[0].timeDefines
                    val areaData = response[1].timeSeries[0].areas.getOrNull(0)
                    val tempMin = response[1].timeSeries[1].areas.getOrNull(0)
                    val tempMax = response[1].timeSeries[1].areas.getOrNull(0)
                    val timeDefines3 = response[0].timeSeries[0].timeDefines
                    val areaData3 = response[0].timeSeries[0].areas.getOrNull(0)
                    val timeDefines4 = response[0].timeSeries[0].timeDefines
                    val areaData4 = response[0].timeSeries[0].areas.getOrNull(1)

                    val dailyForecast = if(areaData != null) {
                        timeDefines.mapIndexed { index, date ->
                            DailyForecast(
                                prefecture = areaData.area.name,
                                date = WeatherMapper.formatDate(date),
                                weather = WeatherMapper.getWeatherIconUrl(
                                    areaData.weatherCodes.getOrNull(
                                        index
                                    ) ?: ""
                                ),
                                pops = areaData.pops?.getOrNull(index) ?: "",
                                weatherInfo = areaData.weathers?.getOrNull(index) ?: "",
                                tempMin = tempMin?.tempsMin?.getOrNull(index) ?: "",
                                tempMax = tempMax?.tempsMax?.getOrNull(index) ?: ""
                            )
                        }
                    }
                    else emptyList()

                    val dailyForecast3 = if (areaData3 != null) {
                        timeDefines3.mapIndexed { index, date ->
                            DailyForecast(
                                prefecture = areaData3.area.name,
                                date = WeatherMapper.formatDate(date),
                                weather = WeatherMapper.getWeatherIconUrl(
                                    areaData3.weatherCodes.getOrNull(
                                        index
                                    ) ?: ""
                                ),
                                pops = areaData3.pops?.getOrNull(index) ?: "",
                                weatherInfo = areaData3.weathers?.getOrNull(index) ?: "",
                                tempMin = "",
                                tempMax = ""
                            )
                        }
                    }
                    else emptyList()

                    val dailyForecast4 = if (areaData4 != null) {
                        timeDefines4.mapIndexed { index, date ->
                            DailyForecast(
                                prefecture = areaData4.area.name,
                                date = WeatherMapper.formatDate(date),
                                weather = WeatherMapper.getWeatherIconUrl(
                                    areaData4.weatherCodes.getOrNull(
                                        index
                                    ) ?: ""
                                ),
                                pops = areaData4.pops?.getOrNull(index) ?: "",
                                weatherInfo = areaData4.weathers?.getOrNull(index) ?: "",
                                tempMin = "",
                                tempMax = ""
                            )
                        }
                    }
                    else emptyList()

                    _uiState.value = WeatherUiState.Success(dailyForecast, dailyForecast3, dailyForecast4)
                },
                onFailure = { exception ->
                    _uiState.value = WeatherUiState.Error(exception.message ?: "情報の取得に失敗しました")
                }
            )
        }
    }
}