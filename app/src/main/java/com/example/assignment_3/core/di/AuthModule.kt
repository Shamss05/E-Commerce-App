package com.example.assignment_3.core.di

import com.example.assignment_3.features.auth.data.datasource.api.AuthApiClient
import com.example.assignment_3.features.auth.data.datasource.local_datasource.AuthLocalDatasource
import com.example.assignment_3.features.auth.data.datasource.local_datasource.AuthLocalDatasourceImpl
import com.example.assignment_3.features.auth.data.repo.AuthRepoImpl
import com.example.assignment_3.features.auth.domain.repo.AuthRepo
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepo(impl: AuthRepoImpl): AuthRepo

    @Binds
    @Singleton
    abstract fun bindAuthLocalDatasource(impl: AuthLocalDatasourceImpl): AuthLocalDatasource

    companion object {
        @Provides
        @Singleton
        fun provideAuthApiClient(retrofit: Retrofit): AuthApiClient =
            retrofit.create(AuthApiClient::class.java)
    }
}
