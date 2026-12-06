package com.lihan.triply.core.data.di

import com.lihan.triply.core.data.local.AUTH_DATA_STORE_FILE_NAME
import com.lihan.triply.core.data.local.createPreferencesDataStore
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
actual val coreDataPlatformModule = module {
    single<HttpClientEngine> { Darwin.create() }
    single {
        createPreferencesDataStore {
            val directory = NSFileManager.defaultManager.URLForDirectory(
                directory = NSDocumentDirectory,
                inDomain = NSUserDomainMask,
                appropriateForURL = null,
                create = false,
                error = null,
            )
            requireNotNull(directory?.path) + "/$AUTH_DATA_STORE_FILE_NAME"
        }
    }
}
