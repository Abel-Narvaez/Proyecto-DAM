package pe.edu.cibertec.myfirebaseapp.ui.home.mis

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import pe.edu.cibertec.myfirebaseapp.data.remote.RetrofitClient

data class MisRecetasUiState(
    val loading: Boolean = false,
    val items: List<RecipeUi> = emptyList(),
    val error: String? = null
)

class MisRecetasViewModel : ViewModel() {

    private val _state = MutableLiveData(MisRecetasUiState())
    val state: LiveData<MisRecetasUiState> = _state

    fun loadMyRecipes() {
        _state.value = MisRecetasUiState(loading = true)

        viewModelScope.launch {
            try {
                val res = RetrofitClient.api.getMyRecipes()

                if (!res.ok) {
                    _state.value = MisRecetasUiState(
                        loading = false,
                        items = emptyList(),
                        error = "No autorizado"
                    )
                    return@launch
                }

                val list = (res.items ?: emptyList()).map {
                    RecipeUi(
                        id = it.id,
                        title = it.title,
                        description = it.description
                    )
                }

                _state.value = MisRecetasUiState(
                    loading = false,
                    items = list,
                    error = null
                )

            } catch (e: Exception) {
                _state.value = MisRecetasUiState(
                    loading = false,
                    items = emptyList(),
                    error = e.message ?: "Error cargando recetas"
                )
            }
        }
    }
}
