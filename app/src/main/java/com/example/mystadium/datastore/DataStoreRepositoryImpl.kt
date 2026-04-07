package com.example.mystadium.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.catch
import java.io.IOException
import kotlinx.coroutines.flow.first

class DataStoreRepositoryImpl(private val context: Context) : IDataStoreRepository {

    private val SCORE_KEY = intPreferencesKey(DataStoreConstants.KEY_SCORE)
    private val TOTAL_QUESTIONS_KEY = intPreferencesKey(DataStoreConstants.KEY_TOTAL_QUESTIONS)
    private val FIRST_RUN_KEY = booleanPreferencesKey(DataStoreConstants.KEY_FIRST_RUN)

    override val score: Flow<Int> = context.dataStore.data
        .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
        .map { it[SCORE_KEY] ?: 0 }

    override val totalQuestions: Flow<Int> = context.dataStore.data
        .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
        .map { it[TOTAL_QUESTIONS_KEY] ?: 0 }

    override val isFirstRun: Flow<Boolean> = context.dataStore.data
        .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
        .map { it[FIRST_RUN_KEY] ?: true }

    override suspend fun saveScore(value: Int) {
        context.dataStore.edit { it[SCORE_KEY] = value }
    }

    override suspend fun saveTotalQuestions(value: Int) {
        context.dataStore.edit { it[TOTAL_QUESTIONS_KEY] = value }
    }

    override suspend fun saveFirstRun(value: Boolean) {
        context.dataStore.edit { it[DataStoreConstants.FIRST_LAUNCH] = value }
    }

    override suspend fun isFirstLaunch(): Boolean {
        return context.dataStore.data.map {
            it[DataStoreConstants.FIRST_LAUNCH] ?: true
        }.first()
    }

    override suspend fun setFirstLaunchDone() {
        context.dataStore.edit {
            it[DataStoreConstants.FIRST_LAUNCH] = false
        }
    }
}
