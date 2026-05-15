package com.karunada.kala.presentation.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.karunada.kala.data.DummyData
import com.karunada.kala.domain.model.ArtForm
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    // Art Forms state
    private val _artForms = DummyData.artForms
    val artForms: List<ArtForm> = _artForms

    // Favorites state
    private val _favorites = mutableStateListOf<ArtForm>()
    val favorites: List<ArtForm> get() = _favorites

    // Events state
    val events = DummyData.events

    fun addToFavorites(art: ArtForm) {
        if (!_favorites.any { it.id == art.id }) {
            _favorites.add(art)
        }
    }

    fun removeFromFavorites(art: ArtForm) {
        _favorites.removeAll { it.id == art.id }
    }

    fun isFavorite(artId: String): Boolean {
        return _favorites.any { it.id == artId }
    }
    
    fun getArtById(id: String): ArtForm? {
        return _artForms.find { it.id == id }
    }
}
