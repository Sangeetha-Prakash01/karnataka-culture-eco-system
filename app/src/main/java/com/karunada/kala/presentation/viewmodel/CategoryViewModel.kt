package com.karunada.kala.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import com.karunada.kala.data.repository.CategoryRepositoryImpl
import com.karunada.kala.domain.model.ArtForm
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {

    private val repository = CategoryRepositoryImpl(
        FirebaseFirestore.getInstance()
    )

    private val _categories =
        MutableStateFlow<List<ArtForm>>(emptyList())

    val categories: StateFlow<List<ArtForm>>
            = _categories

    init {

        loadCategories()
    }

    private fun loadCategories() {

        viewModelScope.launch {

            _categories.value =
                repository.getCategories()
        }
    }
}
