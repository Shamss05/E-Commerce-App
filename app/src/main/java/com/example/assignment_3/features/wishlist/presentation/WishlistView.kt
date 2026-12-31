package com.example.assignment_3.features.wishlist.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.assignment_3.R
import com.example.assignment_3.core.base.Status
import com.example.assignment_3.core.composables.VerticalSpacing
import com.example.assignment_3.core.theme.AppColors
import com.example.assignment_3.core.theme.AppTheme
import com.example.assignment_3.core.theme.AppTypo
import com.example.assignment_3.features.wishlist.presentation.composables.WishlistItemCard

@Composable
fun WishlistView(
    searchQuery: String,
    modifier: Modifier = Modifier,
    onCartCountUpdated: ((Int) -> Unit)? = null,
    viewModel: WishlistViewModel = hiltViewModel()
) {
    val state by viewModel.stateFlow.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(searchQuery) { viewModel.doAction(WishlistActions.ChangeSearchQuery(searchQuery)) }
    LaunchedEffect(Unit) {
        viewModel.doAction(WishlistActions.LoadWishlist)
        viewModel.uiEvents.collect { event ->
            when (event) {
                is WishlistUIEvents.ShowMessage -> {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar(event.message)
                }
                is WishlistUIEvents.CartCountUpdated -> {
                    onCartCountUpdated?.invoke(event.count)
                }
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        when (state.products.status) {
            Status.INITIAL, Status.LOADING -> {
                CircularProgressIndicator(
                    color = AppColors.MAIN,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            Status.ERROR -> {
                WishlistErrorState(
                    message = state.products.error?.message ?: "Something went wrong",
                    onRetry = { viewModel.doAction(WishlistActions.LoadWishlist) },
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            Status.SUCCESS -> {
                val allItems = state.products.data ?: emptyList()
                val query = state.searchQuery.trim()
                val items = if (query.isEmpty()) {
                    allItems
                } else {
                    allItems.filter {
                        it.title.contains(query, ignoreCase = true) ||
                            it.brandName.contains(query, ignoreCase = true) ||
                            it.categoryName.contains(query, ignoreCase = true)
                    }
                }
                if (items.isEmpty()) {
                    WishlistEmptyState(
                        isSearching = query.isNotEmpty(),
                        modifier = Modifier.align(Alignment.Center)
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(
                            items = items,
                            key = { it.id }
                        ) { product ->
                            WishlistItemCard(
                                product = product,
                                onRemoveClick = { viewModel.doAction(WishlistActions.RemoveFromWishlist(product.id)) },
                                onAddToCartClick = { viewModel.doAction(WishlistActions.AddToCart(product.id)) }
                            )
                        }
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun WishlistEmptyState(
    isSearching: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.FavoriteBorder,
            contentDescription = null,
            tint = AppColors.MAIN.copy(alpha = 0.6f),
            modifier = Modifier.size(64.dp)
        )
        16.VerticalSpacing()
        Text(
            text = stringResource(if (isSearching) R.string.wishlist_no_results else R.string.wishlist_empty_title),
            style = AppTypo().titleLarge,
            color = AppColors.TEXT,
            textAlign = TextAlign.Center
        )
        if (!isSearching) {
            8.VerticalSpacing()
            Text(
                text = stringResource(R.string.wishlist_empty_subtitle),
                style = AppTypo().bodyMedium,
                color = AppColors.DESCRIPTION,
                textAlign = TextAlign.Center
            )
            20.VerticalSpacing()
        }
    }
}

@Composable
private fun WishlistErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.ErrorOutline,
            contentDescription = null,
            tint = AppColors.ERROR,
            modifier = Modifier.size(56.dp)
        )
        12.VerticalSpacing()
        Text(
            text = message,
            style = AppTypo().bodyLarge,
            color = AppColors.TEXT,
            textAlign = TextAlign.Center
        )
        16.VerticalSpacing()
        Button(
            onClick = onRetry,
            shape = AppTheme.shapes.large,
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.MAIN,
                contentColor = AppColors.WHITE
            )
        ) {
            Text(text = stringResource(R.string.wishlist_retry))
        }
    }
}
