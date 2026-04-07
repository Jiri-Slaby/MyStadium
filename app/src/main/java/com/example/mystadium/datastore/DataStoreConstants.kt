package com.example.mystadium.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey

object DataStoreConstants {
    const val DATASTORE_NAME = "app_settings"
    const val KEY_SCORE = "score"
    const val KEY_TOTAL_QUESTIONS = "total_questions"
    const val KEY_FIRST_RUN = "first_run"
    val FIRST_LAUNCH = booleanPreferencesKey("first_launch")
}