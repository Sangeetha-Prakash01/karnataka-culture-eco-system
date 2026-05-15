package com.karunada.kala.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject
import com.karunada.kala.data.FirebaseCollections
import com.karunada.kala.domain.model.Artisan
import com.karunada.kala.domain.model.Workshop
import com.karunada.kala.domain.repository.ArtisanRepository
import kotlinx.coroutines.tasks.await

class ArtisanRepositoryImpl(

    private val firestore: FirebaseFirestore

) : ArtisanRepository {

    override suspend fun createArtisanProfile(
        artisan: Artisan
    ) {

        firestore
            .collection(FirebaseCollections.ARTISANS)
            .document(artisan.uid)
            .set(artisan)
            .await()
    }

    override suspend fun getArtisanProfile(
        uid: String
    ): Artisan? {

        val result = firestore
            .collection(FirebaseCollections.ARTISANS)
            .document(uid)
            .get()
            .await()

        return result.toObject<Artisan>()
    }

    override suspend fun getWorkshops(
        artisanId: String
    ): List<Workshop> {

        val result = firestore
            .collection(FirebaseCollections.WORKSHOPS)
            .whereEqualTo("artisanId", artisanId)
            .get()
            .await()

        return result.documents.mapNotNull {
            it.toObject<Workshop>()
        }
    }
}
/*package com.karunada.kala.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.karunada.kala.data.FirebaseCollections
import com.karunada.kala.domain.model.Artisan
import com.karunada.kala.domain.model.Resource
import com.karunada.kala.domain.repository.ArtisanRepository
import kotlinx.coroutines.tasks.await

class ArtisanRepositoryImpl(

    private val firestore: FirebaseFirestore

) : ArtisanRepository {

    ////////////////////////////////////////////////////////////
    // CREATE PROFILE
    ////////////////////////////////////////////////////////////

    override suspend fun createArtisanProfile(

        artisan: Artisan

    ): Resource<Boolean> {

        return try {

            firestore
                .collection(FirebaseCollections.ARTISANS)
                .document(artisan.uid)
                .set(artisan)
                .await()

            Resource.Success(true)

        } catch (e: Exception) {

            Resource.Error(
                e.message ?: "Failed to create profile"
            )
        }
    }

    ////////////////////////////////////////////////////////////
    // GET PROFILE
    ////////////////////////////////////////////////////////////

    override suspend fun getArtisanProfile(

        uid: String

    ): Resource<Artisan> {

        return try {

            val document = firestore
                .collection(FirebaseCollections.ARTISANS)
                .document(uid)
                .get()
                .await()

            val artisan = document.toObject(
                Artisan::class.java
            )

            if (artisan != null) {

                Resource.Success(artisan)

            } else {

                Resource.Error(
                    "Profile not found"
                )
            }

        } catch (e: Exception) {

            Resource.Error(
                e.message ?: "Failed"
            )
        }
    }
}*/