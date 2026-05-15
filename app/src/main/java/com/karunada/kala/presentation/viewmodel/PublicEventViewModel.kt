package com.karunada.kala.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.google.firebase.firestore.FirebaseFirestore

import com.karunada.kala.domain.model.PublicEvent

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PublicEventViewModel : ViewModel() {

    private val firestore =
        FirebaseFirestore.getInstance()

    ////////////////////////////////////////////////////////////
    // EVENTS
    ////////////////////////////////////////////////////////////

    private val _events =
        MutableStateFlow<List<PublicEvent>>(emptyList())

    val events: StateFlow<List<PublicEvent>> =
        _events

    ////////////////////////////////////////////////////////////
    // SINGLE EVENT
    ////////////////////////////////////////////////////////////

    private val _selectedEvent =
        MutableStateFlow<PublicEvent?>(null)

    val selectedEvent: StateFlow<PublicEvent?> =
        _selectedEvent

    ////////////////////////////////////////////////////////////
    // LOADING
    ////////////////////////////////////////////////////////////

    private val _loading =
        MutableStateFlow(false)

    val loading: StateFlow<Boolean> =
        _loading

    ////////////////////////////////////////////////////////////
    // LOAD CATEGORY EVENTS
    ////////////////////////////////////////////////////////////

    fun loadEventsByCategory(

        category: String

    ) {

        viewModelScope.launch {

            _loading.value = true

            firestore.collection("public_events")

                .whereEqualTo(
                    "category",
                    category
                )

                .get()

                .addOnSuccessListener { result ->

                    _events.value =
                        result.documents.mapNotNull {

                            it.toObject(
                                PublicEvent::class.java
                            )
                        }

                    _loading.value = false
                }

                .addOnFailureListener {

                    _loading.value = false
                }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOAD SINGLE EVENT
    ////////////////////////////////////////////////////////////

    fun loadEvent(

        eventId: String

    ) {

        viewModelScope.launch {

            _loading.value = true

            firestore.collection("public_events")

                .document(eventId)

                .get()

                .addOnSuccessListener {

                    _selectedEvent.value =
                        it.toObject(
                            PublicEvent::class.java
                        )

                    _loading.value = false
                }

                .addOnFailureListener {

                    _loading.value = false
                }
        }
    }
}
