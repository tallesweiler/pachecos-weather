package com.example.myapplication.domain

import com.example.myapplication.BuildConfig
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class WeatherRepositoryTest {

    private val repository = WeatherRepository()
    private val apiKey = BuildConfig.OPENWEATHERMAP_API_KEY

    @Test
    fun `getWeatherData returns data for a valid city`() = runBlocking {
        val cityName = "London"

        try {
            val weatherData = repository.getForecastData(cityName, apiKey)

            println("API Response: $weatherData")

            assertNotNull("A resposta da API não pode ser nula", weatherData)
            assertEquals("O nome da cidade deve ser London", "London", weatherData.city.name)

            println("Teste de API bem-sucedido para a cidade: ${weatherData.city.name}")

        } catch (e: Exception) {
            throw AssertionError("A chamada de API falhou com a exceção: ${e.message}", e)
        }
    }
}
