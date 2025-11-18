package com.example.myapplication.ui.weather

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.bumptech.glide.Glide
import com.example.myapplication.BuildConfig
import com.example.myapplication.databinding.ActivityWeatherBinding
import kotlin.math.roundToInt

class WeatherActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherBinding
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout) { view, insets ->
            val systemBarInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(top = systemBarInsets.top)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val cityName = intent.getStringExtra("CITY_NAME")

        viewModel.forecastData.observe(this) { forecastData ->
            if (forecastData.list.isEmpty()) {
                viewModel.error.value
                return@observe
            }

            val weatherToday = forecastData.list.first()
            val forecastsForToday = forecastData.list.take(8)
            val minTemp = forecastsForToday.minOf { it.main.tempMin }
            val maxTemp = forecastsForToday.maxOf { it.main.tempMax }

            binding.cityNameTextView.text = forecastData.city.name
            binding.temperatureTextView.text = "${weatherToday.main.temp.roundToInt()}°C"
            binding.maxTempTextView.text = String.format("Máx: %.1f°C", maxTemp)
            binding.minTempTextView.text = String.format("Mín: %.1f°C", minTemp)
            binding.thermalSensationTextView.text = String.format("Sensação: %.1f°C", weatherToday.main.feelsLike)
            binding.windSpeedTextView.text = String.format("Vento: %.1f km/h", weatherToday.wind.speed)
            binding.humidityTextView.text = "Umidade: ${weatherToday.main.humidity}%"

            val iconUrl = "https://openweathermap.org/img/w/${weatherToday.weather.first().icon}.png"
            Glide.with(this).load(iconUrl).into(binding.weatherImageView)
        }

        viewModel.error.observe(this) { error ->
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            finish()
        }

        if (cityName != null) {
            viewModel.fetchForecastData(cityName, BuildConfig.OPENWEATHERMAP_API_KEY)
        } else {
            Toast.makeText(this, "Nome da cidade não encontrado", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
