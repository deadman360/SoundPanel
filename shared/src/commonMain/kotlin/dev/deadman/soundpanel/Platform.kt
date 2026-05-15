package dev.deadman.soundpanel

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform