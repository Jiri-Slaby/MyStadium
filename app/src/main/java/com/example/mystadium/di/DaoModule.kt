package com.example.mystadium.di

import com.example.mystadium.database.StadiumsDao
import com.example.mystadium.database.StadiumsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {
    @Provides
    @Singleton
    fun provideDao(database: StadiumsDatabase): StadiumsDao {
        return database.stadiumDao()
    }
}