package pe.edu.cibertec.myfirebaseapp.data.repository

import pe.edu.cibertec.myfirebaseapp.data.remote.firebase.FirebaseAuthDataSource
import pe.edu.cibertec.myfirebaseapp.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val ds: FirebaseAuthDataSource = FirebaseAuthDataSource()
) : AuthRepository {

    override fun isLoggedIn(): Boolean = ds.isLoggedIn()

    override suspend fun signInWithGoogle(idToken: String): Result<Unit> {
        return try {
            ds.signInWithGoogle(idToken)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
