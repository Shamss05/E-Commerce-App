package com.example.assignment_3.features.wishlist.data.datasource.api

import com.example.assignment_3.features.wishlist.data.models.AddToCartResponseDto
import com.example.assignment_3.features.wishlist.data.models.ProductIdRequestDto
import com.example.assignment_3.features.wishlist.data.models.WishlistMutationResponseDto
import com.example.assignment_3.features.wishlist.data.models.WishlistResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface WishlistApiClient {
    @GET("/api/v1/wishlist")
    suspend fun getWishlist(): WishlistResponseDto

    @POST("/api/v1/wishlist")
    suspend fun addToWishlist(@Body request: ProductIdRequestDto): WishlistMutationResponseDto

    @DELETE("/api/v1/wishlist/{productId}")
    suspend fun removeFromWishlist(@Path("productId") productId: String): WishlistMutationResponseDto

    @POST("/api/v1/cart")
    suspend fun addToCart(@Body request: ProductIdRequestDto): AddToCartResponseDto
}
