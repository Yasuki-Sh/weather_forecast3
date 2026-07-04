package com.example.weather_forecast3.ui

import android.util.Log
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
                onSuccess = {
                    val forecast1 = WeatherUiModel(
                        prefecture = it[1].timeSeries[0].areas[0].area.name,
                        area = it[1].timeSeries[0].areas[0].area.name,
                        date = it[1].timeSeries[0].timeDefines.map { date -> WeatherMapper.formatDate(date) },
                        weather = it[1].timeSeries[0].areas[0].weatherCodes.map { code -> WeatherMapper.getWeatherIconUrl(code) },
                        pops = it[1].timeSeries[0].areas[0].pops ?: emptyList(),
                        weathers = null
                    )
                    val forecast2 = WeatherUiModel(
                        prefecture = it[0].timeSeries[0].areas[0].area.name,
                        area = it[0].timeSeries[0].areas[0].area.name,
                        date = it[0].timeSeries[0].timeDefines.map { date -> WeatherMapper.formatDate(date) },
                        weather = it[0].timeSeries[0].areas[0].weatherCodes ?: emptyList(),
                        pops = emptyList(),
                        weathers = it[0].timeSeries[0].areas[0].weathers ?: emptyList()
                    )
                    val forecast3 = WeatherUiModel(
                        prefecture = it[0].timeSeries[0].areas[1].area.name,
                        area = it[0].timeSeries[0].areas[1].area.name,
                        date = it[0].timeSeries[0].timeDefines.map { date -> WeatherMapper.formatDate(date) },
                        weather = it[0].timeSeries[0].areas[1].weatherCodes ?: emptyList(),
                        pops = emptyList(),
                        weathers = it[0].timeSeries[0].areas[1].weathers ?: emptyList()
                    )
                    _uiState.value = WeatherUiState.Success(forecast1, forecast2, forecast3)
                },
                onFailure = { exception ->
                    _uiState.value = WeatherUiState.Error(exception.message ?: "情報の取得に失敗しました")
                }
            )
        }
    }
}