package com.lihan.triply.core.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import okio.Path.Companion.toPath

internal const val AUTH_DATA_STORE_FILE_NAME = "triply_auth.preferences_pb"

interface TokenStorage {
    suspend fun saveSession(accessToken: String, refreshToken: String, email: String)
    suspend fun getAccessToken(): String?
    suspend fun getRefreshToken(): String?
    suspend fun getUserEmail(): String?
    suspend fun clearSession()
}

class DataStoreTokenStorage(
    private val dataStore: DataStore<Preferences>,
) : TokenStorage {

    private companion object {
        val KEY_ACCESS_TOKEN = stringPreferencesKey("access_token")
        val KEY_REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val KEY_USER_EMAIL = stringPreferencesKey("user_email")
    }

    override suspend fun saveSession(accessToken: String, refreshToken: String, email: String) {
        dataStore.edit { prefs ->
            prefs[KEY_ACCESS_TOKEN] = accessToken
            prefs[KEY_REFRESH_TOKEN] = refreshToken
            prefs[KEY_USER_EMAIL] = email
        }
    }

    override suspend fun getAccessToken(): String? = dataStore.data.first()[KEY_ACCESS_TOKEN]

    override suspend fun getRefreshToken(): String? = dataStore.data.first()[KEY_REFRESH_TOKEN]

    override suspend fun getUserEmail(): String? = dataStore.data.first()[KEY_USER_EMAIL]

    override suspend fun clearSession() {
        dataStore.edit { prefs ->
            prefs.remove(KEY_ACCESS_TOKEN)
            prefs.remove(KEY_REFRESH_TOKEN)
            prefs.remove(KEY_USER_EMAIL)
        }
    }
}

fun createPreferencesDataStore(producePath: () -> String): DataStore<Preferences> {
    return PreferenceDataStoreFactory.createWithPath(
        produceFile = { producePath().toPath() },
    )
}
