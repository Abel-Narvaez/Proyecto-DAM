package pe.edu.cibertec.myfirebaseapp.data.remote

import android.content.Context
import okhttp3.Interceptor
import okhttp3.Response
import pe.edu.cibertec.myfirebaseapp.data.local.SessionManager

class AuthInterceptor(
    private val context: Context
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val session = SessionManager(context)
        val token = session.getToken()

        val req = if (!token.isNullOrBlank()) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }

        return chain.proceed(req)
    }
}
