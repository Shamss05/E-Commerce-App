package com.example.assignment_3.core.di

import com.example.assignment_3.features.commerce.data.datasource.api.CommerceApiClient
import com.example.assignment_3.features.commerce.data.repo.CommerceRepoImpl
import com.example.assignment_3.features.commerce.domain.repo.CommerceRepo
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CommerceModule {

    @Binds
    @Singleton
    abstract fun bindCommerceRepo(commerceRepoImpl: CommerceRepoImpl): CommerceRepo

    companion object {
        @Provides
        @Singleton
        fun provideCommerceApi(retrofit: Retrofit): CommerceApiClient =
            retrofit.create(CommerceApiClient::class.java)
    }
}
