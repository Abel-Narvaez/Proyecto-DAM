package pe.edu.cibertec.myfirebaseapp.ui.home

import pe.edu.cibertec.myfirebaseapp.ui.home.model.RecipeUiModel

data class HomeUiState(
    val items: List<RecipeUiModel> = emptyList(),
    val error: String? = null
)
