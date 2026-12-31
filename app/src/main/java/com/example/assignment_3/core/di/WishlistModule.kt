package com.example.assignment_3.core.di

import com.example.assignment_3.features.wishlist.data.datasource.api.WishlistApiClient
import com.example.assignment_3.features.wishlist.data.repo.WishlistRepoImpl
import com.example.assignment_3.features.wishlist.domain.repo.WishlistRepo
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class WishlistModule {

    @Binds
    @Singleton
    abstract fun bindWishlistRepo(impl: WishlistRepoImpl): WishlistRepo

    companion object {
        @Provides
        @Singleton
        fun provideWishlistApiClient(retrofit: Retrofit): WishlistApiClient =
            retrofit.create(WishlistApiClient::class.java)
    }
}
