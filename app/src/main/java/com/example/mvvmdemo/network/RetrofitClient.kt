package com.example.mvvmdemo.network

import com.example.mvvmdemo.MVVMDemoApp
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
//    private const val BASE_URL = "https://api.e-driveenergy.com/api/"
    private const val BASE_URL = "http://api.chouflicar.appshub.work/api/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val httpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .addInterceptor { chain ->
//            val langCode = MVVMDemoApp.preferenceManager.getLanguageCode()

            val request = chain.request().newBuilder()
                // .addHeader("Authorization", "Bearer YOUR_API_KEY") // Token
                .addHeader("code", Pref.getStringValue(Pref.PREF_LANGUAGE_CODE, ""))
                .addHeader("x-app-secret", "RkGe5rPmf6ZBY2qTs9y")
//
                .build()
            chain.proceed(request)
        }
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(httpClient)
            .build()
            .create(ApiService::class.java)
    }
}
