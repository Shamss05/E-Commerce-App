package com.example.assignment_3.features.wishlist.domain.use_case

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.wishlist.domain.entities.WishlistProduct
import com.example.assignment_3.features.wishlist.domain.repo.WishlistRepo
import javax.inject.Inject

class GetWishlistUseCase @Inject constructor(
    private val repo: WishlistRepo
) {
    suspend operator fun invoke(): Results<List<WishlistProduct>> = repo.getWishlist()
}
