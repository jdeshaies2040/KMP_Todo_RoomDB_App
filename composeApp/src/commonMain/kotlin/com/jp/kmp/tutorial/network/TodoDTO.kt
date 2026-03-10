package com.jp.kmp.tutorial.network

import com.jp.kmp.tutorial.db.TodoEntity
import kotlinx.serialization.Serializable

@Serializable
data class TodoDTO(
    val id : Int,
    val userId : Int,
    val title : String,
    val completed : Boolean
)

fun com.jp.kmp.tutorial.network.TodoDTO.toEntity() = TodoEntity(id, userId, title, completed)
