package com.example.assignment_3.features.commerce.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment_3.R
import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.theme.AppTheme
import com.example.assignment_3.core.theme.AppTypo
import com.example.assignment_3.features.commerce.domain.entities.BANNERS_INDEX
import com.example.assignment_3.features.commerce.domain.entities.CATEGORIES_INDEX
import com.example.assignment_3.features.commerce.domain.entities.Category
import com.example.assignment_3.features.commerce.domain.entities.HomeSection
import com.example.assignment_3.features.commerce.domain.entities.Product
import com.example.assignment_3.features.commerce.presentation.home.sections_factory.BannersHomeFactoryImpl
import com.example.assignment_3.features.commerce.presentation.home.sections_factory.CategoriesHomeFactoryImpl
import com.example.assignment_3.features.commerce.presentation.home.sections_factory.ProductsHomeFactoryImpl

@Composable
fun HomeView(
    searchQuery: String,
    modifier: Modifier = Modifier,
    onViewAllCategories: () -> Unit = {},
    onCategoryClick: ((Category) -> Unit)? = null,
    onProductClick: ((String) -> Unit)? = null,
    onCartCountUpdated: ((Int) -> Unit)? = null,
    cartQuantities: Map<String, Int> = emptyMap(),
    onAddToCart: ((productId: String, unitPrice: Double) -> Unit)? = null,
    onUpdateCartQuantity: ((productId: String, count: Int) -> Unit)? = null,
    onRemoveFromCart: ((productId: String) -> Unit)? = null,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.stateFlow.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val resources = LocalResources.current

    LaunchedEffect(viewModel) {
        viewModel.doAction(HomeActions.SyncFavoritesAction)
    }

    LaunchedEffect(viewModel, onViewAllCategories, onCategoryClick, onProductClick, onCartCountUpdated) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                HomeUIEvents.NavigateToCategoriesEvent -> onViewAllCategories()
                is HomeUIEvents.NavigateToCategoryProductsEvent -> {
                    if (onCategoryClick != null) {
                        onCategoryClick(event.category)
                    } else {
                        snackbarHostState.currentSnackbarData?.dismiss()
                        snackbarHostState.showSnackbar(
                            message = resources.getString(R.string.home_category_coming_soon),
                        )
                    }
                }
                is HomeUIEvents.NavigateToProductDetailsEvent -> {
                    if (onProductClick != null) {
                        onProductClick(event.productId)
                    } else {
                        snackbarHostState.currentSnackbarData?.dismiss()
                        snackbarHostState.showSnackbar(
                            message = resources.getString(R.string.home_product_coming_soon),
                        )
                    }
                }
                is HomeUIEvents.ShowMessageEvent -> {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar(
                        message = resources.getString(event.messageResId),
                    )
                }
                is HomeUIEvents.ShowTextMessageEvent -> {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar(message = event.message)
                }
                is HomeUIEvents.CartCountUpdatedEvent -> {
                    onCartCountUpdated?.invoke(event.count)
                }
            }
        }
    }

    HomeContent(
        state = state,
        onAction = viewModel::doAction,
        snackbarHostState = snackbarHostState,
        cartQuantities = cartQuantities,
        onAddToCart = onAddToCart,
        onUpdateCartQuantity = onUpdateCartQuantity,
        onRemoveFromCart = onRemoveFromCart,
        modifier = modifier,
    )
}

