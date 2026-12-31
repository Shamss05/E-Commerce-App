package com.example.assignment_3.features.auth.data.datasource.local_datasource

import com.example.assignment_3.core.datastore.LocalKey
import com.example.assignment_3.core.datastore.LocalStorageService
import com.example.assignment_3.features.auth.data.models.AuthResponseDto
import com.google.gson.Gson
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

interface AuthLocalDatasource {
    suspend fun saveToken(token: String)
    suspend fun getToken(): String?
    suspend fun saveUser(user: AuthResponseDto.UserDto)
    suspend fun getUser(): AuthResponseDto.UserDto?
    suspend fun clearSession()
}

class AuthLocalDatasourceImpl @Inject constructor(
    private val storageService: LocalStorageService,
    private val gson: Gson
) : AuthLocalDatasource {

    override suspend fun saveToken(token: String) {
        storageService.saveData(LocalKey.TOKEN, token)
    }

    override suspend fun getToken(): String? =
        storageService.readData(LocalKey.TOKEN).firstOrNull()

    override suspend fun saveUser(user: AuthResponseDto.UserDto) {
        storageService.saveData(LocalKey.USER, gson.toJson(user))
    }

    override suspend fun getUser(): AuthResponseDto.UserDto? = try {
        val json = storageService.readData(LocalKey.USER).firstOrNull()
        gson.fromJson(json, AuthResponseDto.UserDto::class.java)
    } catch (_: Throwable) {
        null
    }

    override suspend fun clearSession() {
        storageService.removeData(LocalKey.TOKEN)
        storageService.removeData(LocalKey.USER)
    }
}
