package pe.edu.cibertec.myfirebaseapp.data.remote

data class RegisterResponse(
    val ok: Boolean,
    val error: String? = null,
    val detail: String? = null
)
