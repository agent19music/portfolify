package com.portfolio.dashboard.di

import com.portfolio.dashboard.data.repository.MockDataRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideMockDataRepository(): MockDataRepository {
        return MockDataRepository()
    }
}

