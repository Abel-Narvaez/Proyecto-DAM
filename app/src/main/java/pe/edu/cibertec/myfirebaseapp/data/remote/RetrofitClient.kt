package pe.edu.cibertec.myfirebaseapp.data.remote

import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import pe.edu.cibertec.myfirebaseapp.data.local.SessionManager

object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2/recetario_api/"

    private lateinit var apiService: ApiService

    fun init(context: Context) {

        val okHttp = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val session = SessionManager(context.applicationContext)
                val token = session.getToken()

                val request = if (!token.isNullOrBlank()) {
                    chain.request().newBuilder()
                        .addHeader("Authorization", "Bearer $token")
                        .build()
                } else {
                    chain.request()
                }

                chain.proceed(request)
            }
            .build()

        apiService = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    val api: ApiService
        get() = apiService
}
