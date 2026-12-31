package com.example.assignment_3.features.wishlist.presentation

import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.features.wishlist.domain.entities.WishlistProduct

data class WishlistState(
    val products: Resources<List<WishlistProduct>> = Resources.Initial(),
    val searchQuery: String = "",
    val cartCount: Int = 0
)

sealed interface WishlistActions {
    object LoadWishlist : WishlistActions
    data class ChangeSearchQuery(val query: String) : WishlistActions
    data class RemoveFromWishlist(val productId: String) : WishlistActions
    data class AddToCart(val productId: String) : WishlistActions
}

sealed interface WishlistUIEvents {
    data class ShowMessage(val message: String) : WishlistUIEvents
    data class CartCountUpdated(val count: Int) : WishlistUIEvents
}
