package com.karunada.kala.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karunada.kala.domain.model.ArtForm
import com.karunada.kala.domain.repository.ArtRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ArtRepository
) : ViewModel() {

    private val _artForms = MutableStateFlow<List<ArtForm>>(emptyList())
    val artForms: StateFlow<List<ArtForm>> = _artForms

    init {
        loadArtForms()
    }

    private fun loadArtForms() {
        viewModelScope.launch {
            repository.getArtForms().collectLatest {
                _artForms.value = it
            }
        }
    }
}
