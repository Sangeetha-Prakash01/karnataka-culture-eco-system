package com.karunada.kala.domain.repository

import com.karunada.kala.domain.model.ArtForm
import kotlinx.coroutines.flow.Flow

interface ArtRepository {
    fun getArtForms(): Flow<List<ArtForm>>
}
