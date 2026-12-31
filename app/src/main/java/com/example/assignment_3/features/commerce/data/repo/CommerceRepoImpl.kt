package com.example.assignment_3.features.commerce.data.repo

import com.example.assignment_3.R
import com.example.assignment_3.core.network.Results
import com.example.assignment_3.core.network.safeCall
import com.example.assignment_3.features.commerce.data.datasource.api.CommerceApiClient
import com.example.assignment_3.features.commerce.data.mapper.toCategories
import com.example.assignment_3.features.commerce.data.mapper.toProducts
import com.example.assignment_3.features.commerce.domain.entities.Category
import com.example.assignment_3.features.commerce.domain.entities.Product
import com.example.assignment_3.features.commerce.domain.repo.CommerceRepo
import javax.inject.Inject

class CommerceRepoImpl @Inject constructor(
    private val commerceApiClient: CommerceApiClient
) : CommerceRepo {

    override suspend fun getBanners(): Results<List<Int>> = safeCall {
        Results.Success(
            listOf(
                R.drawable.banner_1,
                R.drawable.banner_2,
                R.drawable.banner_3,
            )
        )
    }

    override suspend fun getCategories(): Results<List<Category>> = safeCall {
        val result = commerceApiClient.getCategories()
        Results.Success(result.toCategories())
    }

    override suspend fun getProducts(category: String): Results<List<Product>> = safeCall {
        val result = commerceApiClient.getProducts(categoryId = category)
        Results.Success(result.toProducts())
    }
}
