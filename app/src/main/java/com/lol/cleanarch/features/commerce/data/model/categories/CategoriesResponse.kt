package com.lol.cleanarch.features.commerce.data.model.categories

import com.google.gson.annotations.SerializedName

data class CategoriesResponse(

    @field:SerializedName("metadata")
	val metadata: Metadata? = null,

    @field:SerializedName("data")
	val categoriesList: List<CategoryModel?>? = null,

    @field:SerializedName("results")
	val results: Int? = null
)