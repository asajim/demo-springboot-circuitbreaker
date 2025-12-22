package com.example.demo

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class WeatherController(private val weatherService: WeatherService, circuitBreaker: CircuitBreakerRegistry) {
    init {
        circuitBreaker.allCircuitBreakers.forEach { circuitBreaker ->
            println("Circuit Breaker: ${circuitBreaker.name}")
            circuitBreaker.eventPublisher.onEvent { event -> println("Circuit Breaker: $event") }
        }
    }

    @GetMapping("/weather")
    @CircuitBreaker(name = "weatherCircuitBreaker")
    fun getWeather(@RequestParam city: String): String {
        return weatherService.getWeather(city)
    }

//    @Suppress("unused")
//    fun getWeatherFallback(city: String, ex: Throwable): String {
//        return "Weather service is currently unavailable for $city. Please try again later. Error: $ex"
//    }
}