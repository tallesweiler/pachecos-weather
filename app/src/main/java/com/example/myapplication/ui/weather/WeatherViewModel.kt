package com.example.myapplication.ui.weather

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.ForecastData
import com.example.myapplication.domain.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _forecastData = MutableLiveData<ForecastData>()
    val forecastData: LiveData<ForecastData> = _forecastData

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchForecastData(city: String, apiKey: String) {
        viewModelScope.launch {
            try {
                val response = repository.getForecastData(city, apiKey)
                _forecastData.postValue(response)
            } catch (e: Exception) {
                _error.postValue(e.message ?: "Erro desconhecido ao buscar previsão.")
            }
        }
    }
}
