package com.example.weather_forecast3.ui.components

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.weather_forecast3.R
import com.example.weather_forecast3.ui.WeatherUiState
import com.example.weather_forecast3.ui.WeatherViewAdapter
import com.example.weather_forecast3.ui.WeatherViewModel
import kotlinx.coroutines.launch

class WeatherFragment: Fragment() {
    private val viewModel: WeatherViewModel by activityViewModels()

    companion object {
        fun newInstance(type: Int): WeatherFragment {
            val fragment = WeatherFragment()
            val args = Bundle()
            args.putInt("display_type", type)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_weather, container, false)

        val weatherViewAdapter = view.findViewById<RecyclerView>(R.id.recyclerView)
        val linearLayoutManager = LinearLayoutManager(view.context, LinearLayoutManager.HORIZONTAL, false)
        weatherViewAdapter.layoutManager = linearLayoutManager
        weatherViewAdapter.addItemDecoration(
            DividerItemDecoration(view.context, linearLayoutManager.orientation)
        )

        val adapter = WeatherViewAdapter(emptyList())
        weatherViewAdapter.adapter = adapter

        val displayType = arguments?.getInt("display_type") ?: 0

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                when (uiState) {
                    is WeatherUiState.Success -> {
                        val data = when(displayType) {
                            0 -> uiState.dailyForecast
                            2 -> uiState.dailyForecast3
                            3 -> uiState.dailyForecast4
                            else -> emptyList()
                        }
                        adapter.updateData(data)
                    }
                    else -> {}
                }
            }
        }
        return view
    }
}