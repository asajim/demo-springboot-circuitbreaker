package com.example.demo

import java.lang.RuntimeException

class CircuitBreakerException(
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)
