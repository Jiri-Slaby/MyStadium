package com.example.mystadium.database

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.flow.Flow

interface IStadiumLocalRepository {
    suspend fun insert(stadium: Stadium)
    fun getAll(): Flow<List<Stadium>>
    fun copyImageToInternalStorage(context: Context, uri: Uri): String?
    fun getStadiumById(id: Long): Flow<Stadium?>
    suspend fun delete(stadium: Stadium)
}