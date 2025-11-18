package com.example.myapplication.domain

import com.example.myapplication.data.remote.RetrofitInstance

class WeatherRepository {

    private val api = RetrofitInstance.api

    suspend fun getForecastData(city: String, apiKey: String): com.example.myapplication.data.ForecastData {
        val geocodingResponse = api.getCoordinatesByCityName(cityName = city, apiKey = apiKey)
        if (geocodingResponse.isEmpty()) {
            throw Exception("Cidade não encontrada.")
        }
        val location = geocodingResponse.first()

        return api.getForecastByCoordinates(lat = location.lat, lon = location.lon, apiKey = apiKey)
    }
}
