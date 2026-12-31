package com.example.assignment_3.features.wishlist.data.mapper

import com.example.assignment_3.features.wishlist.data.models.WishlistProductDto
import com.example.assignment_3.features.wishlist.domain.entities.WishlistProduct

fun WishlistProductDto.toWishlistProduct(): WishlistProduct = WishlistProduct(
    id = id ?: mongoId.orEmpty(),
    title = title.orEmpty(),
    imageCover = imageCover.orEmpty(),
    price = price?.toInt() ?: 0,
    priceAfterDiscount = priceAfterDiscount?.toInt(),
    brandName = brand?.name.orEmpty(),
    categoryName = category?.name.orEmpty(),
    ratingsAverage = ratingsAverage ?: 0.0
)
