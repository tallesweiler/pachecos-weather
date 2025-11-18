package com.example.myapplication.data

import com.google.gson.annotations.SerializedName

data class WeatherData(
    val name: String,
    val weather: List<Weather>,
    val main: Main,
    val wind: Wind
)

data class Weather(
    val icon: String
)

data class Main(
    val temp: Float,
    @SerializedName("temp_max") val tempMax: Float,
    @SerializedName("temp_min") val tempMin: Float,
    @SerializedName("feels_like") val feelsLike: Float,
    val humidity: Int
)

data class Wind(
    val speed: Float
)
