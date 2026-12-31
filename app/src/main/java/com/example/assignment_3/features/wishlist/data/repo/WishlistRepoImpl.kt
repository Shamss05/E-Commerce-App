package com.example.assignment_3.features.wishlist.data.repo

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.core.network.safeCall
import com.example.assignment_3.features.wishlist.data.datasource.api.WishlistApiClient
import com.example.assignment_3.features.wishlist.data.mapper.toWishlistProduct
import com.example.assignment_3.features.wishlist.data.models.ProductIdRequestDto
import com.example.assignment_3.features.wishlist.domain.entities.WishlistProduct
import com.example.assignment_3.features.wishlist.domain.repo.WishlistRepo
import javax.inject.Inject

class WishlistRepoImpl @Inject constructor(
    private val wishlistApiClient: WishlistApiClient
) : WishlistRepo {

    override suspend fun getWishlist(): Results<List<WishlistProduct>> = safeCall {
        val response = wishlistApiClient.getWishlist()
        val products = response.data.orEmpty().map { it.toWishlistProduct() }
        Results.Success(products)
    }

    override suspend fun addToWishlist(productId: String): Results<String> = safeCall {
        val response = wishlistApiClient.addToWishlist(ProductIdRequestDto(productId))
        Results.Success(response.message ?: "Added to wishlist")
    }

    override suspend fun removeFromWishlist(productId: String): Results<String> = safeCall {
        val response = wishlistApiClient.removeFromWishlist(productId)
        Results.Success(response.message ?: "Removed from wishlist")
    }

    override suspend fun addToCart(productId: String): Results<Int> = safeCall {
        val response = wishlistApiClient.addToCart(ProductIdRequestDto(productId))
        Results.Success(response.numOfCartItems ?: 1)
    }
}