@Composable
private fun HomeContent(
    state: HomeState,
    onAction: (HomeActions) -> Unit,
    snackbarHostState: SnackbarHostState,
    cartQuantities: Map<String, Int> = emptyMap(),
    onAddToCart: ((productId: String, unitPrice: Double) -> Unit)? = null,
    onUpdateCartQuantity: ((productId: String, count: Int) -> Unit)? = null,
    onRemoveFromCart: ((productId: String) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val bannersFactory = remember(onAction) {
        BannersHomeFactoryImpl(
            onBannerClick = { index -> onAction(HomeActions.ClickBannerAction(index)) },
            onRetryClick = { onAction(HomeActions.LoadHomeDataAction) },
        )
    }
    val categoriesFactory = remember(onAction) {
        CategoriesHomeFactoryImpl(
            onViewAllClick = { onAction(HomeActions.ViewAllCategoriesAction) },
            onCategoryClick = { category -> onAction(HomeActions.ClickCategoryAction(category)) },
            onRetryClick = { onAction(HomeActions.LoadHomeDataAction) },
        )
    }
    val productsFactory = remember(
        state.favoriteProductIds,
        cartQuantities,
        onAction,
        onAddToCart,
        onUpdateCartQuantity,
        onRemoveFromCart,
    ) {
        ProductsHomeFactoryImpl(
            favoriteProductIds = state.favoriteProductIds,
            cartQuantities = cartQuantities,
            onProductClick = { product -> onAction(HomeActions.ClickProductAction(product)) },
            onFavoriteClick = { product -> onAction(HomeActions.ToggleFavoriteAction(product)) },
            onAddToCartClick = { product ->
                if (onAddToCart != null) {
                    onAddToCart(product.id, product.activePrice())
                } else {
                    onAction(HomeActions.AddToCartAction(product))
                }
            },
            onIncrementCartClick = { product ->
                val currentQty = cartQuantities[product.id] ?: 0
                if (onUpdateCartQuantity != null && currentQty > 0) {
                    onUpdateCartQuantity(product.id, currentQty + 1)
                } else if (onAddToCart != null) {
                    onAddToCart(product.id, product.activePrice())
                } else {
                    onAction(HomeActions.AddToCartAction(product))
                }
            },
            onDecrementCartClick = { product ->
                val currentQty = cartQuantities[product.id] ?: 0
                if (onUpdateCartQuantity != null && currentQty > 1) {
                    onUpdateCartQuantity(product.id, currentQty - 1)
                }
            },
            onRemoveFromCartClick = { product ->
                onRemoveFromCart?.invoke(product.id)
            },
            onRetryClick = { onAction(HomeActions.LoadHomeDataAction) },
        )
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("home_sections_list"),
            contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            itemsIndexed(
                items = state.sections,
                key = { index, section ->
                    when (val data = section.data) {
                        is HomeSection.BannersSection -> "banners_$index"
                        is HomeSection.CategoriesSection -> "categories_$index"
                        is HomeSection.ProductsSection -> "products_${data.title}_$index"
                        null -> "slot_$index"
                    }
                },
            ) { index, section ->
                when (section.data) {
                    is HomeSection.BannersSection -> bannersFactory.BuildUI(section)
                    is HomeSection.CategoriesSection -> categoriesFactory.BuildUI(section)
                    is HomeSection.ProductsSection -> productsFactory.BuildUI(section)
                    null -> when (index) {
                        BANNERS_INDEX -> bannersFactory.BuildUI(section)
                        CATEGORIES_INDEX -> categoriesFactory.BuildUI(section)
                        else -> productsFactory.BuildUI(section)
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 8.dp),
        )
    }
}

private fun Product.activePrice(): Double =
    if (priceAfterDiscount > 0.0 && priceAfterDiscount < price) priceAfterDiscount else price

@Preview(showBackground = true)
@Composable
private fun HomeViewLoadingPreview() {
    MaterialTheme(
        colorScheme = AppTheme.ColorScheme,
        typography = AppTypo(),
        shapes = AppTheme.shapes,
    ) {
        HomeContent(
            state = HomeState(
                sections = listOf(
                    Resources.Loading<HomeSection.BannersSection>(),
                    Resources.Loading<HomeSection.CategoriesSection>(),
                    Resources.Loading<HomeSection.ProductsSection>(),
                ),
            ),
            onAction = {},
            snackbarHostState = remember { SnackbarHostState() },
        )
    }
}
