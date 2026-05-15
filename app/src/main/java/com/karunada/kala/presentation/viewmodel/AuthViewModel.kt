package com.karunada.kala.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.karunada.kala.data.repository.AuthRepositoryImpl
import com.karunada.kala.domain.model.AuthState
import com.karunada.kala.domain.model.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthViewModel : ViewModel() {

    ////////////////////////////////////////////////////////////
    // REPOSITORY
    ////////////////////////////////////////////////////////////

    private val repository = AuthRepositoryImpl(
        FirebaseAuth.getInstance(),
        FirebaseFirestore.getInstance()
    )

    ////////////////////////////////////////////////////////////
    // AUTH STATE
    ////////////////////////////////////////////////////////////

    private val _authState = MutableStateFlow(AuthState())

    val authState: StateFlow<AuthState> = _authState

    ////////////////////////////////////////////////////////////
    // SIGNUP
    ////////////////////////////////////////////////////////////

    fun signup(

        name: String,
        email: String,
        password: String,

        onSuccess: () -> Unit

    ) {

        viewModelScope.launch {

            _authState.value = AuthState(
                isLoading = true
            )

            val result = repository.signup(
                name,
                email,
                password
            )

            when (result) {

                is Resource.Success -> {

                    _authState.value = AuthState(
                        isSuccess = true
                    )

                    // 🔥 DIRECT NAVIGATION CALLBACK
                    withContext(Dispatchers.Main) {

                        onSuccess()
                    }
                }

                is Resource.Error -> {

                    _authState.value = AuthState(
                        error = result.message ?: "Signup failed"
                    )
                }

                else -> {}
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // LOGIN
    ////////////////////////////////////////////////////////////

    fun login(

        email: String,
        password: String,

        onSuccess: () -> Unit

    ) {

        viewModelScope.launch {

            _authState.value = AuthState(
                isLoading = true
            )

            val result = repository.login(
                email,
                password
            )

            when (result) {

                is Resource.Success -> {

                    _authState.value = AuthState(
                        isSuccess = true
                    )

                    withContext(Dispatchers.Main) {

                        onSuccess()
                    }
                }

                is Resource.Error -> {

                    _authState.value = AuthState(
                        error = result.message ?: "Login failed"
                    )
                }

                else -> {}
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // RESET STATE
    ////////////////////////////////////////////////////////////

    fun resetState() {

        _authState.value = AuthState()
    }
}
