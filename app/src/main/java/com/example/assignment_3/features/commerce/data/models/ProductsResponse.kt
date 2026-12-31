package com.example.assignment_3.features.commerce.data.models

import com.google.gson.annotations.SerializedName

data class ProductsResponse(
    @SerializedName("data")
    val data: List<Data?>?,
    @SerializedName("metadata")
    val metadata: Metadata?,
    @SerializedName("results")
    val results: Int?
) {
    data class Data(
        @SerializedName("brand")
        val brand: Brand?,
        @SerializedName("category")
        val category: Category?,
        @SerializedName("description")
        val description: String?,
        @SerializedName("id")
        val id: String?,
        @SerializedName("imageCover")
        val imageCover: String?,
        @SerializedName("images")
        val images: List<String?>?,
        @SerializedName("price")
        val price: Int?,
        @SerializedName("priceAfterDiscount")
        val priceAfterDiscount: Int?,
        @SerializedName("quantity")
        val quantity: Int?,
        @SerializedName("ratingsAverage")
        val ratingsAverage: Double?,
        @SerializedName("ratingsQuantity")
        val ratingsQuantity: Int?,
        @SerializedName("sold")
        val sold: Int?,
        @SerializedName("title")
        val title: String?,
    ) {
        data class Brand(
            @SerializedName("_id")
            val id: String?,
            @SerializedName("image")
            val image: String?,
            @SerializedName("name")
            val name: String?,
            @SerializedName("slug")
            val slug: String?
        )

        data class Category(
            @SerializedName("_id")
            val id: String?,
            @SerializedName("image")
            val image: String?,
            @SerializedName("name")
            val name: String?,
            @SerializedName("slug")
            val slug: String?
        )
    }

    data class Metadata(
        @SerializedName("currentPage")
        val currentPage: Int?,
        @SerializedName("limit")
        val limit: Int?,
        @SerializedName("nextPage")
        val nextPage: Int?,
        @SerializedName("numberOfPages")
        val numberOfPages: Int?
    )
}
