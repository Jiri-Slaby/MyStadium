package com.example.mystadium.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SearchableStadiumsDao {

    @Update
    suspend fun update(stadium: SearchableStadium)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(stadium: SearchableStadium)

    @Query("SELECT * FROM searchable_stadiums")
    fun getAll(): Flow<List<SearchableStadium>>

    @Delete
    suspend fun delete(stadium: SearchableStadium)

    @Query("SELECT * FROM searchable_stadiums WHERE liked = 1")
    fun getLiked(): Flow<List<SearchableStadium>>

    @Query("DELETE FROM searchable_stadiums")
    suspend fun deleteAll()
}
