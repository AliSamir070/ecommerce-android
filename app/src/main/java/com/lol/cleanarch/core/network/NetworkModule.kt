package com.lol.cleanarch.core.network

import com.lol.cleanarch.features.commerce.data.api.CommerceApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NetworkModule {
    fun provideOkHttpClient(): OkHttpClient {
        val loggerInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(loggerInterceptor)
            .build()
        return client
    }
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit{
        var retrofit = Retrofit.Builder()
            .baseUrl("ecommerce.routemisr.com")
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
        return retrofit
    }
    fun provideCommerceApiService(retrofit: Retrofit): CommerceApiService =
        retrofit.create(CommerceApiService::class.java)
}