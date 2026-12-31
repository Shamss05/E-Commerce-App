package com.example.assignment_3.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

object LocalKey {
    val TOKEN = stringPreferencesKey("token")
    val USER = stringPreferencesKey("user")
}

class LocalStorageService(private val dataStore: DataStore<Preferences>) {
    private val safeData = dataStore.data.catch { e ->
        if (e is IOException) emit(emptyPreferences()) else throw e
    }

    fun <T> readData(key: Preferences.Key<T>): Flow<T?> = safeData.map { it[key] }

    suspend fun <T> saveData(key: Preferences.Key<T>, value: T) {
        dataStore.edit { preferences ->
            preferences[key] = value
        }
    }

    suspend fun <T> removeData(key: Preferences.Key<T>) {
        dataStore.edit { preferences ->
            preferences.remove(key)
        }
    }
}
