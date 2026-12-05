package com.lihan.triply

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
