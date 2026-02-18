package com.erick.dragonz

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform