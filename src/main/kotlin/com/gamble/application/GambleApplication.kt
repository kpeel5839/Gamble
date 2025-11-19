package com.gamble.application

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class GambleApplication

fun main(args: Array<String>) {
    runApplication<GambleApplication>(*args)
}
