package com.example.mystadium.datastore

import kotlinx.coroutines.flow.Flow

interface IDataStoreRepository {
    val score: Flow<Int>
    val totalQuestions: Flow<Int>
    val isFirstRun: Flow<Boolean>

    suspend fun saveScore(value: Int)
    suspend fun saveTotalQuestions(value: Int)
    suspend fun saveFirstRun(value: Boolean)
    suspend fun isFirstLaunch(): Boolean
    suspend fun setFirstLaunchDone()
}