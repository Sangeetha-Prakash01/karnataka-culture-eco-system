package com.karunada.kala.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.google.firebase.firestore.FirebaseFirestore

import com.karunada.kala.domain.model.Artisan

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.launch

class ArtisanViewModel : ViewModel() {

    ////////////////////////////////////////////////////////////
    // FIRESTORE
    ////////////////////////////////////////////////////////////

    private val firestore =
        FirebaseFirestore.getInstance()

    ////////////////////////////////////////////////////////////
    // PRIVATE ARTISAN
    ////////////////////////////////////////////////////////////

    private val _artisan =
        MutableStateFlow(
            Artisan()
        )

    val artisan: StateFlow<Artisan> =
        _artisan

    ////////////////////////////////////////////////////////////
    // PUBLIC ARTISAN
    ////////////////////////////////////////////////////////////

    private val _publicArtisan =
        MutableStateFlow(
            Artisan()
        )

    val publicArtisan:
            StateFlow<Artisan> =
        _publicArtisan
    ////////////////////////////////////////////////////////////
// ALL ARTISANS
////////////////////////////////////////////////////////////

    private val _allArtisans =
        MutableStateFlow<List<Artisan>>(emptyList())

    val allArtisans:
            StateFlow<List<Artisan>> =
        _allArtisans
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
    // PROFILE STATS
    ////////////////////////////////////////////////////////////

    private val _totalWorkshops =
        MutableStateFlow(0)

    val totalWorkshops:
            StateFlow<Int> =
        _totalWorkshops

    private val _totalFollowers =
        MutableStateFlow(0)

    val totalFollowers:
            StateFlow<Int> =
        _totalFollowers

    ////////////////////////////////////////////////////////////
    // CREATE PROFILE
    ////////////////////////////////////////////////////////////

    fun createArtisanProfile(

        artisan: Artisan,

        onSuccess: () -> Unit

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                firestore.collection("artisans")

                    .document(artisan.uid)

                    .set(artisan)

                    .addOnSuccessListener {

                        _artisan.value =
                            artisan

                        _loading.value = false

                        onSuccess()
                    }

                    .addOnFailureListener {

                        _loading.value = false

                        _error.value =
                            it.message
                                ?: "Profile creation failed"
                    }

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Unknown error"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // UPDATE PROFILE
    ////////////////////////////////////////////////////////////

    fun updateArtisanProfile(

        artisan: Artisan,

        onSuccess: () -> Unit

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                firestore.collection("artisans")

                    .document(artisan.uid)

                    .set(artisan)

                    .addOnSuccessListener {

                        _artisan.value =
                            artisan

                        _loading.value = false

                        onSuccess()
                    }

                    .addOnFailureListener {

                        _loading.value = false

                        _error.value =
                            it.message
                                ?: "Update failed"
                    }

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Unknown error"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOAD PRIVATE PROFILE
    ////////////////////////////////////////////////////////////

    fun loadArtisanProfile(

        uid: String

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                firestore.collection("artisans")

                    .document(uid)

                    .get()

                    .addOnSuccessListener { document ->

                        val artisanData =

                            document.toObject(
                                Artisan::class.java
                            )

                        if (artisanData != null) {

                            _artisan.value =
                                artisanData
                        }

                        _loading.value = false
                    }

                    .addOnFailureListener {

                        _loading.value = false

                        _error.value =
                            it.message
                                ?: "Failed loading profile"
                    }

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Unknown error"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOAD PUBLIC ARTISAN
    ////////////////////////////////////////////////////////////

    fun loadPublicArtisan(

        artisanId: String

    ) {

        viewModelScope.launch {

            try {

                _loading.value = true

                firestore.collection("artisans")

                    .document(artisanId)

                    .get()

                    .addOnSuccessListener { document ->

                        val artisanData =

                            document.toObject(
                                Artisan::class.java
                            )

                        if (artisanData != null) {

                            _publicArtisan.value =
                                artisanData
                        }

                        _loading.value = false
                    }

                    .addOnFailureListener {

                        _loading.value = false

                        _error.value =
                            it.message
                                ?: "Failed loading public artisan"
                    }

            } catch (e: Exception) {

                _loading.value = false

                _error.value =
                    e.message ?: "Unknown error"
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOAD PROFILE STATS
    ////////////////////////////////////////////////////////////

    fun loadProfileStats(

        uid: String

    ) {

        firestore.collection("workshops")

            .whereEqualTo(
                "artisanId",
                uid
            )

            .get()

            .addOnSuccessListener { result ->

                _totalWorkshops.value =
                    result.size()
            }
    }

    ////////////////////////////////////////////////////////////
    // LOAD DASHBOARD
    ////////////////////////////////////////////////////////////

    fun loadDashboard(

        uid: String

    ) {

        loadArtisanProfile(uid)

        loadProfileStats(uid)
    }

    ////////////////////////////////////////////////////////////
// LOAD ALL ARTISANS
////////////////////////////////////////////////////////////

    fun loadAllArtisans() {

        viewModelScope.launch {

            _loading.value = true

            firestore
                .collection("artisans")

                .get()

                .addOnSuccessListener { result ->

                    _allArtisans.value =
                        result.documents.mapNotNull {

                            it.toObject(
                                Artisan::class.java
                            )
                        }

                    _loading.value = false
                }

                .addOnFailureListener {

                    _loading.value = false

                    _error.value =
                        it.message
                            ?: "Failed to load artisans"
                }
        }
    }


}