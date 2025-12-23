package com.example.demo

import io.github.resilience4j.circuitbreaker.CallNotPermittedException
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker
import org.springframework.cloud.openfeign.FallbackFactory
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

// If defined here, circuitBreaker will be applied to all methods in this interface
// If circuit is open, all methods will go to fallback
@CircuitBreaker(name = "HttpBinClienttest")
@FeignClient(
    name = "httpbin-client",
    url = "https://httpbin.org",
//    url = "localhost:8080",
//    fallbackFactory = HttpBinClientFallbackFactory::class,
)
interface HttpBinClient {
    @GetMapping(value = ["/delay/{delayInSeconds}"], produces = [MediaType.APPLICATION_JSON_VALUE])
    fun getBinWithDelayInSeconds(
        @PathVariable delayInSeconds: Int,
    ): MutableMap<String, Any>

    //    @GetMapping("/weather?city=error")
    @GetMapping("/status/400")
    fun test(): String

    @GetMapping("/status/500")
    fun test2(): String
}

// @Component
// internal class HttpBinClientFallbackFactory : FallbackFactory<HttpBinClientFallback> {
//    override fun create(cause: Throwable): HttpBinClientFallback = HttpBinClientFallback(cause)
// }
//
// internal class HttpBinClientFallback(
//    private val cause: Throwable,
// ) : HttpBinClient {
//    override fun getBinWithDelayInSeconds(delayInSeconds: Int): MutableMap<String, Any> {
//        if (cause is CallNotPermittedException) {
//            throw CircuitBreakerException("${cause.message}", cause)
//        }
//        throw cause
//    }
//
//    override fun test(): String {
//        if (cause is CallNotPermittedException) {
//            throw CircuitBreakerException(" ${cause.message}", cause)
//        }
//        throw cause
//    }
//
//    override fun test2(): String {
//        if (cause is CallNotPermittedException) {
//            throw CircuitBreakerException(" ${cause.message}", cause)
//        }
//        throw cause
//    }
// }
