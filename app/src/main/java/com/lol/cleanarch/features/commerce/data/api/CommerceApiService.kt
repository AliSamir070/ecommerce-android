package com.lol.cleanarch.features.commerce.data.api

import com.lol.cleanarch.features.commerce.data.model.categories.CategoriesResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CommerceApiService {
    @GET("/api/v1/categories")
    suspend fun getCategories(): CategoriesResponse
    @GET("/api/v1/brands")
    suspend fun getBrands(): CategoriesResponse
}