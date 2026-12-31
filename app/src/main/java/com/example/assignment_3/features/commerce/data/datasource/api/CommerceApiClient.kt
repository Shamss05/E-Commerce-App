package com.example.assignment_3.features.commerce.data.datasource.api

import com.example.assignment_3.features.commerce.data.models.CategoriesResponse
import com.example.assignment_3.features.commerce.data.models.ProductsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CommerceApiClient {
    @GET("/api/v1/categories")
    suspend fun getCategories(): CategoriesResponse

    @GET("/api/v1/products")
    suspend fun getProducts(
        @Query("category[in]") categoryId: String? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
    ): ProductsResponse
}
