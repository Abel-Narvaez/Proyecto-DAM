package pe.edu.cibertec.myfirebaseapp.data.remote

data class LoginResponse(
    val ok: Boolean,
    val token: String? = null,
    val expiresAt: Long? = null,
    val error: String? = null
)
