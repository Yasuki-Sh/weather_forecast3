package com.example.weather_forecast3

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import coil.decode.SvgDecoder
import coil.load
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
                        binding.textView3.text = "エリア: ${result1.area}"
                        binding.textView4.text = "日付: ${result1.date.joinToString(", ")}"
                        binding.imageView.load(result1.weather.firstOrNull()) {
                            decoderFactory(SvgDecoder.Factory())
                        }
                        binding.textView6.text = "降水確率: ${result1.pops?.joinToString("%, ")}%"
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