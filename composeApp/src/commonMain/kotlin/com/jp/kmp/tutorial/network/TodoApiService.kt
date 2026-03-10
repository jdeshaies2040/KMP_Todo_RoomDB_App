package com.jp.kmp.tutorial.network

// https://jsonplaceholder.typicode.com/todos

interface TodoApiService {
    suspend fun getTodos() : Response<List<TodoDTO>>
}