package com.karunada.kala.domain.repository

import com.karunada.kala.domain.model.Artisan
import com.karunada.kala.domain.model.Workshop

interface ArtisanRepository {

    suspend fun createArtisanProfile(
        artisan: Artisan
    )

    suspend fun getArtisanProfile(
        uid: String
    ): Artisan?

    suspend fun getWorkshops(
        artisanId: String
    ): List<Workshop>
}
/*package com.karunada.kala.domain.repository

import com.karunada.kala.domain.model.Artisan
import com.karunada.kala.domain.model.Resource

interface ArtisanRepository {

    suspend fun createArtisanProfile(

        artisan: Artisan

    ): Resource<Boolean>

    suspend fun getArtisanProfile(

        uid: String

    ): Resource<Artisan>
}*/
