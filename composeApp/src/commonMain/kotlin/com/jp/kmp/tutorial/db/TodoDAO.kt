package com.jp.kmp.tutorial.db

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDAO {
    @Query("Select * from todo")
    fun getAll() : Flow<List<TodoEntity>>

    @Insert(onConflict = REPLACE)
    suspend fun insert(todos : List<TodoEntity>)


}

@Database(entities = [TodoEntity::class], version = 1)
abstract class TodoDb : RoomDatabase() {
    abstract fun getTodoDao() : TodoDAO
}

