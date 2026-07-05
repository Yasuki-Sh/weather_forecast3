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
                    val areaData = response[1].timeSeries[0].areas[0]
                    val dailyForecast = timeDefines.mapIndexed { index, date ->
                        DailyForecast(
                            prefecture = areaData.area.name,
                            date = WeatherMapper.formatDate(date),
                            weather = WeatherMapper.getWeatherIconUrl(areaData.weatherCodes.getOrNull(index) ?: ""),
                            pops = areaData.pops?.getOrNull(index) ?: ""
                        )
                    }
                    _uiState.value = WeatherUiState.Success(dailyForecast)
                },
                onFailure = { exception ->
                    _uiState.value = WeatherUiState.Error(exception.message ?: "情報の取得に失敗しました")
                }
            )
        }
    }
}