package com.example.assignment_3.features.wishlist.data.models

import com.google.gson.annotations.SerializedName

data class WishlistResponseDto(
    @SerializedName("status")
    val status: String?,
    @SerializedName("count")
    val count: Int?,
    @SerializedName("data")
    val data: List<WishlistProductDto>?
)

data class WishlistProductDto(
    @SerializedName("_id")
    val mongoId: String?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("title")
    val title: String?,
    @SerializedName("imageCover")
    val imageCover: String?,
    @SerializedName("price")
    val price: Double?,
    @SerializedName("priceAfterDiscount")
    val priceAfterDiscount: Double?,
    @SerializedName("ratingsAverage")
    val ratingsAverage: Double?,
    @SerializedName("brand")
    val brand: NamedRefDto?,
    @SerializedName("category")
    val category: NamedRefDto?
) {
    data class NamedRefDto(
        @SerializedName("_id")
        val id: String?,
        @SerializedName("name")
        val name: String?
    )
}

data class ProductIdRequestDto(
    @SerializedName("productId")
    val productId: String
)

data class WishlistMutationResponseDto(
    @SerializedName("status")
    val status: String?,
    @SerializedName("message")
    val message: String?,
    @SerializedName("data")
    val data: List<String>?
)

data class AddToCartResponseDto(
    @SerializedName("status")
    val status: String?,
    @SerializedName("message")
    val message: String?,
    @SerializedName("numOfCartItems")
    val numOfCartItems: Int?
)
