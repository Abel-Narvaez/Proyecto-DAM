// pe.edu.cibertec.myfirebaseapp.data.remote.ApiService
package pe.edu.cibertec.myfirebaseapp.data.remote

import pe.edu.cibertec.myfirebaseapp.data.remote.dto.LogoutResponse
import pe.edu.cibertec.myfirebaseapp.data.remote.dto.RecipesListResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("auth_logout")
    suspend fun logout(): LogoutResponse

    @POST("auth_register")
    suspend fun register(
        @Body body: RegisterRequest
    ): RegisterResponse


    @POST("auth_login")
    suspend fun login(
        @Body body: LoginRequest
    ): LoginResponse


    // =========================
    // RECIPES
    // =========================

    @POST("recipes_create")
    suspend fun createRecipe(
        @Body body: CreateRecipeRequest
    ): CreateRecipeResponse


        // ✅ TU ENDPOINT PROTEGIDO POR TOKEN
        @GET("recipes_list")
        suspend fun getMyRecipes(): RecipesListResponseDto
}
