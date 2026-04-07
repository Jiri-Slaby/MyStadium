package com.example.mystadium.di

import com.example.mystadium.database.IQuestionRepository
import com.example.mystadium.database.ISearchableStadiumsRepository
import com.example.mystadium.database.IStadiumLocalRepository
import com.example.mystadium.database.QuestionDao
import com.example.mystadium.database.QuestionRepositoryImpl
import com.example.mystadium.database.SearchableStadiumsDao
import com.example.mystadium.database.SearchableStadiumsRepositoryImpl
import com.example.mystadium.database.StadiumsDao
import com.example.mystadium.database.StadiumsDatabase
import com.example.mystadium.database.StadiumsLocalRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideRepository(dao: StadiumsDao): IStadiumLocalRepository {
        return StadiumsLocalRepositoryImpl(dao)
    }

    @Provides
    fun provideSearchableStadiumsDao(db: StadiumsDatabase): SearchableStadiumsDao =
        db.searchableStadiumsDao()

    @Provides
    fun provideSearchableStadiumsRepository(
        dao: SearchableStadiumsDao
    ): ISearchableStadiumsRepository = SearchableStadiumsRepositoryImpl(dao)

    @Provides
    fun provideQuestionDao(db: StadiumsDatabase): QuestionDao =
        db.questionDao()

    @Provides
    fun provideQuestionRepository(
        dao: QuestionDao
    ): IQuestionRepository = QuestionRepositoryImpl(dao)

}