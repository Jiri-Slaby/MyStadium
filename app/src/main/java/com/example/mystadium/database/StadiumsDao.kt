package com.example.mystadium.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface StadiumsDao {
    @Upsert
    suspend fun insert(stadium: Stadium)

    @Query("SELECT * FROM stadiums")
    fun getAll(): Flow<List<Stadium>>

    @Query("SELECT * FROM stadiums WHERE id = :id LIMIT 1")
    fun getStadiumById(id: Long): Flow<Stadium?>

    @Delete
    suspend fun delete(stadium: Stadium)
}