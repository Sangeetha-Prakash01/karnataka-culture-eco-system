package com.karunada.kala.di

import com.karunada.kala.data.repository.ArtRepositoryImpl
import com.karunada.kala.domain.repository.ArtRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindArtRepository(
        artRepositoryImpl: ArtRepositoryImpl
    ): ArtRepository
}
