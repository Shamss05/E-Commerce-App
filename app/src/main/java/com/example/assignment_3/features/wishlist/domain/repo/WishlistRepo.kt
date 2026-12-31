package com.example.assignment_3.features.wishlist.domain.repo

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.wishlist.domain.entities.WishlistProduct

interface WishlistRepo {
    suspend fun getWishlist(): Results<List<WishlistProduct>>
    suspend fun addToWishlist(productId: String): Results<String>
    suspend fun removeFromWishlist(productId: String): Results<String>
    suspend fun addToCart(productId: String): Results<Int>
}
