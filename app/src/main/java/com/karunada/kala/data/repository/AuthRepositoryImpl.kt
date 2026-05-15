package com.karunada.kala.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.karunada.kala.data.FirebaseCollections
import com.karunada.kala.domain.model.Resource
import com.karunada.kala.domain.model.User
import kotlinx.coroutines.tasks.await
import com.karunada.kala.data.UserSession

class AuthRepositoryImpl(

    private val auth: FirebaseAuth,

    private val firestore: FirebaseFirestore

) {

    ////////////////////////////////////////////////////////////
    // SIGN UP
    ////////////////////////////////////////////////////////////

    suspend fun signup(

        name: String,
        email: String,
        password: String

    ): Resource<Boolean> {

        return try {

            // 🔥 CREATE AUTH ACCOUNT
            val result = auth.createUserWithEmailAndPassword(
                email,
                password
            ).await()

            val uid = result.user?.uid ?: ""

            // 🔥 CREATE USER OBJECT
            val user = User(
                uid = uid,
                name = name,
                email = email,
                role = UserSession.selectedRole
            )

            // 🔥 SAVE USER TO FIRESTORE
            firestore.collection(FirebaseCollections.USERS)
                .document(uid)
                .set(user)
                .await()

            Resource.Success(true)

        } catch (e: Exception) {

            Resource.Error(
                e.message ?: "Signup failed"
            )
        }
    }

    ////////////////////////////////////////////////////////////
    // LOGIN
    ////////////////////////////////////////////////////////////

    suspend fun login(

        email: String,
        password: String

    ): Resource<Boolean> {

        return try {

            ////////////////////////////////////////////////////////////
            // FIREBASE LOGIN
            ////////////////////////////////////////////////////////////

            val result = auth.signInWithEmailAndPassword(
                email,
                password
            ).await()

            val uid = result.user?.uid ?: ""

            ////////////////////////////////////////////////////////////
            // FETCH USER FROM FIRESTORE
            ////////////////////////////////////////////////////////////

            val document = firestore
                .collection(FirebaseCollections.USERS)
                .document(uid)
                .get()
                .await()

            ////////////////////////////////////////////////////////////
            // RESTORE USER SESSION
            ////////////////////////////////////////////////////////////

            val role = document.getString("role") ?: "Visitor"

            val name = document.getString("name") ?: ""

            UserSession.selectedRole = role
            UserSession.userName = name
            UserSession.userEmail = email
            UserSession.userUid = uid

            Resource.Success(true)

        } catch (e: Exception) {

            Resource.Error(
                e.message ?: "Login failed"
            )
        }
    }

    ////////////////////////////////////////////////////////////
    // LOGOUT
    ////////////////////////////////////////////////////////////

    fun logout() {

        auth.signOut()
    }

    ////////////////////////////////////////////////////////////
    // CURRENT USER
    ////////////////////////////////////////////////////////////

    fun getCurrentUser() = auth.currentUser
}
