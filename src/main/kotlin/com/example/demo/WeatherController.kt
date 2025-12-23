package com.example.demo

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class WeatherController(
    private val weatherService: WeatherService,
    private val httpBinClient: HttpBinClient,
    circuitBreaker: CircuitBreakerRegistry,
) {
    init {
        circuitBreaker.allCircuitBreakers.forEach { circuitBreaker ->
            println("Circuit Breaker: ${circuitBreaker.name}")
            circuitBreaker.eventPublisher.onEvent { event -> println("Circuit Breaker: $event") }
        }
    }

    @GetMapping("/weather")
    @CircuitBreaker(name = "weatherCircuitBreaker")
    fun getWeather(
        @RequestParam city: String,
    ): String = weatherService.getWeather(city)

    @GetMapping("/bin")
    fun getBin(
        @RequestParam(required = false, defaultValue = "1") delay: Int,
    ): MutableMap<String, Any> = httpBinClient.getBinWithDelayInSeconds(delay)

    @GetMapping("/test")
    fun test(): String = httpBinClient.test()

    @GetMapping("/test2")
    fun test2(): String = httpBinClient.test2()
}
