package com.jp.kmp.tutorial.db

import androidx.room.RoomDatabaseConstructor

actual object TodoDbConstructor :
    RoomDatabaseConstructor<TodoDb> {
    actual override fun initialize(): TodoDb {
        TODO("Not yet implemented")
    }
}
