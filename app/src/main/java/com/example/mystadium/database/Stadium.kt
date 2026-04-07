package com.example.mystadium.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stadiums")
data class Stadium(
    var stadiumName: String,
    var homeTeam: String,
    var awayTeam: String,
    var visitDate: String,
    var note: String,
    var imagePath: String? = null
) {
    @PrimaryKey(autoGenerate = true)
    var id: Long? = null
}