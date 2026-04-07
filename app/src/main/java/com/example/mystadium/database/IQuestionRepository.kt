package com.example.mystadium.database

import kotlinx.coroutines.flow.Flow

interface IQuestionRepository {
    fun getAllQuestions(): Flow<List<Question>>
    suspend fun insertAll(questions: List<Question>)
}