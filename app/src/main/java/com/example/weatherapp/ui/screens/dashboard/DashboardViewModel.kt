package com.example.weatherapp.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.model.WeatherDashboard
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(private val repo: WeatherRepository) : ViewModel() {

    private val _state = MutableStateFlow<UiState<WeatherDashboard>>(UiState.Loading)
    val state: StateFlow<UiState<WeatherDashboard>> = _state

    init {
        load("Berlin")
    }

    fun load(city: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            _state.value = runCatching { repo.getDashboard(city) }
                .fold(
                    onSuccess = { UiState.Data(it) },
                    onFailure = { UiState.Error(it.message ?: "Unknown Error") }
                )
        }
    }
}