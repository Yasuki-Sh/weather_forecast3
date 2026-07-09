package com.example.weather_forecast3.ui

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.decode.SvgDecoder
import coil.load
import com.example.weather_forecast3.R

class WeatherViewAdapter(
    private var weatherData: List<DailyForecast>
) : RecyclerView.Adapter<WeatherViewAdapter.WeatherViewHolder>() {

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newData: List<DailyForecast>) {
        weatherData = newData
        notifyDataSetChanged()
    }

    class WeatherViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var dateText: TextView = itemView.findViewById(R.id.dateText)
        var weatherImage: ImageView = itemView.findViewById(R.id.weatherImage)
        var popText: TextView = itemView.findViewById(R.id.popText)
        var tempText: TextView = itemView.findViewById(R.id.tempText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_weather, parent, false)
        return WeatherViewHolder(view)
    }

    override fun onBindViewHolder(holder: WeatherViewHolder, index: Int) {
        val weather = weatherData[index]
        holder.dateText.text = weather.date
        holder.weatherImage.load(weather.weather){
            decoderFactory(SvgDecoder.Factory())
        }
        if (weather.pops != "") {
            holder.popText.text = "${weather.pops}%"
        }
        else {
            holder.popText.text = "情報なし"
        }
        if (weather.tempMin != "" && weather.tempMax != "")
            holder.tempText.text = "${weather.tempMin}/${weather.tempMax}"
        else holder.tempText.text = ""
    }

    override fun getItemCount(): Int = weatherData.size
}