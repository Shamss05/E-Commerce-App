package com.example.assignment_3.core.network

import com.example.assignment_3.core.datastore.LocalKey
import com.example.assignment_3.core.datastore.LocalStorageService
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val localStorageService: LocalStorageService
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking {
            localStorageService.readData(LocalKey.TOKEN).firstOrNull()
        }

        val requestBuilder = chain.request().newBuilder()
        if (!token.isNullOrBlank()) {
            requestBuilder.addHeader("token", token)
        }

        return chain.proceed(requestBuilder.build())
    }
}
