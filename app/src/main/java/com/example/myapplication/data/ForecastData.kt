package com.example.myapplication.data

import com.google.gson.annotations.SerializedName

data class ForecastData(
    @SerializedName("city")
    val city: City,
    @SerializedName("list")
    val list: List<ForecastItem>
)

data class City(
    @SerializedName("name")
    val name: String
)

data class ForecastItem(
    @SerializedName("dt")
    val dt: Long,
    @SerializedName("main")
    val main: MainDetails,
    @SerializedName("weather")
    val weather: List<WeatherInfo>,
    @SerializedName("wind")
    val wind: WindDetails
)

data class MainDetails(
    @SerializedName("temp")
    val temp: Double,
    @SerializedName("feels_like")
    val feelsLike: Double,
    @SerializedName("temp_min")
    val tempMin: Double,
    @SerializedName("temp_max")
    val tempMax: Double,
    @SerializedName("humidity")
    val humidity: Int
)

data class WeatherInfo(
    @SerializedName("icon")
    val icon: String
)

data class WindDetails(
    @SerializedName("speed")
    val speed: Double
)
