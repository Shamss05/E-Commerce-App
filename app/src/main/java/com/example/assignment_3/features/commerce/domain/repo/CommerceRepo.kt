package com.example.assignment_3.features.commerce.domain.repo

import com.example.assignment_3.core.network.Results
import com.example.assignment_3.features.commerce.domain.entities.Category
import com.example.assignment_3.features.commerce.domain.entities.Product

interface CommerceRepo {
    suspend fun getBanners(): Results<List<Int>>
    suspend fun getCategories(): Results<List<Category>>
    suspend fun getProducts(category: String): Results<List<Product>>
}
