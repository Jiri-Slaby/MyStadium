package com.example.mystadium.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class Question(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val questionText: String,
    val questionTextEN: String,

    val answer1: String,
    val answer1EN: String,

    val answer2: String,
    val answer2EN: String,

    val answer3: String,
    val answer3EN: String,

    val answer4: String,
    val answer4EN: String,

    val rightAnswer: Int
)