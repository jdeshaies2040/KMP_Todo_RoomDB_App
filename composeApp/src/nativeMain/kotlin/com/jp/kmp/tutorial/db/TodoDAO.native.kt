package com.jp.kmp.tutorial.db

actual object TodoDbConstructor :
    androidx.room.RoomDatabaseConstructor<com.jp.kmp.tutorial.db.TodoDb> {
    actual override fun initialize(): com.jp.kmp.tutorial.db.TodoDb {
        TODO("Not yet implemented")
    }
}