package com.example.mystadium.database

import kotlinx.coroutines.flow.Flow

interface ISearchableStadiumsRepository {
    fun getAll(): Flow<List<SearchableStadium>>
    fun getLiked(): Flow<List<SearchableStadium>>
    suspend fun insert(stadium: SearchableStadium)
    suspend fun update(stadium: SearchableStadium)
    suspend fun delete(stadium: SearchableStadium)
    suspend fun insertAll(stadiums: List<SearchableStadium>)
}