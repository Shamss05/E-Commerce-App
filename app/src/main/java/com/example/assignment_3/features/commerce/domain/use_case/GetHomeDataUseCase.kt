package com.example.assignment_3.features.commerce.domain.use_case

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.commerce.domain.entities.Category
import com.example.assignment_3.features.commerce.domain.entities.HomeSection
import com.example.assignment_3.features.commerce.domain.entities.Product
import com.example.assignment_3.features.commerce.domain.repo.CommerceRepo
import javax.inject.Inject

class GetHomeDataUseCase @Inject constructor(
    private val repo: CommerceRepo
) {
    suspend fun getData(): List<Results<HomeSection>> {
        val sections = mutableListOf<Results<HomeSection>>()

        sections.add(getBanners())

        when (val result = repo.getCategories()) {
            is Results.Fail<List<Category>> -> {
                sections.add(Results.Fail<HomeSection.CategoriesSection>(result.error))
            }

            is Results.Success<List<Category>> -> {
                val categories = result.data ?: listOf()
                sections.add(Results.Success(HomeSection.CategoriesSection(categories)))

                if (categories.isNotEmpty()) {
                    val selectedCategories = categories.shuffled().take(3)
                    selectedCategories.forEach { category ->
                        when (val productsResult = repo.getProducts(category.id)) {
                            is Results.Fail<List<Product>> -> {
                                sections.add(Results.Fail<HomeSection.ProductsSection>(productsResult.error))
                            }

                            is Results.Success<List<Product>> -> {
                                if (!productsResult.data.isNullOrEmpty()) {
                                    sections.add(
                                        Results.Success(
                                            HomeSection.ProductsSection(
                                                data = productsResult.data,
                                                title = category.name
                                            )
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        return sections
    }

    private suspend fun getBanners(): Results<HomeSection.BannersSection> =
        when (val result = repo.getBanners()) {
            is Results.Fail<List<Int>> -> Results.Fail(result.error)
            is Results.Success<List<Int>> -> Results.Success(
                HomeSection.BannersSection(result.data ?: listOf())
            )
        }
}
