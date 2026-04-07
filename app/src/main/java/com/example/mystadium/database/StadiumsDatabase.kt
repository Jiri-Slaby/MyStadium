package com.example.mystadium.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Stadium::class, SearchableStadium::class, Question::class], version = 10, exportSchema = true)
abstract class StadiumsDatabase: RoomDatabase() {

    abstract fun stadiumDao(): StadiumsDao
    abstract fun searchableStadiumsDao(): SearchableStadiumsDao
    abstract fun questionDao(): QuestionDao

    companion object {
        private var INSTANCE: StadiumsDatabase? = null
        fun getDatabase(context: Context): StadiumsDatabase {
            if (INSTANCE == null) {
                synchronized(StadiumsDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            StadiumsDatabase::class.java,
                            "stadiums_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}