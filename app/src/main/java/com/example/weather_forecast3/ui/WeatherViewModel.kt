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
                onSuccess = { forecasts ->
                    _uiState.value = WeatherUiState.Success(forecasts)
                },
                onFailure = { exception ->
                    _uiState.value = WeatherUiState.Error(exception.message ?: "Unknown error")
                }
            )
        }
    }
}