package com.gamble.application.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class HealthController {

    @GetMapping("/health")
    fun health(): Map<String, String> {
        return mapOf(
            "status" to "UP",
            "message" to "Gamble application is running!"
        )
    }

    @GetMapping("/welcome")
    fun welcome(): Map<String, String> {
        return mapOf(
            "message" to "Welcome to Gamble - A Spring Boot Kotlin Application!"
        )
    }
}
