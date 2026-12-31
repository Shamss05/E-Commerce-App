package com.example.assignment_3.features.wishlist.domain.entities

data class WishlistProduct(
    val id: String,
    val title: String,
    val imageCover: String,
    val price: Int,
    val priceAfterDiscount: Int?,
    val brandName: String,
    val categoryName: String,
    val ratingsAverage: Double
) {
    val displayPrice: Int
        get() = priceAfterDiscount ?: price

    val oldPrice: Int?
        get() = if (priceAfterDiscount != null && priceAfterDiscount < price) price else null

    val subtitleLabel: String
        get() = brandName.ifBlank { categoryName }
}
