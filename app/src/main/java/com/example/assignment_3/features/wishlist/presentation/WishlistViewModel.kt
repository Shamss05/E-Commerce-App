package com.example.assignment_3.features.wishlist.presentation

import androidx.lifecycle.viewModelScope
import com.example.assignment_3.core.base.BaseViewModel
import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.wishlist.domain.use_case.AddToCartUseCase
import com.example.assignment_3.features.wishlist.domain.use_case.GetWishlistUseCase
import com.example.assignment_3.features.wishlist.domain.use_case.RemoveFromWishlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WishlistViewModel @Inject constructor(
    private val getWishlistUseCase: GetWishlistUseCase,
    private val removeFromWishlistUseCase: RemoveFromWishlistUseCase,
    private val addToCartUseCase: AddToCartUseCase
) : BaseViewModel<WishlistState, WishlistActions, WishlistUIEvents>() {

    init { loadWishlist() }

    override fun createState(): WishlistState = WishlistState()
    override fun doAction(action: WishlistActions) {
        when (action) {
            WishlistActions.LoadWishlist -> loadWishlist()
            is WishlistActions.ChangeSearchQuery -> {
                state.update { it.copy(searchQuery = action.query) }
            }
            is WishlistActions.RemoveFromWishlist -> removeFromWishlist(action.productId)
            is WishlistActions.AddToCart -> addToCart(action.productId)
        }
    }

    private fun loadWishlist() {
        viewModelScope.launch(Dispatchers.IO) {
            state.update { it.copy(products = Resources.Loading()) }
            when (val result = getWishlistUseCase()) {
                is Results.Fail -> { state.update { it.copy(products = Resources.Error(result.error)) } }
                is Results.Success -> { state.update { it.copy(products = Resources.Success(result.data ?: emptyList())) } }
            }
        }
    }

    private fun removeFromWishlist(productId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = removeFromWishlistUseCase(productId)) {
                is Results.Fail -> { emitEvent(WishlistUIEvents.ShowMessage(result.error.message)) }
                is Results.Success -> {
                    val updatedList = state.value.products.data?.filter { it.id != productId } ?: emptyList()
                    state.update { it.copy(products = Resources.Success(updatedList)) }
                    emitEvent(WishlistUIEvents.ShowMessage(result.data ?: "Removed from wishlist"))
                }
            }
        }
    }

    private fun addToCart(productId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = addToCartUseCase(productId)) {
                is Results.Fail -> { emitEvent(WishlistUIEvents.ShowMessage(result.error.message)) }
                is Results.Success -> {
                    val newCount = result.data ?: (state.value.cartCount + 1)
                    state.update { it.copy(cartCount = newCount) }
                    emitEvent(WishlistUIEvents.CartCountUpdated(newCount))
                    emitEvent(WishlistUIEvents.ShowMessage("Product added to cart"))
                }
            }
        }
    }
}
