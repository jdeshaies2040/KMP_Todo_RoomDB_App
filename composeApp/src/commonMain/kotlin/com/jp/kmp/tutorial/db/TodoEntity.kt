package com.jp.kmp.tutorial.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "todo")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    val userId : Int,
    val title : String,
    val completed : Boolean
)
