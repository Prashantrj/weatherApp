package com.app.weatherapp

//import com.google.android.gms.awareness.state.Weather

data class WeatherResponse(
    val name: String,
    val main: Main,
    val weather: List<Weather>
)
data class Main(
    val temp: Float,
    val humidity: Int
)
data class Weather(
    val description: String
)

