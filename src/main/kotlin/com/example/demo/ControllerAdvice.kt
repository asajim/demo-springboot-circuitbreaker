package com.example.demo

import io.github.resilience4j.circuitbreaker.CallNotPermittedException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

@RestControllerAdvice
class ControllerAdvice {
    @ExceptionHandler(Exception::class)
    fun exceptionHandler(e: Exception): ResponseEntity<Map<String, String>> {
        e.printStackTrace()
        if (e is CallNotPermittedException) {
            return ResponseEntity(
                mapOf("message" to "Circuit breaker is open: ${e.message}", "timestamp" to LocalDateTime.now().toString()),
                HttpStatus.SERVICE_UNAVAILABLE,
            )
        }
        val message = mapOf("message" to e.localizedMessage)
        return ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}
