package pe.edu.cibertec.myfirebaseapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LogoutResponse(
    @SerializedName("ok") val ok: Boolean,
    @SerializedName("error") val error: String? = null
)
