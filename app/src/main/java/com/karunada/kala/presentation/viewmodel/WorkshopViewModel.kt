package com.karunada.kala.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.google.firebase.firestore.FirebaseFirestore

import com.karunada.kala.domain.model.Workshop

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import com.karunada.kala.domain.model.WorkshopRegistration

class WorkshopViewModel : ViewModel() {

    ////////////////////////////////////////////////////////////
    // FIRESTORE
    ////////////////////////////////////////////////////////////

    private val firestore =
        FirebaseFirestore.getInstance()

    ////////////////////////////////////////////////////////////
    // WORKSHOPS
    ////////////////////////////////////////////////////////////

    private val _workshops =
        MutableStateFlow<List<Workshop>>(emptyList())

    val workshops: StateFlow<List<Workshop>> =
        _workshops

    ////////////////////////////////////////////////////////////
    // SELECTED WORKSHOP
    ////////////////////////////////////////////////////////////

    private val _selectedWorkshop =
        MutableStateFlow<Workshop?>(null)

    val selectedWorkshop: StateFlow<Workshop?> =
        _selectedWorkshop

    ////////////////////////////////////////////////////////////
    // LOADING
    ////////////////////////////////////////////////////////////

    private val _loading =
        MutableStateFlow(false)

    val loading: StateFlow<Boolean> =
        _loading

    ////////////////////////////////////////////////////////////
    // ERROR
    ////////////////////////////////////////////////////////////

    private val _error =
        MutableStateFlow("")

    val error: StateFlow<String> =
        _error

    ////////////////////////////////////////////////////////////
    // CREATE WORKSHOP
    ////////////////////////////////////////////////////////////

    fun createWorkshop(

        workshop: Workshop,

        onSuccess: () -> Unit = {}

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                val workshopId =
                    firestore.collection("workshops")
                        .document()
                        .id

                val finalWorkshop =
                    workshop.copy(
                        workshopId = workshopId
                    )

                firestore.collection("workshops")

                    .document(workshopId)

                    .set(finalWorkshop)
                    .await()

                loadWorkshops(
                    workshop.artisanId
                )

                _loading.value = false

                onSuccess()

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Create Failed"
            }
        }
    }
    fun updateWorkshop(

        workshop: Workshop,

        artisanId: String,

        onSuccess: () -> Unit = {}

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                firestore
                    .collection("workshops")
                    .document(workshop.workshopId)
                    .set(workshop)
                    .await()

                loadWorkshops(artisanId)

                _loading.value = false

                onSuccess()

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Update Failed"
            }
        }
    }
    fun deleteWorkshop(

        workshopId: String,

        artisanId: String,

        onSuccess: () -> Unit = {}

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                firestore
                    .collection("workshops")
                    .document(workshopId)
                    .delete()
                    .await()

                loadWorkshops(artisanId)

                _loading.value = false

                onSuccess()

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Delete Failed"
            }
        }
    }
    fun registerForWorkshop(

        registration: WorkshopRegistration,

        workshop: Workshop,

        onSuccess: () -> Unit = {}

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                ////////////////////////////////////////////////////
                // AUTO ID IF EMPTY
                ////////////////////////////////////////////////////

                val registrationId =

                    if (
                        registration.registrationId.isEmpty()
                    ) {

                        firestore
                            .collection("workshop_registrations")
                            .document()
                            .id

                    } else {

                        registration.registrationId
                    }

                val finalRegistration =
                    registration.copy(

                        registrationId =
                            registrationId
                    )

                ////////////////////////////////////////////////////
                // SAVE REGISTRATION
                ////////////////////////////////////////////////////

                firestore
                    .collection("workshop_registrations")
                    .document(registrationId)
                    .set(finalRegistration)
                    .await()

                ////////////////////////////////////////////////////
                // UPDATE COUNT
                ////////////////////////////////////////////////////

                firestore
                    .collection("workshops")
                    .document(workshop.workshopId)
                    .update(

                        "registrations",

                        workshop.registrations + 1
                    )
                    .await()

                _loading.value = false

                onSuccess()

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Registration Failed"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOAD ARTISAN WORKSHOPS
    ////////////////////////////////////////////////////////////

    fun loadWorkshops(

        artisanId: String

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                val result =
                    firestore.collection("workshops")

                        .whereEqualTo(
                            "artisanId",
                            artisanId
                        )

                        .get()
                        .await()

                val workshopList =
                    result.documents.mapNotNull {

                        try {

                            it.toObject(
                                Workshop::class.java
                            )

                        } catch (e: Exception) {

                            null
                        }
                    }

                _workshops.value =
                    workshopList

                _loading.value = false

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Load Failed"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOAD PUBLIC WORKSHOPS
    ////////////////////////////////////////////////////////////

    fun loadAllPublicWorkshops() {

        viewModelScope.launch {

            try {

                _loading.value = true

                val result =
                    firestore.collection("workshops")
                        .whereEqualTo(
                            "active",
                            true
                        )
                        .get()
                        .await()

                val workshopList =
                    result.documents.mapNotNull {

                        try {

                            it.toObject(
                                Workshop::class.java
                            )

                        } catch (e: Exception) {

                            null
                        }
                    }

                _workshops.value =
                    workshopList

                _loading.value = false

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Public Load Failed"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // SELECT WORKSHOP
    ////////////////////////////////////////////////////////////

    fun selectWorkshop(

        workshop: Workshop

    ) {

        _selectedWorkshop.value =
            workshop
    }

    ////////////////////////////////////////////////////////////
    // CLEAR SELECTED
    ////////////////////////////////////////////////////////////

    fun clearSelectedWorkshop() {

        _selectedWorkshop.value =
            null
    }
}