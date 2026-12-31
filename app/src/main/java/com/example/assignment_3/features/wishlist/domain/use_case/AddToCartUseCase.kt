package com.example.assignment_3.features.wishlist.domain.use_case

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.wishlist.domain.repo.WishlistRepo
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(
    private val repo: WishlistRepo
) {
    suspend operator fun invoke(productId: String): Results<Int> =
        repo.addToCart(productId)
}
