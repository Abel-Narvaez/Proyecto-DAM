package pe.edu.cibertec.myfirebaseapp.core.utils

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

object AuthManager {

    private val auth: FirebaseAuth by lazy {
        FirebaseAuth.getInstance()
    }

    /** 🔐 ¿Hay sesión activa? */
    fun isLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    /** 👤 Usuario actual (si existe) */
    fun currentUser(): FirebaseUser? {
        return auth.currentUser
    }

    /** 📧 Email del usuario */
    fun currentUserEmail(): String? {
        return auth.currentUser?.email
    }

    /** 🚪 Logout */
    fun logout() {
        auth.signOut()
    }
}
