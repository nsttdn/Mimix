package com.example.mimix.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [HightScoreEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HightScoreDB: RoomDatabase() {
    abstract val dao: Dao

    companion object {
        @Volatile
        private var INSTANCE: HightScoreDB? = null

        fun createDB(context: Context): HightScoreDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HightScoreDB::class.java,
                    "HightScoreDB"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
