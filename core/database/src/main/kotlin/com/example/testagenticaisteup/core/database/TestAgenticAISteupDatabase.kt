package com.example.testagenticaisteup.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.testagenticaisteup.core.database.dao.UserDao
import com.example.testagenticaisteup.core.database.entity.UserEntity

/** Bump [version] + add a migration (and commit the exported schema in `schemas/`) for every schema change. */
@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class TestAgenticAISteupDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    companion object {
        const val NAME = "testagenticaisteup.db"
    }
}
