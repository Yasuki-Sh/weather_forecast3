package com.example.weather_forecast3

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.weather_forecast3.databinding.ActivityMainBinding
import com.example.weather_forecast3.ui.WeatherUiState
import com.example.weather_forecast3.ui.WeatherViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: WeatherViewModel by viewModels()

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        viewModel.fetchForecast("280000") // 例として兵庫県を設定

        lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                when (uiState) {
                    is WeatherUiState.Loading -> {
                        binding.textView2.text = "Loading..."
                    }

                    is WeatherUiState.Success -> {
                        binding.textView2.text = uiState.forecast1.prefecture
                        val result1 = uiState.forecast1
                        val result2 = uiState.forecast2
                        val result3 = uiState.forecast3
                        binding.textView3.text = "エリア: ${result1.area}\n"+
                                "日付: ${result1.date.joinToString(", ")}\n"+
                                "天気: ${result1.weather.joinToString(", ")}\n"+
                                "降水確率: ${result1.pops?.joinToString("%, ")}%"
                        binding.textView4.text = "エリア: ${result2.area}\n"+
                                "日付: ${result2.date.joinToString(", ")}\n"+
                                "天気: ${result2.weather.joinToString(", ")}\n"+
                                "予報: ${result2.weathers?.joinToString("\n")}"
                        binding.textView5.text = "エリア: ${result3.area}\n"+
                                "日付: ${result3.date.joinToString(", ")}\n"+
                                "天気: ${result3.weather.joinToString(", ")}\n"+
                                "予報: ${result3.weathers?.joinToString("\n")}"
                    }

                    is WeatherUiState.Error -> {
                        binding.textView2.text = "Error: ${uiState.message}"
                    }
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}