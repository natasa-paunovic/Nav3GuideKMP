package com.android.nav3guide

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform