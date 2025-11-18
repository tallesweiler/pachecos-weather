package com.example.myapplication.data

import com.google.gson.annotations.SerializedName

class GeocodingData : ArrayList<GeocodingDataItem>()

data class GeocodingDataItem(
    @SerializedName("name")
    val name: String,
    @SerializedName("lat")
    val lat: Double,
    @SerializedName("lon")
    val lon: Double
)
