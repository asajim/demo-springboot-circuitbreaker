package com.example.demo

import org.springframework.cloud.openfeign.CircuitBreakerNameResolver
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class CircuitBreakerConfiguration {
//    @Bean
//    fun circuitBreakerNameResolver(): CircuitBreakerNameResolver =
//        CircuitBreakerNameResolver {
//            feignClientName,
//            _,
//            method,
//            ->
//            "${feignClientName}_${method.name}"
//        }
}
