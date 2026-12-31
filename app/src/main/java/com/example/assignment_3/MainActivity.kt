package com.example.assignment_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.assignment_3.core.composables.RouteBottomNavBar
import com.example.assignment_3.core.composables.RouteBrandHeader
import com.example.assignment_3.core.theme.AppColors
import com.example.assignment_3.core.theme.AppTheme
import com.example.assignment_3.core.theme.AppTypo
import com.example.assignment_3.features.auth.domain.repo.AuthRepo
import com.example.assignment_3.features.auth.presentation.login.LoginView
import com.example.assignment_3.features.auth.presentation.register.RegisterView
import com.example.assignment_3.features.commerce.presentation.home.HomeView
import com.example.assignment_3.features.commerce.presentation.main.HomeTab
import com.example.assignment_3.features.wishlist.presentation.WishlistView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

private enum class AppScreen {
    LOADING,
    LOGIN,
    REGISTER,
    MAIN
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var authRepo: AuthRepo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RouteEcommerceApp(authRepo = authRepo)
        }
    }
}

@Composable
private fun RouteEcommerceApp(authRepo: AuthRepo) {
    var currentScreen by remember { mutableStateOf(AppScreen.LOADING) }

    LaunchedEffect(Unit) {
        val savedToken = authRepo.getToken()
        currentScreen = if (savedToken.isNullOrBlank()) {
            AppScreen.LOGIN
        } else {
            AppScreen.MAIN
        }
    }

    MaterialTheme(
        colorScheme = AppTheme.ColorScheme,
        typography = AppTypo(),
        shapes = AppTheme.shapes
    ) {
        when (currentScreen) {
            AppScreen.LOADING -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = AppColors.MAIN)
                }
            }

            AppScreen.LOGIN -> {
                LoginView(
                    onRegisterNav = { currentScreen = AppScreen.REGISTER },
                    onLoginSuccess = { currentScreen = AppScreen.MAIN }
                )
            }

            AppScreen.REGISTER -> {
                RegisterView(
                    onLoginNav = { currentScreen = AppScreen.LOGIN },
                    onRegisterSuccess = { currentScreen = AppScreen.MAIN }
                )
            }

            AppScreen.MAIN -> {
                MainShell()
            }
        }
    }
}

@Composable
private fun MainShell() {
    var selectedTab by rememberSaveable { mutableStateOf(HomeTab.HOME) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var cartItemCount by rememberSaveable { mutableIntStateOf(0) }
    val saveableStateHolder = rememberSaveableStateHolder()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val cartComingSoonMessage = stringResource(id = R.string.home_cart_coming_soon)
    val navItems = remember { HomeTab.entries.map { it.toRouteNavItem() } }

    BackHandler(enabled = selectedTab != HomeTab.HOME) {
        selectedTab = HomeTab.HOME
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            AnimatedVisibility(visible = selectedTab.showsSearchHeader) {
                RouteBrandHeader(
                    searchQuery = searchQuery,
                    onSearchQueryChange = { searchQuery = it },
                    onSearchSubmit = { query ->
                        val trimmed = query.trim()
                        if (trimmed.isNotEmpty()) {
                            coroutineScope.launch {
                                snackbarHostState.currentSnackbarData?.dismiss()
                                snackbarHostState.showSnackbar("Searching for \"$trimmed\"")
                            }
                        }
                    },
                    onCartClick = {
                        coroutineScope.launch {
                            snackbarHostState.currentSnackbarData?.dismiss()
                            snackbarHostState.showSnackbar(cartComingSoonMessage)
                        }
                    },
                    cartItemCount = cartItemCount,
                )
            }
        },
        bottomBar = {
            RouteBottomNavBar(
                items = navItems,
                selectedIndex = selectedTab.ordinal,
                onItemSelected = { index ->
                    val tab = HomeTab.entries[index]
                    if (tab == HomeTab.HOME || tab == HomeTab.WISHLIST) {
                        selectedTab = tab
                    }
                },
            )
        },
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            saveableStateHolder.SaveableStateProvider(key = selectedTab.name) {
                when (selectedTab) {
                    HomeTab.HOME -> HomeView(
                        searchQuery = searchQuery,
                        onCartCountUpdated = { cartItemCount = it },
                    )
                    HomeTab.WISHLIST -> WishlistView(
                        searchQuery = searchQuery,
                        onCartCountUpdated = { cartItemCount = it },
                    )
                    HomeTab.CATEGORIES, HomeTab.PROFILE -> Unit
                }
            }
        }
    }
}
