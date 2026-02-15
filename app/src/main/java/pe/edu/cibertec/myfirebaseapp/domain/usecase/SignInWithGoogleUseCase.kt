package pe.edu.cibertec.myfirebaseapp.domain.usecase

import pe.edu.cibertec.myfirebaseapp.domain.repository.AuthRepository

class SignInWithGoogleUseCase(
    private val repo: AuthRepository
) {
    suspend operator fun invoke(idToken: String): Result<Unit> {
        return repo.signInWithGoogle(idToken)
    }
}
