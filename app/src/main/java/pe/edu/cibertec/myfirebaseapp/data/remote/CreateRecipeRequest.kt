package pe.edu.cibertec.myfirebaseapp.data.remote

data class CreateRecipeRequest(
    val title: String,
    val description: String,
    val visibility: String = "private",
    val createdAt: Long = System.currentTimeMillis() / 1000
)
