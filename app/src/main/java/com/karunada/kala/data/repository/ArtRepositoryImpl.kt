package com.karunada.kala.data.repository

import com.karunada.kala.data.DummyData
import com.karunada.kala.domain.model.ArtForm
import com.karunada.kala.domain.repository.ArtRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArtRepositoryImpl @Inject constructor() : ArtRepository {
    override fun getArtForms(): Flow<List<ArtForm>> = flow {
        emit(DummyData.artForms)
    }
}
