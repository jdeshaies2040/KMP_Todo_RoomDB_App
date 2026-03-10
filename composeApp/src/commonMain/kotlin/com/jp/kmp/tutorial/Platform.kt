package com.jp.kmp.tutorial

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform