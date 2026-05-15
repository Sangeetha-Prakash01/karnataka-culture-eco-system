package com.karunada.kala.data.repository

import com.google.firebase.firestore.FirebaseFirestore

import com.karunada.kala.domain.model.Workshop
import com.karunada.kala.domain.repository.WorkshopRepository

import kotlinx.coroutines.tasks.await

class WorkshopRepositoryImpl(

    private val firestore: FirebaseFirestore

) : WorkshopRepository {

    override suspend fun getWorkshops(): List<Workshop> {

        return try {

            ////////////////////////////////////////////////////
            // FIRESTORE
            ////////////////////////////////////////////////////

            val snapshot = firestore
                .collection("workshops")
                .get()
                .await()

            ////////////////////////////////////////////////////
            // MAP DOCUMENTS
            ////////////////////////////////////////////////////

            snapshot.documents.mapNotNull { document ->

                try {

                    Workshop(

                        //////////////////////////////////////////////////
                        // IDS
                        //////////////////////////////////////////////////

                        workshopId = document.id,

                        artisanId =
                            document.getString("artisanId") ?: "",

                        //////////////////////////////////////////////////
                        // BASIC INFO
                        //////////////////////////////////////////////////

                        title =
                            document.getString("title") ?: "",

                        mentor =
                            document.getString("mentor") ?: "",

                        description =
                            document.getString("description") ?: "",

                        category =
                            document.getString("category") ?: "",

                        //////////////////////////////////////////////////
                        // IMAGES
                        //////////////////////////////////////////////////

                        imageUrl =
                            document.getString("imageUrl") ?: "",

                        coverImageUrl =
                            document.getString("coverImageUrl") ?: "",

                        galleryImages =
                            document.get("galleryImages")
                                    as? List<String>
                                ?: emptyList(),

                        //////////////////////////////////////////////////
                        // EVENT DETAILS
                        //////////////////////////////////////////////////

                        date =
                            document.getString("date") ?: "",

                        time =
                            document.getString("time") ?: "",

                        duration =
                            document.getString("duration") ?: "",

                        location =
                            document.getString("location") ?: "",

                        venueName =
                            document.getString("venueName") ?: "",

                        //////////////////////////////////////////////////
                        // EXPERIENCE
                        //////////////////////////////////////////////////

                        culturalStory =
                            document.getString("culturalStory") ?: "",

                        dressCode =
                            document.getString("dressCode") ?: "",

                        foodIncluded =
                            document.getBoolean("foodIncluded")
                                ?: false,

                        //////////////////////////////////////////////////
                        // BOOKING
                        //////////////////////////////////////////////////

                        totalSeats =
                            document.getLong("totalSeats")
                                ?.toInt() ?: 0,

                        availableSeats =
                            document.getLong("availableSeats")
                                ?.toInt() ?: 0,

                        ticketPrice =
                            document.getDouble("ticketPrice")
                                ?: 0.0,

                        registrations =
                            document.getLong("registrations")
                                ?.toInt() ?: 0,

                        //////////////////////////////////////////////////
                        // TAGS
                        //////////////////////////////////////////////////

                        tags =
                            document.get("tags")
                                    as? List<String>
                                ?: emptyList(),

                        //////////////////////////////////////////////////
                        // STATUS
                        //////////////////////////////////////////////////

                        featured =
                            document.getBoolean("featured")
                                ?: false,

                        active =
                            document.getBoolean("active")
                                ?: true,

                        //////////////////////////////////////////////////
                        // TIMESTAMP
                        //////////////////////////////////////////////////

                        createdAt =
                            document.getLong("createdAt")
                                ?: System.currentTimeMillis()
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