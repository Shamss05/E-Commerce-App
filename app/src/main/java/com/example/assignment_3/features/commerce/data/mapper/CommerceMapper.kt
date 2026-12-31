package com.example.assignment_3.features.commerce.data.mapper

import com.example.assignment_3.features.commerce.data.models.CategoriesResponse
import com.example.assignment_3.features.commerce.data.models.ProductsResponse
import com.example.assignment_3.features.commerce.domain.entities.Category
import com.example.assignment_3.features.commerce.domain.entities.Product
import java.net.URI

private val WHITESPACE_REGEX = Regex("\\s+")

fun CategoriesResponse.toCategories(): List<Category> {
    return (data ?: listOf()).map { categoryDto ->
        Category(
            categoryDto?.id ?: "",
            categoryDto?.name ?: "",
            categoryDto?.image ?: ""
        )
    }
}

fun ProductsResponse.toProducts(): List<Product> {
    return (data ?: emptyList()).mapNotNull { productDto ->
        val id = productDto?.id?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
        val cover = sanitizeImageUrl(productDto.imageCover).orEmpty()
        val gallery = buildOrderedImages(cover, productDto.images)
        Product(
            id = id,
            name = productDto.title.orEmpty().trim(),
            image = cover,
            price = productDto.price?.toDouble().safeNonNegative(),
            priceAfterDiscount = productDto.priceAfterDiscount?.toDouble().safeNonNegative(),
            rating = productDto.ratingsAverage.safeRating(),
            description = productDto.description.orEmpty().replace(WHITESPACE_REGEX, " ").trim(),
            images = gallery,
            ratingsQuantity = (productDto.ratingsQuantity ?: 0).coerceAtLeast(0),
            sold = (productDto.sold?.toLong() ?: 0L).coerceAtLeast(0L),
            quantityInStock = (productDto.quantity ?: 0).coerceAtLeast(0),
            categoryName = productDto.category?.name.orEmpty().trim(),
            brandName = productDto.brand?.name.orEmpty().trim(),
        )
    }
}

private fun buildOrderedImages(
    imageCover: String,
    images: List<String?>?,
): List<String> = buildList {
    sanitizeImageUrl(imageCover)?.let(::add)
    images.orEmpty().forEach { url ->
        sanitizeImageUrl(url)?.let(::add)
    }
}.distinct()

private fun sanitizeImageUrl(raw: String?): String? {
    val candidate = raw?.trim()?.takeIf { it.isNotEmpty() } ?: return null
    val uri = runCatching { URI(candidate) }.getOrNull() ?: return null
    val hasValidScheme = uri.scheme.equals("https", ignoreCase = true)
    val hasValidHost = !uri.host.isNullOrBlank()
    return candidate.takeIf { hasValidScheme && hasValidHost }
}

private fun Double?.safeNonNegative(): Double =
    this?.takeIf { it.isFinite() }?.coerceAtLeast(0.0) ?: 0.0

private fun Double?.safeRating(): Double =
    this?.takeIf { it.isFinite() }?.coerceIn(0.0, 5.0) ?: 0.0
