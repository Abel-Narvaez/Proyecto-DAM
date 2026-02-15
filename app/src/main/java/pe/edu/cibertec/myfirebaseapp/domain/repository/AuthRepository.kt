package pe.edu.cibertec.myfirebaseapp.domain.repository

interface AuthRepository {
    suspend fun signInWithGoogle(idToken: String): Result<Unit>
    fun isLoggedIn(): Boolean
}
