package com.example.assignment_3.features.commerce.presentation.home

import androidx.annotation.StringRes
import com.example.assignment_3.features.commerce.domain.entities.Category
import com.example.assignment_3.features.commerce.domain.entities.Product

sealed interface HomeActions {
    data object LoadHomeDataAction : HomeActions
    data object SyncFavoritesAction : HomeActions
    data object ViewAllCategoriesAction : HomeActions
    data class ClickBannerAction(val index: Int) : HomeActions
    data class ClickCategoryAction(val category: Category) : HomeActions
    data class ClickProductAction(val product: Product) : HomeActions
    data class ToggleFavoriteAction(val product: Product) : HomeActions
    data class AddToCartAction(val product: Product) : HomeActions
}

sealed interface HomeUIEvents {
    data object NavigateToCategoriesEvent : HomeUIEvents
    data class NavigateToCategoryProductsEvent(val category: Category) : HomeUIEvents
    data class NavigateToProductDetailsEvent(val productId: String) : HomeUIEvents
    data class ShowMessageEvent(@param:StringRes val messageResId: Int) : HomeUIEvents
    data class ShowTextMessageEvent(val message: String) : HomeUIEvents
    data class CartCountUpdatedEvent(val count: Int) : HomeUIEvents
}
