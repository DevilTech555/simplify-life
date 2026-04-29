package com.navbyte.simplifylife

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform