package com.example.demo

import org.springframework.stereotype.Service

@Service
class WeatherService {
    fun getWeather(city: String): String {
        if (city == "error") {
            throw RuntimeException("Simulated service failure")
        }
        if (city == "timeout") {
            Thread.sleep(5000) // Simulate a timeout
            throw RuntimeException("Simulated timeout")
        }
        return "Sunny in $city"
    }
}
