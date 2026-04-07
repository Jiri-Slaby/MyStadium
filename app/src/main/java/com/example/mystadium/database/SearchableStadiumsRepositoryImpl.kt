package com.example.mystadium.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchableStadiumsRepositoryImpl @Inject constructor(private val dao: SearchableStadiumsDao) : ISearchableStadiumsRepository {
    override fun getAll(): Flow<List<SearchableStadium>> = dao.getAll()
    override fun getLiked(): Flow<List<SearchableStadium>> = dao.getLiked()
    override suspend fun insert(stadium: SearchableStadium) = dao.insert(stadium)
    override suspend fun update(stadium: SearchableStadium) = dao.update(stadium)
    override suspend fun delete(stadium: SearchableStadium) = dao.delete(stadium)
    override suspend fun insertAll(stadiums: List<SearchableStadium>) {
        stadiums.forEach { insert(it) }
    }
}