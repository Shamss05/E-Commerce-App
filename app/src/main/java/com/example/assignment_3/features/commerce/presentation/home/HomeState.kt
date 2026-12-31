package com.example.assignment_3.features.commerce.presentation.home

import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.features.commerce.domain.entities.HomeSection

data class HomeState(
    val sections: List<Resources<HomeSection>> = listOf(
        Resources.Initial<HomeSection.BannersSection>(),
        Resources.Initial<HomeSection.CategoriesSection>(),
        Resources.Initial<HomeSection.ProductsSection>(),
    ),
    val favoriteProductIds: Set<String> = emptySet(),
    val isLoading: Boolean = false,
)
