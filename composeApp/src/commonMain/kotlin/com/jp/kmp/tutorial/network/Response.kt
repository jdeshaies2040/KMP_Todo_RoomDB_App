package com.jp.kmp.tutorial.network

sealed class Response<out T> {
    data class Success<out T>(val result : T) : Response<T>()
    data class Error(val msg : String) : Response<Nothing>()
}

