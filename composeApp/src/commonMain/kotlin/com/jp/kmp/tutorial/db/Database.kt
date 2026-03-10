package com.jp.kmp.tutorial.db

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor


expect object TodoDbConstructor : RoomDatabaseConstructor<TodoDb> {
    override fun initialize(): TodoDb
}

/*
fun getDatabaseBuilder(context : Context): RoomDatabase.Builder<TodoDb> {
    val appContext = context.applicationContext
    val dbfile = appContext.getDatabasePath("todo.db")
    return Room.databaseBuilder<TodoDB>(
        context,
        name = dbFile.absolutePath
    ).fallbackToDestructiveMigration(false)
}
*/
