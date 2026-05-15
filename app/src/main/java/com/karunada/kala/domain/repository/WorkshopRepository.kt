package com.karunada.kala.domain.repository

import com.karunada.kala.domain.model.Workshop

interface WorkshopRepository {

    suspend fun getWorkshops(): List<Workshop>
}
