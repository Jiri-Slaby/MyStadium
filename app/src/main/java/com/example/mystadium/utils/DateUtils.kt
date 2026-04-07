package com.example.mystadium.utils

import java.text.SimpleDateFormat
import java.util.Locale

fun formatDateEuropean(dateString: String): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val outputFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        val date = inputFormat.parse(dateString)
        outputFormat.format(date ?: "")
    } catch (e: Exception) {
        dateString // fallback to original if parsing fails
    }
}