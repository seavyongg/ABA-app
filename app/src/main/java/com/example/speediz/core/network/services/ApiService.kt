package com.example.speediz.core.network.services

import android.content.Context
import com.example.speediz.BuildConfig
import com.example.speediz.core.data.CategoriesResponse
import com.example.speediz.core.data.MealsResponse
import com.example.speediz.core.network.interceptor.NetworkConnectionInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Headers

interface ApiService {

    @Headers("X-DB-NAME:09835524-96b3-4d2b-84c2-4d280bf026e1")
    @GET("categories")
    suspend fun getCategories(): Response<List<CategoriesResponse>>

    @Headers("X-DB-NAME:09835524-96b3-4d2b-84c2-4d280bf026e1")
    @GET("meals")
    suspend fun getMeals(): Response<List<MealsResponse>>
    companion object {
        val baseUrl = BuildConfig.API_BASE_URL
        operator fun invoke(
            context: Context,
            networkConnectionInterceptor: NetworkConnectionInterceptor
        ) : ApiService {
            val okHttpClient = okhttp3.OkHttpClient.Builder()
                .build()
            val gson = com.google.gson.GsonBuilder()
                .setLenient()
                .create()
            return Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(baseUrl) // Replace with your API base URL
                .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create(gson))
                .build()
                .create(ApiService::class.java)
        }
    }
}