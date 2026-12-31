package com.example.assignment_3.features.commerce.presentation.home

import androidx.lifecycle.viewModelScope
import com.example.assignment_3.R
import com.example.assignment_3.core.base.BaseViewModel
import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.commerce.domain.entities.HomeSection
import com.example.assignment_3.features.commerce.domain.use_case.GetHomeDataUseCase
import com.example.assignment_3.features.wishlist.domain.use_case.AddToCartUseCase
import com.example.assignment_3.features.wishlist.domain.use_case.AddToWishlistUseCase
import com.example.assignment_3.features.wishlist.domain.use_case.GetWishlistUseCase
import com.example.assignment_3.features.wishlist.domain.use_case.RemoveFromWishlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val useCase: GetHomeDataUseCase,
    private val getWishlistUseCase: GetWishlistUseCase,
    private val addToWishlistUseCase: AddToWishlistUseCase,
    private val removeFromWishlistUseCase: RemoveFromWishlistUseCase,
    private val addToCartUseCase: AddToCartUseCase,
) : BaseViewModel<HomeState, HomeActions, HomeUIEvents>() {

    init {
        getHomeData()
    }

    override fun createState(): HomeState = HomeState()

    override fun doAction(action: HomeActions) {
        when (action) {
            HomeActions.LoadHomeDataAction -> getHomeData()
            HomeActions.SyncFavoritesAction -> syncFavorites()
            HomeActions.ViewAllCategoriesAction -> {
                emitEvent(HomeUIEvents.NavigateToCategoriesEvent)
            }
            is HomeActions.ClickBannerAction -> {
                emitEvent(HomeUIEvents.ShowMessageEvent(R.string.home_banner_coming_soon))
            }
            is HomeActions.ClickCategoryAction -> {
                emitEvent(HomeUIEvents.NavigateToCategoryProductsEvent(action.category))
            }
            is HomeActions.ClickProductAction -> {
                emitEvent(HomeUIEvents.NavigateToProductDetailsEvent(action.product.id))
            }
            is HomeActions.ToggleFavoriteAction -> toggleFavorite(action.product.id)
            is HomeActions.AddToCartAction -> addToCart(action.product.id)
        }
    }

    private fun getHomeData() {
        if (state.value.isLoading) return
        viewModelScope.launch(Dispatchers.IO) {
            state.update {
                it.copy(
                    isLoading = true,
                    sections = listOf(
                        Resources.Loading<HomeSection.BannersSection>(),
                        Resources.Loading<HomeSection.CategoriesSection>(),
                        Resources.Loading<HomeSection.ProductsSection>(),
                    ),
                )
            }
            val results = useCase.getData()
            val sections = results.map { section ->
                when (section) {
                    is Results.Fail<HomeSection> -> Resources.Error(section.error)
                    is Results.Success<HomeSection> -> Resources.Success(section.data)
                }
            }
            val favoriteIds = when (val wishlist = getWishlistUseCase()) {
                is Results.Success -> wishlist.data.orEmpty().map { it.id }.toSet()
                is Results.Fail -> state.value.favoriteProductIds
            }
            state.update {
                it.copy(
                    isLoading = false,
                    sections = sections,
                    favoriteProductIds = favoriteIds,
                )
            }
        }
    }

    private fun syncFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            when (val wishlist = getWishlistUseCase()) {
                is Results.Success -> {
                    val ids = wishlist.data.orEmpty().map { it.id }.toSet()
                    state.update { it.copy(favoriteProductIds = ids) }
                }
                is Results.Fail -> Unit
            }
        }
    }

    private fun toggleFavorite(productId: String) {
        val wasFavorite = productId in state.value.favoriteProductIds
        state.update { current ->
            val updated = if (wasFavorite) {
                current.favoriteProductIds - productId
            } else {
                current.favoriteProductIds + productId
            }
            current.copy(favoriteProductIds = updated)
        }

        viewModelScope.launch(Dispatchers.IO) {
            val result = if (wasFavorite) {
                removeFromWishlistUseCase(productId)
            } else {
                addToWishlistUseCase(productId)
            }

            when (result) {
                is Results.Fail -> {
                    state.update { current ->
                        val reverted = if (wasFavorite) {
                            current.favoriteProductIds + productId
                        } else {
                            current.favoriteProductIds - productId
                        }
                        current.copy(favoriteProductIds = reverted)
                    }
                    emitEvent(HomeUIEvents.ShowTextMessageEvent(result.error.message))
                }

                is Results.Success -> {
                    emitEvent(
                        HomeUIEvents.ShowTextMessageEvent(
                            result.data ?: if (wasFavorite) "Removed from wishlist" else "Added to wishlist"
                        )
                    )
                }
            }
        }
    }

    private fun addToCart(productId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = addToCartUseCase(productId)) {
                is Results.Fail -> {
                    emitEvent(HomeUIEvents.ShowTextMessageEvent(result.error.message))
                }

                is Results.Success -> {
                    result.data?.let { count ->
                        emitEvent(HomeUIEvents.CartCountUpdatedEvent(count))
                    }
                    emitEvent(HomeUIEvents.ShowTextMessageEvent("Product added to cart"))
                }
            }
        }
    }
}
