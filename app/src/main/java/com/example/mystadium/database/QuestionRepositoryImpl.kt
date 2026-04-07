package com.example.mystadium.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class QuestionRepositoryImpl @Inject constructor(private val dao: QuestionDao) : IQuestionRepository {

    override fun getAllQuestions(): Flow<List<Question>> = dao.getAllQuestions()


    override suspend fun insertAll(questions: List<Question>) {
        dao.insertAll(questions)
    }
}