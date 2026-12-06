package com.lihan.triply.core.data.di

import com.lihan.triply.core.data.local.AUTH_DATA_STORE_FILE_NAME
import com.lihan.triply.core.data.local.createPreferencesDataStore
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val coreDataPlatformModule = module {
    single<HttpClientEngine> { OkHttp.create() }
    single {
        val context = androidContext()
        createPreferencesDataStore {
            context.filesDir.resolve(AUTH_DATA_STORE_FILE_NAME).absolutePath
        }
    }
}
