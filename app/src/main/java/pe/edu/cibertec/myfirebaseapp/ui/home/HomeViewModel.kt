package pe.edu.cibertec.myfirebaseapp.ui.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import pe.edu.cibertec.myfirebaseapp.ui.home.model.RecipeUiModel

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    private var pendingContinue: String? = null

    init {
        // Datos fake (luego Firebase)
        _uiState.value = HomeUiState(
            items = listOf(
                RecipeUiModel("1", "Lomo Saltado", "Receta clásica peruana"),
                RecipeUiModel("2", "Ají de Gallina", "Paso a paso")
            )
        )
    }

    fun isLoggedIn(): Boolean {
        // luego FirebaseAuth.getInstance().currentUser != null
        return false
    }

    fun setPendingContinue(id: String) {
        pendingContinue = id
    }

    fun consumePendingContinue(): String? {
        val value = pendingContinue
        pendingContinue = null
        return value
    }
}
