package com.example.demo

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ControllerAdvice {
    @ExceptionHandler(Exception::class)
    fun exceptionHandler(e: Exception): ResponseEntity<Map<String, String>> {
        e.printStackTrace()
        val message = mapOf("message" to e.localizedMessage)
        return ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}
