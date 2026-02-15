package pe.edu.cibertec.myfirebaseapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RecipesListResponseDto(
    @SerializedName("ok")
    val ok: Boolean,

    @SerializedName("items")
    val items: List<RecipeDto>?
)

data class RecipeDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("visibility")
    val visibility: String?,

    @SerializedName("created_at")
    val createdAt: String?
)
