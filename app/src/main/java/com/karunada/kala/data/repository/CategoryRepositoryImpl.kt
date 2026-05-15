package com.karunada.kala.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.karunada.kala.data.FirebaseCollections
import com.karunada.kala.domain.model.ArtForm
import com.karunada.kala.domain.repository.CategoryRepository
import kotlinx.coroutines.tasks.await

class CategoryRepositoryImpl(

    private val firestore: FirebaseFirestore

) : CategoryRepository {

    override suspend fun getCategories(): List<ArtForm> {

        return try {

            val snapshot = firestore
                .collection(FirebaseCollections.CATEGORIES)
                .get()
                .await()

            snapshot.documents.mapNotNull { document ->

                try {

                    ArtForm(
                        id = document.id,
                        name = document.getString("name") ?: "",
                        description = document.getString("description") ?: "",
                        imageUrl = document.getString("imageUrl") ?: "",
                        region = document.getString("region") ?: "",
                        category = document.getString("category") ?: ""
                    )

                } catch (e: Exception) {

                    null
                }
            }

        } catch (e: Exception) {

            emptyList()
        }
    }
}
