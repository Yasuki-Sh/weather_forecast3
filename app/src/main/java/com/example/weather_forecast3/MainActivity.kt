package com.example.weather_forecast3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.weather_forecast3.databinding.ActivityMainBinding
import com.example.weather_forecast3.ui.WeatherUiState
import com.example.weather_forecast3.ui.WeatherViewModel
import com.example.weather_forecast3.ui.components.AreaSpinnerListener
import com.example.weather_forecast3.ui.components.WeatherFragment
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

        lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                when (uiState) {
                    is WeatherUiState.Loading -> {
                        binding.textView2.text = "Loading..."
                    }

                    is WeatherUiState.Success -> {
                        binding.textView2.text = uiState.dailyForecast.firstOrNull()?.prefecture
                        binding.textView3.text = "週間予報"
                        supportFragmentManager
                            .beginTransaction()
                            .replace(R.id.fl_activity_main, WeatherFragment.newInstance(0))
                            .commit()
                        binding.textView4.text = uiState.dailyForecast3.firstOrNull()?.prefecture
                        supportFragmentManager
                            .beginTransaction()
                            .replace(R.id.fl_activity_main2, WeatherFragment.newInstance(2))
                            .commit()
                        binding.textView5.text = uiState.dailyForecast4.firstOrNull()?.prefecture
                        supportFragmentManager
                            .beginTransaction()
                            .replace(R.id.fl_activity_main3, WeatherFragment.newInstance(3))
                            .commit()
                    }

                    is WeatherUiState.Error -> {
                        binding.textView2.text = "Error: ${uiState.message}"
                    }
                }
            }
        }

        val spinner: Spinner = findViewById(R.id.area_spinner)
        ArrayAdapter.createFromResource(
            this,
            R.array.area_spinner,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter
            spinner.setSelection(26)
        }

        spinner.onItemSelectedListener = AreaSpinnerListener(viewModel)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}