package com.lol.cleanarch.features.commerce.data.api

import retrofit2.http.GET
import retrofit2.http.Path

interface CommerceApiService {
    @GET("/categories")
    fun getCategories()
    @GET("/categories/{id}")
    fun getSpecificCategory(@Path("id") categoryId:String)
    @GET("/brands")
    fun getBrands()
}