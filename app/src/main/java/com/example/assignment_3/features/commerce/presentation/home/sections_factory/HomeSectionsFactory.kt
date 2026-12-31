package com.example.assignment_3.features.commerce.presentation.home.sections_factory

import androidx.compose.runtime.Composable
import com.example.assignment_3.core.base.Resources
import com.example.assignment_3.core.base.Status
import com.example.assignment_3.features.commerce.domain.entities.HomeSection

interface HomeSectionsFactory<T : HomeSection> {
    val sectionClass: Class<T>

    @Composable
    fun BuildUI(section: Resources<HomeSection>) {
        val typedData = section.data
            ?.takeIf { sectionClass.isInstance(it) }
            ?.let { sectionClass.cast(it) }

        when (section.status) {
            Status.SUCCESS -> BuildSuccess(typedData)
            Status.ERROR -> BuildError(typedData)
            Status.LOADING, Status.INITIAL -> BuildLoading(typedData)
        }
    }

    @Composable
    fun BuildSuccess(section: T?)

    @Composable
    fun BuildError(section: T?)

    @Composable
    fun BuildLoading(section: T?)
}
