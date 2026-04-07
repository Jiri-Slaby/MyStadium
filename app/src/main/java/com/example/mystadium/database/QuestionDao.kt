package com.example.mystadium.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(questions: List<Question>)

    @Query("SELECT * FROM questions WHERE id = :id")
    fun getQuestionById(id: Long): Flow<Question>

    @Query("SELECT * FROM questions")
    fun getAllQuestions(): Flow<List<Question>>

}