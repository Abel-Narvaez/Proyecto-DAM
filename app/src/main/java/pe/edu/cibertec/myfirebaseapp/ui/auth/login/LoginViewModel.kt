package pe.edu.cibertec.myfirebaseapp.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.data.repository.AuthRepositoryImpl
import pe.edu.cibertec.myfirebaseapp.domain.usecase.SignInWithGoogleUseCase

class LoginViewModel : ViewModel() {

    // (Sin DI por ahora) - Simple y funcional
    private val repo = AuthRepositoryImpl()
    private val signInUseCase = SignInWithGoogleUseCase(repo)

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState

    fun isLoggedIn(): Boolean = repo.isLoggedIn()

    fun signInWithGoogle(idToken: String) {
        _uiState.value = LoginUiState.Loading

        viewModelScope.launch {
            val result = signInUseCase(idToken)
            _uiState.value = result.fold(
                onSuccess = { LoginUiState.Success },
                onFailure = { LoginUiState.Error(it.message ?: "Error desconocido") }
            )
        }
    }

    fun reset() {
        _uiState.value = LoginUiState.Idle
    }
}
