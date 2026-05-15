package com.karunada.kala.domain.repository

import com.karunada.kala.domain.model.ArtForm

interface CategoryRepository {

    suspend fun getCategories(): List<ArtForm>
}