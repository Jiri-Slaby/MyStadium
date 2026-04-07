package com.example.mystadium.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "searchable_stadiums")
data class SearchableStadium(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val stadiumName: String,
    val location: String,
    val capacity: Int,
    val liked: Boolean
)